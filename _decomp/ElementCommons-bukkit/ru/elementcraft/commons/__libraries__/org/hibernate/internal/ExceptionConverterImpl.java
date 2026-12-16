// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.NoResultException;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock.PessimisticEntityLockException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.LockTimeoutException;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock.OptimisticEntityLockException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OptimisticLockException;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.StaleObjectStateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransientObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.MultipleBagFetchException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.IllegalQueryOperationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SyntaxException;
import ru.elementcraft.commons.__libraries__.org.hibernate.UnresolvableObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.NonUniqueResultException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityExistsException;
import ru.elementcraft.commons.__libraries__.org.hibernate.PersistentObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.NonUniqueObjectException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.ObjectNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryTimeoutException;
import ru.elementcraft.commons.__libraries__.org.hibernate.PessimisticLockException;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock.LockingStrategyException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.LockAcquisitionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.StaleStateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.RollbackException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ExceptionConverter;

public class ExceptionConverterImpl implements ExceptionConverter
{
    private static final EntityManagerMessageLogger log;
    private final SharedSessionContractImplementor sharedSessionContract;
    private final boolean isJpaBootstrap;
    
    public ExceptionConverterImpl(final SharedSessionContractImplementor sharedSessionContract) {
        this.sharedSessionContract = sharedSessionContract;
        this.isJpaBootstrap = sharedSessionContract.getFactory().getSessionFactoryOptions().isJpaBootstrap();
    }
    
    @Override
    public RuntimeException convertCommitException(final RuntimeException exception) {
        if (this.isJpaBootstrap) {
            try {
                this.sharedSessionContract.getTransaction().rollback();
            }
            catch (final Exception ex) {}
            return new RollbackException("Error while committing the transaction", this.wrapCommitException(exception));
        }
        return exception;
    }
    
    private Throwable wrapCommitException(final RuntimeException exception) {
        if (exception instanceof HibernateException) {
            return this.convert((HibernateException)exception);
        }
        if (!(exception instanceof PersistenceException)) {
            return exception;
        }
        final Throwable cause = (exception.getCause() == null) ? exception : exception.getCause();
        if (cause instanceof HibernateException) {
            return this.convert((HibernateException)cause);
        }
        return cause;
    }
    
    @Override
    public RuntimeException convert(final HibernateException exception, final LockOptions lockOptions) {
        if (exception instanceof StaleStateException) {
            final PersistenceException converted = this.wrapStaleStateException((StaleStateException)exception);
            this.rollbackIfNecessary(converted);
            return converted;
        }
        if (exception instanceof LockAcquisitionException) {
            final PersistenceException converted = this.wrapLockException(exception, lockOptions);
            this.rollbackIfNecessary(converted);
            return converted;
        }
        if (exception instanceof LockingStrategyException) {
            final PersistenceException converted = this.wrapLockException(exception, lockOptions);
            this.rollbackIfNecessary(converted);
            return converted;
        }
        if (exception instanceof PessimisticLockException) {
            final PersistenceException converted = this.wrapLockException(exception, lockOptions);
            this.rollbackIfNecessary(converted);
            return converted;
        }
        if (exception instanceof QueryTimeoutException) {
            final ru.elementcraft.commons.__libraries__.jakarta.persistence.QueryTimeoutException converted2 = new ru.elementcraft.commons.__libraries__.jakarta.persistence.QueryTimeoutException(exception.getMessage(), exception);
            this.rollbackIfNecessary(converted2);
            return converted2;
        }
        if (exception instanceof ObjectNotFoundException) {
            final EntityNotFoundException converted3 = new EntityNotFoundException(exception.getMessage(), exception);
            this.rollbackIfNecessary(converted3);
            return converted3;
        }
        if (exception instanceof NonUniqueObjectException || exception instanceof PersistentObjectException) {
            final EntityExistsException converted4 = new EntityExistsException(exception.getMessage(), exception);
            this.rollbackIfNecessary(converted4);
            return converted4;
        }
        if (exception instanceof NonUniqueResultException) {
            final ru.elementcraft.commons.__libraries__.jakarta.persistence.NonUniqueResultException converted5 = new ru.elementcraft.commons.__libraries__.jakarta.persistence.NonUniqueResultException(exception.getMessage(), exception);
            this.rollbackIfNecessary(converted5);
            return converted5;
        }
        if (exception instanceof UnresolvableObjectException) {
            final EntityNotFoundException converted3 = new EntityNotFoundException(exception.getMessage(), exception);
            this.rollbackIfNecessary(converted3);
            return converted3;
        }
        if (exception instanceof SyntaxException || exception instanceof SemanticException || exception instanceof IllegalQueryOperationException) {
            return new IllegalArgumentException(exception);
        }
        if (exception instanceof MultipleBagFetchException) {
            return new IllegalArgumentException(exception);
        }
        if (exception instanceof TransientObjectException) {
            try {
                this.sharedSessionContract.markForRollbackOnly();
            }
            catch (final Exception ne) {
                ExceptionConverterImpl.log.unableToMarkForRollbackOnTransientObjectException(ne);
            }
            return new IllegalStateException(exception);
        }
        this.rollbackIfNecessary(exception);
        return exception;
    }
    
