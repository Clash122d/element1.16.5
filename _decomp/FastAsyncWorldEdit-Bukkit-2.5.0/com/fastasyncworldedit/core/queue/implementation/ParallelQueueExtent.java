// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue.implementation;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.worldedit.function.mask.ExistingBlockMask;
import com.sk89q.worldedit.function.pattern.BlockPattern;
import java.util.Collection;
import com.sk89q.worldedit.function.mask.BlockMask;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.fastasyncworldedit.core.extent.clipboard.WorldCopyClipboard;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.world.block.BlockType;
import com.fastasyncworldedit.core.extent.filter.DistrFilter;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.util.Countable;
import java.util.List;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.extent.filter.LinkedFilter;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.fastasyncworldedit.core.function.mask.BlockMaskBuilder;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.fastasyncworldedit.core.extent.filter.MaskFilter;
import com.fastasyncworldedit.core.extent.filter.CountFilter;
import com.sk89q.worldedit.function.mask.Mask;
import java.util.Iterator;
import java.util.Set;
import com.fastasyncworldedit.core.Fawe;
import java.util.stream.IntStream;
import java.util.concurrent.ForkJoinTask;
import com.fastasyncworldedit.core.extent.filter.block.ChunkFilterBlock;
import com.sk89q.worldedit.math.BlockVector2;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.queue.Filter;
import com.sk89q.worldedit.regions.Region;
import com.fastasyncworldedit.core.extent.NullExtent;
import com.fastasyncworldedit.core.FaweCache;
import com.fastasyncworldedit.core.queue.IQueueChunk;
import com.fastasyncworldedit.core.queue.IQueueExtent;
import com.fastasyncworldedit.core.extent.processor.MultiBatchProcessor;
import com.fastasyncworldedit.core.internal.exception.FaweException;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.queue.IBatchProcessor;
import com.fastasyncworldedit.core.extent.processor.BatchProcessorHolder;
import com.sk89q.worldedit.world.World;
import org.apache.logging.log4j.Logger;
import com.fastasyncworldedit.core.extent.PassthroughExtent;

public class ParallelQueueExtent extends PassthroughExtent
{
    private static final Logger LOGGER;
    private final World world;
    private final QueueHandler handler;
    private final BatchProcessorHolder processor;
    private final BatchProcessorHolder postProcessor;
    private final boolean[] faweExceptionReasonsUsed;
    private final boolean fastmode;
    private int changes;
    private int lastException;
    private int exceptionCount;
    
    public ParallelQueueExtent(final QueueHandler handler, final World world, final boolean fastmode) {
        super(handler.getQueue(world, new BatchProcessorHolder(), new BatchProcessorHolder()));
        this.faweExceptionReasonsUsed = new boolean[FaweException.Type.values().length];
        this.lastException = Integer.MIN_VALUE;
        this.exceptionCount = 0;
        this.world = world;
        this.handler = handler;
        this.processor = (BatchProcessorHolder)this.getExtent().getProcessor();
        if (this.processor.getProcessor() instanceof MultiBatchProcessor) {
            ((MultiBatchProcessor)this.processor.getProcessor()).setFaweExceptionArray(this.faweExceptionReasonsUsed);
        }
        this.postProcessor = (BatchProcessorHolder)this.getExtent().getPostProcessor();
        if (this.postProcessor.getProcessor() instanceof MultiBatchProcessor) {
            ((MultiBatchProcessor)this.postProcessor.getProcessor()).setFaweExceptionArray(this.faweExceptionReasonsUsed);
        }
        this.fastmode = fastmode;
    }
    
    @Override
    public IQueueExtent<IQueueChunk> getExtent() {
        return (IQueueExtent)super.getExtent();
    }
    
    @Override
    public boolean cancel() {
        if (super.cancel()) {
            this.processor.setProcessor(new NullExtent(this, FaweCache.MANUAL));
            this.postProcessor.setPostProcessor(new NullExtent(this, FaweCache.MANUAL));
            return true;
        }
        return false;
    }
    
    private IQueueExtent<IQueueChunk> getNewQueue() {
        return this.handler.getQueue(this.world, this.processor, this.postProcessor);
    }
    
