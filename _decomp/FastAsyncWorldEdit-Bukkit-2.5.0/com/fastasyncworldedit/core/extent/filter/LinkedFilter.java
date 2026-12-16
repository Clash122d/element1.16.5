// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.filter;

import com.fastasyncworldedit.core.extent.filter.block.FilterBlock;
import com.fastasyncworldedit.core.extent.filter.block.DelegateFilter;
import com.fastasyncworldedit.core.queue.Filter;

public final class LinkedFilter<T extends Filter, S extends Filter> extends DelegateFilter<T>
{
    private final S child;
    
    public LinkedFilter(final T parent, final S child) {
        super(parent);
        this.child = child;
    }
    
    public S getChild() {
        return this.child;
    }
    
    @Override
    public void applyBlock(final FilterBlock block) {
        this.getParent().applyBlock(block);
        this.getChild().applyBlock(block);
    }
    
    @Override
    public LinkedFilter<LinkedFilter<T, S>, Filter> newInstance(final Filter other) {
        return new LinkedFilter<LinkedFilter<T, S>, Filter>(this, other);
    }
}
