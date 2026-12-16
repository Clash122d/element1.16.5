// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcSessionOwner;

public interface TransactionCoordinatorOwner
{
    boolean isActive();
    
    default void startTransactionBoundary() {
        this.getJdbcSessionOwner().startTransactionBoundary();
    }
    
    void afterTransactionBegin();
    
    void beforeTransactionCompletion();
    
    void afterTransactionCompletion(final boolean p0, final boolean p1);
    
    JdbcSessionOwner getJdbcSessionOwner();
    
    void setTransactionTimeOut(final int p0);
    
    void flushBeforeTransactionCompletion();
}
