// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi;

public interface SynchronizationRegistryImplementor extends SynchronizationRegistry
{
    void notifySynchronizationsBeforeTransactionCompletion();
    
    void notifySynchronizationsAfterTransactionCompletion(final int p0);
    
    void clearSynchronizations();
}
