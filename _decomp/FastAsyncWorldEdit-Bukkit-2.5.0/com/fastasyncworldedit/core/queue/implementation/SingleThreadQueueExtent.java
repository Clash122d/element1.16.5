// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue.implementation;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.fastasyncworldedit.core.extent.processor.ProcessorScope;
import com.fastasyncworldedit.core.extent.filter.block.CharFilterBlock;
import com.fastasyncworldedit.core.extent.filter.block.ChunkFilterBlock;
import java.util.concurrent.ExecutionException;
import java.util.Iterator;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.util.MemUtil;
import com.fastasyncworldedit.core.queue.implementation.chunk.NullChunk;
import com.fastasyncworldedit.core.queue.implementation.chunk.ChunkHolder;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.Fawe;
import com.google.common.util.concurrent.Futures;
import com.fastasyncworldedit.core.util.MathMan;
import com.fastasyncworldedit.core.wrappers.WorldWrapper;
import com.sk89q.worldedit.EditSession;
import com.fastasyncworldedit.core.extent.PassthroughExtent;
import com.fastasyncworldedit.core.queue.implementation.blocks.CharSetBlocks;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.bukkit.fastutil.objects.ObjectIterator;
import com.fastasyncworldedit.core.queue.IBatchProcessor;
import com.fastasyncworldedit.core.extent.processor.EmptyBatchProcessor;
import com.fastasyncworldedit.core.queue.IChunk;
import com.fastasyncworldedit.core.internal.exception.FaweException;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunkCache;
import com.sk89q.worldedit.world.World;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.Future;
import java.util.concurrent.ConcurrentLinkedQueue;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import org.apache.logging.log4j.Logger;
import com.fastasyncworldedit.core.queue.IQueueChunk;
import com.fastasyncworldedit.core.queue.IQueueExtent;
import com.fastasyncworldedit.core.extent.processor.ExtentBatchProcessorHolder;

public class SingleThreadQueueExtent extends ExtentBatchProcessorHolder implements IQueueExtent<IQueueChunk>
{
    private static final Logger LOGGER;
    private final Long2ObjectLinkedOpenHashMap<IQueueChunk> chunks;
    private final ConcurrentLinkedQueue<Future> submissions;
    private final ReentrantLock getChunkLock;
    private World world;
    private int minY;
    private int maxY;
    private IChunkCache<IChunkGet> cacheGet;
    private IChunkCache<IChunkSet> cacheSet;
    private boolean initialized;
    private Thread currentThread;
    private IQueueChunk lastChunk;
    private long lastPair;
    private boolean enabledQueue;
    private boolean fastmode;
    private boolean[] faweExceptionReasonsUsed;
    private int lastException;
    private int exceptionCount;
    
    public SingleThreadQueueExtent() {
        this.chunks = new Long2ObjectLinkedOpenHashMap<IQueueChunk>();
        this.submissions = new ConcurrentLinkedQueue<Future>();
        this.getChunkLock = new ReentrantLock();
        this.world = null;
        this.minY = 0;
        this.maxY = 255;
        this.lastPair = Long.MAX_VALUE;
        this.enabledQueue = true;
        this.fastmode = false;
        this.faweExceptionReasonsUsed = new boolean[FaweException.Type.values().length];
        this.lastException = Integer.MIN_VALUE;
        this.exceptionCount = 0;
    }
    
    public SingleThreadQueueExtent(final int minY, final int maxY) {
        this.chunks = new Long2ObjectLinkedOpenHashMap<IQueueChunk>();
        this.submissions = new ConcurrentLinkedQueue<Future>();
        this.getChunkLock = new ReentrantLock();
        this.world = null;
        this.minY = 0;
        this.maxY = 255;
        this.lastPair = Long.MAX_VALUE;
        this.enabledQueue = true;
        this.fastmode = false;
        this.faweExceptionReasonsUsed = new boolean[FaweException.Type.values().length];
        this.lastException = Integer.MIN_VALUE;
        this.exceptionCount = 0;
        this.minY = minY;
        this.maxY = maxY;
    }
    
