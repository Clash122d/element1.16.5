// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.transaction;

public interface TransactionSynchronizationRegistry
{
    Object getTransactionKey();
    
    void putResource(final Object p0, final Object p1);
    
    Object getResource(final Object p0);
    
    void registerInterposedSynchronization(final Synchronization p0);
    
    int getTransactionStatus();
    
    void setRollbackOnly();
    
    boolean getRollbackOnly();
}
