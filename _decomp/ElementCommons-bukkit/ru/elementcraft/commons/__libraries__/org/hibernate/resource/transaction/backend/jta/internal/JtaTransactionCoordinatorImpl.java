// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.IsolationDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.SynchronizationRegistry;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.UserTransaction;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.JpaCompliance;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.TransactionRequiredForJoinException;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionStatus;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.Synchronization;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal.synchronization.RegisteredSynchronization;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal.synchronization.SynchronizationCallbackCoordinatorNonTrackingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal.synchronization.SynchronizationCallbackCoordinatorTrackingImpl;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcSessionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionObserver;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.internal.SynchronizationRegistryStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal.synchronization.SynchronizationCallbackCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorOwner;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorBuilder;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal.synchronization.SynchronizationCallbackTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinator;

public class JtaTransactionCoordinatorImpl implements TransactionCoordinator, SynchronizationCallbackTarget
{
    private static final Logger log;
    private final TransactionCoordinatorBuilder transactionCoordinatorBuilder;
    private final TransactionCoordinatorOwner transactionCoordinatorOwner;
    private final JtaPlatform jtaPlatform;
    private final boolean autoJoinTransactions;
    private final boolean preferUserTransactions;
    private final boolean performJtaThreadTracking;
    private boolean synchronizationRegistered;
    private SynchronizationCallbackCoordinator callbackCoordinator;
    private TransactionDriverControlImpl physicalTransactionDelegate;
    private final SynchronizationRegistryStandardImpl synchronizationRegistry;
    private int timeOut;
    private transient List<TransactionObserver> observers;
    
    JtaTransactionCoordinatorImpl(final TransactionCoordinatorBuilder transactionCoordinatorBuilder, final TransactionCoordinatorOwner owner, final boolean autoJoinTransactions, final JtaPlatform jtaPlatform) {
        this.synchronizationRegistry = new SynchronizationRegistryStandardImpl();
        this.timeOut = -1;
        this.observers = null;
        this.transactionCoordinatorBuilder = transactionCoordinatorBuilder;
        this.transactionCoordinatorOwner = owner;
        this.autoJoinTransactions = autoJoinTransactions;
        final JdbcSessionContext jdbcSessionContext = owner.getJdbcSessionOwner().getJdbcSessionContext();
        this.jtaPlatform = jtaPlatform;
        this.preferUserTransactions = jdbcSessionContext.isPreferUserTransaction();
        this.performJtaThreadTracking = jdbcSessionContext.isJtaTrackByThread();
        this.synchronizationRegistered = false;
        this.pulse();
    }
    
    public JtaTransactionCoordinatorImpl(final TransactionCoordinatorBuilder transactionCoordinatorBuilder, final TransactionCoordinatorOwner owner, final boolean autoJoinTransactions, final JtaPlatform jtaPlatform, final boolean preferUserTransactions, final boolean performJtaThreadTracking, final TransactionObserver... observers) {
        this.synchronizationRegistry = new SynchronizationRegistryStandardImpl();
        this.timeOut = -1;
        this.observers = null;
        this.transactionCoordinatorBuilder = transactionCoordinatorBuilder;
        this.transactionCoordinatorOwner = owner;
        this.autoJoinTransactions = autoJoinTransactions;
        this.jtaPlatform = jtaPlatform;
        this.preferUserTransactions = preferUserTransactions;
        this.performJtaThreadTracking = performJtaThreadTracking;
        if (observers != null) {
            Collections.addAll(this.observers = new ArrayList<TransactionObserver>(observers.length), observers);
        }
        this.synchronizationRegistered = false;
        this.pulse();
    }
    
    private Iterable<TransactionObserver> observers() {
        return (Iterable<TransactionObserver>)((this.observers == null) ? Collections.emptyList() : new ArrayList<Object>(this.observers));
    }
    
    public SynchronizationCallbackCoordinator getSynchronizationCallbackCoordinator() {
        if (this.callbackCoordinator == null) {
            this.callbackCoordinator = (this.performJtaThreadTracking ? new SynchronizationCallbackCoordinatorTrackingImpl(this) : new SynchronizationCallbackCoordinatorNonTrackingImpl(this));
        }
        return this.callbackCoordinator;
    }
    
