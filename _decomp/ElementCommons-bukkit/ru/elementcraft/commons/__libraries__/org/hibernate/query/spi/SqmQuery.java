// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ParameterMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.CommonQueryContract;

public interface SqmQuery extends CommonQueryContract
{
    String getQueryString();
    
    SqmStatement getSqmStatement();
    
    ParameterMetadata getParameterMetadata();
    
    QueryOptions getQueryOptions();
    
    SqmQuery setParameter(final String p0, final Object p1);
    
     <P> SqmQuery setParameter(final String p0, final P p1, final Class<P> p2);
    
     <P> SqmQuery setParameter(final String p0, final P p1, final BindableType<P> p2);
    
    SqmQuery setParameter(final String p0, final Instant p1, final TemporalType p2);
    
    SqmQuery setParameter(final String p0, final Calendar p1, final TemporalType p2);
    
    SqmQuery setParameter(final String p0, final Date p1, final TemporalType p2);
    
    SqmQuery setParameter(final int p0, final Object p1);
    
     <P> SqmQuery setParameter(final int p0, final P p1, final Class<P> p2);
    
     <P> SqmQuery setParameter(final int p0, final P p1, final BindableType<P> p2);
    
    SqmQuery setParameter(final int p0, final Instant p1, final TemporalType p2);
    
    SqmQuery setParameter(final int p0, final Date p1, final TemporalType p2);
    
    SqmQuery setParameter(final int p0, final Calendar p1, final TemporalType p2);
    
     <T> SqmQuery setParameter(final QueryParameter<T> p0, final T p1);
    
     <P> SqmQuery setParameter(final QueryParameter<P> p0, final P p1, final Class<P> p2);
    
     <P> SqmQuery setParameter(final QueryParameter<P> p0, final P p1, final BindableType<P> p2);
    
     <T> SqmQuery setParameter(final Parameter<T> p0, final T p1);
    
    SqmQuery setParameter(final Parameter<Calendar> p0, final Calendar p1, final TemporalType p2);
    
    SqmQuery setParameter(final Parameter<Date> p0, final Date p1, final TemporalType p2);
    
    SqmQuery setParameterList(final String p0, final Collection p1);
    
     <P> SqmQuery setParameterList(final String p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> SqmQuery setParameterList(final String p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
    SqmQuery setParameterList(final String p0, final Object[] p1);
    
     <P> SqmQuery setParameterList(final String p0, final P[] p1, final Class<P> p2);
    
     <P> SqmQuery setParameterList(final String p0, final P[] p1, final BindableType<P> p2);
    
    SqmQuery setParameterList(final int p0, final Collection p1);
    
     <P> SqmQuery setParameterList(final int p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> SqmQuery setParameterList(final int p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
    SqmQuery setParameterList(final int p0, final Object[] p1);
    
     <P> SqmQuery setParameterList(final int p0, final P[] p1, final Class<P> p2);
    
     <P> SqmQuery setParameterList(final int p0, final P[] p1, final BindableType<P> p2);
    
     <P> SqmQuery setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1);
    
     <P> SqmQuery setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> SqmQuery setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
     <P> SqmQuery setParameterList(final QueryParameter<P> p0, final P[] p1);
    
     <P> SqmQuery setParameterList(final QueryParameter<P> p0, final P[] p1, final Class<P> p2);
    
     <P> SqmQuery setParameterList(final QueryParameter<P> p0, final P[] p1, final BindableType<P> p2);
    
    SqmQuery setProperties(final Object p0);
    
    SqmQuery setProperties(final Map p0);
    
    SqmQuery setHibernateFlushMode(final FlushMode p0);
}
