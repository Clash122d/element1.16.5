// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.reorder;

import java.util.List;
import com.sk89q.worldedit.internal.util.RegionOptimizedVectorSorter;
import java.util.Collection;
import java.util.ArrayList;
import com.sk89q.worldedit.function.operation.RunContext;
import java.util.Iterator;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.util.collection.BlockMap;
import com.sk89q.worldedit.extent.AbstractBufferingExtent;

public class ChunkBatchingExtent extends AbstractBufferingExtent
{
    private final BlockMap<BaseBlock> blockMap;
    private boolean enabled;
    
    public ChunkBatchingExtent(final Extent extent) {
        this(extent, true);
    }
    
    public ChunkBatchingExtent(final Extent extent, final boolean enabled) {
        super(extent);
        this.blockMap = BlockMap.createForBaseBlock();
        this.enabled = enabled;
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }
    
    public boolean commitRequired() {
        return this.enabled;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 location, final B block) throws WorldEditException {
        if (!this.enabled) {
            return this.setDelegateBlock(location, block);
        }
        this.blockMap.put(location, block.toBaseBlock());
        return true;
    }
    
    @Override
    protected BaseBlock getBufferedFullBlock(final BlockVector3 position) {
        return this.blockMap.get(position);
    }
    
    @Override
    protected Operation commitBefore() {
        if (!this.commitRequired()) {
            return null;
        }
        return new Operation() {
            private Iterator<BlockVector3> iterator;
            
            @Override
            public Operation resume(final RunContext run) throws WorldEditException {
                if (this.iterator == null) {
                    final List<BlockVector3> blockVectors = new ArrayList<BlockVector3>((Collection<? extends BlockVector3>)ChunkBatchingExtent.this.blockMap.keySet());
                    RegionOptimizedVectorSorter.sort(blockVectors);
                    this.iterator = blockVectors.iterator();
                }
                while (this.iterator.hasNext()) {
                    final BlockVector3 position = this.iterator.next();
                    final BaseBlock block = ChunkBatchingExtent.this.blockMap.get(position);
                    ChunkBatchingExtent.this.getExtent().setBlock(position, block);
                }
                ChunkBatchingExtent.this.blockMap.clear();
                return null;
            }
            
            @Override
            public void cancel() {
            }
        };
    }
}
