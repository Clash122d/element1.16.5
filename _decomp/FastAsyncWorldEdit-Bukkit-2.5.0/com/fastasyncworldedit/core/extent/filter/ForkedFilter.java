// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.filter;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import com.fastasyncworldedit.core.queue.Filter;

public abstract class ForkedFilter<T extends ForkedFilter<T>> implements Filter
{
    protected final Map<Thread, T> children;
    
    public ForkedFilter(final T root) {
        if (root != null) {
            this.children = root.children;
        }
        else {
            (this.children = new ConcurrentHashMap<Thread, T>()).put(Thread.currentThread(), (T)this);
        }
    }
    
    @Override
    public final Filter fork() {
        return this.children.computeIfAbsent(Thread.currentThread(), thread -> this.init());
    }
    
    public abstract T init();
    
    @Override
    public void join() {
        for (final Map.Entry<Thread, T> entry : this.children.entrySet()) {
            final T filter = entry.getValue();
            if (filter != this) {
                this.join(filter);
            }
        }
        this.children.clear();
    }
    
    public abstract void join(final T filter);
}
