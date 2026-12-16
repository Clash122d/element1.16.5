// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.scheduler;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ScheduledExecutorService;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.FluxSink;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;

final class SchedulerState<T>
{
    @Nullable
    final T initialResource;
    final T currentResource;
    final Mono<Void> onDispose;
    
    private SchedulerState(@Nullable final T initialResource, final T currentResource, final Mono<Void> onDispose) {
        this.initialResource = initialResource;
        this.currentResource = currentResource;
        this.onDispose = onDispose;
    }
    
    static <T> SchedulerState<T> init(final T resource) {
        return new SchedulerState<T>(resource, resource, Mono.empty());
    }
    
    static <T> SchedulerState<T> transition(@Nullable final T initial, final T next, final DisposeAwaiter<T> awaiter) {
        return new SchedulerState<T>(initial, next, (initial == null) ? Mono.empty() : Flux.create(sink -> DisposeAwaiterRunnable.awaitInPool(awaiter, initial, sink, 100)).replay().refCount().next());
    }
    
    static class DisposeAwaiterRunnable<T> implements Runnable
    {
        static final ScheduledExecutorService TRANSITION_AWAIT_POOL;
        private final DisposeAwaiter<T> awaiter;
        private final T initial;
        private final int awaitMs;
        private final FluxSink<Void> sink;
        volatile boolean cancelled;
        
        static <R> void awaitInPool(final DisposeAwaiter<R> awaiter, final R initial, final FluxSink<Void> sink, final int awaitMs) {
            final DisposeAwaiterRunnable<R> poller = new DisposeAwaiterRunnable<R>(awaiter, initial, sink, awaitMs);
            DisposeAwaiterRunnable.TRANSITION_AWAIT_POOL.submit(poller);
        }
        
        DisposeAwaiterRunnable(final DisposeAwaiter<T> awaiter, final T initial, final FluxSink<Void> sink, final int awaitMs) {
            this.awaiter = awaiter;
            this.initial = initial;
            this.sink = sink;
            this.awaitMs = awaitMs;
            sink.onCancel(this::cancel);
        }
        
        void cancel() {
            this.cancelled = true;
        }
        
        @Override
        public void run() {
            if (this.cancelled) {
                return;
            }
            try {
                if (this.awaiter.await(this.initial, this.awaitMs, TimeUnit.MILLISECONDS)) {
                    this.sink.complete();
                }
                else {
                    if (this.cancelled) {
                        return;
                    }
                    DisposeAwaiterRunnable.TRANSITION_AWAIT_POOL.submit(this);
                }
            }
            catch (final InterruptedException ex) {}
        }
        
        static {
            final ScheduledThreadPoolExecutor executor = new ScheduledThreadPoolExecutor(0);
            executor.setKeepAliveTime(10L, TimeUnit.SECONDS);
            executor.allowCoreThreadTimeOut(true);
            executor.setMaximumPoolSize(Schedulers.DEFAULT_POOL_SIZE);
            TRANSITION_AWAIT_POOL = executor;
        }
    }
    
    interface DisposeAwaiter<T>
    {
        boolean await(final T p0, final long p1, final TimeUnit p2) throws InterruptedException;
    }
}
