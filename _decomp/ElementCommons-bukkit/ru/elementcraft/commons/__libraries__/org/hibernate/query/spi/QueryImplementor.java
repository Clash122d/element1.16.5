// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.TypedQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.MutationQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.CommonQueryContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SelectionQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollableResults;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import java.util.Map;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;
import java.util.Date;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.transform.ResultTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ResultListTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollMode;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Query;

@Incubating
public interface QueryImplementor<R> extends Query<R>
{
    SharedSessionContractImplementor getSession();
    
    void setOptionalId(final Serializable p0);
    
    void setOptionalEntityName(final String p0);
    
    void setOptionalObject(final Object p0);
    
    QueryParameterBindings getParameterBindings();
    
    ScrollableResultsImplementor<R> scroll();
    
    ScrollableResultsImplementor<R> scroll(final ScrollMode p0);
    
     <T> QueryImplementor<T> setTupleTransformer(final TupleTransformer<T> p0);
    
    QueryImplementor<R> setResultListTransformer(final ResultListTransformer<R> p0);
    
    @Deprecated
    default <T> QueryImplementor<T> setResultTransformer(final ResultTransformer<T> transformer) {
        super.setResultTransformer(transformer);
        return (QueryImplementor<T>)this;
    }
    
    QueryImplementor<R> setParameter(final String p0, final Object p1);
    
     <P> QueryImplementor<R> setParameter(final String p0, final P p1, final Class<P> p2);
    
     <P> QueryImplementor<R> setParameter(final String p0, final P p1, final BindableType<P> p2);
    
    QueryImplementor<R> setParameter(final String p0, final Instant p1, final TemporalType p2);
    
    QueryImplementor<R> setParameter(final String p0, final Calendar p1, final TemporalType p2);
    
    QueryImplementor<R> setParameter(final String p0, final Date p1, final TemporalType p2);
    
    QueryImplementor<R> setParameter(final int p0, final Object p1);
    
     <P> QueryImplementor<R> setParameter(final int p0, final P p1, final Class<P> p2);
    
     <P> QueryImplementor<R> setParameter(final int p0, final P p1, final BindableType<P> p2);
    
    QueryImplementor<R> setParameter(final int p0, final Instant p1, final TemporalType p2);
    
    QueryImplementor<R> setParameter(final int p0, final Date p1, final TemporalType p2);
    
    QueryImplementor<R> setParameter(final int p0, final Calendar p1, final TemporalType p2);
    
     <T> QueryImplementor<R> setParameter(final QueryParameter<T> p0, final T p1);
    
     <P> QueryImplementor<R> setParameter(final QueryParameter<P> p0, final P p1, final Class<P> p2);
    
     <P> QueryImplementor<R> setParameter(final QueryParameter<P> p0, final P p1, final BindableType<P> p2);
    
     <T> QueryImplementor<R> setParameter(final Parameter<T> p0, final T p1);
    
    QueryImplementor<R> setParameter(final Parameter<Calendar> p0, final Calendar p1, final TemporalType p2);
    
    QueryImplementor<R> setParameter(final Parameter<Date> p0, final Date p1, final TemporalType p2);
    
    QueryImplementor<R> setParameterList(final String p0, final Collection p1);
    
     <P> QueryImplementor<R> setParameterList(final String p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> QueryImplementor<R> setParameterList(final String p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
    QueryImplementor<R> setParameterList(final String p0, final Object[] p1);
    
     <P> QueryImplementor<R> setParameterList(final String p0, final P[] p1, final Class<P> p2);
    
     <P> QueryImplementor<R> setParameterList(final String p0, final P[] p1, final BindableType<P> p2);
    
    QueryImplementor<R> setParameterList(final int p0, final Collection p1);
    
     <P> QueryImplementor<R> setParameterList(final int p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> QueryImplementor<R> setParameterList(final int p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
    QueryImplementor<R> setParameterList(final int p0, final Object[] p1);
    
     <P> QueryImplementor<R> setParameterList(final int p0, final P[] p1, final Class<P> p2);
    
     <P> QueryImplementor<R> setParameterList(final int p0, final P[] p1, final BindableType<P> p2);
    
     <P> QueryImplementor<R> setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1);
    
     <P> QueryImplementor<R> setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> QueryImplementor<R> setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
     <P> QueryImplementor<R> setParameterList(final QueryParameter<P> p0, final P[] p1);
    
     <P> QueryImplementor<R> setParameterList(final QueryParameter<P> p0, final P[] p1, final Class<P> p2);
    
     <P> QueryImplementor<R> setParameterList(final QueryParameter<P> p0, final P[] p1, final BindableType<P> p2);
    
    QueryImplementor<R> setProperties(final Object p0);
    
    QueryImplementor<R> setProperties(final Map p0);
}
