// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.scheduler;

import java.util.concurrent.Executors;
import java.util.concurrent.Executor;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.function.Supplier;

final class ParallelScheduler implements Scheduler, Supplier<ScheduledExecutorService>, SchedulerState.DisposeAwaiter<ScheduledExecutorService[]>, Scannable
{
    static final ScheduledExecutorService TERMINATED;
    static final ScheduledExecutorService[] SHUTDOWN;
    static final AtomicLong COUNTER;
    final int n;
    final ThreadFactory factory;
    volatile SchedulerState<ScheduledExecutorService[]> state;
    private static final AtomicReferenceFieldUpdater<ParallelScheduler, SchedulerState> STATE;
    int roundRobin;
    
    ParallelScheduler(final int n, final ThreadFactory factory) {
        if (n <= 0) {
            throw new IllegalArgumentException("n > 0 required but it was " + n);
        }
        this.n = n;
        this.factory = factory;
    }
    
    @Override
    public ScheduledExecutorService get() {
        final ScheduledThreadPoolExecutor poolExecutor = new ScheduledThreadPoolExecutor(1, this.factory);
        poolExecutor.setMaximumPoolSize(1);
        poolExecutor.setRemoveOnCancelPolicy(true);
        return poolExecutor;
    }
    
    @Override
    public boolean isDisposed() {
        final SchedulerState<ScheduledExecutorService[]> current = this.state;
        return current != null && current.currentResource == ParallelScheduler.SHUTDOWN;
    }
    
    @Override
    public void init() {
        final SchedulerState<ScheduledExecutorService[]> a = this.state;
        if (a == null) {
            final SchedulerState<ScheduledExecutorService[]> b = SchedulerState.init(new ScheduledExecutorService[this.n]);
            for (int i = 0; i < this.n; ++i) {
                b.currentResource[i] = Schedulers.decorateExecutorService(this, this.get());
            }
            if (!ParallelScheduler.STATE.compareAndSet(this, null, b)) {
                for (final ScheduledExecutorService exec : b.currentResource) {
                    exec.shutdownNow();
                }
                if (this.isDisposed()) {
                    throw new IllegalStateException("Initializing a disposed scheduler is not permitted");
                }
            }
            return;
        }
        if (a.currentResource == ParallelScheduler.SHUTDOWN) {
            throw new IllegalStateException("Initializing a disposed scheduler is not permitted");
        }
    }
    
    @Override
    public void start() {
        final SchedulerState<ScheduledExecutorService[]> a = this.state;
        if (a != null && a.currentResource != ParallelScheduler.SHUTDOWN) {
            return;
        }
        final SchedulerState<ScheduledExecutorService[]> b = SchedulerState.init(new ScheduledExecutorService[this.n]);
        for (int i = 0; i < this.n; ++i) {
            b.currentResource[i] = Schedulers.decorateExecutorService(this, this.get());
        }
        if (ParallelScheduler.STATE.compareAndSet(this, a, b)) {
            return;
        }
        for (final ScheduledExecutorService exec : b.currentResource) {
            exec.shutdownNow();
        }
    }
    
