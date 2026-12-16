// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionStatus;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.RollbackException;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jdbc.spi.JdbcResourceTransaction;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.IsolationDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.SynchronizationRegistry;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionObserver;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.JpaCompliance;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.internal.SynchronizationRegistryStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorOwner;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jdbc.spi.JdbcResourceTransactionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinator;

public class JdbcResourceLocalTransactionCoordinatorImpl implements TransactionCoordinator
{
    private static final CoreMessageLogger log;
    private final TransactionCoordinatorBuilder transactionCoordinatorBuilder;
    private final JdbcResourceTransactionAccess jdbcResourceTransactionAccess;
    private final TransactionCoordinatorOwner transactionCoordinatorOwner;
    private final SynchronizationRegistryStandardImpl synchronizationRegistry;
    private final JpaCompliance jpaCompliance;
    private TransactionDriverControlImpl physicalTransactionDelegate;
    private int timeOut;
    private transient List<TransactionObserver> observers;
    
    JdbcResourceLocalTransactionCoordinatorImpl(final TransactionCoordinatorBuilder transactionCoordinatorBuilder, final TransactionCoordinatorOwner owner, final JdbcResourceTransactionAccess jdbcResourceTransactionAccess) {
        this.synchronizationRegistry = new SynchronizationRegistryStandardImpl();
        this.timeOut = -1;
        this.observers = null;
        this.transactionCoordinatorBuilder = transactionCoordinatorBuilder;
        this.jdbcResourceTransactionAccess = jdbcResourceTransactionAccess;
        this.transactionCoordinatorOwner = owner;
        this.jpaCompliance = owner.getJdbcSessionOwner().getJdbcSessionContext().getJpaCompliance();
    }
    
    private Iterable<TransactionObserver> observers() {
        return (Iterable<TransactionObserver>)((this.observers == null || this.observers.isEmpty()) ? Collections.emptyList() : new ArrayList<Object>(this.observers));
    }
    
    @Override
    public TransactionDriver getTransactionDriverControl() {
        if (this.physicalTransactionDelegate == null) {
            this.physicalTransactionDelegate = new TransactionDriverControlImpl(this.jdbcResourceTransactionAccess.getResourceLocalTransaction());
        }
        return this.physicalTransactionDelegate;
    }
    
    @Override
    public void explicitJoin() {
        JdbcResourceLocalTransactionCoordinatorImpl.log.callingJoinTransactionOnNonJtaEntityManager();
    }
    
    @Override
    public boolean isJoined() {
        return this.physicalTransactionDelegate != null && this.getTransactionDriverControl().isActive(true);
    }
    
    @Override
    public void pulse() {
    }
    
    @Override
    public SynchronizationRegistry getLocalSynchronizations() {
        return this.synchronizationRegistry;
    }
    
    @Override
    public JpaCompliance getJpaCompliance() {
        return this.jpaCompliance;
    }
    
    @Override
    public boolean isActive() {
        return this.transactionCoordinatorOwner.isActive();
    }
    
    @Override
    public IsolationDelegate createIsolationDelegate() {
        return new JdbcIsolationDelegate(this.transactionCoordinatorOwner);
    }
    
    @Override
    public TransactionCoordinatorBuilder getTransactionCoordinatorBuilder() {
        return this.transactionCoordinatorBuilder;
    }
    
    @Override
    public void setTimeOut(final int seconds) {
        this.timeOut = seconds;
    }
    
    @Override
    public int getTimeOut() {
        return this.timeOut;
    }
    
    private void afterBeginCallback() {
        if (this.timeOut > 0) {
            this.transactionCoordinatorOwner.setTransactionTimeOut(this.timeOut);
        }
        this.transactionCoordinatorOwner.startTransactionBoundary();
        this.transactionCoordinatorOwner.afterTransactionBegin();
        for (final TransactionObserver observer : this.observers()) {
            observer.afterBegin();
        }
        JdbcResourceLocalTransactionCoordinatorImpl.log.trace("ResourceLocalTransactionCoordinatorImpl#afterBeginCallback");
    }
    
    private void beforeCompletionCallback() {
        JdbcResourceLocalTransactionCoordinatorImpl.log.trace("ResourceLocalTransactionCoordinatorImpl#beforeCompletionCallback");
        try {
            this.transactionCoordinatorOwner.beforeTransactionCompletion();
            this.synchronizationRegistry.notifySynchronizationsBeforeTransactionCompletion();
            for (final TransactionObserver observer : this.observers()) {
                observer.beforeCompletion();
            }
        }
        catch (final RuntimeException e) {
            if (this.physicalTransactionDelegate != null) {
                this.physicalTransactionDelegate.markRollbackOnly();
            }
            throw e;
        }
    }
    
