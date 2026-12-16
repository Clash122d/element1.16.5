// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util.collection;

import org.jetbrains.annotations.NotNull;
import java.util.Iterator;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Set;

public class IdentityHashSet<E> implements Set<E>
{
    private final IdentityHashMap<E, Object> map;
    private static final Object PRESENT;
    
    public IdentityHashSet() {
        this.map = new IdentityHashMap<E, Object>();
    }
    
    public IdentityHashSet(final Collection<? extends E> c) {
        this.map = new IdentityHashMap<E, Object>(Math.max(c.size(), 12));
        this.addAll(c);
    }
    
    public IdentityHashSet(final int initialCapacity) {
        this.map = new IdentityHashMap<E, Object>(initialCapacity);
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
        return this.map.containsKey(o);
    }
    
    @NotNull
    @Override
    public Iterator<E> iterator() {
        return this.map.keySet().iterator();
    }
    
    @NotNull
    @Override
    public Object[] toArray() {
        return this.map.keySet().toArray();
    }
    
    @NotNull
    @Override
    public <T1> T1[] toArray(@NotNull final T1[] a) {
        return this.map.keySet().toArray(a);
    }
    
    @Override
    public boolean add(final E e) {
        return this.map.put(e, IdentityHashSet.PRESENT) == null;
    }
    
    @Override
    public boolean remove(final Object o) {
        return this.map.remove(o) == null;
    }
    
    @Override
    public boolean containsAll(@NotNull final Collection<?> c) {
        return this.map.keySet().containsAll(c);
    }
    
    @Override
    public boolean addAll(@NotNull final Collection<? extends E> c) {
        boolean modified = false;
        for (final E element : c) {
            if (this.add(element)) {
                modified = true;
            }
        }
        return modified;
    }
    
    @Override
    public boolean retainAll(@NotNull final Collection<?> c) {
        return this.map.keySet().retainAll(c);
    }
    
    @Override
    public boolean removeAll(@NotNull final Collection<?> c) {
        return this.map.keySet().removeAll(c);
    }
    
    @Override
    public void clear() {
        this.map.clear();
    }
    
    static {
        PRESENT = new Object();
    }
}
