// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

import java.util.Collection;

public interface Expression<T> extends Selection<T>
{
    Predicate isNull();
    
    Predicate isNotNull();
    
    Predicate in(final Object... p0);
    
    Predicate in(final Expression<?>... p0);
    
    Predicate in(final Collection<?> p0);
    
    Predicate in(final Expression<Collection<?>> p0);
    
     <X> Expression<X> as(final Class<X> p0);
}
