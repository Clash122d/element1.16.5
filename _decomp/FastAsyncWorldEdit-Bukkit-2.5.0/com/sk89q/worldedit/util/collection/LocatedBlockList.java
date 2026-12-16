// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.collection;

import com.google.common.collect.Iterators;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.Collection;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.util.LocatedBlock;

public class LocatedBlockList implements Iterable<LocatedBlock>
{
    private final BlockMap<BaseBlock> blocks;
    private final PositionList order;
    
    public LocatedBlockList() {
        this.blocks = BlockMap.createForBaseBlock();
        this.order = PositionList.create(WorldEdit.getInstance().getConfiguration().extendedYLimit);
    }
    
    public LocatedBlockList(final Collection<? extends LocatedBlock> collection) {
        this.blocks = BlockMap.createForBaseBlock();
        this.order = PositionList.create(WorldEdit.getInstance().getConfiguration().extendedYLimit);
        for (final LocatedBlock locatedBlock : collection) {
            this.add(locatedBlock.getLocation(), locatedBlock.getBlock());
        }
    }
    
    public void add(final LocatedBlock setBlockCall) {
        Preconditions.checkNotNull((Object)setBlockCall);
        this.add(setBlockCall.getLocation(), setBlockCall.getBlock());
    }
    
    public <B extends BlockStateHolder<B>> void add(final BlockVector3 location, final B block) {
        this.blocks.put(location, block.toBaseBlock());
        this.order.add(location);
    }
    
    public boolean containsLocation(final BlockVector3 location) {
        return this.blocks.containsKey(location);
    }
    
    @Nullable
    public BaseBlock get(final BlockVector3 location) {
        return this.blocks.get(location);
    }
    
    public int size() {
        return this.order.size();
    }
    
    public void clear() {
        this.blocks.clear();
        this.order.clear();
    }
    
    @Override
    public Iterator<LocatedBlock> iterator() {
        return Iterators.transform((Iterator)this.order.iterator(), position -> new LocatedBlock(position, this.blocks.get(position)));
    }
    
    public Iterator<LocatedBlock> reverseIterator() {
        return Iterators.transform((Iterator)this.order.reverseIterator(), position -> new LocatedBlock(position, this.blocks.get(position)));
    }
}