    private void afterCompletionCallback(final boolean successful) {
        JdbcResourceLocalTransactionCoordinatorImpl.log.tracef("ResourceLocalTransactionCoordinatorImpl#afterCompletionCallback(%s)", (Object)successful);
        final int statusToSend = successful ? 3 : 5;
        this.synchronizationRegistry.notifySynchronizationsAfterTransactionCompletion(statusToSend);
        this.transactionCoordinatorOwner.afterTransactionCompletion(successful, false);
        for (final TransactionObserver observer : this.observers()) {
            observer.afterCompletion(successful, false);
        }
    }
    
    @Override
    public void addObserver(final TransactionObserver observer) {
        if (this.observers == null) {
            this.observers = new ArrayList<TransactionObserver>(6);
        }
        this.observers.add(observer);
    }
    
    @Override
    public void removeObserver(final TransactionObserver observer) {
        if (this.observers != null) {
            this.observers.remove(observer);
        }
    }
    
    static {
        log = CoreLogging.messageLogger(JdbcResourceLocalTransactionCoordinatorImpl.class);
    }
    
    public class TransactionDriverControlImpl implements TransactionDriver
    {
        private final JdbcResourceTransaction jdbcResourceTransaction;
        private boolean invalid;
        private boolean rollbackOnly;
        
        public TransactionDriverControlImpl(final JdbcResourceTransaction jdbcResourceTransaction) {
            this.rollbackOnly = false;
            this.jdbcResourceTransaction = jdbcResourceTransaction;
        }
        
        protected void invalidate() {
            this.invalid = true;
        }
        
        @Override
        public void begin() {
            this.errorIfInvalid();
            this.jdbcResourceTransaction.begin();
            JdbcResourceLocalTransactionCoordinatorImpl.this.afterBeginCallback();
        }
        
        protected void errorIfInvalid() {
            if (this.invalid) {
                throw new IllegalStateException("Physical-transaction delegate is no longer valid");
            }
        }
        
        @Override
        public void commit() {
            try {
                if (this.rollbackOnly) {
                    JdbcResourceLocalTransactionCoordinatorImpl.log.debug("On commit, transaction was marked for roll-back only, rolling back");
                    try {
                        this.rollback();
                        if (JdbcResourceLocalTransactionCoordinatorImpl.this.jpaCompliance.isJpaTransactionComplianceEnabled()) {
                            JdbcResourceLocalTransactionCoordinatorImpl.log.debug("Throwing RollbackException on roll-back of transaction marked rollback-only on commit");
                            throw new RollbackException("Transaction was marked for rollback-only");
                        }
                        return;
                    }
                    catch (final RollbackException e) {
                        throw e;
                    }
                    catch (final RuntimeException e2) {
                        JdbcResourceLocalTransactionCoordinatorImpl.log.debug("Encountered failure rolling back failed commit", e2);
                        throw e2;
                    }
                }
                JdbcResourceLocalTransactionCoordinatorImpl.this.beforeCompletionCallback();
                this.jdbcResourceTransaction.commit();
                JdbcResourceLocalTransactionCoordinatorImpl.this.afterCompletionCallback(true);
            }
            catch (final RollbackException e) {
                throw e;
            }
            catch (final RuntimeException e2) {
                try {
                    this.rollback();
                }
                catch (final RuntimeException e3) {
                    JdbcResourceLocalTransactionCoordinatorImpl.log.debug("Encountered failure rolling back failed commit", e3);
                }
                throw e2;
            }
        }
        
        @Override
        public void rollback() {
            try {
                if (this.rollbackOnly || this.jdbcResourceTransaction.getStatus() == TransactionStatus.ACTIVE) {
                    this.jdbcResourceTransaction.rollback();
                    JdbcResourceLocalTransactionCoordinatorImpl.this.afterCompletionCallback(false);
                }
            }
            finally {
                this.rollbackOnly = false;
            }
        }
        
        @Override
        public TransactionStatus getStatus() {
            return this.rollbackOnly ? TransactionStatus.MARKED_ROLLBACK : this.jdbcResourceTransaction.getStatus();
        }
        
        @Override
        public void markRollbackOnly() {
            if (this.getStatus() != TransactionStatus.ROLLED_BACK) {
                if (JdbcResourceLocalTransactionCoordinatorImpl.log.isDebugEnabled()) {
                    JdbcResourceLocalTransactionCoordinatorImpl.log.debug("JDBC transaction marked for rollback-only (exception provided for stack trace)", new Exception("exception just for purpose of providing stack trace"));
                }
                this.rollbackOnly = true;
            }
        }
    }
}
