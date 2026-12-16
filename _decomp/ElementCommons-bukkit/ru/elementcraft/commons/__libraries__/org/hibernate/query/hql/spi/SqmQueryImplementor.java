// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.TypedQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.MutationQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.CommonQueryContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SelectionQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ParameterMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Query;
import java.util.Map;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;
import java.util.Date;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.transform.ResultTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ResultListTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ParameterMetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NameableQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.SqmQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryImplementor;

public interface SqmQueryImplementor<R> extends QueryImplementor<R>, SqmQuery, NameableQuery
{
    NamedQueryMemento toMemento(final String p0);
    
    ParameterMetadataImplementor getParameterMetadata();
    
    SqmStatement<R> getSqmStatement();
    
    SqmQueryImplementor<R> setCacheMode(final CacheMode p0);
    
    SqmQueryImplementor<R> setCacheable(final boolean p0);
    
    SqmQueryImplementor<R> setCacheRegion(final String p0);
    
    SqmQueryImplementor<R> setTimeout(final int p0);
    
    SqmQueryImplementor<R> setFetchSize(final int p0);
    
    SqmQueryImplementor<R> setReadOnly(final boolean p0);
    
    SqmQueryImplementor<R> applyGraph(final RootGraph p0, final GraphSemantic p1);
    
    default SqmQueryImplementor<R> applyFetchGraph(final RootGraph graph) {
        super.applyFetchGraph(graph);
        return this;
    }
    
    default SqmQueryImplementor<R> applyLoadGraph(final RootGraph graph) {
        super.applyLoadGraph(graph);
        return this;
    }
    
    SqmQueryImplementor<R> setComment(final String p0);
    
    SqmQueryImplementor<R> addQueryHint(final String p0);
    
    SqmQueryImplementor<R> setLockOptions(final LockOptions p0);
    
    SqmQueryImplementor<R> setLockMode(final String p0, final LockMode p1);
    
     <T> SqmQueryImplementor<T> setTupleTransformer(final TupleTransformer<T> p0);
    
    SqmQueryImplementor<R> setResultListTransformer(final ResultListTransformer<R> p0);
    
    @Deprecated(since = "5.2")
    default <T> SqmQueryImplementor<T> setResultTransformer(final ResultTransformer<T> transformer) {
        return this.setTupleTransformer((TupleTransformer<T>)transformer).setResultListTransformer((ResultListTransformer<T>)transformer);
    }
    
    SqmQueryImplementor<R> setHibernateFlushMode(final FlushMode p0);
    
    SqmQueryImplementor<R> setMaxResults(final int p0);
    
    SqmQueryImplementor<R> setFirstResult(final int p0);
    
    SqmQueryImplementor<R> setHint(final String p0, final Object p1);
    
    SqmQueryImplementor<R> setFlushMode(final FlushModeType p0);
    
    SqmQueryImplementor<R> setLockMode(final LockModeType p0);
    
    SqmQueryImplementor<R> setParameter(final String p0, final Object p1);
    
     <P> SqmQueryImplementor<R> setParameter(final String p0, final P p1, final Class<P> p2);
    
     <P> SqmQueryImplementor<R> setParameter(final String p0, final P p1, final BindableType<P> p2);
    
    SqmQueryImplementor<R> setParameter(final String p0, final Instant p1, final TemporalType p2);
    
    SqmQueryImplementor<R> setParameter(final String p0, final Calendar p1, final TemporalType p2);
    
    SqmQueryImplementor<R> setParameter(final String p0, final Date p1, final TemporalType p2);
    
    SqmQueryImplementor<R> setParameter(final int p0, final Object p1);
    
     <P> SqmQueryImplementor<R> setParameter(final int p0, final P p1, final Class<P> p2);
    
     <P> SqmQueryImplementor<R> setParameter(final int p0, final P p1, final BindableType<P> p2);
    
    SqmQueryImplementor<R> setParameter(final int p0, final Instant p1, final TemporalType p2);
    
    SqmQueryImplementor<R> setParameter(final int p0, final Date p1, final TemporalType p2);
    
    SqmQueryImplementor<R> setParameter(final int p0, final Calendar p1, final TemporalType p2);
    
     <T> SqmQueryImplementor<R> setParameter(final QueryParameter<T> p0, final T p1);
    
     <P> SqmQueryImplementor<R> setParameter(final QueryParameter<P> p0, final P p1, final Class<P> p2);
    
     <P> SqmQueryImplementor<R> setParameter(final QueryParameter<P> p0, final P p1, final BindableType<P> p2);
    
     <T> SqmQueryImplementor<R> setParameter(final Parameter<T> p0, final T p1);
    
    SqmQueryImplementor<R> setParameter(final Parameter<Calendar> p0, final Calendar p1, final TemporalType p2);
    
    SqmQueryImplementor<R> setParameter(final Parameter<Date> p0, final Date p1, final TemporalType p2);
    
    SqmQueryImplementor<R> setParameterList(final String p0, final Collection p1);
    
     <P> SqmQueryImplementor<R> setParameterList(final String p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> SqmQueryImplementor<R> setParameterList(final String p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
    SqmQueryImplementor<R> setParameterList(final String p0, final Object[] p1);
    
     <P> SqmQueryImplementor<R> setParameterList(final String p0, final P[] p1, final Class<P> p2);
    
     <P> SqmQueryImplementor<R> setParameterList(final String p0, final P[] p1, final BindableType<P> p2);
    
    SqmQueryImplementor<R> setParameterList(final int p0, final Collection p1);
    
     <P> SqmQueryImplementor<R> setParameterList(final int p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> SqmQueryImplementor<R> setParameterList(final int p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
    SqmQueryImplementor<R> setParameterList(final int p0, final Object[] p1);
    
     <P> SqmQueryImplementor<R> setParameterList(final int p0, final P[] p1, final Class<P> p2);
    
     <P> SqmQueryImplementor<R> setParameterList(final int p0, final P[] p1, final BindableType<P> p2);
    
     <P> SqmQueryImplementor<R> setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1);
    
     <P> SqmQueryImplementor<R> setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> SqmQueryImplementor<R> setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
     <P> SqmQueryImplementor<R> setParameterList(final QueryParameter<P> p0, final P[] p1);
    
     <P> SqmQueryImplementor<R> setParameterList(final QueryParameter<P> p0, final P[] p1, final Class<P> p2);
    
     <P> SqmQueryImplementor<R> setParameterList(final QueryParameter<P> p0, final P[] p1, final BindableType<P> p2);
    
    SqmQueryImplementor<R> setProperties(final Object p0);
    
    SqmQueryImplementor<R> setProperties(final Map p0);
}
