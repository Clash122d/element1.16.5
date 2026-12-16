// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal.synchronization;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.internal.jta.JtaStatusHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class SynchronizationCallbackCoordinatorNonTrackingImpl implements SynchronizationCallbackCoordinator
{
    private static final CoreMessageLogger log;
    private final SynchronizationCallbackTarget target;
    
    public SynchronizationCallbackCoordinatorNonTrackingImpl(final SynchronizationCallbackTarget target) {
        this.target = target;
        this.reset();
    }
    
    public void reset() {
    }
    
    @Override
    public void synchronizationRegistered() {
    }
    
    @Override
    public void beforeCompletion() {
        SynchronizationCallbackCoordinatorNonTrackingImpl.log.trace("Synchronization coordinator: beforeCompletion()");
        if (!this.target.isActive()) {
            return;
        }
        this.target.beforeCompletion();
    }
    
    @Override
    public void afterCompletion(final int status) {
        SynchronizationCallbackCoordinatorNonTrackingImpl.log.tracef("Synchronization coordinator: afterCompletion(status=%s)", status);
        this.doAfterCompletion(JtaStatusHelper.isCommitted(status), false);
    }
    
    protected void doAfterCompletion(final boolean successful, final boolean delayed) {
        SynchronizationCallbackCoordinatorNonTrackingImpl.log.tracef("Synchronization coordinator: doAfterCompletion(successful=%s, delayed=%s)", (Object)successful, delayed);
        try {
            this.target.afterCompletion(successful, delayed);
        }
        finally {
            this.reset();
        }
    }
    
    @Override
    public void processAnyDelayedAfterCompletion() {
    }
    
    static {
        log = CoreLogging.messageLogger(SynchronizationCallbackCoordinatorNonTrackingImpl.class);
    }
}
