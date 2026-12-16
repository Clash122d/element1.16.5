// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

import java.util.Date;
import java.util.Calendar;
import java.util.stream.Stream;
import java.util.List;

public interface TypedQuery<X> extends Query
{
    List<X> getResultList();
    
    default Stream<X> getResultStream() {
        return this.getResultList().stream();
    }
    
    X getSingleResult();
    
    TypedQuery<X> setMaxResults(final int p0);
    
    TypedQuery<X> setFirstResult(final int p0);
    
    TypedQuery<X> setHint(final String p0, final Object p1);
    
     <T> TypedQuery<X> setParameter(final Parameter<T> p0, final T p1);
    
    TypedQuery<X> setParameter(final Parameter<Calendar> p0, final Calendar p1, final TemporalType p2);
    
    TypedQuery<X> setParameter(final Parameter<Date> p0, final Date p1, final TemporalType p2);
    
    TypedQuery<X> setParameter(final String p0, final Object p1);
    
    TypedQuery<X> setParameter(final String p0, final Calendar p1, final TemporalType p2);
    
    TypedQuery<X> setParameter(final String p0, final Date p1, final TemporalType p2);
    
    TypedQuery<X> setParameter(final int p0, final Object p1);
    
    TypedQuery<X> setParameter(final int p0, final Calendar p1, final TemporalType p2);
    
    TypedQuery<X> setParameter(final int p0, final Date p1, final TemporalType p2);
    
    TypedQuery<X> setFlushMode(final FlushModeType p0);
    
    TypedQuery<X> setLockMode(final LockModeType p0);
}
