// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.filter.block;

import com.fastasyncworldedit.core.queue.IDelegateFilter;
import com.fastasyncworldedit.core.queue.Filter;

public abstract class DelegateFilter<T extends Filter> implements IDelegateFilter
{
    private final Filter parent;
    
    public DelegateFilter(final T parent) {
        this.parent = parent;
    }
    
    @Override
    public final T getParent() {
        return (T)this.parent;
    }
}
