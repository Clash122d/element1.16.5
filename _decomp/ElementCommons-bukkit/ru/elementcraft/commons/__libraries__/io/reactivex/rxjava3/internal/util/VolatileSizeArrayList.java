// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util;

import java.util.ListIterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.RandomAccess;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public final class VolatileSizeArrayList<T> extends AtomicInteger implements List<T>, RandomAccess
{
    private static final long serialVersionUID = 3972397474470203923L;
    final ArrayList<T> list;
    
    public VolatileSizeArrayList() {
        this.list = new ArrayList<T>();
    }
    
    public VolatileSizeArrayList(final int initialCapacity) {
        this.list = new ArrayList<T>(initialCapacity);
    }
    
    @Override
    public int size() {
        return this.get();
    }
    
    @Override
    public boolean isEmpty() {
        return this.get() == 0;
    }
    
    @Override
    public boolean contains(final Object o) {
        return this.list.contains(o);
    }
    
    @Override
    public Iterator<T> iterator() {
        return this.list.iterator();
    }
    
    @Override
    public Object[] toArray() {
        return this.list.toArray();
    }
    
    @Override
    public <E> E[] toArray(@NonNull final E[] a) {
        return this.list.toArray(a);
    }
    
    @Override
    public boolean add(final T e) {
        final boolean b = this.list.add(e);
        this.lazySet(this.list.size());
        return b;
    }
    
    @Override
    public boolean remove(final Object o) {
        final boolean b = this.list.remove(o);
        this.lazySet(this.list.size());
        return b;
    }
    
    @Override
    public boolean containsAll(@NonNull final Collection<?> c) {
        return this.list.containsAll(c);
    }
    
    @Override
    public boolean addAll(@NonNull final Collection<? extends T> c) {
        final boolean b = this.list.addAll(c);
        this.lazySet(this.list.size());
        return b;
    }
    
    @Override
    public boolean addAll(final int index, @NonNull final Collection<? extends T> c) {
        final boolean b = this.list.addAll(index, c);
        this.lazySet(this.list.size());
        return b;
    }
    
    @Override
    public boolean removeAll(@NonNull final Collection<?> c) {
        final boolean b = this.list.removeAll(c);
        this.lazySet(this.list.size());
        return b;
    }
    
    @Override
    public boolean retainAll(@NonNull final Collection<?> c) {
        final boolean b = this.list.retainAll(c);
        this.lazySet(this.list.size());
        return b;
    }
    
    @Override
    public void clear() {
        this.list.clear();
        this.lazySet(0);
    }
    
    @Override
    public T get(final int index) {
        return this.list.get(index);
    }
    
    @Override
    public T set(final int index, final T element) {
        return this.list.set(index, element);
    }
    
    @Override
    public void add(final int index, final T element) {
        this.list.add(index, element);
        this.lazySet(this.list.size());
    }
    
    @Override
    public T remove(final int index) {
        final T v = this.list.remove(index);
        this.lazySet(this.list.size());
        return v;
    }
    
    @Override
    public int indexOf(final Object o) {
        return this.list.indexOf(o);
    }
    
    @Override
    public int lastIndexOf(final Object o) {
        return this.list.lastIndexOf(o);
    }
    
    @Override
    public ListIterator<T> listIterator() {
        return this.list.listIterator();
    }
    
    @Override
    public ListIterator<T> listIterator(final int index) {
        return this.list.listIterator(index);
    }
    
    @Override
    public List<T> subList(final int fromIndex, final int toIndex) {
        return this.list.subList(fromIndex, toIndex);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof VolatileSizeArrayList) {
            return this.list.equals(((VolatileSizeArrayList)obj).list);
        }
        return this.list.equals(obj);
    }
    
    @Override
    public int hashCode() {
        return this.list.hashCode();
    }
    
    @Override
    public String toString() {
        return this.list.toString();
    }
}
