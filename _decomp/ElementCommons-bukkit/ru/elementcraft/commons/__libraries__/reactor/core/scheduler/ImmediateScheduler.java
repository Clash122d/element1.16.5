// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.scheduler;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposables;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class ImmediateScheduler implements Scheduler, Scannable
{
    private static final ImmediateScheduler INSTANCE;
    static final Disposable FINISHED;
    
    public static Scheduler instance() {
        return ImmediateScheduler.INSTANCE;
    }
    
    private ImmediateScheduler() {
    }
    
    @Override
    public Disposable schedule(final Runnable task) {
        task.run();
        return ImmediateScheduler.FINISHED;
    }
    
    @Override
    public void dispose() {
    }
    
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.TERMINATED || key == Attr.CANCELLED) {
            return this.isDisposed();
        }
        if (key == Attr.NAME) {
            return "immediate";
        }
        return null;
    }
    
    @Override
    public Worker createWorker() {
        return new ImmediateSchedulerWorker();
    }
    
    static {
        (INSTANCE = new ImmediateScheduler()).init();
        FINISHED = Disposables.disposed();
    }
    
    static final class ImmediateSchedulerWorker implements Worker, Scannable
    {
        volatile boolean shutdown;
        
        @Override
        public Disposable schedule(final Runnable task) {
            if (this.shutdown) {
                throw Exceptions.failWithRejected();
            }
            task.run();
            return ImmediateScheduler.FINISHED;
        }
        
        @Override
        public void dispose() {
            this.shutdown = true;
        }
        
        @Override
        public boolean isDisposed() {
            return this.shutdown;
        }
        
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.TERMINATED || key == Attr.CANCELLED) {
                return this.shutdown;
            }
            if (key == Attr.NAME) {
                return "immediate.worker";
            }
            return null;
        }
    }
}
