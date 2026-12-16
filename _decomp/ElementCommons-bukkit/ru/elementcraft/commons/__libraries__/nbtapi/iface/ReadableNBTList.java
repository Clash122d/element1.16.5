// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi.iface;

import java.util.Iterator;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.nbtapi.NBTType;

public interface ReadableNBTList<T> extends Iterable<T>
{
    T get(final int p0);
    
    int size();
    
    NBTType getType();
    
    boolean isEmpty();
    
    boolean contains(final Object p0);
    
    int indexOf(final Object p0);
    
    boolean containsAll(final Collection<?> p0);
    
    int lastIndexOf(final Object p0);
    
    Object[] toArray();
    
     <E> E[] toArray(final E[] p0);
    
    List<T> subList(final int p0, final int p1);
    
    default List<T> toListCopy() {
        final List<T> list = new ArrayList<T>();
        final Iterator<T> iterator = this.iterator();
        final List<T> obj = list;
        Objects.requireNonNull((ArrayList)obj);
        iterator.forEachRemaining(obj::add);
        return list;
    }
}