    private void checkThread() {
        if (Thread.currentThread() != this.currentThread && this.currentThread != null) {
            throw new UnsupportedOperationException("This class must be used from a single thread. Use multiple queues for concurrent operations");
        }
    }
    
    @Override
    public void enableQueue() {
        this.enabledQueue = true;
    }
    
    @Override
    public void disableQueue() {
        this.enabledQueue = false;
    }
    
    @Override
    public IChunkGet getCachedGet(final int chunkX, final int chunkZ) {
        return this.cacheGet.get(chunkX, chunkZ);
    }
    
    @Override
    public IChunkSet getCachedSet(final int chunkX, final int chunkZ) {
        return this.cacheSet.get(chunkX, chunkZ);
    }
    
    @Override
    public boolean isFastMode() {
        return this.fastmode;
    }
    
    @Override
    public void setFastMode(final boolean fastmode) {
        this.fastmode = fastmode;
    }
    
    @Override
    public int getMinY() {
        return this.minY;
    }
    
    @Override
    public int getMaxY() {
        return this.maxY;
    }
    
    public void setFaweExceptionArray(final boolean[] faweExceptionReasonsUsed) {
        this.faweExceptionReasonsUsed = faweExceptionReasonsUsed;
    }
    
    protected synchronized void reset() {
        if (!this.initialized) {
            return;
        }
        if (!this.chunks.isEmpty()) {
            for (final IChunk chunk : this.chunks.values()) {
                chunk.recycle();
            }
            this.getChunkLock.lock();
            this.chunks.clear();
            this.getChunkLock.unlock();
        }
        this.enabledQueue = true;
        this.lastChunk = null;
        this.lastPair = Long.MAX_VALUE;
        this.currentThread = null;
        this.initialized = false;
        this.setProcessor(EmptyBatchProcessor.getInstance());
        this.setPostProcessor(EmptyBatchProcessor.getInstance());
        this.world = null;
    }
    
    @Override
    public synchronized void init(final Extent extent, IChunkCache<IChunkGet> get, IChunkCache<IChunkSet> set) {
        this.reset();
        this.minY = extent.getMinY();
        this.maxY = extent.getMaxY();
        this.currentThread = Thread.currentThread();
        if (get == null) {
            get = ((x, z) -> {
                throw new UnsupportedOperationException();
            });
        }
        if (set == null) {
            set = (IChunkCache<IChunkSet>)((x, z) -> CharSetBlocks.newInstance());
        }
        this.cacheGet = get;
        this.cacheSet = set;
        this.setProcessor(EmptyBatchProcessor.getInstance());
        this.setPostProcessor(EmptyBatchProcessor.getInstance());
        this.initialized = true;
        if (extent.isWorld()) {
            this.world = (World)((extent instanceof PassthroughExtent) ? ((PassthroughExtent)extent).getExtent() : extent);
        }
        else if (extent instanceof final EditSession editSession) {
            this.world = editSession.getWorld();
        }
        else {
            this.world = WorldWrapper.unwrap(extent);
        }
    }
    
    @Override
    public int size() {
        return this.chunks.size() + this.submissions.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.chunks.isEmpty() && this.submissions.isEmpty();
    }
    
    @Override
    public <V extends Future<V>> V submit(final IQueueChunk chunk) {
        if (this.lastChunk == chunk) {
            this.lastPair = Long.MAX_VALUE;
            this.lastChunk = null;
        }
        final long index = MathMan.pairInt(chunk.getX(), chunk.getZ());
        this.getChunkLock.lock();
        this.chunks.remove(index, chunk);
        this.getChunkLock.unlock();
        final V future = (V)this.submitUnchecked(chunk);
        this.submissions.add(future);
        return future;
    }
    
