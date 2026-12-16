// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.DisposableContainer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import java.util.concurrent.ConcurrentLinkedQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;

public final class IoScheduler extends Scheduler
{
    private static final String WORKER_THREAD_NAME_PREFIX = "RxCachedThreadScheduler";
    static final RxThreadFactory WORKER_THREAD_FACTORY;
    private static final String EVICTOR_THREAD_NAME_PREFIX = "RxCachedWorkerPoolEvictor";
    static final RxThreadFactory EVICTOR_THREAD_FACTORY;
    private static final String KEY_KEEP_ALIVE_TIME = "rx3.io-keep-alive-time";
    public static final long KEEP_ALIVE_TIME_DEFAULT = 60L;
    private static final long KEEP_ALIVE_TIME;
    private static final TimeUnit KEEP_ALIVE_UNIT;
    static final ThreadWorker SHUTDOWN_THREAD_WORKER;
    final ThreadFactory threadFactory;
    final AtomicReference<CachedWorkerPool> pool;
    private static final String KEY_IO_PRIORITY = "rx3.io-priority";
    private static final String KEY_SCHEDULED_RELEASE = "rx3.io-scheduled-release";
    static boolean USE_SCHEDULED_RELEASE;
    static final CachedWorkerPool NONE;
    
    public IoScheduler() {
        this(IoScheduler.WORKER_THREAD_FACTORY);
    }
    
    public IoScheduler(final ThreadFactory threadFactory) {
        this.threadFactory = threadFactory;
        this.pool = new AtomicReference<CachedWorkerPool>(IoScheduler.NONE);
        this.start();
    }
    
    @Override
    public void start() {
        final CachedWorkerPool update = new CachedWorkerPool(IoScheduler.KEEP_ALIVE_TIME, IoScheduler.KEEP_ALIVE_UNIT, this.threadFactory);
        if (!this.pool.compareAndSet(IoScheduler.NONE, update)) {
            update.shutdown();
        }
    }
    
    @Override
    public void shutdown() {
        final CachedWorkerPool curr = this.pool.getAndSet(IoScheduler.NONE);
        if (curr != IoScheduler.NONE) {
            curr.shutdown();
        }
    }
    
    @NonNull
    @Override
    public Worker createWorker() {
        return new EventLoopWorker(this.pool.get());
    }
    
    public int size() {
        return this.pool.get().allWorkers.size();
    }
    
    static {
        KEEP_ALIVE_UNIT = TimeUnit.SECONDS;
        KEEP_ALIVE_TIME = Long.getLong("rx3.io-keep-alive-time", 60L);
        (SHUTDOWN_THREAD_WORKER = new ThreadWorker(new RxThreadFactory("RxCachedThreadSchedulerShutdown"))).dispose();
        final int priority = Math.max(1, Math.min(10, Integer.getInteger("rx3.io-priority", 5)));
        WORKER_THREAD_FACTORY = new RxThreadFactory("RxCachedThreadScheduler", priority);
        EVICTOR_THREAD_FACTORY = new RxThreadFactory("RxCachedWorkerPoolEvictor", priority);
        IoScheduler.USE_SCHEDULED_RELEASE = Boolean.getBoolean("rx3.io-scheduled-release");
        (NONE = new CachedWorkerPool(0L, null, IoScheduler.WORKER_THREAD_FACTORY)).shutdown();
    }
    
    static final class CachedWorkerPool implements Runnable
    {
        private final long keepAliveTime;
        private final ConcurrentLinkedQueue<ThreadWorker> expiringWorkerQueue;
        final CompositeDisposable allWorkers;
        private final ScheduledExecutorService evictorService;
        private final Future<?> evictorTask;
        private final ThreadFactory threadFactory;
        
