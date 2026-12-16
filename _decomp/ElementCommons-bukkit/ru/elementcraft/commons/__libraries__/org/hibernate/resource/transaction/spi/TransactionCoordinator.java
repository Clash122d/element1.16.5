// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.JpaCompliance;

public interface TransactionCoordinator
{
    TransactionCoordinatorBuilder getTransactionCoordinatorBuilder();
    
    TransactionDriver getTransactionDriverControl();
    
    SynchronizationRegistry getLocalSynchronizations();
    
    JpaCompliance getJpaCompliance();
    
    void explicitJoin();
    
    boolean isJoined();
    
    void pulse();
    
    boolean isActive();
    
    IsolationDelegate createIsolationDelegate();
    
    void addObserver(final TransactionObserver p0);
    
    void removeObserver(final TransactionObserver p0);
    
    void setTimeOut(final int p0);
    
    int getTimeOut();
    
    default boolean isTransactionActive() {
        return this.isTransactionActive(true);
    }
    
    default boolean isTransactionActive(final boolean isMarkedRollbackConsideredActive) {
        return this.isJoined() && this.getTransactionDriverControl().isActive(isMarkedRollbackConsideredActive);
    }
    
    default void invalidate() {
    }
    
    public interface TransactionDriver
    {
        void begin();
        
        void commit();
        
        void rollback();
        
        TransactionStatus getStatus();
        
        void markRollbackOnly();
        
        default boolean isActive(final boolean isMarkedRollbackConsideredActive) {
            final TransactionStatus status = this.getStatus();
            return status == TransactionStatus.ACTIVE || (isMarkedRollbackConsideredActive && status == TransactionStatus.MARKED_ROLLBACK);
        }
    }
}
