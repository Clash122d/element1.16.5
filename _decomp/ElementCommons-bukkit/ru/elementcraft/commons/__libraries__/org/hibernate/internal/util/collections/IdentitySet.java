// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.IdentityHashMap;
import java.util.Set;

public class IdentitySet<E> implements Set<E>
{
    private static final Object DUMP_VALUE;
    private final IdentityHashMap<E, Object> map;
    
    public IdentitySet() {
        this.map = new IdentityHashMap<E, Object>();
    }
    
    public IdentitySet(final int sizing) {
        this.map = new IdentityHashMap<E, Object>(sizing);
    }
    
    @Override
    public int size() {
        return this.map.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.map.isEmpty();
    }
    
    @Override
    public boolean contains(final Object o) {
        return this.map.get(o) == IdentitySet.DUMP_VALUE;
    }
    
    @Override
    public Iterator<E> iterator() {
        return this.map.keySet().iterator();
    }
    
    @Override
    public Object[] toArray() {
        return this.map.keySet().toArray();
    }
    
    @Override
    public <T> T[] toArray(final T[] a) {
        return this.map.keySet().toArray(a);
    }
    
    @Override
    public boolean add(final E o) {
        return this.map.put(o, IdentitySet.DUMP_VALUE) == null;
    }
    
    @Override
    public boolean remove(final Object o) {
        return this.map.remove(o) == IdentitySet.DUMP_VALUE;
    }
    
    @Override
    public boolean containsAll(final Collection<?> checkValues) {
        for (final Object checkValue : checkValues) {
            if (!this.map.containsKey(checkValue)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean addAll(final Collection<? extends E> additions) {
        boolean changed = false;
        for (final E addition : additions) {
            changed = (this.add(addition) || changed);
        }
        return changed;
    }
    
    @Override
    public boolean retainAll(final Collection<?> keepers) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean removeAll(final Collection<?> removals) {
        boolean changed = false;
        for (final Object removal : removals) {
            changed = (this.remove(removal) || changed);
        }
        return changed;
    }
    
    @Override
    public void clear() {
        this.map.clear();
    }
    
    static {
        DUMP_VALUE = new Object();
    }
}