        CachedWorkerPool(final long keepAliveTime, final TimeUnit unit, final ThreadFactory threadFactory) {
            this.keepAliveTime = ((unit != null) ? unit.toNanos(keepAliveTime) : 0L);
            this.expiringWorkerQueue = new ConcurrentLinkedQueue<ThreadWorker>();
            this.allWorkers = new CompositeDisposable();
            this.threadFactory = threadFactory;
            ScheduledExecutorService evictor = null;
            Future<?> task = null;
            if (unit != null) {
                evictor = Executors.newScheduledThreadPool(1, IoScheduler.EVICTOR_THREAD_FACTORY);
                task = evictor.scheduleWithFixedDelay(this, this.keepAliveTime, this.keepAliveTime, TimeUnit.NANOSECONDS);
            }
            this.evictorService = evictor;
            this.evictorTask = task;
        }
        
        @Override
        public void run() {
            evictExpiredWorkers(this.expiringWorkerQueue, this.allWorkers);
        }
        
        ThreadWorker get() {
            if (this.allWorkers.isDisposed()) {
                return IoScheduler.SHUTDOWN_THREAD_WORKER;
            }
            while (!this.expiringWorkerQueue.isEmpty()) {
                final ThreadWorker threadWorker = this.expiringWorkerQueue.poll();
                if (threadWorker != null) {
                    return threadWorker;
                }
            }
            final ThreadWorker w = new ThreadWorker(this.threadFactory);
            this.allWorkers.add(w);
            return w;
        }
        
        void release(final ThreadWorker threadWorker) {
            threadWorker.setExpirationTime(now() + this.keepAliveTime);
            this.expiringWorkerQueue.offer(threadWorker);
        }
        
        static void evictExpiredWorkers(final ConcurrentLinkedQueue<ThreadWorker> expiringWorkerQueue, final CompositeDisposable allWorkers) {
            if (!expiringWorkerQueue.isEmpty()) {
                final long currentTimestamp = now();
                for (final ThreadWorker threadWorker : expiringWorkerQueue) {
                    if (threadWorker.getExpirationTime() > currentTimestamp) {
                        break;
                    }
                    if (!expiringWorkerQueue.remove(threadWorker)) {
                        continue;
                    }
                    allWorkers.remove(threadWorker);
                }
            }
        }
        
        static long now() {
            return System.nanoTime();
        }
        
        void shutdown() {
            this.allWorkers.dispose();
            if (this.evictorTask != null) {
                this.evictorTask.cancel(true);
            }
            if (this.evictorService != null) {
                this.evictorService.shutdownNow();
            }
        }
    }
    
    static final class EventLoopWorker extends Worker implements Runnable
    {
        private final CompositeDisposable tasks;
        private final CachedWorkerPool pool;
        private final ThreadWorker threadWorker;
        final AtomicBoolean once;
        
        EventLoopWorker(final CachedWorkerPool pool) {
            this.once = new AtomicBoolean();
            this.pool = pool;
            this.tasks = new CompositeDisposable();
            this.threadWorker = pool.get();
        }
        
        @Override
        public void dispose() {
            if (this.once.compareAndSet(false, true)) {
                this.tasks.dispose();
                if (IoScheduler.USE_SCHEDULED_RELEASE) {
                    this.threadWorker.scheduleActual(this, 0L, TimeUnit.NANOSECONDS, null);
                }
                else {
                    this.pool.release(this.threadWorker);
                }
            }
        }
        
        @Override
        public void run() {
            this.pool.release(this.threadWorker);
        }
        
        @Override
        public boolean isDisposed() {
            return this.once.get();
        }
        
        @NonNull
        @Override
        public Disposable schedule(@NonNull final Runnable action, final long delayTime, @NonNull final TimeUnit unit) {
            if (this.tasks.isDisposed()) {
                return EmptyDisposable.INSTANCE;
            }
            return this.threadWorker.scheduleActual(action, delayTime, unit, this.tasks);
        }
    }
    
    static final class ThreadWorker extends NewThreadWorker
    {
        long expirationTime;
        
        ThreadWorker(final ThreadFactory threadFactory) {
            super(threadFactory);
            this.expirationTime = 0L;
        }
        
        public long getExpirationTime() {
            return this.expirationTime;
        }
        
        public void setExpirationTime(final long expirationTime) {
            this.expirationTime = expirationTime;
        }
    }
}
