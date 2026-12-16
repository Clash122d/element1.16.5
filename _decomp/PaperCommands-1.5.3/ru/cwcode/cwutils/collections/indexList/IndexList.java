// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.collections.indexList;

import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.function.Consumer;
import java.util.Spliterator;
import java.util.ListIterator;
import java.util.Comparator;
import java.util.function.UnaryOperator;
import java.util.Collection;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import java.util.ArrayList;
import java.util.List;

public class IndexList<E> implements List<E>
{
    List<E> elements;
    List<Index<?, E>> indexes;
    
    public IndexList(final List<E> elements) {
        this.indexes = new ArrayList<Index<?, E>>();
        this.elements = elements;
    }
    
    public void registerIndex(@NotNull final Index<?, E> index) {
        this.indexes.add(index);
    }
    
    @Override
    public boolean add(final E element) {
        this.elements.add(element);
        this.notifyAdd(element);
        return true;
    }
    
    @Override
    public E remove(final int index) {
        final E removed = this.elements.remove(index);
        this.notifyRemove(removed);
        return removed;
    }
    
    @Override
    public int size() {
        return this.elements.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.elements.isEmpty();
    }
    
    @Override
    public boolean contains(final Object o) {
        return this.elements.contains(o);
    }
    
    @NotNull
    @Override
    public Iterator<E> iterator() {
        return this.elements.iterator();
    }
    
    @NotNull
    @Override
    public Object[] toArray() {
        return this.elements.toArray();
    }
    
    @NotNull
    @Override
    public <T> T[] toArray(@NotNull final T[] a) {
        return this.elements.toArray(a);
    }
    
    @Override
    public boolean remove(final Object o) {
        final boolean removed = this.elements.remove(o);
        this.notifyRemove(o);
        return removed;
    }
    
    @Override
    public boolean containsAll(@NotNull final Collection<?> c) {
        return this.elements.containsAll(c);
    }
    
    @Override
    public boolean addAll(@NotNull final Collection<? extends E> c) {
        final boolean added = this.elements.addAll(c);
        for (final E e : c) {
            this.notifyAdd(e);
        }
        return added;
    }
    
    @Override
    public boolean addAll(final int index, @NotNull final Collection<? extends E> c) {
        final boolean added = this.elements.addAll(index, c);
        for (final E e : c) {
            this.notifyAdd(e);
        }
        return added;
    }
    
    @Override
    public boolean removeAll(@NotNull final Collection<?> c) {
        final boolean removed = this.elements.removeAll(c);
        for (final Object e : c) {
            this.notifyRemove(e);
        }
        return removed;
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
        this.elements.sort(c);
    }
    
    @Override
    public void clear() {
        for (final E e : this.elements) {
            this.notifyRemove(e);
        }
        this.elements.clear();
    }
    
    @Override
    public boolean equals(final Object o) {
        return this.elements.equals(o);
    }
    
    @Override
    public int hashCode() {
        return this.elements.hashCode();
    }
    
    @Override
    public E get(final int index) {
        return this.elements.get(index);
    }
    
    @Override
    public E set(final int index, final E element) {
        final E previous = this.elements.set(index, element);
        this.notifyRemove(previous);
        this.notifyAdd(element);
        return previous;
    }
    
    @Override
    public void add(final int index, final E element) {
        this.elements.add(index, element);
        this.notifyAdd(element);
    }
    
    @Override
    public int indexOf(final Object o) {
        return this.elements.indexOf(o);
    }
    
    @Override
    public int lastIndexOf(final Object o) {
        return this.elements.lastIndexOf(o);
    }
    
    @NotNull
    @Override
    public ListIterator<E> listIterator() {
        return this.elements.listIterator();
    }
    
    @NotNull
    @Override
    public ListIterator<E> listIterator(final int index) {
        return this.elements.listIterator(index);
    }
    
    @NotNull
    @Override
    public List<E> subList(final int fromIndex, final int toIndex) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Spliterator<E> spliterator() {
        return this.elements.spliterator();
    }
    
    @Override
    public void forEach(final Consumer<? super E> action) {
        this.elements.forEach(action);
    }
    
    @Override
    public Stream<E> parallelStream() {
        return this.elements.parallelStream();
    }
    
    @Override
    public Stream<E> stream() {
        return this.elements.stream();
    }
    
    @Override
    public boolean removeIf(final Predicate<? super E> filter) {
        for (final E element : this.elements) {
            if (filter.test(element)) {
                this.notifyRemove(element);
            }
        }
        return this.elements.removeIf(filter);
    }
    
    @Override
    public <T> T[] toArray(final IntFunction<T[]> generator) {
        return this.elements.toArray(generator);
    }
    
    protected void notifyRemove(final E removed) {
        for (final Index<?, E> index : this.indexes) {
            index.onElementRemoved(removed);
        }
    }
    
    protected void notifyAdd(final E element) {
        for (final Index<?, E> index : this.indexes) {
            index.onElementAdded(element);
        }
    }
}
