// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.scheduler;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import me.lucko.helper.internal.exception.HelperExceptions;
import java.util.Iterator;
import java.util.concurrent.Executors;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.Map;
import java.util.Collections;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.AbstractExecutorService;

final class HelperAsyncExecutor extends AbstractExecutorService implements ScheduledExecutorService
{
    private final ExecutorService taskService;
    private final ScheduledExecutorService timerExecutionService;
    private final Set<ScheduledFuture<?>> tasks;
    
    HelperAsyncExecutor() {
        this.tasks = Collections.newSetFromMap(new WeakHashMap<ScheduledFuture<?>, Boolean>());
        this.taskService = Executors.newCachedThreadPool(new ThreadFactoryBuilder().setDaemon(true).setNameFormat("helper-scheduler-%d").build());
        this.timerExecutionService = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryBuilder().setDaemon(true).setNameFormat("helper-scheduler-timer").build());
    }
    
    private ScheduledFuture<?> consumeTask(final ScheduledFuture<?> future) {
        synchronized (this.tasks) {
            this.tasks.add(future);
        }
        return future;
    }
    
    public void cancelRepeatingTasks() {
        synchronized (this.tasks) {
            for (final ScheduledFuture<?> task : this.tasks) {
                task.cancel(false);
            }
        }
    }
    
    @Override
    public void execute(final Runnable runnable) {
        this.taskService.execute(HelperExceptions.wrapSchedulerTask(runnable));
    }
    
    @Override
    public ScheduledFuture<?> schedule(final Runnable command, final long delay, final TimeUnit unit) {
        final Runnable delegate = HelperExceptions.wrapSchedulerTask(command);
        return this.consumeTask(this.timerExecutionService.schedule(() -> this.taskService.execute(delegate), delay, unit));
    }
    
    @Override
    public <V> ScheduledFuture<V> schedule(final Callable<V> callable, final long delay, final TimeUnit unit) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public ScheduledFuture<?> scheduleAtFixedRate(final Runnable command, final long initialDelay, final long period, final TimeUnit unit) {
        return this.consumeTask(this.timerExecutionService.scheduleAtFixedRate(new FixedRateWorker(HelperExceptions.wrapSchedulerTask(command)), initialDelay, period, unit));
    }
    
    @Override
    public ScheduledFuture<?> scheduleWithFixedDelay(final Runnable command, final long initialDelay, final long delay, final TimeUnit unit) {
        return this.scheduleAtFixedRate(command, initialDelay, delay, unit);
    }
    
    @Override
    public void shutdown() {
    }
    
    @Override
    public List<Runnable> shutdownNow() {
        return Collections.emptyList();
    }
    
    @Override
    public boolean isShutdown() {
        return false;
    }
    
    @Override
    public boolean isTerminated() {
        return false;
    }
    
    @Override
    public boolean awaitTermination(final long timeout, final TimeUnit unit) {
        throw new IllegalStateException("Not shutdown");
    }
    
    private final class FixedRateWorker implements Runnable
    {
        private final Runnable delegate;
        private final ReentrantLock lock;
        private final AtomicInteger running;
        
        private FixedRateWorker(final Runnable delegate) {
            this.lock = new ReentrantLock();
            this.running = new AtomicInteger(0);
            this.delegate = delegate;
        }
        
        @Override
        public void run() {
            if (this.running.incrementAndGet() > 2) {
                this.running.decrementAndGet();
                return;
            }
            HelperAsyncExecutor.this.taskService.execute(() -> {
                this.lock.lock();
                try {
                    this.delegate.run();
                }
                finally {
                    this.lock.unlock();
                    this.running.decrementAndGet();
                }
            });
        }
    }
}