    @Override
    public <T extends Filter> T apply(final Region region, final T filter, final boolean full) {
        final Set<BlockVector2> chunks = region.getChunks();
        final Iterator<BlockVector2> chunksIter = chunks.iterator();
        final int size = Math.min(chunks.size(), Settings.settings().QUEUE.PARALLEL_THREADS);
        if (size <= 1 && chunksIter.hasNext()) {
            final BlockVector2 pos = chunksIter.next();
            this.getExtent().apply(null, filter, region, pos.getX(), pos.getZ(), full);
        }
        else {
            final ForkJoinTask[] array;
            final ForkJoinTask[] tasks = array = IntStream.range(0, size).mapToObj(i -> this.handler.submit(() -> {
                try {
                    final Filter newFilter = filter.fork();
                    final SingleThreadQueueExtent queue = (SingleThreadQueueExtent)this.getNewQueue();
                    queue.setFastMode(this.fastmode);
                    queue.setFaweExceptionArray(this.faweExceptionReasonsUsed);
                    synchronized (queue) {
                        try {
                            ChunkFilterBlock block = null;
                            while (true) {
                                int chunkX;
                                int chunkZ;
                                synchronized (chunksIter) {
                                    if (!chunksIter.hasNext()) {
                                        break;
                                    }
                                    else {
                                        final BlockVector2 pos2 = chunksIter.next();
                                        chunkX = pos2.getX();
                                        chunkZ = pos2.getZ();
                                    }
                                }
                                block = queue.apply(block, newFilter, region, chunkX, chunkZ, full);
                            }
                            queue.flush();
                        }
                        catch (final Throwable t) {
                            if (t instanceof final FaweException ex2) {
                                Fawe.handleFaweException(this.faweExceptionReasonsUsed, ex2, ParallelQueueExtent.LOGGER);
                            }
                            else if (t.getCause() instanceof final FaweException ex) {
                                Fawe.handleFaweException(this.faweExceptionReasonsUsed, ex, ParallelQueueExtent.LOGGER);
                            }
                            else {
                                throw t;
                            }
                        }
                    }
                }
                catch (final Throwable e) {
                    final String message = e.getMessage();
                    final int hash = (message != null) ? message.hashCode() : 0;
                    if (this.lastException != hash) {
                        this.lastException = hash;
                        this.exceptionCount = 0;
                        ParallelQueueExtent.LOGGER.catching(e);
                    }
                    else if (this.exceptionCount < Settings.settings().QUEUE.PARALLEL_THREADS) {
                        ++this.exceptionCount;
                        ParallelQueueExtent.LOGGER.warn(message);
                    }
                }
                return;
            })).toArray(ForkJoinTask[]::new);
            for (final ForkJoinTask task : array) {
                if (task != null) {
                    task.quietlyJoin();
                }
            }
            filter.join();
        }
        return filter;
    }
    
    @Override
    public int countBlocks(final Region region, final Mask searchMask) {
        return this.apply(region, searchMask.toFilter(new CountFilter()), searchMask.replacesAir()).getParent().getTotal();
    }
    
    @Override
    public <B extends BlockStateHolder<B>> int setBlocks(final Region region, final B block) throws MaxChangedBlocksException {
        final Mask mask = new BlockMaskBuilder().add((BlockStateHolder<BlockStateHolder>)block).build(this).inverse();
        return this.changes = this.apply(region, mask.toFilter(block), mask.replacesAir()).getBlocksApplied();
    }
    
    @Override
    public int setBlocks(final Region region, final Pattern pattern) throws MaxChangedBlocksException {
        return this.changes = this.apply(region, (LinkedFilter<T, CountFilter>)new LinkedFilter<Filter, CountFilter>((T)pattern, new CountFilter()), true).getChild().getTotal();
    }
    
    @Override
    public int setBlocks(final Set<BlockVector3> vset, final Pattern pattern) {
        if (vset instanceof final Region region) {
            this.changes = this.setBlocks(region, pattern);
        }
        for (final BlockVector3 blockVector3 : vset) {
            if (pattern.apply(this, blockVector3, blockVector3)) {
                ++this.changes;
            }
        }
        return this.changes;
    }
    
    @Override
    public int replaceBlocks(final Region region, final Mask mask, final Pattern pattern) throws MaxChangedBlocksException {
        final boolean full = mask.replacesAir();
        return this.changes = this.apply(region, mask.toFilter(pattern), full).getBlocksApplied();
    }
    
    @Override
    public List<Countable<BlockState>> getBlockDistributionWithData(final Region region) {
        return this.apply(region, new DistrFilter(), true).getDistribution();
    }
    
    @Override
    public List<Countable<BlockType>> getBlockDistribution(final Region region) {
        return this.apply(region, new DistrFilter(), true).getTypeDistribution();
    }
    
    @Override
    public Clipboard lazyCopy(final Region region) {
        final Clipboard clipboard = new WorldCopyClipboard(() -> this, region);
        clipboard.setOrigin(region.getMinimumPoint());
        return clipboard;
    }
    
    @Override
    public int countBlocks(final Region region, final Set<BaseBlock> searchBlocks) {
        final Mask mask = new BlockMask(this, searchBlocks);
        return this.countBlocks(region, mask);
    }
    
    @Override
    public <B extends BlockStateHolder<B>> int replaceBlocks(final Region region, final Set<BaseBlock> filter, final B replacement) throws MaxChangedBlocksException {
        return this.replaceBlocks(region, filter, (Pattern)new BlockPattern(replacement));
    }
    
    @Override
    public int replaceBlocks(final Region region, final Set<BaseBlock> filter, final Pattern pattern) throws MaxChangedBlocksException {
        final Mask mask = (filter == null) ? new ExistingBlockMask(this) : new BlockMask(this, filter);
        return this.replaceBlocks(region, mask, pattern);
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