    private <V extends Future<V>> V submitUnchecked(final IQueueChunk chunk) {
        if (chunk.isEmpty()) {
            chunk.recycle();
            final Future result = (Future)Futures.immediateFuture((Object)null);
            return (V)result;
        }
        if (!Fawe.isMainThread()) {
            return Fawe.instance().getQueueHandler().submit((IQueueChunk<V>)chunk);
        }
        final V result2 = chunk.call();
        if (result2 == null) {
            return (V)Futures.immediateFuture((Object)null);
        }
        return result2;
    }
    
    @Override
    public synchronized boolean trim(final boolean aggressive) {
        this.cacheGet.trim(aggressive);
        this.cacheSet.trim(aggressive);
        if (Thread.currentThread() == this.currentThread) {
            this.lastChunk = null;
            this.lastPair = Long.MAX_VALUE;
            return this.chunks.isEmpty();
        }
        if (!this.submissions.isEmpty()) {
            if (aggressive) {
                this.pollSubmissions(0, aggressive);
            }
            else {
                this.pollSubmissions(Settings.settings().QUEUE.PARALLEL_THREADS, aggressive);
            }
        }
        synchronized (this) {
            return this.currentThread == null;
        }
    }
    
    private ChunkHolder poolOrCreate(final int chunkX, final int chunkZ) {
        final ChunkHolder next = this.create(false);
        next.init(this, chunkX, chunkZ);
        return next;
    }
    
    @Override
    public final IQueueChunk getOrCreateChunk(final int x, final int z) {
        this.getChunkLock.lock();
        try {
            final long pair = (long)x << 32 | ((long)z & 0xFFFFFFFFL);
            if (pair == this.lastPair) {
                return this.lastChunk;
            }
            if (!this.processGet(x, z)) {
                this.lastPair = pair;
                this.lastChunk = NullChunk.getInstance();
                return NullChunk.getInstance();
            }
            IQueueChunk chunk = this.chunks.get(pair);
            if (chunk != null) {
                this.lastPair = pair;
                return this.lastChunk = chunk;
            }
            final int size = this.chunks.size();
            final boolean lowMem = MemUtil.isMemoryLimited();
            if (this.enabledQueue && ((lowMem && size > Settings.settings().QUEUE.PARALLEL_THREADS + 8) || (size > Settings.settings().QUEUE.TARGET_SIZE && Fawe.instance().getQueueHandler().isUnderutilized()))) {
                chunk = this.chunks.removeFirst();
                final Future future = this.submitUnchecked(chunk);
                if (future != null && !future.isDone()) {
                    int targetSize;
                    if (lowMem) {
                        targetSize = Settings.settings().QUEUE.PARALLEL_THREADS + 8;
                    }
                    else {
                        targetSize = Settings.settings().QUEUE.TARGET_SIZE;
                    }
                    this.pollSubmissions(targetSize, lowMem);
                    this.submissions.add(future);
                }
            }
            chunk = this.poolOrCreate(x, z);
            chunk = this.wrap(chunk);
            this.chunks.put(pair, chunk);
            this.lastPair = pair;
            return this.lastChunk = chunk;
        }
        finally {
            this.getChunkLock.unlock();
        }
    }
    
    public void addChunkLoad(final int cx, final int cz) {
        if (this.world == null) {
            return;
        }
        this.world.checkLoadedChunk(BlockVector3.at(cx << 4, 0, cz << 4));
    }
    
    public void preload(final Region region) {
        if (Settings.settings().QUEUE.PRELOAD_CHUNK_COUNT > 1) {
            int loadCount = 0;
            for (final BlockVector2 from : region.getChunks()) {
                if (loadCount >= Settings.settings().QUEUE.PRELOAD_CHUNK_COUNT) {
                    break;
                }
                ++loadCount;
                this.addChunkLoad(from.getBlockX(), from.getBlockZ());
            }
        }
    }
    
    @Override
    public ChunkHolder create(final boolean isFull) {
        return ChunkHolder.newInstance();
    }
    
