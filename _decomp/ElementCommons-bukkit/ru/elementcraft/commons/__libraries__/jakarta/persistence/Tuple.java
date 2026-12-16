// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

import java.util.List;

public interface Tuple
{
     <X> X get(final TupleElement<X> p0);
    
     <X> X get(final String p0, final Class<X> p1);
    
    Object get(final String p0);
    
     <X> X get(final int p0, final Class<X> p1);
    
    Object get(final int p0);
    
    Object[] toArray();
    
    List<TupleElement<?>> getElements();
}
