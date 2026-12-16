// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.registry.state;

import java.util.NoSuchElementException;
import javax.annotation.Nonnull;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Collection;
import java.util.BitSet;
import java.util.Set;

public class PropertyKeySet implements Set<PropertyKey>
{
    private final BitSet bits;
    
    public PropertyKeySet() {
        this.bits = new BitSet(PropertyKey.getCount());
    }
    
    public static PropertyKeySet empty() {
        return new PropertyKeySet();
    }
    
    public static PropertyKeySet ofCollection(final Collection<? extends PropertyKey> collection) {
        final PropertyKeySet set = new PropertyKeySet();
        if (collection instanceof final PropertyKeySet set2) {
            set.bits.or(set2.bits);
            return set;
        }
        for (final PropertyKey key : collection) {
            set.bits.set(key.getId());
        }
        return set;
    }
    
    public static PropertyKeySet of(final PropertyKey propertyKey) {
        final PropertyKeySet set = new PropertyKeySet();
        set.bits.set(propertyKey.getId());
        return set;
    }
    
    public static PropertyKeySet of(final PropertyKey... propertyKeys) {
        return ofCollection(Arrays.asList(propertyKeys));
    }
    
    @Override
    public int size() {
        return this.bits.cardinality();
    }
    
    @Override
    public boolean isEmpty() {
        return this.bits.isEmpty();
    }
    
    @Override
    public boolean contains(final Object o) {
        return o instanceof PropertyKey && this.bits.get(((PropertyKey)o).getId());
    }
    
    @Nonnull
    @Override
    public Iterator<PropertyKey> iterator() {
        return new PropertyKeyIterator();
    }
    
    @Nonnull
    @Override
    public Object[] toArray() {
        return this.toArray(new Object[0]);
    }
    
    @Nonnull
    @Override
    public <T> T[] toArray(@Nonnull final T[] a) {
        final T[] array = Arrays.copyOf(a, this.bits.cardinality());
        final Iterator<PropertyKey> iter = this.iterator();
        for (int i = 0; i < array.length && iter.hasNext(); ++i) {
            array[i] = (T)iter.next();
        }
        return array;
    }
    
    @Override
    public boolean add(final PropertyKey propertyKey) {
        if (this.bits.get(propertyKey.getId())) {
            return false;
        }
        this.bits.set(propertyKey.getId());
        return true;
    }
    
    @Override
    public boolean remove(final Object o) {
        if (!(o instanceof PropertyKey)) {
            return false;
        }
        if (!this.bits.get(((PropertyKey)o).getId())) {
            return false;
        }
        this.bits.clear(((PropertyKey)o).getId());
        return true;
    }
    
    @Override
    public boolean containsAll(@Nonnull final Collection<?> c) {
        if (c instanceof final PropertyKeySet set) {
            return set.bits.intersects(this.bits);
        }
        for (final Object o : c) {
            if (!(o instanceof PropertyKey)) {
                return false;
            }
            if (!this.bits.get(((PropertyKey)o).getId())) {
                return false;
            }
        }
        return false;
    }
    
    @Override
    public boolean addAll(@Nonnull final Collection<? extends PropertyKey> c) {
        final int cardinality = this.bits.cardinality();
        if (c instanceof final PropertyKeySet set) {
            this.bits.or(set.bits);
        }
        else {
            for (final PropertyKey key : c) {
                this.bits.set(key.getId());
            }
        }
        return cardinality != this.bits.cardinality();
    }
    
    @Override
    public boolean retainAll(@Nonnull final Collection<?> c) {
        final int cardinality = this.bits.cardinality();
        BitSet removal;
        if (c instanceof final PropertyKeySet set) {
            removal = set.bits;
        }
        else {
            removal = new BitSet(this.bits.length());
            for (final PropertyKey key : this) {
                if (!c.contains(key)) {
                    removal.set(key.getId());
                }
            }
        }
        this.bits.and(removal);
        return cardinality != this.bits.cardinality();
    }
    
    @Override
    public boolean removeAll(@Nonnull final Collection<?> c) {
        final int cardinality = this.bits.cardinality();
        if (c instanceof final PropertyKeySet set) {
            this.bits.andNot(set.bits);
        }
        else {
            for (final Object o : c) {
                if (o instanceof final PropertyKey propertyKey) {
                    this.bits.clear(propertyKey.getId());
                }
            }
        }
        return cardinality != this.bits.cardinality();
    }
    
    @Override
    public void clear() {
        this.bits.clear();
    }
    
    private class PropertyKeyIterator implements Iterator<PropertyKey>
    {
        private int current;
        
        private PropertyKeyIterator() {
            this.current = PropertyKeySet.this.bits.nextSetBit(0);
        }
        
        @Override
        public boolean hasNext() {
            return this.current >= 0;
        }
        
        @Override
        public PropertyKey next() {
            if (!this.hasNext()) {
                throw new NoSuchElementException();
            }
            final PropertyKey next = PropertyKey.getById(this.current);
            this.current = PropertyKeySet.this.bits.nextSetBit(this.current + 1);
            return next;
        }
    }
}
