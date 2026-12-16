// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.task.progress;

import java.util.List;
import com.google.common.base.Preconditions;
import java.util.Iterator;

public class ProgressIterator<V> implements Iterator<V>, ProgressObservable
{
    private final Iterator<V> iterator;
    private final int count;
    private int visited;
    
    private ProgressIterator(final Iterator<V> iterator, final int count) {
        this.visited = 0;
        Preconditions.checkNotNull((Object)iterator);
        this.iterator = iterator;
        this.count = count;
    }
    
    @Override
    public boolean hasNext() {
        return this.iterator.hasNext();
    }
    
    @Override
    public V next() {
        final V value = this.iterator.next();
        ++this.visited;
        return value;
    }
    
    @Override
    public void remove() {
        this.iterator.remove();
    }
    
    @Override
    public Progress getProgress() {
        return Progress.of((this.count > 0) ? Math.min(1.0, Math.max(0.0, this.visited / (double)this.count)) : 1.0);
    }
    
    public static <V> ProgressIterator<V> create(final Iterator<V> iterator, final int count) {
        return new ProgressIterator<V>(iterator, count);
    }
    
    public static <V> ProgressIterator<V> create(final List<V> list) {
        return create(list.iterator(), list.size());
    }
}
