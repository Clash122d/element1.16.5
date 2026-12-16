// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

import java.util.Set;
import java.util.Date;
import java.util.Calendar;
import java.util.Map;
import java.util.stream.Stream;
import java.util.List;

public interface Query
{
    List getResultList();
    
    default Stream getResultStream() {
        return this.getResultList().stream();
    }
    
    Object getSingleResult();
    
    int executeUpdate();
    
    Query setMaxResults(final int p0);
    
    int getMaxResults();
    
    Query setFirstResult(final int p0);
    
    int getFirstResult();
    
    Query setHint(final String p0, final Object p1);
    
    Map<String, Object> getHints();
    
     <T> Query setParameter(final Parameter<T> p0, final T p1);
    
    Query setParameter(final Parameter<Calendar> p0, final Calendar p1, final TemporalType p2);
    
    Query setParameter(final Parameter<Date> p0, final Date p1, final TemporalType p2);
    
    Query setParameter(final String p0, final Object p1);
    
    Query setParameter(final String p0, final Calendar p1, final TemporalType p2);
    
    Query setParameter(final String p0, final Date p1, final TemporalType p2);
    
    Query setParameter(final int p0, final Object p1);
    
    Query setParameter(final int p0, final Calendar p1, final TemporalType p2);
    
    Query setParameter(final int p0, final Date p1, final TemporalType p2);
    
    Set<Parameter<?>> getParameters();
    
    Parameter<?> getParameter(final String p0);
    
     <T> Parameter<T> getParameter(final String p0, final Class<T> p1);
    
    Parameter<?> getParameter(final int p0);
    
     <T> Parameter<T> getParameter(final int p0, final Class<T> p1);
    
    boolean isBound(final Parameter<?> p0);
    
     <T> T getParameterValue(final Parameter<T> p0);
    
    Object getParameterValue(final String p0);
    
    Object getParameterValue(final int p0);
    
    Query setFlushMode(final FlushModeType p0);
    
    FlushModeType getFlushMode();
    
    Query setLockMode(final LockModeType p0);
    
    LockModeType getLockMode();
    
     <T> T unwrap(final Class<T> p0);
}
