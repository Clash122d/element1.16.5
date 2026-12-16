// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.filter;

import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.mask.AbstractExtentMask;
import com.fastasyncworldedit.core.extent.filter.block.FilterBlock;
import java.util.concurrent.atomic.AtomicInteger;
import com.sk89q.worldedit.function.mask.Mask;
import com.fastasyncworldedit.core.extent.filter.block.DelegateFilter;
import com.fastasyncworldedit.core.queue.Filter;

public class MaskFilter<T extends Filter> extends DelegateFilter<T>
{
    private final Mask mask;
    private final AtomicInteger changes;
    
    public MaskFilter(final T other, final Mask root) {
        this(other, root, new AtomicInteger());
    }
    
    public MaskFilter(final T other, final Mask root, final AtomicInteger changes) {
        super(other);
        this.mask = root;
        this.changes = changes;
    }
    
    @Override
    public void applyBlock(final FilterBlock block) {
        if (this.mask instanceof final AbstractExtentMask abstractExtentMask) {
            if (abstractExtentMask.test(block.getExtent(), block)) {
                this.getParent().applyBlock(block);
                this.changes.incrementAndGet();
            }
        }
        else if (this.mask.test(block)) {
            this.getParent().applyBlock(block);
            this.changes.incrementAndGet();
        }
    }
    
    public int getBlocksApplied() {
        return this.changes.get();
    }
    
    @Override
    public MaskFilter<?> newInstance(final Filter other) {
        return new MaskFilter<Object>(other, this.mask);
    }
    
    @Override
    public Filter fork() {
        return new MaskFilter<Object>(this.getParent().fork(), this.mask.copy(), this.changes);
    }
}
