// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal.synchronization;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.internal.jta.JtaStatusHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class SynchronizationCallbackCoordinatorTrackingImpl extends SynchronizationCallbackCoordinatorNonTrackingImpl
{
    private static final CoreMessageLogger log;
    private volatile long registrationThreadId;
    private volatile boolean delayedCompletionHandling;
    
    public SynchronizationCallbackCoordinatorTrackingImpl(final SynchronizationCallbackTarget target) {
        super(target);
    }
    
    @Override
    public void reset() {
        super.reset();
        this.delayedCompletionHandling = false;
    }
    
    @Override
    public void afterCompletion(final int status) {
        SynchronizationCallbackCoordinatorTrackingImpl.log.tracef("Synchronization coordinator: afterCompletion(status=%s)", status);
        if (JtaStatusHelper.isRollback(status)) {
            final long currentThreadId = Thread.currentThread().getId();
            final boolean isRegistrationThread = currentThreadId == this.registrationThreadId;
            if (!isRegistrationThread) {
                this.delayedCompletionHandling = true;
                SynchronizationCallbackCoordinatorTrackingImpl.log.rollbackFromBackgroundThread(status);
                return;
            }
        }
        this.doAfterCompletion(JtaStatusHelper.isCommitted(status), false);
    }
    
    @Override
    public void synchronizationRegistered() {
        this.registrationThreadId = Thread.currentThread().getId();
    }
    
    @Override
    public void processAnyDelayedAfterCompletion() {
        if (this.delayedCompletionHandling) {
            this.doAfterCompletion(this.delayedCompletionHandling = false, true);
            throw new HibernateException("Transaction was rolled back in a different thread");
        }
    }
    
    static {
        log = CoreLogging.messageLogger(SynchronizationCallbackCoordinatorTrackingImpl.class);
    }
}