    @Override
    public RuntimeException convert(final HibernateException exception) {
        return this.convert(exception, null);
    }
    
    @Override
    public RuntimeException convert(final RuntimeException exception) {
        if (exception instanceof HibernateException) {
            return this.convert((HibernateException)exception);
        }
        this.sharedSessionContract.markForRollbackOnly();
        return exception;
    }
    
    @Override
    public RuntimeException convert(final RuntimeException exception, final LockOptions lockOptions) {
        if (exception instanceof HibernateException) {
            return this.convert((HibernateException)exception, lockOptions);
        }
        this.sharedSessionContract.markForRollbackOnly();
        return exception;
    }
    
    @Override
    public JDBCException convert(final SQLException e, final String message) {
        return this.sharedSessionContract.getJdbcServices().getSqlExceptionHelper().convert(e, message);
    }
    
    protected PersistenceException wrapStaleStateException(final StaleStateException exception) {
        if (exception instanceof StaleObjectStateException) {
            final StaleObjectStateException sose = (StaleObjectStateException)exception;
            final Object identifier = sose.getIdentifier();
            if (identifier != null) {
                try {
                    final Object entity = this.sharedSessionContract.internalLoad(sose.getEntityName(), identifier, false, true);
                    if (entity instanceof Serializable) {
                        return new OptimisticLockException(exception.getMessage(), exception, entity);
                    }
                    return new OptimisticLockException(exception.getMessage(), exception);
                }
                catch (final EntityNotFoundException enfe) {
                    return new OptimisticLockException(exception.getMessage(), exception);
                }
            }
            return new OptimisticLockException(exception.getMessage(), exception);
        }
        return new OptimisticLockException(exception.getMessage(), exception);
    }
    
    protected PersistenceException wrapLockException(final HibernateException exception, final LockOptions lockOptions) {
        if (exception instanceof OptimisticEntityLockException) {
            final OptimisticEntityLockException lockException = (OptimisticEntityLockException)exception;
            return new OptimisticLockException(lockException.getMessage(), lockException, lockException.getEntity());
        }
        if (exception instanceof LockTimeoutException) {
            return new ru.elementcraft.commons.__libraries__.jakarta.persistence.LockTimeoutException(exception.getMessage(), exception, null);
        }
        if (exception instanceof PessimisticEntityLockException) {
            final PessimisticEntityLockException lockException2 = (PessimisticEntityLockException)exception;
            if (lockOptions != null && lockOptions.getTimeOut() > -1) {
                return new ru.elementcraft.commons.__libraries__.jakarta.persistence.LockTimeoutException(lockException2.getMessage(), lockException2, lockException2.getEntity());
            }
            return new ru.elementcraft.commons.__libraries__.jakarta.persistence.PessimisticLockException(lockException2.getMessage(), lockException2, lockException2.getEntity());
        }
        else {
            if (!(exception instanceof PessimisticLockException)) {
                return new OptimisticLockException(exception);
            }
            final PessimisticLockException lockException3 = (PessimisticLockException)exception;
            if (lockOptions != null && lockOptions.getTimeOut() > -1) {
                return new ru.elementcraft.commons.__libraries__.jakarta.persistence.LockTimeoutException(lockException3.getMessage(), lockException3, null);
            }
            return new ru.elementcraft.commons.__libraries__.jakarta.persistence.PessimisticLockException(lockException3.getMessage(), lockException3, null);
        }
    }
    
    private void rollbackIfNecessary(final PersistenceException e) {
        if (!(e instanceof NoResultException) && !(e instanceof ru.elementcraft.commons.__libraries__.jakarta.persistence.NonUniqueResultException) && !(e instanceof ru.elementcraft.commons.__libraries__.jakarta.persistence.LockTimeoutException) && !(e instanceof ru.elementcraft.commons.__libraries__.jakarta.persistence.QueryTimeoutException)) {
            try {
                this.sharedSessionContract.markForRollbackOnly();
            }
            catch (final Exception ne) {
                ExceptionConverterImpl.log.unableToMarkForRollbackOnPersistenceException(ne);
            }
        }
    }
    
    static {
        log = HEMLogging.messageLogger(ExceptionConverterImpl.class);
    }
}
