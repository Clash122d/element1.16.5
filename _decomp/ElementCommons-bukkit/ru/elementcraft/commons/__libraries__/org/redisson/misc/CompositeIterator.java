// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.misc;

import java.util.NoSuchElementException;
import java.util.Iterator;

public class CompositeIterator<T> implements Iterator<T>
{
    private Iterator<Iterator<T>> listIterator;
    private Iterator<T> currentIterator;
    private int limit;
    private int counter;
    
    public CompositeIterator(final Iterator<Iterator<T>> iterators, final int limit) {
        this.listIterator = iterators;
        this.limit = limit;
    }
    
    @Override
    public boolean hasNext() {
        if (this.currentIterator == null || !this.currentIterator.hasNext()) {
            while (this.listIterator.hasNext()) {
                final Iterator<T> iterator = this.listIterator.next();
                this.currentIterator = iterator;
                if (iterator.hasNext()) {
                    return this.limit == 0 || this.limit >= this.counter + 1;
                }
            }
            return false;
        }
        return this.currentIterator.hasNext() && (this.limit == 0 || this.limit >= this.counter + 1);
    }
    
    @Override
    public T next() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        ++this.counter;
        return this.currentIterator.next();
    }
    
    @Override
    public void remove() {
        if (this.currentIterator == null) {
            throw new IllegalStateException("next() has not yet been called");
        }
        this.currentIterator.remove();
    }
}