    @Override
    public boolean await(final ScheduledExecutorService[] resource, final long timeout, final TimeUnit timeUnit) throws InterruptedException {
        for (final ScheduledExecutorService executor : resource) {
            if (!executor.awaitTermination(timeout, timeUnit)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public void dispose() {
        final SchedulerState<ScheduledExecutorService[]> previous = this.state;
        if (previous != null && previous.currentResource == ParallelScheduler.SHUTDOWN) {
            if (previous.initialResource != null) {
                for (final ScheduledExecutorService executor : previous.initialResource) {
                    executor.shutdownNow();
                }
            }
            return;
        }
        final SchedulerState<ScheduledExecutorService[]> shutdown = SchedulerState.transition((ScheduledExecutorService[])((previous == null) ? null : ((ScheduledExecutorService[])previous.currentResource)), ParallelScheduler.SHUTDOWN, this);
        ParallelScheduler.STATE.compareAndSet(this, previous, shutdown);
        if (shutdown.initialResource != null) {
            for (final ScheduledExecutorService executor2 : shutdown.initialResource) {
                executor2.shutdownNow();
            }
        }
    }
    
    @Override
    public Mono<Void> disposeGracefully() {
        return Mono.defer(() -> {
            final SchedulerState<ScheduledExecutorService[]> previous = this.state;
            if (previous != null && previous.currentResource == ParallelScheduler.SHUTDOWN) {
                return previous.onDispose;
            }
            else {
                final SchedulerState<ScheduledExecutorService[]> shutdown = SchedulerState.transition((ScheduledExecutorService[])((previous == null) ? null : ((ScheduledExecutorService[])previous.currentResource)), ParallelScheduler.SHUTDOWN, this);
                ParallelScheduler.STATE.compareAndSet(this, previous, shutdown);
                if (shutdown.initialResource != null) {
                    final ScheduledExecutorService[] array = shutdown.initialResource;
                    int i = 0;
                    for (int length = array.length; i < length; ++i) {
                        final ScheduledExecutorService executor = array[i];
                        executor.shutdown();
                    }
                }
                return shutdown.onDispose;
            }
        });
    }
    
    ScheduledExecutorService pick() {
        SchedulerState<ScheduledExecutorService[]> a = this.state;
        if (a == null) {
            this.init();
            a = this.state;
            if (a == null) {
                throw new IllegalStateException("executors uninitialized after implicit init()");
            }
        }
        if (a.currentResource != ParallelScheduler.SHUTDOWN) {
            int idx = this.roundRobin;
            if (idx == this.n) {
                idx = 0;
                this.roundRobin = 1;
            }
            else {
                this.roundRobin = idx + 1;
            }
            return a.currentResource[idx];
        }
        return ParallelScheduler.TERMINATED;
    }
    
    @Override
    public Disposable schedule(final Runnable task) {
        return Schedulers.directSchedule(this.pick(), task, null, 0L, TimeUnit.MILLISECONDS);
    }
    
    @Override
    public Disposable schedule(final Runnable task, final long delay, final TimeUnit unit) {
        return Schedulers.directSchedule(this.pick(), task, null, delay, unit);
    }
    
    @Override
    public Disposable schedulePeriodically(final Runnable task, final long initialDelay, final long period, final TimeUnit unit) {
        return Schedulers.directSchedulePeriodically(this.pick(), task, initialDelay, period, unit);
    }
    
    @Override
    public String toString() {
        final StringBuilder ts = new StringBuilder("parallel").append('(').append(this.n);
        if (this.factory instanceof ReactorThreadFactory) {
            ts.append(",\"").append(((ReactorThreadFactory)this.factory).get()).append('\"');
        }
        ts.append(')');
        return ts.toString();
    }
    
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.TERMINATED || key == Attr.CANCELLED) {
            return this.isDisposed();
        }
        if (key == Attr.CAPACITY || key == Attr.BUFFERED) {
            return this.n;
        }
        if (key == Attr.NAME) {
            return this.toString();
        }
        return null;
    }
    
    @Override
    public Stream<? extends Scannable> inners() {
        return Stream.of((Object[])this.state.currentResource).map(exec -> key -> Schedulers.scanExecutor(exec, key));
    }
    
    @Override
    public Worker createWorker() {
        return new ExecutorServiceWorker(this.pick());
    }
    
    static {
        SHUTDOWN = new ScheduledExecutorService[0];
        COUNTER = new AtomicLong();
        (TERMINATED = Executors.newSingleThreadScheduledExecutor()).shutdownNow();
        STATE = AtomicReferenceFieldUpdater.newUpdater(ParallelScheduler.class, SchedulerState.class, "state");
    }
}
