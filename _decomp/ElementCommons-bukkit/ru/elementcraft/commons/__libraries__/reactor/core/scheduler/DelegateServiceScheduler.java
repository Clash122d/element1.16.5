// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.scheduler;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import java.util.Collection;
import java.util.concurrent.Future;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.NonNull;
import java.util.List;
import java.util.function.Supplier;
import java.util.concurrent.Executors;
import java.util.concurrent.Executor;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.concurrent.ScheduledExecutorService;

final class DelegateServiceScheduler implements Scheduler, SchedulerState.DisposeAwaiter<ScheduledExecutorService>, Scannable
{
    static final ScheduledExecutorService TERMINATED;
    final String executorName;
    final ScheduledExecutorService original;
    @Nullable
    volatile SchedulerState<ScheduledExecutorService> state;
    static final AtomicReferenceFieldUpdater<DelegateServiceScheduler, SchedulerState> STATE;
    
    DelegateServiceScheduler(final String executorName, final ExecutorService executorService) {
        this.executorName = executorName;
        this.original = convert(executorService);
    }
    
    ScheduledExecutorService getOrCreate() {
        SchedulerState<ScheduledExecutorService> s = this.state;
        if (s == null) {
            this.init();
            s = this.state;
            if (s == null) {
                throw new IllegalStateException("executor is null after implicit start()");
            }
        }
        return s.currentResource;
    }
    
    @Override
    public Worker createWorker() {
        return new ExecutorServiceWorker(this.getOrCreate());
    }
    
    @Override
    public Disposable schedule(final Runnable task) {
        return Schedulers.directSchedule(this.getOrCreate(), task, null, 0L, TimeUnit.MILLISECONDS);
    }
    
    @Override
    public Disposable schedule(final Runnable task, final long delay, final TimeUnit unit) {
        return Schedulers.directSchedule(this.getOrCreate(), task, null, delay, unit);
    }
    
    @Override
    public Disposable schedulePeriodically(final Runnable task, final long initialDelay, final long period, final TimeUnit unit) {
        return Schedulers.directSchedulePeriodically(this.getOrCreate(), task, initialDelay, period, unit);
    }
    
    @Override
    public void start() {
        DelegateServiceScheduler.STATE.compareAndSet(this, null, SchedulerState.init(Schedulers.decorateExecutorService(this, this.original)));
    }
    
    @Override
    public void init() {
        final SchedulerState<ScheduledExecutorService> a = this.state;
        if (a != null) {
            if (a.currentResource == DelegateServiceScheduler.TERMINATED) {
                throw new IllegalStateException("Initializing a disposed scheduler is not permitted");
            }
        }
        else if (!DelegateServiceScheduler.STATE.compareAndSet(this, null, SchedulerState.init(Schedulers.decorateExecutorService(this, this.original))) && this.isDisposed()) {
            throw new IllegalStateException("Initializing a disposed scheduler is not permitted");
        }
    }
    
    @Override
    public boolean isDisposed() {
        final SchedulerState<ScheduledExecutorService> current = this.state;
        return current != null && current.currentResource == DelegateServiceScheduler.TERMINATED;
    }
    
    @Override
    public boolean await(final ScheduledExecutorService resource, final long timeout, final TimeUnit timeUnit) throws InterruptedException {
        return resource.awaitTermination(timeout, timeUnit);
    }
    
    @Override
    public void dispose() {
        final SchedulerState<ScheduledExecutorService> previous = this.state;
        if (previous == null || previous.currentResource != DelegateServiceScheduler.TERMINATED) {
            final SchedulerState<ScheduledExecutorService> terminated = SchedulerState.transition((previous == null) ? null : previous.currentResource, DelegateServiceScheduler.TERMINATED, this);
            DelegateServiceScheduler.STATE.compareAndSet(this, previous, terminated);
            if (terminated.initialResource != null) {
                terminated.initialResource.shutdownNow();
            }
            return;
        }
        assert previous.initialResource != null;
        previous.initialResource.shutdownNow();
    }
    
    @Override
    public Mono<Void> disposeGracefully() {
        return Mono.defer(() -> {
            final SchedulerState<ScheduledExecutorService> previous = this.state;
            if (previous != null && previous.currentResource == DelegateServiceScheduler.TERMINATED) {
                return previous.onDispose;
            }
            else {
                final SchedulerState<ScheduledExecutorService> terminated = SchedulerState.transition((previous == null) ? null : previous.currentResource, DelegateServiceScheduler.TERMINATED, this);
                DelegateServiceScheduler.STATE.compareAndSet(this, previous, terminated);
                if (terminated.initialResource != null) {
                    terminated.initialResource.shutdown();
                }
                return terminated.onDispose;
            }
        });
    }
    
