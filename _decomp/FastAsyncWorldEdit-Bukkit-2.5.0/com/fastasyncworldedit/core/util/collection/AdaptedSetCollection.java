// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.collection;

import java.util.function.Consumer;
import java.util.stream.Stream;
import java.util.Spliterator;
import java.util.function.Predicate;
import javax.annotation.Nonnull;
import java.util.Iterator;
import com.google.common.collect.Collections2;
import com.google.common.base.Function;
import java.util.Collection;
import java.util.Set;

public class AdaptedSetCollection<T, V> implements Set<V>
{
    private final Collection<V> adapted;
    private final Collection<T> original;
    
    public AdaptedSetCollection(final Collection<T> collection, final Function<T, V> adapter) {
        this.original = collection;
        this.adapted = Collections2.transform((Collection)collection, (Function)adapter);
    }
    
    public Collection<T> getOriginal() {
        return this.original;
    }
    
    @Override
    public int size() {
        return this.adapted.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.adapted.isEmpty();
    }
    
    @Override
    public boolean contains(final Object o) {
        return this.adapted.contains(o);
    }
    
    @Nonnull
    @Override
    public Iterator<V> iterator() {
        return this.adapted.iterator();
    }
    
    @Nonnull
    @Override
    public Object[] toArray() {
        return this.adapted.toArray();
    }
    
    @Nonnull
    @Override
    public <V> V[] toArray(@Nonnull final V[] a) {
        return this.adapted.toArray(a);
    }
    
    @Override
    public boolean add(final V v) {
        return this.adapted.add(v);
    }
    
    @Override
    public boolean remove(final Object o) {
        return this.adapted.remove(o);
    }
    
    @Override
    public boolean containsAll(@Nonnull final Collection<?> c) {
        return this.adapted.containsAll(c);
    }
    
    @Override
    public boolean addAll(@Nonnull final Collection<? extends V> c) {
        return this.adapted.addAll(c);
    }
    
    @Override
    public boolean removeAll(@Nonnull final Collection<?> c) {
        return this.adapted.removeAll(c);
    }
    
    @Override
    public boolean removeIf(final Predicate<? super V> filter) {
        return this.adapted.removeIf(filter);
    }
    
    @Override
    public boolean retainAll(@Nonnull final Collection<?> c) {
        return this.adapted.retainAll(c);
    }
    
    @Override
    public void clear() {
        this.adapted.clear();
    }
    
    @Override
    public boolean equals(final Object o) {
        return this.adapted.equals(o);
    }
    
    @Override
    public int hashCode() {
        return this.adapted.hashCode();
    }
    
    @Override
    public Spliterator<V> spliterator() {
        return this.adapted.spliterator();
    }
    
    @Override
    public Stream<V> stream() {
        return this.adapted.stream();
    }
    
    @Override
    public Stream<V> parallelStream() {
        return this.adapted.parallelStream();
    }
    
    @Override
    public void forEach(final Consumer<? super V> action) {
        this.adapted.forEach(action);
    }
}
