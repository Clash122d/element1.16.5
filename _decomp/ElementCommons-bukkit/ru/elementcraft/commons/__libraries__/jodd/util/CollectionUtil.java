// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import java.util.Spliterator;
import java.util.stream.StreamSupport;
import java.util.stream.Stream;
import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import java.util.NoSuchElementException;
import java.util.Enumeration;
import java.util.Iterator;

public class CollectionUtil
{
    public static <E> Enumeration<E> asEnumeration(final Iterator<E> iter) {
        return new Enumeration<E>() {
            @Override
            public boolean hasMoreElements() {
                return iter.hasNext();
            }
            
            @Override
            public E nextElement() {
                return iter.next();
            }
        };
    }
    
    public static <E> Iterator<E> asIterator(final Enumeration<E> e) {
        return new Iterator<E>() {
            @Override
            public boolean hasNext() {
                return e.hasMoreElements();
            }
            
            @Override
            public E next() {
                if (!this.hasNext()) {
                    throw new NoSuchElementException();
                }
                return e.nextElement();
            }
            
            @Override
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }
    
    public static <T> Collection<T> collectionOf(final Iterator<? extends T> iterator) {
        final List<T> list = new ArrayList<T>();
        while (iterator.hasNext()) {
            list.add((T)iterator.next());
        }
        return list;
    }
    
    public static <T> Stream<T> streamOf(final Iterator<T> iterator) {
        return StreamSupport.stream((Spliterator<T>)((Iterable<T>)(() -> iterator)).spliterator(), false);
    }
    
    public static <T> Stream<T> streamOf(final Iterable<T> iterable) {
        return StreamSupport.stream(iterable.spliterator(), false);
    }
    
    public static <T> Stream<T> parallelStreamOf(final Iterator<T> iterator) {
        return StreamSupport.stream((Spliterator<T>)((Iterable<T>)(() -> iterator)).spliterator(), true);
    }
    
    public static <T> Stream<T> parallelStreamOf(final Iterable<T> iterable) {
        return StreamSupport.stream(iterable.spliterator(), true);
    }
}
