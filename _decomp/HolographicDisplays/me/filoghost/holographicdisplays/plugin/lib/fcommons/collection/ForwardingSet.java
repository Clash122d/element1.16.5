// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.collection;

import java.util.function.Consumer;
import java.util.stream.Stream;
import java.util.function.Predicate;
import java.util.Spliterator;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import java.util.Iterator;
import java.util.Set;

public class ForwardingSet<E> implements Set<E>
{
    private final Set<E> delegate;
    
    protected ForwardingSet(final Set<E> delegate) {
        this.delegate = delegate;
    }
    
    protected Object getMutex() {
        return this.delegate;
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj == this || this.delegate.equals(obj);
    }
    
    @Override
    public int hashCode() {
        return this.delegate.hashCode();
    }
    
    @Override
    public String toString() {
        return this.delegate.toString();
    }
    
    @Override
    public int size() {
        return this.delegate.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.delegate.isEmpty();
    }
    
    @Override
    public boolean contains(final Object element) {
        return this.delegate.contains(element);
    }
    
    @NotNull
    @Override
    public Iterator<E> iterator() {
        return this.delegate.iterator();
    }
    
    @Override
    public Object[] toArray() {
        return this.delegate.toArray();
    }
    
    @Override
    public <T> T[] toArray(final T[] array) {
        return this.delegate.toArray(array);
    }
    
    @Override
    public boolean add(final E element) {
        return this.delegate.add(element);
    }
    
    @Override
    public boolean remove(final Object element) {
        return this.delegate.remove(element);
    }
    
    @Override
    public boolean containsAll(@NotNull final Collection<?> collection) {
        return this.delegate.containsAll(collection);
    }
    
    @Override
    public boolean addAll(@NotNull final Collection<? extends E> collection) {
        return this.delegate.addAll(collection);
    }
    
    @Override
    public boolean retainAll(@NotNull final Collection<?> collection) {
        return this.delegate.retainAll(collection);
    }
    
    @Override
    public boolean removeAll(@NotNull final Collection<?> collection) {
        return this.delegate.removeAll(collection);
    }
    
    @Override
    public void clear() {
        this.delegate.clear();
    }
    
    @Override
    public Spliterator<E> spliterator() {
        return this.delegate.spliterator();
    }
    
    @Override
    public boolean removeIf(final Predicate<? super E> filter) {
        return this.delegate.removeIf(filter);
    }
    
    @Override
    public Stream<E> stream() {
        return this.delegate.stream();
    }
    
    @Override
    public Stream<E> parallelStream() {
        return this.delegate.parallelStream();
    }
    
    @Override
    public void forEach(final Consumer<? super E> action) {
        this.delegate.forEach(action);
    }
}
