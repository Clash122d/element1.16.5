// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.iface;

import java.util.ListIterator;
import java.util.function.Predicate;
import java.util.Collection;

public interface ReadWriteNBTList<T> extends ReadableNBTList<T>
{
    boolean add(final T p0);
    
    void add(final int p0, final T p1);
    
    T set(final int p0, final T p1);
    
    T remove(final int p0);
    
    void clear();
    
    boolean addAll(final Collection<? extends T> p0);
    
    boolean addAll(final int p0, final Collection<? extends T> p1);
    
    boolean removeAll(final Collection<?> p0);
    
    boolean retainAll(final Collection<?> p0);
    
    boolean removeIf(final Predicate<? super T> p0);
    
    boolean remove(final Object p0);
    
    ListIterator<T> listIterator(final int p0);
}