    @Override
    public void pulse() {
        if (!this.autoJoinTransactions) {
            return;
        }
        if (this.synchronizationRegistered) {
            return;
        }
        if (!this.jtaPlatform.canRegisterSynchronization()) {
            JtaTransactionCoordinatorImpl.log.trace("JTA platform says we cannot currently register synchronization; skipping");
            return;
        }
        this.joinJtaTransaction();
    }
    
    private void joinJtaTransaction() {
        if (this.synchronizationRegistered) {
            return;
        }
        this.jtaPlatform.registerSynchronization(new RegisteredSynchronization(this.getSynchronizationCallbackCoordinator()));
        this.getSynchronizationCallbackCoordinator().synchronizationRegistered();
        this.synchronizationRegistered = true;
        JtaTransactionCoordinatorImpl.log.debug("Hibernate RegisteredSynchronization successfully registered with JTA platform");
        this.getTransactionCoordinatorOwner().startTransactionBoundary();
    }
    
    @Override
    public void explicitJoin() {
        if (this.synchronizationRegistered) {
            JtaTransactionCoordinatorImpl.log.debug("JTA transaction was already joined (RegisteredSynchronization already registered)");
            return;
        }
        if (this.getTransactionDriverControl().getStatus() != TransactionStatus.ACTIVE) {
            throw new TransactionRequiredForJoinException("Explicitly joining a JTA transaction requires a JTA transaction be currently active");
        }
        this.joinJtaTransaction();
    }
    
    @Override
    public boolean isJoined() {
        return this.synchronizationRegistered;
    }
    
    public boolean isSynchronizationRegistered() {
        return this.synchronizationRegistered;
    }
    
    public TransactionCoordinatorOwner getTransactionCoordinatorOwner() {
        return this.transactionCoordinatorOwner;
    }
    
    @Override
    public JpaCompliance getJpaCompliance() {
        return this.transactionCoordinatorOwner.getJdbcSessionOwner().getJdbcSessionContext().getJpaCompliance();
    }
    
    @Override
    public TransactionDriver getTransactionDriverControl() {
        if (this.physicalTransactionDelegate == null) {
            this.physicalTransactionDelegate = this.makePhysicalTransactionDelegate();
        }
        return this.physicalTransactionDelegate;
    }
    
    private TransactionDriverControlImpl makePhysicalTransactionDelegate() {
        JtaTransactionAdapter adapter;
        if (this.preferUserTransactions) {
            adapter = this.makeUserTransactionAdapter();
            if (adapter == null) {
                JtaTransactionCoordinatorImpl.log.debug("Unable to access UserTransaction, attempting to use TransactionManager instead");
                adapter = this.makeTransactionManagerAdapter();
            }
        }
        else {
            adapter = this.makeTransactionManagerAdapter();
            if (adapter == null) {
                JtaTransactionCoordinatorImpl.log.debug("Unable to access TransactionManager, attempting to use UserTransaction instead");
                adapter = this.makeUserTransactionAdapter();
            }
        }
        if (adapter == null) {
            throw new JtaPlatformInaccessibleException("Unable to access TransactionManager or UserTransaction to make physical transaction delegate");
        }
        return new TransactionDriverControlImpl(adapter);
    }
    
    private JtaTransactionAdapter makeUserTransactionAdapter() {
        try {
            final UserTransaction userTransaction = this.jtaPlatform.retrieveUserTransaction();
            if (userTransaction != null) {
                return new JtaTransactionAdapterUserTransactionImpl(userTransaction);
            }
            JtaTransactionCoordinatorImpl.log.debug("JtaPlatform#retrieveUserTransaction returned null");
        }
        catch (final Exception exception) {
            JtaTransactionCoordinatorImpl.log.debugf("JtaPlatform#retrieveUserTransaction threw an exception [%s]", exception.getMessage());
        }
        return null;
    }
    
    private JtaTransactionAdapter makeTransactionManagerAdapter() {
        try {
            final TransactionManager transactionManager = this.jtaPlatform.retrieveTransactionManager();
            if (transactionManager != null) {
                return new JtaTransactionAdapterTransactionManagerImpl(transactionManager);
            }
            JtaTransactionCoordinatorImpl.log.debug("JtaPlatform#retrieveTransactionManager returned null");
        }
        catch (final Exception exception) {
            JtaTransactionCoordinatorImpl.log.debugf("JtaPlatform#retrieveTransactionManager threw an exception [%s]", exception.getMessage());
        }
        return null;
    }
    
