// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent;

import com.fastasyncworldedit.core.extent.processor.ProcessorScope;
import com.fastasyncworldedit.core.extent.filter.block.FilterBlock;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunk;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.extent.filter.block.CharFilterBlock;
import com.fastasyncworldedit.core.FaweCache;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.function.mask.Mask;
import com.fastasyncworldedit.core.extent.filter.block.ChunkFilterBlock;
import java.util.function.LongFunction;
import com.fastasyncworldedit.core.queue.Filter;
import com.fastasyncworldedit.core.queue.IBatchProcessor;

public class MaskingExtent extends AbstractDelegateExtent implements IBatchProcessor, Filter
{
    private final LongFunction<ChunkFilterBlock> getOrCreateFilterBlock;
    private Mask mask;
    
    public MaskingExtent(final Extent extent, final Mask mask) {
        super(extent);
        Preconditions.checkNotNull((Object)mask);
        this.mask = mask;
        this.getOrCreateFilterBlock = (LongFunction<ChunkFilterBlock>)FaweCache.INSTANCE.createMainThreadSafeCache(() -> new CharFilterBlock(this.getExtent()));
    }
    
    private MaskingExtent(final Extent extent, final Mask mask, final LongFunction<ChunkFilterBlock> getOrCreateFilterBlock) {
        super(extent);
        Preconditions.checkNotNull((Object)mask);
        this.mask = mask;
        this.getOrCreateFilterBlock = getOrCreateFilterBlock;
    }
    
    public Mask getMask() {
        return this.mask;
    }
    
    public void setMask(final Mask mask) {
        Preconditions.checkNotNull((Object)mask);
        this.mask = mask;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 location, final B block) throws WorldEditException {
        return this.mask.test(location) && super.setBlock(location, block);
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        return this.mask.test(BlockVector3.at(x, y, z)) && super.setBiome(x, y, z, biome);
    }
    
    @Override
    public IChunkSet processSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        final ChunkFilterBlock filter = this.getOrCreateFilterBlock.apply(Thread.currentThread().getId());
        return filter.filter(chunk, get, set, this);
    }
    
    @Override
    public void applyBlock(final FilterBlock block) {
        if (!this.mask.test(block)) {
            block.setOrdinal(0);
        }
    }
    
    @Override
    public Extent construct(final Extent child) {
        if (child == this.getExtent()) {
            return this;
        }
        return new MaskingExtent(child, this.mask.copy(), this.getOrCreateFilterBlock);
    }
    
    @Override
    public Filter fork() {
        return new MaskingExtent(this.getExtent(), this.mask.copy(), this.getOrCreateFilterBlock);
    }
    
    @Override
    public ProcessorScope getScope() {
        return ProcessorScope.REMOVING_BLOCKS;
    }
}
