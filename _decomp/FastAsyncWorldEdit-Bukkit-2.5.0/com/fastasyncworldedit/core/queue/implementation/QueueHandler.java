// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue.implementation;

import java.util.Iterator;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.queue.IBatchProcessor;
import com.fastasyncworldedit.core.queue.implementation.chunk.ChunkCache;
import com.fastasyncworldedit.core.wrappers.WorldWrapper;
import java.util.Objects;
import com.google.common.util.concurrent.Futures;
import java.util.function.Supplier;
import java.util.concurrent.ForkJoinTask;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import com.fastasyncworldedit.core.configuration.Settings;
import java.util.Queue;
import com.fastasyncworldedit.core.util.MemUtil;
import com.fastasyncworldedit.core.Fawe;
import com.fastasyncworldedit.core.util.TaskManager;
import java.util.HashMap;
import com.fastasyncworldedit.core.FaweCache;
import com.fastasyncworldedit.core.queue.IQueueChunk;
import com.fastasyncworldedit.core.queue.IQueueExtent;
import com.fastasyncworldedit.core.util.collection.CleanableThreadLocal;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunkCache;
import java.lang.ref.WeakReference;
import com.sk89q.worldedit.world.World;
import java.util.Map;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.ForkJoinPool;
import com.fastasyncworldedit.core.queue.Trimable;

public abstract class QueueHandler implements Trimable, Runnable
{
    private final ForkJoinPool forkJoinPoolPrimary;
    private final ForkJoinPool forkJoinPoolSecondary;
    private final ThreadPoolExecutor blockingExecutor;
    private final ConcurrentLinkedQueue<FutureTask> syncTasks;
    private final ConcurrentLinkedQueue<FutureTask> syncWhenFree;
    private final Map<World, WeakReference<IChunkCache<IChunkGet>>> chunkGetCache;
    private final CleanableThreadLocal<IQueueExtent<IQueueChunk>> queuePool;
    private long last;
    private long allocate;
    private double targetTPS;
    
    public QueueHandler() {
        this.forkJoinPoolPrimary = new ForkJoinPool();
        this.forkJoinPoolSecondary = new ForkJoinPool();
        this.blockingExecutor = FaweCache.INSTANCE.newBlockingExecutor();
        this.syncTasks = new ConcurrentLinkedQueue<FutureTask>();
        this.syncWhenFree = new ConcurrentLinkedQueue<FutureTask>();
        this.chunkGetCache = new HashMap<World, WeakReference<IChunkCache<IChunkGet>>>();
        this.queuePool = new CleanableThreadLocal<IQueueExtent<IQueueChunk>>(this::create);
        this.allocate = 50L;
        this.targetTPS = 18.0;
        TaskManager.taskManager().repeat(this, 1);
    }
    
    @Override
    public void run() {
        if (!Fawe.isMainThread()) {
            throw new IllegalStateException("Not main thread");
        }
        if (!this.syncTasks.isEmpty()) {
            final long currentAllocate = this.getAllocate();
            if (!MemUtil.isMemoryFree()) {}
            this.operate(this.syncTasks, this.last, currentAllocate);
        }
        else if (!this.syncWhenFree.isEmpty()) {
            this.operate(this.syncWhenFree, this.last, this.getAllocate());
        }
    }
    
    public boolean isUnderutilized() {
        return this.blockingExecutor.getActiveCount() < this.blockingExecutor.getMaximumPoolSize();
    }
    
    private long getAllocate() {
        final long now = System.currentTimeMillis();
        this.targetTPS = 18.0 - Math.max(Settings.settings().QUEUE.EXTRA_TIME_MS * 0.05, 0.0);
        final long n = 50L + this.last;
        final long last = now;
        this.last = last;
        final long diff = n - last;
        final long absDiff = Math.abs(diff);
        if (diff == 0L) {
            this.allocate = Math.min(50L, this.allocate + 1L);
        }
        else if (diff < 0L) {
            this.allocate = Math.max(5L, this.allocate + diff);
        }
        else if (!Fawe.instance().getTimer().isAbove(this.targetTPS)) {
            this.allocate = Math.max(5L, this.allocate - 1L);
        }
        return this.allocate - absDiff;
    }
    
