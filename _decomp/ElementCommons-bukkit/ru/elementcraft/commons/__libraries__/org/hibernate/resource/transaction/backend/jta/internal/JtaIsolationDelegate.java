// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.ViolatedConstraintNameExtractor;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.WorkExecutor;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.NotSupportedException;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.Transaction;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.SystemException;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.WorkExecutorVisitable;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.internal.SQLStateConversionDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcSessionOwner;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorOwner;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import java.sql.SQLException;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.IsolationDelegate;

public class JtaIsolationDelegate implements IsolationDelegate
{
    private static final CoreMessageLogger LOG;
    private final JdbcConnectionAccess connectionAccess;
    private final BiFunction<SQLException, String, JDBCException> sqlExceptionConverter;
    private final TransactionManager transactionManager;
    
    public JtaIsolationDelegate(final TransactionCoordinatorOwner transactionCoordinatorOwner, final TransactionManager transactionManager) {
        this(transactionCoordinatorOwner.getJdbcSessionOwner(), transactionManager);
    }
    
    public JtaIsolationDelegate(final JdbcSessionOwner jdbcSessionOwner, final TransactionManager transactionManager) {
        this(jdbcSessionOwner.getJdbcConnectionAccess(), jdbcSessionOwner.getSqlExceptionHelper(), transactionManager);
    }
    
    public JtaIsolationDelegate(final JdbcConnectionAccess connectionAccess, final SqlExceptionHelper sqlExceptionConverter, final TransactionManager transactionManager) {
        this.connectionAccess = connectionAccess;
        this.transactionManager = transactionManager;
        if (sqlExceptionConverter != null) {
            Objects.requireNonNull(sqlExceptionConverter);
            this.sqlExceptionConverter = sqlExceptionConverter::convert;
        }
        else {
            final SQLStateConversionDelegate delegate = new SQLStateConversionDelegate(() -> {
                throw new AssertionFailure("Unexpected call to ConversionContext.getViolatedConstraintNameExtractor");
            });
            this.sqlExceptionConverter = (BiFunction<SQLException, String, JDBCException>)((sqlException, message) -> delegate.convert(sqlException, message, null));
        }
    }
    
    private JdbcConnectionAccess jdbcConnectionAccess() {
        return this.connectionAccess;
    }
    
    private BiFunction<SQLException, String, JDBCException> sqlExceptionConverter() {
        return this.sqlExceptionConverter;
    }
    
    @Override
    public <T> T delegateWork(final WorkExecutorVisitable<T> work, final boolean transacted) throws HibernateException {
        return this.doInSuspendedTransaction(() -> transacted ? this.doInNewTransaction(() -> this.doTheWork((WorkExecutorVisitable<Object>)work), this.transactionManager) : this.doTheWork((WorkExecutorVisitable<Object>)work));
    }
    
    @Override
    public <T> T delegateCallable(final Callable<T> callable, final boolean transacted) throws HibernateException {
        return this.doInSuspendedTransaction(() -> transacted ? this.doInNewTransaction(() -> call((Callable<Object>)callable), this.transactionManager) : call((Callable<Object>)callable));
    }
    
    private static <T> T call(final Callable<T> callable) {
        try {
            return callable.call();
        }
        catch (final HibernateException e) {
            throw e;
        }
        catch (final Exception e2) {
            throw new HibernateException(e2);
        }
    }
    
    private <T> T doInSuspendedTransaction(final HibernateCallable<T> callable) {
        Throwable originalException = null;
        try {
            final Transaction surroundingTransaction = this.transactionManager.suspend();
            if (surroundingTransaction != null) {
                JtaIsolationDelegate.LOG.debugf("Surrounding JTA transaction suspended [%s]", surroundingTransaction);
            }
            try {
                return callable.call();
            }
            catch (final Throwable t1) {
                originalException = t1;
                try {
                    if (surroundingTransaction != null) {
                        this.transactionManager.resume(surroundingTransaction);
                        JtaIsolationDelegate.LOG.debugf("Surrounding JTA transaction resumed [%s]", surroundingTransaction);
                    }
                }
                catch (final Throwable t2) {
                    if (originalException == null) {
                        originalException = new HibernateException("Unable to resume previously suspended transaction", t2);
                    }
                    else {
                        originalException.addSuppressed(t2);
                    }
                }
            }
            finally {
                try {
                    if (surroundingTransaction != null) {
                        this.transactionManager.resume(surroundingTransaction);
                        JtaIsolationDelegate.LOG.debugf("Surrounding JTA transaction resumed [%s]", surroundingTransaction);
                    }
                }
                catch (final Throwable t3) {
                    if (originalException == null) {
                        originalException = new HibernateException("Unable to resume previously suspended transaction", t3);
                    }
                    else {
                        originalException.addSuppressed(t3);
                    }
                }
            }
        }
        catch (final SystemException e) {
            originalException = new HibernateException("Unable to suspend current JTA transaction", e);
        }
        ExceptionHelper.doThrow(originalException);
        return null;
    }
    
    private <T> T doInNewTransaction(final HibernateCallable<T> callable, final TransactionManager transactionManager) {
        try {
            transactionManager.begin();
            try {
                final T result = callable.call();
                transactionManager.commit();
                return result;
            }
            catch (final Exception e) {
                try {
                    transactionManager.rollback();
                }
                catch (final Exception exception) {
                    JtaIsolationDelegate.LOG.unableToRollbackIsolatedTransaction(e, exception);
                }
                throw new HibernateException("Could not apply work", e);
            }
        }
        catch (final SystemException | NotSupportedException e) {
            throw new HibernateException("Unable to start isolated transaction", e);
        }
    }
    
    private <T> T doTheWork(final WorkExecutorVisitable<T> work) {
        try {
            final Connection connection = this.jdbcConnectionAccess().obtainConnection();
            try {
                return work.accept(new WorkExecutor<T>(), connection);
            }
            catch (final HibernateException e) {
                throw e;
            }
            catch (final Exception e2) {
                throw new HibernateException("Unable to perform isolated work", e2);
            }
            finally {
                try {
                    this.jdbcConnectionAccess().releaseConnection(connection);
                }
                catch (final Throwable throwable) {
                    JtaIsolationDelegate.LOG.unableToReleaseIsolatedConnection(throwable);
                }
            }
        }
        catch (final SQLException e3) {
            final JDBCException jdbcException = this.sqlExceptionConverter().apply(e3, "unable to obtain isolated JDBC connection");
            if (jdbcException == null) {
                throw new HibernateException("Unable to obtain isolated JDBC connection", e3);
            }
            throw jdbcException;
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(JtaIsolationDelegate.class);
    }
    
    private interface HibernateCallable<T>
    {
        T call() throws HibernateException;
    }
}
