// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.CommonQueryContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import java.util.Map;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;
import java.util.Date;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SelectionQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.SqmQuery;

public interface SqmSelectionQuery<R> extends SqmQuery, SelectionQuery<R>
{
    SqmSelectionQuery<R> setParameter(final String p0, final Object p1);
    
     <P> SqmSelectionQuery<R> setParameter(final String p0, final P p1, final Class<P> p2);
    
     <P> SqmSelectionQuery<R> setParameter(final String p0, final P p1, final BindableType<P> p2);
    
    SqmSelectionQuery<R> setParameter(final String p0, final Instant p1, final TemporalType p2);
    
    SqmSelectionQuery<R> setParameter(final String p0, final Calendar p1, final TemporalType p2);
    
    SqmSelectionQuery<R> setParameter(final String p0, final Date p1, final TemporalType p2);
    
    SqmSelectionQuery<R> setParameter(final int p0, final Object p1);
    
     <P> SqmSelectionQuery<R> setParameter(final int p0, final P p1, final Class<P> p2);
    
     <P> SqmSelectionQuery<R> setParameter(final int p0, final P p1, final BindableType<P> p2);
    
    SqmSelectionQuery<R> setParameter(final int p0, final Instant p1, final TemporalType p2);
    
    SqmSelectionQuery<R> setParameter(final int p0, final Date p1, final TemporalType p2);
    
    SqmSelectionQuery<R> setParameter(final int p0, final Calendar p1, final TemporalType p2);
    
     <T> SqmSelectionQuery<R> setParameter(final QueryParameter<T> p0, final T p1);
    
     <P> SqmSelectionQuery<R> setParameter(final QueryParameter<P> p0, final P p1, final Class<P> p2);
    
     <P> SqmSelectionQuery<R> setParameter(final QueryParameter<P> p0, final P p1, final BindableType<P> p2);
    
     <T> SqmSelectionQuery<R> setParameter(final Parameter<T> p0, final T p1);
    
    SqmSelectionQuery<R> setParameter(final Parameter<Calendar> p0, final Calendar p1, final TemporalType p2);
    
    SqmSelectionQuery<R> setParameter(final Parameter<Date> p0, final Date p1, final TemporalType p2);
    
    SqmSelectionQuery<R> setParameterList(final String p0, final Collection p1);
    
     <P> SqmSelectionQuery<R> setParameterList(final String p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> SqmSelectionQuery<R> setParameterList(final String p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
    SqmSelectionQuery<R> setParameterList(final String p0, final Object[] p1);
    
     <P> SqmSelectionQuery<R> setParameterList(final String p0, final P[] p1, final Class<P> p2);
    
     <P> SqmSelectionQuery<R> setParameterList(final String p0, final P[] p1, final BindableType<P> p2);
    
    SqmSelectionQuery<R> setParameterList(final int p0, final Collection p1);
    
     <P> SqmSelectionQuery<R> setParameterList(final int p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> SqmSelectionQuery<R> setParameterList(final int p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
    SqmSelectionQuery<R> setParameterList(final int p0, final Object[] p1);
    
     <P> SqmSelectionQuery<R> setParameterList(final int p0, final P[] p1, final Class<P> p2);
    
     <P> SqmSelectionQuery<R> setParameterList(final int p0, final P[] p1, final BindableType<P> p2);
    
     <P> SqmSelectionQuery<R> setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1);
    
     <P> SqmSelectionQuery<R> setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> SqmSelectionQuery<R> setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
     <P> SqmSelectionQuery<R> setParameterList(final QueryParameter<P> p0, final P[] p1);
    
     <P> SqmSelectionQuery<R> setParameterList(final QueryParameter<P> p0, final P[] p1, final Class<P> p2);
    
     <P> SqmSelectionQuery<R> setParameterList(final QueryParameter<P> p0, final P[] p1, final BindableType<P> p2);
    
    SqmSelectionQuery<R> setProperties(final Object p0);
    
    SqmSelectionQuery<R> setProperties(final Map p0);
    
    SqmSelectionQuery<R> setHibernateFlushMode(final FlushMode p0);
    
    SqmSelectionQuery<R> setCacheMode(final CacheMode p0);
    
    SqmSelectionQuery<R> setCacheable(final boolean p0);
    
    SqmSelectionQuery<R> setCacheRegion(final String p0);
    
    SqmSelectionQuery<R> setTimeout(final int p0);
    
    SqmSelectionQuery<R> setFetchSize(final int p0);
    
    SqmSelectionQuery<R> setReadOnly(final boolean p0);
}