    private void operate(final Queue<FutureTask> queue, final long start, final long currentAllocate) {
        boolean wait = false;
        do {
            Runnable task = queue.poll();
            if (task == null) {
                if (!wait) {
                    break;
                }
                synchronized (this.syncTasks) {
                    try {
                        queue.wait(1L);
                    }
                    catch (final InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                task = queue.poll();
                wait = false;
            }
            if (task != null) {
                task.run();
                wait = true;
            }
        } while (System.currentTimeMillis() - start < currentAllocate);
    }
    
    public <T extends Future<T>> void complete(Future<T> task) {
        try {
            while (task != null) {
                task = task.get();
            }
        }
        catch (final InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
    }
    
    public <T> Future<T> async(final Runnable run, final T value) {
        return this.forkJoinPoolSecondary.submit(run, value);
    }
    
    public Future<?> async(final Runnable run) {
        return this.forkJoinPoolSecondary.submit(run);
    }
    
    public <T> Future<T> async(final Callable<T> call) {
        return this.forkJoinPoolSecondary.submit(call);
    }
    
    public ForkJoinTask submit(final Runnable call) {
        return this.forkJoinPoolPrimary.submit(call);
    }
    
    public <T> Future<T> sync(final Runnable run) {
        return this.sync(run, this.syncTasks);
    }
    
    public <T> Future<T> sync(final Callable<T> call) throws Exception {
        return this.sync(call, this.syncTasks);
    }
    
    public <T> Future<T> sync(final Supplier<T> call) {
        return this.sync(call, this.syncTasks);
    }
    
    public <T> Future<T> syncWhenFree(final Runnable run, final T value) {
        return this.sync(run, value, this.syncWhenFree);
    }
    
    public <T> Future<T> syncWhenFree(final Runnable run) {
        return this.sync(run, this.syncWhenFree);
    }
    
    public <T> Future<T> syncWhenFree(final Callable<T> call) throws Exception {
        return this.sync(call, this.syncWhenFree);
    }
    
    public <T> Future<T> syncWhenFree(final Supplier<T> call) {
        return this.sync(call, this.syncWhenFree);
    }
    
    private <T> Future<T> sync(final Runnable run, final T value, final Queue<FutureTask> queue) {
        if (Fawe.isMainThread()) {
            run.run();
            return (Future<T>)Futures.immediateFuture((Object)value);
        }
        final FutureTask<T> result = new FutureTask<T>(run, value);
        queue.add(result);
        this.notifySync(queue);
        return result;
    }
    
    private <T> Future<T> sync(final Runnable run, final Queue<FutureTask> queue) {
        if (Fawe.isMainThread()) {
            run.run();
            return (Future<T>)Futures.immediateCancelledFuture();
        }
        final FutureTask<T> result = new FutureTask<T>(run, null);
        queue.add(result);
        this.notifySync(queue);
        return result;
    }
    
    private <T> Future<T> sync(final Callable<T> call, final Queue<FutureTask> queue) throws Exception {
        if (Fawe.isMainThread()) {
            return (Future<T>)Futures.immediateFuture((Object)call.call());
        }
        final FutureTask<T> result = new FutureTask<T>(call);
        queue.add(result);
        this.notifySync(queue);
        return result;
    }
    
    private <T> Future<T> sync(final Supplier<T> call, final Queue<FutureTask> queue) {
        if (Fawe.isMainThread()) {
            return (Future<T>)Futures.immediateFuture((Object)call.get());
        }
        Objects.requireNonNull(call);
        final FutureTask<T> result = new FutureTask<T>(call::get);
        queue.add(result);
        this.notifySync(queue);
        return result;
    }
    
    private void notifySync(final Object object) {
        synchronized (object) {
            object.notifyAll();
        }
    }
    
    public <T extends Future<T>> T submit(final IQueueChunk<T> chunk) {
        return (T)this.blockingExecutor.submit(chunk);
    }
    
    public IChunkCache<IChunkGet> getOrCreateWorldCache(World world) {
        world = WorldWrapper.unwrap(world);
        synchronized (this.chunkGetCache) {
            final WeakReference<IChunkCache<IChunkGet>> ref = this.chunkGetCache.get(world);
            if (ref != null) {
                final IChunkCache<IChunkGet> cached = ref.get();
                if (cached != null) {
                    return cached;
                }
            }
            final IChunkCache<IChunkGet> created = new ChunkCache<IChunkGet>(world);
            this.chunkGetCache.put(world, new WeakReference<IChunkCache<IChunkGet>>(created));
            return created;
        }
    }
    
    public IQueueExtent<IQueueChunk> create() {
        return new SingleThreadQueueExtent();
    }
    
    public void unCache() {
        this.queuePool.set(null);
    }
    
    private IQueueExtent<IQueueChunk> pool() {
        IQueueExtent<IQueueChunk> queue = this.queuePool.get();
        if (queue == null) {
            this.queuePool.set(queue = this.queuePool.init());
        }
        return queue;
    }
    
    public abstract void startSet(final boolean parallel);
    
    public abstract void endSet(final boolean parallel);
    
    public IQueueExtent<IQueueChunk> getQueue(final World world) {
        return this.getQueue(world, null, null);
    }
    
    public IQueueExtent<IQueueChunk> getQueue(final World world, final IBatchProcessor processor, final IBatchProcessor postProcessor) {
        final IQueueExtent<IQueueChunk> queue = this.pool();
        final IChunkCache<IChunkGet> cacheGet = this.getOrCreateWorldCache(world);
        final IChunkCache<IChunkSet> set = null;
        queue.init(world, cacheGet, set);
        if (processor != null) {
            queue.setProcessor(processor);
        }
        if (postProcessor != null) {
            queue.setPostProcessor(postProcessor);
        }
        return queue;
    }
    
    @Override
    public boolean trim(final boolean aggressive) {
        boolean result = true;
        synchronized (this.chunkGetCache) {
            final Iterator<Map.Entry<World, WeakReference<IChunkCache<IChunkGet>>>> iter = this.chunkGetCache.entrySet().iterator();
            while (iter.hasNext()) {
                final Map.Entry<World, WeakReference<IChunkCache<IChunkGet>>> entry = iter.next();
                final WeakReference<IChunkCache<IChunkGet>> value = entry.getValue();
                final IChunkCache<IChunkGet> cache = value.get();
                if (cache.trim(aggressive)) {
                    iter.remove();
                }
                else {
                    result = false;
                }
            }
        }
        return result;
    }
}
