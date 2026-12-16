// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.misc;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CompositeIterable<T> implements Iterable<T>
{
    private List<Iterable<T>> iterablesList;
    private Iterable<T>[] iterables;
    private int limit;
    
    public CompositeIterable(final List<Iterable<T>> iterables) {
        this.iterablesList = iterables;
    }
    
    public CompositeIterable(final List<Iterable<T>> iterables, final int limit) {
        this.iterablesList = iterables;
        this.limit = limit;
    }
    
    public CompositeIterable(final Iterable<T>... iterables) {
        this.iterables = iterables;
    }
    
    public CompositeIterable(final CompositeIterable<T> iterable) {
        this.iterables = iterable.iterables;
        this.iterablesList = iterable.iterablesList;
    }
    
    @Override
    public Iterator<T> iterator() {
        final List<Iterator<T>> iterators = new ArrayList<Iterator<T>>();
        if (this.iterables != null) {
            for (final Iterable<T> iterable : this.iterables) {
                iterators.add(iterable.iterator());
            }
        }
        else {
            for (final Iterable<T> iterable2 : this.iterablesList) {
                iterators.add(iterable2.iterator());
            }
        }
        final Iterator<Iterator<T>> listIterator = iterators.iterator();
        return new CompositeIterator<T>(listIterator, this.limit);
    }
}
