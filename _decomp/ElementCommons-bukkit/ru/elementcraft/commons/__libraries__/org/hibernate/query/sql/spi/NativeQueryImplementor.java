// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SynchronizeableQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TypedQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.MutationQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.CommonQueryContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SelectionQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Query;
import java.util.Map;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;
import java.util.Calendar;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ResultListTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicResultBuilderEntityStandard;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BasicDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.transform.ResultTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NameableQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NativeQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryImplementor;

@Incubating
public interface NativeQueryImplementor<R> extends QueryImplementor<R>, NativeQuery<R>, NameableQuery
{
    Boolean isSelectQuery();
    
    @Deprecated
    default <T> NativeQueryImplementor<T> setResultTransformer(final ResultTransformer<T> transformer) {
        super.setResultTransformer(transformer);
        return (NativeQueryImplementor<T>)this;
    }
    
    NamedNativeQueryMemento toMemento(final String p0);
    
    NativeQueryImplementor<R> addScalar(final String p0);
    
    NativeQueryImplementor<R> addScalar(final String p0, final BasicDomainType p1);
    
    NativeQueryImplementor<R> addScalar(final String p0, final Class p1);
    
     <C> NativeQueryImplementor<R> addScalar(final String p0, final Class<C> p1, final AttributeConverter<?, C> p2);
    
     <O, J> NativeQueryImplementor<R> addScalar(final String p0, final Class<O> p1, final Class<J> p2, final AttributeConverter<O, J> p3);
    
     <C> NativeQueryImplementor<R> addScalar(final String p0, final Class<C> p1, final Class<? extends AttributeConverter<?, C>> p2);
    
     <O, J> NativeQueryImplementor<R> addScalar(final String p0, final Class<O> p1, final Class<J> p2, final Class<? extends AttributeConverter<O, J>> p3);
    
    NativeQueryImplementor<R> addAttributeResult(final String p0, final Class p1, final String p2);
    
    NativeQueryImplementor<R> addAttributeResult(final String p0, final String p1, final String p2);
    
    NativeQueryImplementor<R> addAttributeResult(final String p0, final SingularAttribute p1);
    
    DynamicResultBuilderEntityStandard addRoot(final String p0, final String p1);
    
    NativeQueryImplementor<R> addEntity(final String p0);
    
    NativeQueryImplementor<R> addEntity(final String p0, final String p1);
    
    NativeQueryImplementor<R> addEntity(final String p0, final String p1, final LockMode p2);
    
    NativeQueryImplementor<R> addEntity(final Class p0);
    
    NativeQueryImplementor<R> addEntity(final Class<R> p0, final LockMode p1);
    
    NativeQueryImplementor<R> addEntity(final String p0, final Class p1);
    
    NativeQueryImplementor<R> addEntity(final String p0, final Class p1, final LockMode p2);
    
    NativeQueryImplementor<R> addJoin(final String p0, final String p1);
    
    NativeQueryImplementor<R> addJoin(final String p0, final String p1, final String p2);
    
    NativeQueryImplementor<R> addJoin(final String p0, final String p1, final LockMode p2);
    
    NativeQueryImplementor<R> addSynchronizedQuerySpace(final String p0);
    
    NativeQueryImplementor<R> addSynchronizedEntityName(final String p0) throws MappingException;
    
    NativeQueryImplementor<R> addSynchronizedEntityClass(final Class p0) throws MappingException;
    
    NativeQueryImplementor<R> setHint(final String p0, final Object p1);
    
    NativeQueryImplementor<R> setHibernateFlushMode(final FlushMode p0);
    
    NativeQueryImplementor<R> setFlushMode(final FlushModeType p0);
    
    NativeQueryImplementor<R> setCacheMode(final CacheMode p0);
    
    NativeQueryImplementor<R> setCacheable(final boolean p0);
    
    NativeQueryImplementor<R> setCacheRegion(final String p0);
    
    NativeQueryImplementor<R> setTimeout(final int p0);
    
    NativeQueryImplementor<R> setFetchSize(final int p0);
    
    NativeQueryImplementor<R> setReadOnly(final boolean p0);
    
    NativeQueryImplementor<R> setLockOptions(final LockOptions p0);
    
    NativeQueryImplementor<R> setHibernateLockMode(final LockMode p0);
    
    NativeQueryImplementor<R> setLockMode(final LockModeType p0);
    
