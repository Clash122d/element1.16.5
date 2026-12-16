// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal.synchronization;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.Synchronization;

public interface SynchronizationCallbackCoordinator extends Synchronization
{
    void synchronizationRegistered();
    
    void processAnyDelayedAfterCompletion();
}
