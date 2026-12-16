// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.LocalSynchronizationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.NullSynchronizationException;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.Synchronization;
import java.util.LinkedHashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.SynchronizationRegistryImplementor;

public class SynchronizationRegistryStandardImpl implements SynchronizationRegistryImplementor
{
    private static final CoreMessageLogger log;
    private LinkedHashSet<Synchronization> synchronizations;
    
    public int getNumberOfRegisteredSynchronizations() {
        return (this.synchronizations == null) ? 0 : this.synchronizations.size();
    }
    
    @Override
    public void registerSynchronization(final Synchronization synchronization) {
        if (synchronization == null) {
            throw new NullSynchronizationException();
        }
        if (this.synchronizations == null) {
            this.synchronizations = new LinkedHashSet<Synchronization>();
        }
        final boolean added = this.synchronizations.add(synchronization);
        if (!added) {
            SynchronizationRegistryStandardImpl.log.synchronizationAlreadyRegistered(synchronization);
        }
    }
    
    @Override
    public void notifySynchronizationsBeforeTransactionCompletion() {
        SynchronizationRegistryStandardImpl.log.trace("SynchronizationRegistryStandardImpl.notifySynchronizationsBeforeTransactionCompletion");
        if (this.synchronizations != null) {
            for (final Synchronization synchronization : this.synchronizations) {
                try {
                    synchronization.beforeCompletion();
                }
                catch (final Throwable t) {
                    SynchronizationRegistryStandardImpl.log.synchronizationFailed(synchronization, t);
                    throw new LocalSynchronizationException("Exception calling user Synchronization (beforeCompletion): " + synchronization.getClass().getName(), t);
                }
            }
        }
    }
    
    @Override
    public void notifySynchronizationsAfterTransactionCompletion(final int status) {
        SynchronizationRegistryStandardImpl.log.tracef("SynchronizationRegistryStandardImpl.notifySynchronizationsAfterTransactionCompletion(%s)", status);
        if (this.synchronizations != null) {
            try {
                for (final Synchronization synchronization : this.synchronizations) {
                    try {
                        synchronization.afterCompletion(status);
                    }
                    catch (final Throwable t) {
                        SynchronizationRegistryStandardImpl.log.synchronizationFailed(synchronization, t);
                        throw new LocalSynchronizationException("Exception calling user Synchronization (afterCompletion): " + synchronization.getClass().getName(), t);
                    }
                }
            }
            finally {
                this.clearSynchronizations();
            }
        }
    }
    
    @Override
    public void clearSynchronizations() {
        SynchronizationRegistryStandardImpl.log.debug("Clearing local Synchronizations");
        if (this.synchronizations != null) {
            this.synchronizations.clear();
        }
    }
    
    static {
        log = CoreLogging.messageLogger(SynchronizationRegistryStandardImpl.class);
    }
}
