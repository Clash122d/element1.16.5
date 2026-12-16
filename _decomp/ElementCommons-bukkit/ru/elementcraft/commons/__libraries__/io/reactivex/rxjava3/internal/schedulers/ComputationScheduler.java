// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.DisposableContainer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.ListCompositeDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.ObjectHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.ThreadFactory;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;

public final class ComputationScheduler extends Scheduler implements SchedulerMultiWorkerSupport
{
    static final FixedSchedulerPool NONE;
    private static final String THREAD_NAME_PREFIX = "RxComputationThreadPool";
    static final RxThreadFactory THREAD_FACTORY;
    static final String KEY_MAX_THREADS = "rx3.computation-threads";
    static final int MAX_THREADS;
    static final PoolWorker SHUTDOWN_WORKER;
    final ThreadFactory threadFactory;
    final AtomicReference<FixedSchedulerPool> pool;
    private static final String KEY_COMPUTATION_PRIORITY = "rx3.computation-priority";
    
    static int cap(final int cpuCount, final int paramThreads) {
        return (paramThreads <= 0 || paramThreads > cpuCount) ? cpuCount : paramThreads;
    }
    
    public ComputationScheduler() {
        this(ComputationScheduler.THREAD_FACTORY);
    }
    
    public ComputationScheduler(final ThreadFactory threadFactory) {
        this.threadFactory = threadFactory;
        this.pool = new AtomicReference<FixedSchedulerPool>(ComputationScheduler.NONE);
        this.start();
    }
    
    @NonNull
    @Override
    public Worker createWorker() {
        return new EventLoopWorker(this.pool.get().getEventLoop());
    }
    
    @Override
    public void createWorkers(final int number, final WorkerCallback callback) {
        ObjectHelper.verifyPositive(number, "number > 0 required");
        this.pool.get().createWorkers(number, callback);
    }
    
    @NonNull
    @Override
    public Disposable scheduleDirect(@NonNull final Runnable run, final long delay, final TimeUnit unit) {
        final PoolWorker w = this.pool.get().getEventLoop();
        return w.scheduleDirect(run, delay, unit);
    }
    
    @NonNull
    @Override
    public Disposable schedulePeriodicallyDirect(@NonNull final Runnable run, final long initialDelay, final long period, final TimeUnit unit) {
        final PoolWorker w = this.pool.get().getEventLoop();
        return w.schedulePeriodicallyDirect(run, initialDelay, period, unit);
    }
    
    @Override
    public void start() {
        final FixedSchedulerPool update = new FixedSchedulerPool(ComputationScheduler.MAX_THREADS, this.threadFactory);
        if (!this.pool.compareAndSet(ComputationScheduler.NONE, update)) {
            update.shutdown();
        }
    }
    
    @Override
    public void shutdown() {
        final FixedSchedulerPool curr = this.pool.getAndSet(ComputationScheduler.NONE);
        if (curr != ComputationScheduler.NONE) {
            curr.shutdown();
        }
    }
    
    static {
        MAX_THREADS = cap(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx3.computation-threads", 0));
        (SHUTDOWN_WORKER = new PoolWorker(new RxThreadFactory("RxComputationShutdown"))).dispose();
        final int priority = Math.max(1, Math.min(10, Integer.getInteger("rx3.computation-priority", 5)));
        THREAD_FACTORY = new RxThreadFactory("RxComputationThreadPool", priority, true);
        (NONE = new FixedSchedulerPool(0, ComputationScheduler.THREAD_FACTORY)).shutdown();
    }
    
    static final class FixedSchedulerPool implements SchedulerMultiWorkerSupport
    {
        final int cores;
        final PoolWorker[] eventLoops;
        long n;
        
        FixedSchedulerPool(final int maxThreads, final ThreadFactory threadFactory) {
            this.cores = maxThreads;
            this.eventLoops = new PoolWorker[maxThreads];
            for (int i = 0; i < maxThreads; ++i) {
                this.eventLoops[i] = new PoolWorker(threadFactory);
            }
        }
        
        public PoolWorker getEventLoop() {
            final int c = this.cores;
            if (c == 0) {
                return ComputationScheduler.SHUTDOWN_WORKER;
            }
            return this.eventLoops[(int)(this.n++ % c)];
        }
        
        public void shutdown() {
            for (final PoolWorker w : this.eventLoops) {
                w.dispose();
            }
        }
        
        @Override
        public void createWorkers(final int number, final WorkerCallback callback) {
            final int c = this.cores;
            if (c == 0) {
                for (int i = 0; i < number; ++i) {
                    callback.onWorker(i, ComputationScheduler.SHUTDOWN_WORKER);
                }
            }
            else {
                int index = (int)this.n % c;
                for (int j = 0; j < number; ++j) {
                    callback.onWorker(j, new EventLoopWorker(this.eventLoops[index]));
                    if (++index == c) {
                        index = 0;
                    }
                }
                this.n = index;
            }
        }
    }
    
    static final class EventLoopWorker extends Worker
    {
        private final ListCompositeDisposable serial;
        private final CompositeDisposable timed;
        private final ListCompositeDisposable both;
        private final PoolWorker poolWorker;
        volatile boolean disposed;
        
        EventLoopWorker(final PoolWorker poolWorker) {
            this.poolWorker = poolWorker;
            this.serial = new ListCompositeDisposable();
            this.timed = new CompositeDisposable();
            (this.both = new ListCompositeDisposable()).add(this.serial);
            this.both.add(this.timed);
        }
        
        @Override
        public void dispose() {
            if (!this.disposed) {
                this.disposed = true;
                this.both.dispose();
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.disposed;
        }
        
        @NonNull
        @Override
        public Disposable schedule(@NonNull final Runnable action) {
            if (this.disposed) {
                return EmptyDisposable.INSTANCE;
            }
            return this.poolWorker.scheduleActual(action, 0L, TimeUnit.MILLISECONDS, this.serial);
        }
        
        @NonNull
        @Override
        public Disposable schedule(@NonNull final Runnable action, final long delayTime, @NonNull final TimeUnit unit) {
            if (this.disposed) {
                return EmptyDisposable.INSTANCE;
            }
            return this.poolWorker.scheduleActual(action, delayTime, unit, this.timed);
        }
    }
    
    static final class PoolWorker extends NewThreadWorker
    {
        PoolWorker(final ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }
}
