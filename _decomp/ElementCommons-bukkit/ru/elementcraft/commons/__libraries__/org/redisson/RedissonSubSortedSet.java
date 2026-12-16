// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.Comparator;
import java.util.Collection;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import java.util.SortedSet;

class RedissonSubSortedSet<V> implements SortedSet<V>
{
    private ConnectionManager connectionManager;
    private RedissonSortedSet<V> redissonSortedSet;
    private V headValue;
    private V tailValue;
    
    RedissonSubSortedSet(final RedissonSortedSet<V> redissonSortedSet, final ConnectionManager connectionManager, final V headValue, final V tailValue) {
        this.headValue = headValue;
        this.tailValue = tailValue;
        this.connectionManager = connectionManager;
        this.redissonSortedSet = redissonSortedSet;
    }
    
    @Override
    public int size() {
        throw new UnsupportedOperationException();
    }
    
    private int getTailScore(final RedisConnection connection) {
        throw new UnsupportedOperationException();
    }
    
    private int getHeadScore(final RedisConnection connection) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }
    
    @Override
    public boolean contains(final Object o) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Iterator<V> iterator() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Object[] toArray() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <T> T[] toArray(final T[] a) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean add(final V e) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean remove(final Object o) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        for (final Object object : c) {
            if (!this.contains(object)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean addAll(final Collection<? extends V> c) {
        boolean changed = false;
        for (final V v : c) {
            if (this.add(v)) {
                changed = true;
            }
        }
        return changed;
    }
    
    @Override
    public boolean retainAll(final Collection<?> c) {
        boolean changed = false;
        for (final Object object : this) {
            if (!c.contains(object)) {
                this.remove(object);
                changed = true;
            }
        }
        return changed;
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        boolean changed = false;
        for (final Object obj : c) {
            if (this.remove(obj)) {
                changed = true;
            }
        }
        return changed;
    }
    
    @Override
    public void clear() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Comparator<? super V> comparator() {
        return this.redissonSortedSet.comparator();
    }
    
    @Override
    public SortedSet<V> subSet(final V fromElement, final V toElement) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public SortedSet<V> headSet(final V toElement) {
        return this.subSet(null, toElement);
    }
    
    @Override
    public SortedSet<V> tailSet(final V fromElement) {
        return this.subSet(fromElement, null);
    }
    
    @Override
    public V first() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public V last() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public String toString() {
        final Iterator<V> it = this.iterator();
        if (!it.hasNext()) {
            return "[]";
        }
        final StringBuilder sb = new StringBuilder();
        sb.append('[');
        while (true) {
            final V e = it.next();
            sb.append((e == this) ? "(this Collection)" : e);
            if (!it.hasNext()) {
                break;
            }
            sb.append(',').append(' ');
        }
        return sb.append(']').toString();
    }
}
