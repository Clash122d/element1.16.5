// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.iface;

import java.util.function.Consumer;
import java.util.ArrayList;
import java.util.List;
import java.util.Collection;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.NBTType;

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
        this.iterator().forEachRemaining(list::add);
        return list;
    }
}
