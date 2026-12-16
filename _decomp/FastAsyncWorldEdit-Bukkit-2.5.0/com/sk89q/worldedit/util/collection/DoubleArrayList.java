// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.collection;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DoubleArrayList<A, B> implements Iterable<Map.Entry<A, B>>
{
    private final List<A> listA;
    private final List<B> listB;
    private boolean isReversed;
    
    public DoubleArrayList(final boolean isReversed) {
        this.listA = new ArrayList<A>();
        this.listB = new ArrayList<B>();
        this.isReversed = false;
        this.isReversed = isReversed;
    }
    
    public void put(final A a, final B b) {
        this.listA.add(a);
        this.listB.add(b);
    }
    
    public int size() {
        return this.listA.size();
    }
    
    public void clear() {
        this.listA.clear();
        this.listB.clear();
    }
    
    public Iterator<Map.Entry<A, B>> iterator(final boolean reversed) {
        if (reversed) {
            return new ReverseEntryIterator<Object>(this.listA.listIterator(this.listA.size()), this.listB.listIterator(this.listB.size()));
        }
        return new ForwardEntryIterator<Object>(this.listA.iterator(), this.listB.iterator());
    }
    
    @Override
    public Iterator<Map.Entry<A, B>> iterator() {
        return this.iterator(this.isReversed);
    }
    
    public class ForwardEntryIterator<T extends Map.Entry<A, B>> implements Iterator<Map.Entry<A, B>>
    {
        private final Iterator<A> keyIterator;
        private final Iterator<B> valueIterator;
        
        public ForwardEntryIterator(final Iterator<A> keyIterator, final Iterator<B> valueIterator) {
            this.keyIterator = keyIterator;
            this.valueIterator = valueIterator;
        }
        
        @Override
        public boolean hasNext() {
            return this.keyIterator.hasNext();
        }
        
        @Override
        public Map.Entry<A, B> next() throws NoSuchElementException {
            return new Entry<Object, Object>(this.keyIterator.next(), this.valueIterator.next());
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }
    
    public class ReverseEntryIterator<T extends Map.Entry<A, B>> implements Iterator<Map.Entry<A, B>>
    {
        private final ListIterator<A> keyIterator;
        private final ListIterator<B> valueIterator;
        
        public ReverseEntryIterator(final ListIterator<A> keyIterator, final ListIterator<B> valueIterator) {
            this.keyIterator = keyIterator;
            this.valueIterator = valueIterator;
        }
        
        @Override
        public boolean hasNext() {
            return this.keyIterator.hasPrevious();
        }
        
        @Override
        public Map.Entry<A, B> next() throws NoSuchElementException {
            return new Entry<Object, Object>(this.keyIterator.previous(), this.valueIterator.previous());
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }
    
    public class Entry<C, D> implements Map.Entry<A, B>
    {
        private final A key;
        private final B value;
        
        private Entry(final A key, final B value) {
            this.key = key;
            this.value = value;
        }
        
        @Override
        public A getKey() {
            return this.key;
        }
        
        @Override
        public B getValue() {
            return this.value;
        }
        
        @Override
        public B setValue(final B value) {
            throw new UnsupportedOperationException();
        }
    }
}