    static ScheduledExecutorService convert(final ExecutorService executor) {
        if (executor instanceof ScheduledExecutorService) {
            return (ScheduledExecutorService)executor;
        }
        return new UnsupportedScheduledExecutorService(executor);
    }
    
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.TERMINATED || key == Attr.CANCELLED) {
            return this.isDisposed();
        }
        if (key == Attr.NAME) {
            return this.toString();
        }
        final SchedulerState<ScheduledExecutorService> s = this.state;
        if (s != null) {
            return Schedulers.scanExecutor(s.currentResource, key);
        }
        return null;
    }
    
    @Override
    public String toString() {
        return "fromExecutorService(" + this.executorName + ')';
    }
    
    static {
        (TERMINATED = Executors.newSingleThreadScheduledExecutor()).shutdownNow();
        STATE = AtomicReferenceFieldUpdater.newUpdater(DelegateServiceScheduler.class, SchedulerState.class, "state");
    }
    
    static final class UnsupportedScheduledExecutorService implements ScheduledExecutorService, Supplier<ExecutorService>
    {
        final ExecutorService exec;
        
        UnsupportedScheduledExecutorService(final ExecutorService exec) {
            this.exec = exec;
        }
        
        @Override
        public ExecutorService get() {
            return this.exec;
        }
        
        @Override
        public void shutdown() {
            this.exec.shutdown();
        }
        
        @NonNull
        @Override
        public List<Runnable> shutdownNow() {
            return this.exec.shutdownNow();
        }
        
        @Override
        public boolean isShutdown() {
            return this.exec.isShutdown();
        }
        
        @Override
        public boolean isTerminated() {
            return this.exec.isTerminated();
        }
        
        @Override
        public boolean awaitTermination(final long timeout, @NonNull final TimeUnit unit) throws InterruptedException {
            return this.exec.awaitTermination(timeout, unit);
        }
        
        @NonNull
        @Override
        public <T> Future<T> submit(@NonNull final Callable<T> task) {
            return this.exec.submit(task);
        }
        
        @NonNull
        @Override
        public <T> Future<T> submit(@NonNull final Runnable task, final T result) {
            return this.exec.submit(task, result);
        }
        
        @NonNull
        @Override
        public Future<?> submit(@NonNull final Runnable task) {
            return this.exec.submit(task);
        }
        
        @NonNull
        @Override
        public <T> List<Future<T>> invokeAll(@NonNull final Collection<? extends Callable<T>> tasks) throws InterruptedException {
            return this.exec.invokeAll(tasks);
        }
        
        @NonNull
        @Override
        public <T> List<Future<T>> invokeAll(@NonNull final Collection<? extends Callable<T>> tasks, final long timeout, @NonNull final TimeUnit unit) throws InterruptedException {
            return this.exec.invokeAll(tasks, timeout, unit);
        }
        
        @NonNull
        @Override
        public <T> T invokeAny(@NonNull final Collection<? extends Callable<T>> tasks) throws InterruptedException, ExecutionException {
            return this.exec.invokeAny(tasks);
        }
        
        @Override
        public <T> T invokeAny(@NonNull final Collection<? extends Callable<T>> tasks, final long timeout, @NonNull final TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
            return this.exec.invokeAny(tasks, timeout, unit);
        }
        
        @Override
        public void execute(@NonNull final Runnable command) {
            this.exec.execute(command);
        }
        
        @NonNull
        @Override
        public ScheduledFuture<?> schedule(@NonNull final Runnable command, final long delay, @NonNull final TimeUnit unit) {
            throw Exceptions.failWithRejectedNotTimeCapable();
        }
        
        @NonNull
        @Override
        public <V> ScheduledFuture<V> schedule(@NonNull final Callable<V> callable, final long delay, @NonNull final TimeUnit unit) {
            throw Exceptions.failWithRejectedNotTimeCapable();
        }
        
        @NonNull
        @Override
        public ScheduledFuture<?> scheduleAtFixedRate(@NonNull final Runnable command, final long initialDelay, final long period, @NonNull final TimeUnit unit) {
            throw Exceptions.failWithRejectedNotTimeCapable();
        }
        
        @NonNull
        @Override
        public ScheduledFuture<?> scheduleWithFixedDelay(@NonNull final Runnable command, final long initialDelay, final long delay, @NonNull final TimeUnit unit) {
            throw Exceptions.failWithRejectedNotTimeCapable();
        }
        
        @Override
        public String toString() {
            return this.exec.toString();
        }
    }
}
