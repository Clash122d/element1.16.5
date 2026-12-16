// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.Synchronization;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionStatus;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityTransaction;

public interface Transaction extends EntityTransaction
{
    TransactionStatus getStatus();
    
    void registerSynchronization(final Synchronization p0);
    
    void setTimeout(final int p0);
    
    int getTimeout();
    
    default void markRollbackOnly() {
        this.setRollbackOnly();
    }
}
