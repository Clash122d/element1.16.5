// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.scheduler;

import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ThreadFactory;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class BoundedElasticThreadPerTaskScheduler implements Scheduler, SchedulerState.DisposeAwaiter<BoundedServices>, Scannable
{
    BoundedElasticThreadPerTaskScheduler(final int maxThreads, final int maxTaskQueuedPerThread, final ThreadFactory factory) {
        throw new UnsupportedOperationException("Unsupported in JDK lower than 21");
    }
    
    @Override
    public boolean await(final BoundedServices resource, final long timeout, final TimeUnit timeUnit) throws InterruptedException {
        return false;
    }
    
    @Override
    public Object scanUnsafe(final Attr key) {
        return null;
    }
    
    @Override
    public Disposable schedule(final Runnable task) {
        throw new UnsupportedOperationException("Unsupported in JDK lower than 21");
    }
    
    @Override
    public Worker createWorker() {
        throw new UnsupportedOperationException("Unsupported in JDK lower than 21");
    }
    
    static final class BoundedServices
    {
        private BoundedServices() {
        }
        
        BoundedServices(final BoundedElasticThreadPerTaskScheduler parent) {
        }
    }
}
