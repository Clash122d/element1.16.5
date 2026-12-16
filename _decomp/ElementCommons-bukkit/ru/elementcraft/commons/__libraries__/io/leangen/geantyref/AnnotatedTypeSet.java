// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.leangen.geantyref;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Collection;
import java.util.Iterator;
import java.util.HashSet;
import java.util.Set;
import java.lang.reflect.AnnotatedType;

public class AnnotatedTypeSet<E extends AnnotatedType> implements Set<E>
{
    private final Set<E> inner;
    
    public AnnotatedTypeSet() {
        this((Set)new HashSet());
    }
    
    public AnnotatedTypeSet(final Set<E> inner) {
        this.inner = inner;
    }
    
    @Override
    public int size() {
        return this.inner.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.inner.isEmpty();
    }
    
    @Override
    public boolean contains(final Object o) {
        return o instanceof AnnotatedType && this.inner.contains(GenericTypeReflector.toCanonical(o));
    }
    
    @Override
    public Iterator<E> iterator() {
        return this.inner.iterator();
    }
    
    @Override
    public Object[] toArray() {
        return this.inner.toArray();
    }
    
    @Override
    public <T> T[] toArray(final T[] a) {
        return this.inner.toArray(a);
    }
    
    @Override
    public boolean add(final E e) {
        return this.inner.add(GenericTypeReflector.toCanonical(e));
    }
    
    @Override
    public boolean remove(final Object o) {
        return o instanceof AnnotatedType && this.inner.remove(GenericTypeReflector.toCanonical(o));
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        return this.inner.containsAll(this.canonical(c));
    }
    
    @Override
    public boolean addAll(final Collection<? extends E> c) {
        return this.inner.addAll(c.stream().map((Function<? super E, ?>)GenericTypeReflector::toCanonical).collect((Collector<? super Object, ?, Collection<? extends E>>)Collectors.toList()));
    }
    
    @Override
    public boolean retainAll(final Collection<?> c) {
        return this.inner.retainAll(this.canonical(c));
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        return this.inner.removeAll(this.canonical(c));
    }
    
    @Override
    public void clear() {
        this.inner.clear();
    }
    
    private Collection<?> canonical(final Collection<?> c) {
        return c.stream().map(e -> (e instanceof AnnotatedType) ? GenericTypeReflector.toCanonical(e) : e).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList());
    }
}