    private void pollSubmissions(final int targetSize, final boolean aggressive) {
        final int overflow = this.submissions.size() - targetSize;
        if (aggressive) {
            if (targetSize == 0) {
                while (!this.submissions.isEmpty()) {
                    this.iterateSubmissions();
                }
            }
            for (int i = 0; i < overflow; ++i) {
                this.iterateSubmissions();
            }
        }
        else {
            for (int i = 0; i < overflow; ++i) {
                Future next = this.submissions.peek();
                while (next != null) {
                    if (!next.isDone()) {
                        return;
                    }
                    Future after = null;
                    try {
                        after = next.get();
                    }
                    catch (final FaweException e) {
                        Fawe.handleFaweException(this.faweExceptionReasonsUsed, e, SingleThreadQueueExtent.LOGGER);
                    }
                    catch (final ExecutionException | InterruptedException e2) {
                        if (e2.getCause() instanceof final FaweException ex) {
                            Fawe.handleFaweException(this.faweExceptionReasonsUsed, ex, SingleThreadQueueExtent.LOGGER);
                        }
                        else {
                            final String message = e2.getMessage();
                            final int hash = (message != null) ? message.hashCode() : 0;
                            if (this.lastException != hash) {
                                this.lastException = hash;
                                this.exceptionCount = 0;
                                SingleThreadQueueExtent.LOGGER.catching((Throwable)e2);
                            }
                            else if (this.exceptionCount < Settings.settings().QUEUE.PARALLEL_THREADS) {
                                ++this.exceptionCount;
                                SingleThreadQueueExtent.LOGGER.warn(message);
                            }
                        }
                    }
                    finally {
                        next = after;
                    }
                }
                this.submissions.poll();
            }
        }
    }
    
    private void iterateSubmissions() {
        Future first = this.submissions.poll();
        try {
            while (first != null) {
                first = first.get();
            }
        }
        catch (final FaweException e) {
            Fawe.handleFaweException(this.faweExceptionReasonsUsed, e, SingleThreadQueueExtent.LOGGER);
        }
        catch (final ExecutionException | InterruptedException e2) {
            if (e2.getCause() instanceof final FaweException ex) {
                Fawe.handleFaweException(this.faweExceptionReasonsUsed, ex, SingleThreadQueueExtent.LOGGER);
            }
            else {
                final String message = e2.getMessage();
                final int hash = (message != null) ? message.hashCode() : 0;
                if (this.lastException != hash) {
                    this.lastException = hash;
                    this.exceptionCount = 0;
                    SingleThreadQueueExtent.LOGGER.catching((Throwable)e2);
                }
                else if (this.exceptionCount < Settings.settings().QUEUE.PARALLEL_THREADS) {
                    ++this.exceptionCount;
                    SingleThreadQueueExtent.LOGGER.warn(message);
                }
            }
        }
    }
    
    @Override
    public synchronized void flush() {
        if (!this.chunks.isEmpty()) {
            if (MemUtil.isMemoryLimited()) {
                for (final IQueueChunk chunk : this.chunks.values()) {
                    final Future future = this.submitUnchecked(chunk);
                    if (future != null && !future.isDone()) {
                        this.pollSubmissions(Settings.settings().QUEUE.PARALLEL_THREADS, true);
                        this.submissions.add(future);
                    }
                }
            }
            else {
                for (final IQueueChunk chunk : this.chunks.values()) {
                    final Future future = this.submitUnchecked(chunk);
                    if (future != null && !future.isDone()) {
                        this.submissions.add(future);
                    }
                }
            }
            this.getChunkLock.lock();
            this.chunks.clear();
            this.getChunkLock.unlock();
        }
        this.pollSubmissions(0, true);
    }
    
    @Override
    public ChunkFilterBlock initFilterBlock() {
        return new CharFilterBlock(this);
    }
    
    @Override
    public ProcessorScope getScope() {
        return ProcessorScope.ADDING_BLOCKS;
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
