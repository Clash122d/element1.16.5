// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal.synchronization;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.Synchronization;

public class RegisteredSynchronization implements Synchronization
{
    private static final Logger log;
    private final SynchronizationCallbackCoordinator synchronizationCallbackCoordinator;
    
    public RegisteredSynchronization(final SynchronizationCallbackCoordinator synchronizationCallbackCoordinator) {
        this.synchronizationCallbackCoordinator = synchronizationCallbackCoordinator;
    }
    
    @Override
    public void beforeCompletion() {
        RegisteredSynchronization.log.trace("Registered JTA Synchronization : beforeCompletion()");
        this.synchronizationCallbackCoordinator.beforeCompletion();
    }
    
    @Override
    public void afterCompletion(final int status) {
        RegisteredSynchronization.log.tracef("Registered JTA Synchronization : afterCompletion(%s)", status);
        this.synchronizationCallbackCoordinator.afterCompletion(status);
    }
    
    static {
        log = CoreLogging.logger(RegisteredSynchronization.class);
    }
}
