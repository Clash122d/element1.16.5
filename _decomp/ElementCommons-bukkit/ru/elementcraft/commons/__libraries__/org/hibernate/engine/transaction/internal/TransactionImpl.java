// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.Synchronization;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransactionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionStatus;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.AbstractSharedSessionContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.JpaCompliance;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinator;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.spi.TransactionImplementor;

public class TransactionImpl implements TransactionImplementor
{
    private static final Logger LOG;
    private final TransactionCoordinator transactionCoordinator;
    private final JpaCompliance jpaCompliance;
    private final AbstractSharedSessionContract session;
    private TransactionCoordinator.TransactionDriver transactionDriverControl;
    
    public TransactionImpl(final TransactionCoordinator transactionCoordinator, final AbstractSharedSessionContract session) {
        this.transactionCoordinator = transactionCoordinator;
        this.jpaCompliance = session.getFactory().getSessionFactoryOptions().getJpaCompliance();
        this.session = session;
        if (session.isOpen() && transactionCoordinator.isActive()) {
            this.transactionDriverControl = transactionCoordinator.getTransactionDriverControl();
        }
        else {
            TransactionImpl.LOG.debug("TransactionImpl created on closed Session/EntityManager");
        }
        if (TransactionImpl.LOG.isDebugEnabled()) {
            TransactionImpl.LOG.debugf("On TransactionImpl creation, JpaCompliance#isJpaTransactionComplianceEnabled == %s", (Object)this.jpaCompliance.isJpaTransactionComplianceEnabled());
        }
    }
    
    @Override
    public void begin() {
        if (!this.session.isOpen()) {
            throw new IllegalStateException("Cannot begin Transaction on closed Session/EntityManager");
        }
        if (this.transactionDriverControl == null) {
            this.transactionDriverControl = this.transactionCoordinator.getTransactionDriverControl();
        }
        if (!this.isActive()) {
            TransactionImpl.LOG.debug("begin");
            this.transactionDriverControl.begin();
            return;
        }
        if (this.jpaCompliance.isJpaTransactionComplianceEnabled() || !this.transactionCoordinator.getTransactionCoordinatorBuilder().isJta()) {
            throw new IllegalStateException("Transaction already active");
        }
    }
    
    @Override
    public void commit() {
        if (!this.isActive(true)) {
            throw new IllegalStateException("Transaction not successfully started");
        }
        TransactionImpl.LOG.debug("committing");
        try {
            this.internalGetTransactionDriverControl().commit();
        }
        catch (final RuntimeException e) {
            throw this.session.getExceptionConverter().convertCommitException(e);
        }
    }
    
    public TransactionCoordinator.TransactionDriver internalGetTransactionDriverControl() {
        if (this.transactionDriverControl == null) {
            throw new IllegalStateException("Transaction was not properly begun/started");
        }
        return this.transactionDriverControl;
    }
    
    @Override
    public void rollback() {
        if (!this.isActive() && this.jpaCompliance.isJpaTransactionComplianceEnabled()) {
            throw new IllegalStateException("JPA compliance dictates throwing IllegalStateException when #rollback is called on non-active transaction");
        }
        final TransactionStatus status = this.getStatus();
        if (status == TransactionStatus.ROLLED_BACK || status == TransactionStatus.NOT_ACTIVE) {
            TransactionImpl.LOG.debug("rollback() called on an inactive transaction");
            return;
        }
        if (!status.canRollback()) {
            throw new TransactionException("Cannot rollback transaction in current status [" + status.name());
        }
        TransactionImpl.LOG.debug("rolling back");
        if (status != TransactionStatus.FAILED_COMMIT || this.allowFailedCommitToPhysicallyRollback()) {
            this.internalGetTransactionDriverControl().rollback();
        }
    }
    
    @Override
    public boolean isActive() {
        return this.isActive(true);
    }
    
    @Override
    public boolean isActive(final boolean isMarkedForRollbackConsideredActive) {
        if (this.transactionDriverControl == null) {
            if (!this.session.isOpen()) {
                return false;
            }
            this.transactionDriverControl = this.transactionCoordinator.getTransactionDriverControl();
        }
        return this.transactionDriverControl.isActive(isMarkedForRollbackConsideredActive);
    }
    
    @Override
    public TransactionStatus getStatus() {
        if (this.transactionDriverControl == null) {
            if (!this.session.isOpen()) {
                return TransactionStatus.NOT_ACTIVE;
            }
            this.transactionDriverControl = this.transactionCoordinator.getTransactionDriverControl();
        }
        return this.transactionDriverControl.getStatus();
    }
    
    @Override
    public void registerSynchronization(final Synchronization synchronization) throws HibernateException {
        this.transactionCoordinator.getLocalSynchronizations().registerSynchronization(synchronization);
    }
    
    @Override
    public void setTimeout(final int seconds) {
        this.transactionCoordinator.setTimeOut(seconds);
    }
    
    @Override
    public int getTimeout() {
        return this.transactionCoordinator.getTimeOut();
    }
    
    @Override
    public void markRollbackOnly() {
        if (this.isActive()) {
            this.internalGetTransactionDriverControl().markRollbackOnly();
        }
    }
    
    @Override
    public void setRollbackOnly() {
        if (!this.isActive()) {
            if (this.jpaCompliance.isJpaTransactionComplianceEnabled()) {
                throw new IllegalStateException("JPA compliance dictates throwing IllegalStateException when #setRollbackOnly is called on non-active transaction");
            }
            TransactionImpl.LOG.debug("#setRollbackOnly called on a not-active transaction");
        }
        else {
            this.markRollbackOnly();
        }
    }
    
    @Override
    public boolean getRollbackOnly() {
        if (!this.isActive() && this.jpaCompliance.isJpaTransactionComplianceEnabled()) {
            throw new IllegalStateException("JPA compliance dictates throwing IllegalStateException when #getRollbackOnly is called on non-active transaction");
        }
        return this.getStatus() == TransactionStatus.MARKED_ROLLBACK;
    }
    
    protected boolean allowFailedCommitToPhysicallyRollback() {
        return false;
    }
    
    static {
        LOG = CoreLogging.logger(TransactionImpl.class);
    }
}
