// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util.collection;

import java.util.stream.Stream;
import java.util.Spliterator;
import java.util.ListIterator;
import java.util.Comparator;
import java.util.function.UnaryOperator;
import java.util.function.Predicate;
import java.util.HashSet;
import java.util.Collection;
import java.util.function.IntFunction;
import java.util.function.Consumer;
import org.jetbrains.annotations.NotNull;
import java.util.Iterator;
import java.util.Collections;
import java.util.List;

public class ImmutableArrayList<E> implements List<E>
{
    private final List<E> handle;
    
    public ImmutableArrayList(final List<E> handle) {
        this.handle = Collections.unmodifiableList((List<? extends E>)handle);
    }
    
    @Override
    public int size() {
        return this.handle.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.handle.isEmpty();
    }
    
    @Override
    public boolean contains(final Object o) {
        return this.handle.contains(o);
    }
    
    @NotNull
    @Override
    public Iterator<E> iterator() {
        return this.handle.iterator();
    }
    
    @Override
    public void forEach(final Consumer<? super E> action) {
        this.handle.forEach(action);
    }
    
    @NotNull
    @Override
    public Object[] toArray() {
        return this.handle.toArray();
    }
    
    @NotNull
    @Override
    public <T> T[] toArray(@NotNull final T[] a) {
        return this.handle.toArray(a);
    }
    
    @Override
    public <T> T[] toArray(final IntFunction<T[]> generator) {
        return this.handle.toArray(generator);
    }
    
    @Override
    public boolean add(final E e) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean remove(final Object o) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean containsAll(@NotNull final Collection<?> c) {
        return new HashSet(this.handle).containsAll(c);
    }
    
    @Override
    public boolean addAll(@NotNull final Collection<? extends E> c) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean addAll(final int index, @NotNull final Collection<? extends E> c) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean removeAll(@NotNull final Collection<?> c) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean removeIf(final Predicate<? super E> filter) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean retainAll(@NotNull final Collection<?> c) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void replaceAll(final UnaryOperator<E> operator) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void sort(final Comparator<? super E> c) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void clear() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public E get(final int index) {
        return this.handle.get(index);
    }
    
    @Override
    public E set(final int index, final E element) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void add(final int index, final E element) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public E remove(final int index) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public int indexOf(final Object o) {
        return this.handle.indexOf(o);
    }
    
    @Override
    public int lastIndexOf(final Object o) {
        return this.handle.lastIndexOf(o);
    }
    
    @NotNull
    @Override
    public ListIterator<E> listIterator() {
        return this.handle.listIterator();
    }
    
    @NotNull
    @Override
    public ListIterator<E> listIterator(final int index) {
        return this.handle.listIterator(index);
    }
    
    @NotNull
    @Override
    public List<E> subList(final int fromIndex, final int toIndex) {
        return new ImmutableArrayList((List<Object>)this.handle.subList(fromIndex, toIndex));
    }
    
    @Override
    public Spliterator<E> spliterator() {
        return this.handle.spliterator();
    }
    
    @Override
    public Stream<E> stream() {
        return this.handle.stream();
    }
    
    @Override
    public Stream<E> parallelStream() {
        return this.handle.parallelStream();
    }
}
