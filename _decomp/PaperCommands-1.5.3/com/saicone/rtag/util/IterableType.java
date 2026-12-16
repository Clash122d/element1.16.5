// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.util;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import java.lang.reflect.Array;
import java.util.Map;
import java.util.Objects;
import java.util.Iterator;

public abstract class IterableType<T> implements Iterable<T>
{
    protected abstract T getIterable();
    
    protected abstract void setIterable(final T p0);
    
    public boolean isIterable() {
        return this.getIterable() != null && (this.getIterable() instanceof Iterable || this.getIterable().getClass().isArray());
    }
    
    public boolean isNotIterable() {
        return !this.isIterable();
    }
    
    @Override
    public Iterator<T> iterator() {
        final Object value = this.getIterable();
        Objects.requireNonNull(value, "Cannot iterate over empty object");
        if (value instanceof Iterable) {
            return ((Iterable)value).iterator();
        }
        if (value instanceof Map) {
            return ((Map)value).entrySet().iterator();
        }
        if (value instanceof Object[]) {
            return new ObjectArrayIterator();
        }
        if (value.getClass().isArray()) {
            return new PrimitiveArrayIterator();
        }
        return new SingleObjectIterator();
    }
    
    private class ObjectArrayIterator extends ArrayIterator
    {
        @Override
        public int size() {
            return ((Object[])(Object)IterableType.this.getIterable()).length;
        }
        
        @Override
        public T get(final int index) {
            return (T)((Object[])(Object)IterableType.this.getIterable())[index];
        }
    }
    
    private class PrimitiveArrayIterator extends ArrayIterator
    {
        @Override
        public int size() {
            return Array.getLength(IterableType.this.getIterable());
        }
        
        @Override
        public T get(final int index) {
            return (T)Array.get(IterableType.this.getIterable(), index);
        }
    }
    
    private abstract class ArrayIterator implements Iterator<T>
    {
        int currentIndex;
        int lastIndex;
        
        private ArrayIterator() {
            this.lastIndex = -1;
        }
        
        public abstract int size();
        
        public abstract T get(final int p0);
        
        @Override
        public boolean hasNext() {
            return this.currentIndex != this.size();
        }
        
        @Override
        public T next() {
            final int i = this.currentIndex;
            if (i >= this.size()) {
                throw new NoSuchElementException();
            }
            this.currentIndex = i + 1;
            final int lastIndex = i;
            this.lastIndex = lastIndex;
            return this.get(lastIndex);
        }
        
        @Override
        public void remove() {
            if (this.lastIndex < 0) {
                throw new IllegalStateException();
            }
            this.remove(this.lastIndex);
            this.currentIndex = this.lastIndex;
            this.lastIndex = -1;
        }
        
        public void remove(final int index) {
            final int size = this.size();
            if (size == 0 || index >= size) {
                throw new ConcurrentModificationException();
            }
            final Object newArray = Array.newInstance(IterableType.this.getIterable().getClass().getComponentType(), size - 1);
            boolean decrement = false;
            for (int i = 0; i < size; ++i) {
                if (i != index) {
                    Array.set(newArray, decrement ? (i - 1) : i, this.get(i));
                }
                else {
                    decrement = true;
                }
            }
            IterableType.this.setIterable(newArray);
        }
    }
    
    private class SingleObjectIterator implements Iterator<T>
    {
        private boolean consumed;
        
        private SingleObjectIterator() {
            this.consumed = false;
        }
        
        @Override
        public boolean hasNext() {
            return !this.consumed && IterableType.this.getIterable() != null;
        }
        
        @Override
        public T next() {
            if (this.consumed || IterableType.this.getIterable() == null) {
                throw new NoSuchElementException();
            }
            this.consumed = true;
            return IterableType.this.getIterable();
        }
        
        @Override
        public void remove() {
            if (this.consumed) {
                IterableType.this.setIterable(null);
                return;
            }
            throw new IllegalStateException();
        }
    }
}
