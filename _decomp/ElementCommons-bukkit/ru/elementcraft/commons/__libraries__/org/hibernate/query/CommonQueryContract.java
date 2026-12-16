// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import java.util.Map;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import java.util.Date;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;

public interface CommonQueryContract
{
    FlushModeType getFlushMode();
    
    CommonQueryContract setFlushMode(final FlushModeType p0);
    
    FlushMode getHibernateFlushMode();
    
    CommonQueryContract setHibernateFlushMode(final FlushMode p0);
    
    Integer getTimeout();
    
    CommonQueryContract setTimeout(final int p0);
    
    String getComment();
    
    CommonQueryContract setComment(final String p0);
    
    CommonQueryContract setHint(final String p0, final Object p1);
    
    CommonQueryContract setParameter(final String p0, final Object p1);
    
     <P> CommonQueryContract setParameter(final String p0, final P p1, final Class<P> p2);
    
     <P> CommonQueryContract setParameter(final String p0, final P p1, final BindableType<P> p2);
    
    CommonQueryContract setParameter(final String p0, final Instant p1, final TemporalType p2);
    
    CommonQueryContract setParameter(final String p0, final Calendar p1, final TemporalType p2);
    
    CommonQueryContract setParameter(final String p0, final Date p1, final TemporalType p2);
    
    CommonQueryContract setParameter(final int p0, final Object p1);
    
     <P> CommonQueryContract setParameter(final int p0, final P p1, final Class<P> p2);
    
     <P> CommonQueryContract setParameter(final int p0, final P p1, final BindableType<P> p2);
    
    CommonQueryContract setParameter(final int p0, final Instant p1, final TemporalType p2);
    
    CommonQueryContract setParameter(final int p0, final Date p1, final TemporalType p2);
    
    CommonQueryContract setParameter(final int p0, final Calendar p1, final TemporalType p2);
    
     <T> CommonQueryContract setParameter(final QueryParameter<T> p0, final T p1);
    
     <P> CommonQueryContract setParameter(final QueryParameter<P> p0, final P p1, final Class<P> p2);
    
     <P> CommonQueryContract setParameter(final QueryParameter<P> p0, final P p1, final BindableType<P> p2);
    
     <T> CommonQueryContract setParameter(final Parameter<T> p0, final T p1);
    
    CommonQueryContract setParameter(final Parameter<Calendar> p0, final Calendar p1, final TemporalType p2);
    
    CommonQueryContract setParameter(final Parameter<Date> p0, final Date p1, final TemporalType p2);
    
    CommonQueryContract setParameterList(final String p0, final Collection p1);
    
     <P> CommonQueryContract setParameterList(final String p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> CommonQueryContract setParameterList(final String p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
    CommonQueryContract setParameterList(final String p0, final Object[] p1);
    
     <P> CommonQueryContract setParameterList(final String p0, final P[] p1, final Class<P> p2);
    
     <P> CommonQueryContract setParameterList(final String p0, final P[] p1, final BindableType<P> p2);
    
    CommonQueryContract setParameterList(final int p0, final Collection p1);
    
     <P> CommonQueryContract setParameterList(final int p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> CommonQueryContract setParameterList(final int p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
    CommonQueryContract setParameterList(final int p0, final Object[] p1);
    
     <P> CommonQueryContract setParameterList(final int p0, final P[] p1, final Class<P> p2);
    
     <P> CommonQueryContract setParameterList(final int p0, final P[] p1, final BindableType<P> p2);
    
     <P> CommonQueryContract setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1);
    
     <P> CommonQueryContract setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> CommonQueryContract setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
     <P> CommonQueryContract setParameterList(final QueryParameter<P> p0, final P[] p1);
    
     <P> CommonQueryContract setParameterList(final QueryParameter<P> p0, final P[] p1, final Class<P> p2);
    
     <P> CommonQueryContract setParameterList(final QueryParameter<P> p0, final P[] p1, final BindableType<P> p2);
    
    CommonQueryContract setProperties(final Object p0);
    
    CommonQueryContract setProperties(final Map p0);
}
