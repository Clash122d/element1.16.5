// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util;

import java.util.NoSuchElementException;
import java.util.Iterator;

public class FilterIterator<E> implements Iterator<E>
{
    protected final Filter<E> filter;
    protected final Iterator<E> iterator;
    private E next;
    private E current;
    
    public FilterIterator(final Iterator<E> iterator, final Filter<E> filter) {
        this.next = null;
        this.current = null;
        if (iterator == null) {
            throw new IllegalArgumentException("iterator == null");
        }
        if (filter == null) {
            throw new IllegalArgumentException("filter == null");
        }
        this.iterator = iterator;
        this.filter = filter;
    }
    
    @Override
    public boolean hasNext() {
        while (this.next == null && this.iterator.hasNext()) {
            final E next = this.iterator.next();
            if (this.filter.accept(next)) {
                this.next = next;
                break;
            }
        }
        return this.next != null;
    }
    
    @Override
    public E next() {
        if (this.hasNext()) {
            this.current = this.next;
            this.next = null;
            return this.current;
        }
        throw new NoSuchElementException("Iteration has no more elements.");
    }
    
    @Override
    public void remove() {
        if (this.current != null) {
            this.iterator.remove();
            return;
        }
        throw new IllegalStateException("Iteration has no current element.");
    }
    
    public interface Filter<E>
    {
        boolean accept(final E p0);
    }
}
