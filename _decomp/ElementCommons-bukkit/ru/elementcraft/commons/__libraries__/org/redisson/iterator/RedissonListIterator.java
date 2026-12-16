// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.iterator;

import java.util.NoSuchElementException;
import java.util.ListIterator;

public abstract class RedissonListIterator<V> implements ListIterator<V>
{
    private V prevCurrentValue;
    private V nextCurrentValue;
    private V currentValueHasRead;
    private int currentIndex;
    private boolean hasBeenModified;
    
    public RedissonListIterator(final int startIndex) {
        this.hasBeenModified = true;
        this.currentIndex = startIndex - 1;
    }
    
    public abstract V getValue(final int p0);
    
    public abstract V remove(final int p0);
    
    public abstract void fastSet(final int p0, final V p1);
    
    public abstract void add(final int p0, final V p1);
    
    @Override
    public boolean hasNext() {
        final V val = this.getValue(this.currentIndex + 1);
        if (val != null) {
            this.nextCurrentValue = val;
        }
        return val != null;
    }
    
    @Override
    public V next() {
        if (this.nextCurrentValue == null && !this.hasNext()) {
            throw new NoSuchElementException("No such element at index " + this.currentIndex);
        }
        ++this.currentIndex;
        this.currentValueHasRead = this.nextCurrentValue;
        this.nextCurrentValue = null;
        this.hasBeenModified = false;
        return this.currentValueHasRead;
    }
    
    @Override
    public void remove() {
        if (this.currentValueHasRead == null) {
            throw new IllegalStateException("Neither next nor previous have been called");
        }
        if (this.hasBeenModified) {
            throw new IllegalStateException("Element been already deleted");
        }
        this.remove(this.currentIndex);
        --this.currentIndex;
        this.hasBeenModified = true;
        this.currentValueHasRead = null;
    }
    
    @Override
    public boolean hasPrevious() {
        if (this.currentIndex < 0) {
            return false;
        }
        final V val = this.getValue(this.currentIndex);
        if (val != null) {
            this.prevCurrentValue = val;
        }
        return val != null;
    }
    
    @Override
    public V previous() {
        if (this.prevCurrentValue == null && !this.hasPrevious()) {
            throw new NoSuchElementException("No such element at index " + this.currentIndex);
        }
        --this.currentIndex;
        this.hasBeenModified = false;
        this.currentValueHasRead = this.prevCurrentValue;
        this.prevCurrentValue = null;
        return this.currentValueHasRead;
    }
    
    @Override
    public int nextIndex() {
        return this.currentIndex + 1;
    }
    
    @Override
    public int previousIndex() {
        return this.currentIndex;
    }
    
    @Override
    public void set(final V e) {
        if (this.hasBeenModified) {
            throw new IllegalStateException();
        }
        this.fastSet(this.currentIndex, e);
    }
    
    @Override
    public void add(final V e) {
        this.add(this.currentIndex + 1, e);
        ++this.currentIndex;
        this.hasBeenModified = true;
    }
}
