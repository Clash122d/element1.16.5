// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionSynchronizationRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.internal.jta.JtaStatusHelper;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.Synchronization;

public class SynchronizationRegistryBasedSynchronizationStrategy implements JtaSynchronizationStrategy
{
    private final SynchronizationRegistryAccess synchronizationRegistryAccess;
    
    public SynchronizationRegistryBasedSynchronizationStrategy(final SynchronizationRegistryAccess synchronizationRegistryAccess) {
        this.synchronizationRegistryAccess = synchronizationRegistryAccess;
    }
    
    @Override
    public void registerSynchronization(final Synchronization synchronization) {
        this.synchronizationRegistryAccess.getSynchronizationRegistry().registerInterposedSynchronization(synchronization);
    }
    
    @Override
    public boolean canRegisterSynchronization() {
        final TransactionSynchronizationRegistry registry = this.synchronizationRegistryAccess.getSynchronizationRegistry();
        return JtaStatusHelper.isActive(registry.getTransactionStatus()) && !registry.getRollbackOnly();
    }
}