    @Override
    public SynchronizationRegistry getLocalSynchronizations() {
        return this.synchronizationRegistry;
    }
    
    @Override
    public boolean isActive() {
        return this.transactionCoordinatorOwner.isActive();
    }
    
    public boolean isJtaTransactionCurrentlyActive() {
        return this.getTransactionDriverControl().getStatus() == TransactionStatus.ACTIVE;
    }
    
    @Override
    public IsolationDelegate createIsolationDelegate() {
        return new JtaIsolationDelegate(this.transactionCoordinatorOwner, this.jtaPlatform.retrieveTransactionManager());
    }
    
    @Override
    public TransactionCoordinatorBuilder getTransactionCoordinatorBuilder() {
        return this.transactionCoordinatorBuilder;
    }
    
    @Override
    public void setTimeOut(final int seconds) {
        this.timeOut = seconds;
        this.physicalTransactionDelegate.jtaTransactionAdapter.setTimeOut(seconds);
    }
    
    @Override
    public int getTimeOut() {
        return this.timeOut;
    }
    
    @Override
    public void invalidate() {
        if (this.physicalTransactionDelegate != null) {
            this.physicalTransactionDelegate.invalidate();
        }
        this.physicalTransactionDelegate = null;
    }
    
    @Override
    public void beforeCompletion() {
        try {
            this.transactionCoordinatorOwner.beforeTransactionCompletion();
        }
        catch (final Exception e) {
            this.physicalTransactionDelegate.markRollbackOnly();
            throw e;
        }
        finally {
            this.synchronizationRegistry.notifySynchronizationsBeforeTransactionCompletion();
            for (final TransactionObserver observer : this.observers()) {
                observer.beforeCompletion();
            }
        }
    }
    
    @Override
    public void afterCompletion(final boolean successful, final boolean delayed) {
        if (!this.transactionCoordinatorOwner.isActive()) {
            return;
        }
        final int statusToSend = successful ? 3 : 5;
        this.synchronizationRegistry.notifySynchronizationsAfterTransactionCompletion(statusToSend);
        this.transactionCoordinatorOwner.afterTransactionCompletion(successful, delayed);
        for (final TransactionObserver observer : this.observers()) {
            observer.afterCompletion(successful, delayed);
        }
        this.synchronizationRegistered = false;
    }
    
    @Override
    public void addObserver(final TransactionObserver observer) {
        if (this.observers == null) {
            this.observers = new ArrayList<TransactionObserver>(3);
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
        log = CoreLogging.logger(JtaTransactionCoordinatorImpl.class);
    }
    
    public class TransactionDriverControlImpl implements TransactionDriver
    {
        private final JtaTransactionAdapter jtaTransactionAdapter;
        private boolean invalid;
        
        public TransactionDriverControlImpl(final JtaTransactionAdapter jtaTransactionAdapter) {
            this.jtaTransactionAdapter = jtaTransactionAdapter;
        }
        
        protected void invalidate() {
            this.invalid = true;
        }
        
        @Override
        public void begin() {
            this.errorIfInvalid();
            this.jtaTransactionAdapter.begin();
            JtaTransactionCoordinatorImpl.this.joinJtaTransaction();
        }
        
        protected void errorIfInvalid() {
            if (this.invalid) {
                throw new IllegalStateException("Physical-transaction delegate is no longer valid");
            }
        }
        
        @Override
        public void commit() {
            this.errorIfInvalid();
            JtaTransactionCoordinatorImpl.this.getTransactionCoordinatorOwner().flushBeforeTransactionCompletion();
            this.jtaTransactionAdapter.commit();
        }
        
        @Override
        public void rollback() {
            this.errorIfInvalid();
            this.jtaTransactionAdapter.rollback();
        }
        
        @Override
        public TransactionStatus getStatus() {
            return this.jtaTransactionAdapter.getStatus();
        }
        
        @Override
        public void markRollbackOnly() {
            if (this.jtaTransactionAdapter.getStatus() != TransactionStatus.NOT_ACTIVE) {
                this.jtaTransactionAdapter.markRollbackOnly();
            }
        }
    }
}
