// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.util.concurrent.Callable;
import java.sql.Connection;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.WorkExecutor;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.WorkExecutorVisitable;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcSessionOwner;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorOwner;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.IsolationDelegate;

public class JdbcIsolationDelegate implements IsolationDelegate
{
    private static final CoreMessageLogger LOG;
    private final JdbcConnectionAccess connectionAccess;
    private final SqlExceptionHelper sqlExceptionHelper;
    
    public JdbcIsolationDelegate(final TransactionCoordinatorOwner transactionCoordinatorOwner) {
        this(transactionCoordinatorOwner.getJdbcSessionOwner());
    }
    
    public JdbcIsolationDelegate(final JdbcSessionOwner jdbcSessionOwner) {
        this(jdbcSessionOwner.getJdbcConnectionAccess(), jdbcSessionOwner.getSqlExceptionHelper());
    }
    
    public JdbcIsolationDelegate(final JdbcConnectionAccess connectionAccess, final SqlExceptionHelper sqlExceptionHelper) {
        this.connectionAccess = connectionAccess;
        this.sqlExceptionHelper = sqlExceptionHelper;
    }
    
    protected JdbcConnectionAccess jdbcConnectionAccess() {
        return this.connectionAccess;
    }
    
    protected SqlExceptionHelper sqlExceptionHelper() {
        return this.sqlExceptionHelper;
    }
    
    @Override
    public <T> T delegateWork(final WorkExecutorVisitable<T> work, final boolean transacted) throws HibernateException {
        boolean wasAutoCommit = false;
        try {
            final Connection connection = this.jdbcConnectionAccess().obtainConnection();
            try {
                if (transacted && connection.getAutoCommit()) {
                    wasAutoCommit = true;
                    connection.setAutoCommit(false);
                }
                final T result = work.accept(new WorkExecutor<T>(), connection);
                if (transacted) {
                    connection.commit();
                }
                return result;
            }
            catch (final Exception e) {
                try {
                    if (transacted && !connection.isClosed()) {
                        connection.rollback();
                    }
                }
                catch (final Exception exception) {
                    JdbcIsolationDelegate.LOG.unableToRollbackConnection(exception);
                }
                if (e instanceof HibernateException) {
                    throw (HibernateException)e;
                }
                if (e instanceof SQLException) {
                    throw this.sqlExceptionHelper().convert((SQLException)e, "error performing isolated work");
                }
                throw new HibernateException("error performing isolated work", e);
            }
            finally {
                if (transacted && wasAutoCommit) {
                    try {
                        connection.setAutoCommit(true);
                    }
                    catch (final Exception ignore) {
                        JdbcIsolationDelegate.LOG.trace("was unable to reset connection back to auto-commit");
                    }
                }
                try {
                    this.jdbcConnectionAccess().releaseConnection(connection);
                }
                catch (final Exception ignore) {
                    JdbcIsolationDelegate.LOG.unableToReleaseIsolatedConnection(ignore);
                }
            }
        }
        catch (final SQLException sqle) {
            throw this.sqlExceptionHelper().convert(sqle, "unable to obtain isolated JDBC connection");
        }
    }
    
    @Override
    public <T> T delegateCallable(final Callable<T> callable, final boolean transacted) throws HibernateException {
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
    
    static {
        LOG = CoreLogging.messageLogger(JdbcIsolationDelegate.class);
    }
}
