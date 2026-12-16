// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util.collection;

import java.util.List;
import java.util.Iterator;

public class CyclicIterator<T> implements Iterator<T>
{
    private final List<T> list;
    private int current;
    
    public CyclicIterator(final List<T> list) {
        this.current = 0;
        this.list = list;
    }
    
    @Override
    public boolean hasNext() {
        return !this.list.isEmpty();
    }
    
    @Override
    public T next() {
        if (this.list.isEmpty()) {
            throw new IllegalStateException("List is empty");
        }
        this.current %= this.list.size();
        return this.list.get(this.current++);
    }
    
    @Override
    public void remove() {
        if (this.list.isEmpty()) {
            throw new IllegalStateException("Cannot remove from empty list");
        }
        final int current = this.current - 1;
        this.current = current;
        this.current = Math.max(current % this.list.size(), 0);
        this.list.remove(this.current);
        if (this.list.size() >= this.current) {
            this.current = 0;
        }
    }
}
