// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.scheduler;

import java.util.concurrent.Executor;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.function.Supplier;

final class SingleScheduler implements Scheduler, Supplier<ScheduledExecutorService>, Scannable, SchedulerState.DisposeAwaiter<ScheduledExecutorService>
{
    static final AtomicLong COUNTER;
    static final ScheduledExecutorService TERMINATED;
    final ThreadFactory factory;
    volatile SchedulerState<ScheduledExecutorService> state;
    private static final AtomicReferenceFieldUpdater<SingleScheduler, SchedulerState> STATE;
    private static final SchedulerState<ScheduledExecutorService> INIT;
    static final /* synthetic */ boolean $assertionsDisabled;
    
    SingleScheduler(final ThreadFactory factory) {
        this.factory = factory;
        SingleScheduler.STATE.lazySet(this, SingleScheduler.INIT);
    }
    
    @Override
    public ScheduledExecutorService get() {
        final ScheduledThreadPoolExecutor e = (ScheduledThreadPoolExecutor)Executors.newScheduledThreadPool(1, this.factory);
        e.setRemoveOnCancelPolicy(true);
        e.setMaximumPoolSize(1);
        return e;
    }
    
    @Override
    public boolean isDisposed() {
        final SchedulerState<ScheduledExecutorService> current = this.state;
        return current != SingleScheduler.INIT && current.currentResource == SingleScheduler.TERMINATED;
    }
    
    @Override
    public void init() {
        final SchedulerState<ScheduledExecutorService> a = this.state;
        if (a == SingleScheduler.INIT) {
            final SchedulerState<ScheduledExecutorService> b = SchedulerState.init(Schedulers.decorateExecutorService(this, this.get()));
            if (!SingleScheduler.STATE.compareAndSet(this, SingleScheduler.INIT, b)) {
                b.currentResource.shutdownNow();
                if (this.isDisposed()) {
                    throw new IllegalStateException("Initializing a disposed scheduler is not permitted");
                }
            }
            return;
        }
        if (a.currentResource == SingleScheduler.TERMINATED) {
            throw new IllegalStateException("Initializing a disposed scheduler is not permitted");
        }
    }
    
    @Override
    public void start() {
        final SchedulerState<ScheduledExecutorService> a = this.state;
        if (a.currentResource != SingleScheduler.TERMINATED) {
            return;
        }
        final SchedulerState<ScheduledExecutorService> b = SchedulerState.init(Schedulers.decorateExecutorService(this, this.get()));
        if (SingleScheduler.STATE.compareAndSet(this, a, b)) {
            return;
        }
        b.currentResource.shutdownNow();
    }
    
    @Override
    public boolean await(final ScheduledExecutorService resource, final long timeout, final TimeUnit timeUnit) throws InterruptedException {
        return resource.awaitTermination(timeout, timeUnit);
    }
    
    @Override
    public void dispose() {
        final SchedulerState<ScheduledExecutorService> previous = this.state;
        if (previous.currentResource == SingleScheduler.TERMINATED) {
            assert previous.initialResource != null;
            previous.initialResource.shutdownNow();
        }
        else {
            final SchedulerState<ScheduledExecutorService> terminated = SchedulerState.transition(previous.currentResource, SingleScheduler.TERMINATED, this);
            SingleScheduler.STATE.compareAndSet(this, previous, terminated);
            assert terminated.initialResource != null;
            terminated.initialResource.shutdownNow();
        }
    }
    
    @Override
    public Mono<Void> disposeGracefully() {
        return Mono.defer(() -> {
            final SchedulerState<ScheduledExecutorService> previous = this.state;
            if (previous.currentResource == SingleScheduler.TERMINATED) {
                return previous.onDispose;
            }
            else {
                final SchedulerState<ScheduledExecutorService> terminated = SchedulerState.transition(previous.currentResource, SingleScheduler.TERMINATED, this);
                SingleScheduler.STATE.compareAndSet(this, previous, terminated);
                if (!SingleScheduler.$assertionsDisabled && terminated.initialResource == null) {
                    throw new AssertionError();
                }
                else {
                    terminated.initialResource.shutdown();
                    return terminated.onDispose;
                }
            }
        });
    }
    
    @Override
    public Disposable schedule(final Runnable task) {
        final ScheduledExecutorService executor = this.state.currentResource;
        return Schedulers.directSchedule(executor, task, null, 0L, TimeUnit.MILLISECONDS);
    }
    
    @Override
    public Disposable schedule(final Runnable task, final long delay, final TimeUnit unit) {
        return Schedulers.directSchedule(this.state.currentResource, task, null, delay, unit);
    }
    
    @Override
    public Disposable schedulePeriodically(final Runnable task, final long initialDelay, final long period, final TimeUnit unit) {
        return Schedulers.directSchedulePeriodically(this.state.currentResource, task, initialDelay, period, unit);
    }
    
    @Override
    public String toString() {
        final StringBuilder ts = new StringBuilder("single").append('(');
        if (this.factory instanceof ReactorThreadFactory) {
            ts.append('\"').append(((ReactorThreadFactory)this.factory).get()).append('\"');
        }
        return ts.append(')').toString();
    }
    
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.TERMINATED || key == Attr.CANCELLED) {
            return this.isDisposed();
        }
        if (key == Attr.NAME) {
            return this.toString();
        }
        if (key == Attr.CAPACITY || key == Attr.BUFFERED) {
            return 1;
        }
        return Schedulers.scanExecutor(this.state.currentResource, key);
    }
    
    @Override
    public Worker createWorker() {
        return new ExecutorServiceWorker(this.state.currentResource);
    }
    
    static {
        COUNTER = new AtomicLong();
        (TERMINATED = Executors.newSingleThreadScheduledExecutor()).shutdownNow();
        STATE = AtomicReferenceFieldUpdater.newUpdater(SingleScheduler.class, SchedulerState.class, "state");
        INIT = SchedulerState.init(SingleScheduler.TERMINATED);
    }
}