    NativeQueryImplementor<R> setLockMode(final String p0, final LockMode p1);
    
    NativeQueryImplementor<R> setComment(final String p0);
    
    NativeQueryImplementor<R> setMaxResults(final int p0);
    
    NativeQueryImplementor<R> setFirstResult(final int p0);
    
    NativeQueryImplementor<R> addQueryHint(final String p0);
    
     <T> NativeQueryImplementor<T> setTupleTransformer(final TupleTransformer<T> p0);
    
    NativeQueryImplementor<R> setResultListTransformer(final ResultListTransformer<R> p0);
    
    NativeQueryImplementor<R> setParameter(final String p0, final Object p1);
    
     <P> NativeQueryImplementor<R> setParameter(final String p0, final P p1, final BindableType<P> p2);
    
     <P> NativeQueryImplementor<R> setParameter(final String p0, final P p1, final Class<P> p2);
    
    NativeQueryImplementor<R> setParameter(final String p0, final Instant p1, final TemporalType p2);
    
    NativeQueryImplementor<R> setParameter(final String p0, final Date p1, final TemporalType p2);
    
    NativeQueryImplementor<R> setParameter(final String p0, final Calendar p1, final TemporalType p2);
    
    NativeQueryImplementor<R> setParameter(final int p0, final Object p1);
    
     <P> NativeQueryImplementor<R> setParameter(final int p0, final P p1, final Class<P> p2);
    
     <P> NativeQueryImplementor<R> setParameter(final int p0, final P p1, final BindableType<P> p2);
    
    NativeQueryImplementor<R> setParameter(final int p0, final Instant p1, final TemporalType p2);
    
    NativeQueryImplementor<R> setParameter(final int p0, final Date p1, final TemporalType p2);
    
    NativeQueryImplementor<R> setParameter(final int p0, final Calendar p1, final TemporalType p2);
    
     <P> NativeQueryImplementor<R> setParameter(final QueryParameter<P> p0, final P p1);
    
     <P> NativeQueryImplementor<R> setParameter(final QueryParameter<P> p0, final P p1, final Class<P> p2);
    
     <P> NativeQueryImplementor<R> setParameter(final QueryParameter<P> p0, final P p1, final BindableType<P> p2);
    
     <P> NativeQueryImplementor<R> setParameter(final Parameter<P> p0, final P p1);
    
    NativeQueryImplementor<R> setParameter(final Parameter<Date> p0, final Date p1, final TemporalType p2);
    
    NativeQueryImplementor<R> setParameter(final Parameter<Calendar> p0, final Calendar p1, final TemporalType p2);
    
    NativeQueryImplementor<R> setParameterList(final String p0, final Collection p1);
    
     <P> NativeQueryImplementor<R> setParameterList(final String p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> NativeQueryImplementor<R> setParameterList(final String p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
    NativeQueryImplementor<R> setParameterList(final String p0, final Object[] p1);
    
     <P> NativeQueryImplementor<R> setParameterList(final String p0, final P[] p1, final Class<P> p2);
    
     <P> NativeQueryImplementor<R> setParameterList(final String p0, final P[] p1, final BindableType<P> p2);
    
    NativeQueryImplementor<R> setParameterList(final int p0, final Collection p1);
    
     <P> NativeQueryImplementor<R> setParameterList(final int p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> NativeQueryImplementor<R> setParameterList(final int p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
    NativeQueryImplementor<R> setParameterList(final int p0, final Object[] p1);
    
     <P> NativeQueryImplementor<R> setParameterList(final int p0, final P[] p1, final Class<P> p2);
    
     <P> NativeQueryImplementor<R> setParameterList(final int p0, final P[] p1, final BindableType<P> p2);
    
     <P> NativeQueryImplementor<R> setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1);
    
     <P> NativeQueryImplementor<R> setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> NativeQueryImplementor<R> setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
     <P> NativeQueryImplementor<R> setParameterList(final QueryParameter<P> p0, final P[] p1);
    
     <P> NativeQueryImplementor<R> setParameterList(final QueryParameter<P> p0, final P[] p1, final Class<P> p2);
    
     <P> NativeQueryImplementor<R> setParameterList(final QueryParameter<P> p0, final P[] p1, final BindableType<P> p2);
    
    NativeQueryImplementor<R> setProperties(final Object p0);
    
    NativeQueryImplementor<R> setProperties(final Map p0);
    
    void addResultTypeClass(final Class<?> p0);
}
