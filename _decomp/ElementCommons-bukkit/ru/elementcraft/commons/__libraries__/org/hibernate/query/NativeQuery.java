// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TypedQuery;
import java.util.Map;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import java.util.Date;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.hibernate.transform.ResultTransformer;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BasicDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicTypeReference;

public interface NativeQuery<T> extends Query<T>, SynchronizeableQuery
{
    NativeQuery<T> addScalar(final String p0);
    
    NativeQuery<T> addScalar(final String p0, final BasicTypeReference p1);
    
    NativeQuery<T> addScalar(final String p0, final BasicDomainType p1);
    
    NativeQuery<T> addScalar(final String p0, final Class p1);
    
     <C> NativeQuery<T> addScalar(final String p0, final Class<C> p1, final AttributeConverter<?, C> p2);
    
     <O, R> NativeQuery<T> addScalar(final String p0, final Class<O> p1, final Class<R> p2, final AttributeConverter<O, R> p3);
    
     <C> NativeQuery<T> addScalar(final String p0, final Class<C> p1, final Class<? extends AttributeConverter<?, C>> p2);
    
     <O, R> NativeQuery<T> addScalar(final String p0, final Class<O> p1, final Class<R> p2, final Class<? extends AttributeConverter<O, R>> p3);
    
     <J> InstantiationResultNode<J> addInstantiation(final Class<J> p0);
    
    NativeQuery<T> addAttributeResult(final String p0, final Class p1, final String p2);
    
    NativeQuery<T> addAttributeResult(final String p0, final String p1, final String p2);
    
    NativeQuery<T> addAttributeResult(final String p0, final SingularAttribute p1);
    
    RootReturn addRoot(final String p0, final String p1);
    
    RootReturn addRoot(final String p0, final Class p1);
    
    NativeQuery<T> addEntity(final String p0);
    
    NativeQuery<T> addEntity(final String p0, final String p1);
    
    NativeQuery<T> addEntity(final String p0, final String p1, final LockMode p2);
    
    NativeQuery<T> addEntity(final Class p0);
    
    NativeQuery<T> addEntity(final String p0, final Class p1);
    
    NativeQuery<T> addEntity(final String p0, final Class p1, final LockMode p2);
    
    FetchReturn addFetch(final String p0, final String p1, final String p2);
    
    NativeQuery<T> addJoin(final String p0, final String p1);
    
    NativeQuery<T> addJoin(final String p0, final String p1, final String p2);
    
    NativeQuery<T> addJoin(final String p0, final String p1, final LockMode p2);
    
    NativeQuery<T> addSynchronizedQuerySpace(final String p0);
    
    NativeQuery<T> addSynchronizedEntityName(final String p0) throws MappingException;
    
    NativeQuery<T> addSynchronizedEntityClass(final Class p0) throws MappingException;
    
    NativeQuery<T> setHibernateFlushMode(final FlushMode p0);
    
    NativeQuery<T> setFlushMode(final FlushModeType p0);
    
    NativeQuery<T> setCacheMode(final CacheMode p0);
    
    NativeQuery<T> setCacheStoreMode(final CacheStoreMode p0);
    
    NativeQuery<T> setCacheRetrieveMode(final CacheRetrieveMode p0);
    
    NativeQuery<T> setCacheable(final boolean p0);
    
    NativeQuery<T> setCacheRegion(final String p0);
    
    NativeQuery<T> setTimeout(final int p0);
    
    NativeQuery<T> setFetchSize(final int p0);
    
    NativeQuery<T> setReadOnly(final boolean p0);
    
    LockOptions getLockOptions();
    
    NativeQuery<T> setLockOptions(final LockOptions p0);
    
    NativeQuery<T> setLockMode(final String p0, final LockMode p1);
    
    NativeQuery<T> setComment(final String p0);
    
    NativeQuery<T> addQueryHint(final String p0);
    
    NativeQuery<T> setMaxResults(final int p0);
    
    NativeQuery<T> setFirstResult(final int p0);
    
    NativeQuery<T> setHint(final String p0, final Object p1);
    
    LockModeType getLockMode();
    
    LockMode getHibernateLockMode();
    
    NativeQuery<T> setLockMode(final LockModeType p0);
    
    NativeQuery<T> setHibernateLockMode(final LockMode p0);
    
     <R> NativeQuery<R> setTupleTransformer(final TupleTransformer<R> p0);
    
    NativeQuery<T> setResultListTransformer(final ResultListTransformer<T> p0);
    
    @Deprecated
     <S> NativeQuery<S> setResultTransformer(final ResultTransformer<S> p0);
    
    NativeQuery<T> setParameter(final String p0, final Object p1);
    
     <P> NativeQuery<T> setParameter(final String p0, final P p1, final Class<P> p2);
    
     <P> NativeQuery<T> setParameter(final String p0, final P p1, final BindableType<P> p2);
    
    NativeQuery<T> setParameter(final String p0, final Instant p1, final TemporalType p2);
    
    NativeQuery<T> setParameter(final String p0, final Calendar p1, final TemporalType p2);
    
    NativeQuery<T> setParameter(final String p0, final Date p1, final TemporalType p2);
    
    NativeQuery<T> setParameter(final int p0, final Object p1);
    
     <P> NativeQuery<T> setParameter(final int p0, final P p1, final Class<P> p2);
    
     <P> NativeQuery<T> setParameter(final int p0, final P p1, final BindableType<P> p2);
    
    NativeQuery<T> setParameter(final int p0, final Instant p1, final TemporalType p2);
    
    NativeQuery<T> setParameter(final int p0, final Calendar p1, final TemporalType p2);
    
    NativeQuery<T> setParameter(final int p0, final Date p1, final TemporalType p2);
    
     <P> NativeQuery<T> setParameter(final QueryParameter<P> p0, final P p1);
    
     <P> NativeQuery<T> setParameter(final QueryParameter<P> p0, final P p1, final Class<P> p2);
    
     <P> NativeQuery<T> setParameter(final QueryParameter<P> p0, final P p1, final BindableType<P> p2);
    
     <P> NativeQuery<T> setParameter(final Parameter<P> p0, final P p1);
    
    NativeQuery<T> setParameter(final Parameter<Calendar> p0, final Calendar p1, final TemporalType p2);
    
    NativeQuery<T> setParameter(final Parameter<Date> p0, final Date p1, final TemporalType p2);
    
    NativeQuery<T> setParameterList(final String p0, final Collection p1);
    
     <P> NativeQuery<T> setParameterList(final String p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> NativeQuery<T> setParameterList(final String p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
    NativeQuery<T> setParameterList(final String p0, final Object[] p1);
    
     <P> NativeQuery<T> setParameterList(final String p0, final P[] p1, final Class<P> p2);
    
     <P> NativeQuery<T> setParameterList(final String p0, final P[] p1, final BindableType<P> p2);
    
    NativeQuery<T> setParameterList(final int p0, final Collection p1);
    
     <P> NativeQuery<T> setParameterList(final int p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> NativeQuery<T> setParameterList(final int p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
    NativeQuery<T> setParameterList(final int p0, final Object[] p1);
    
     <P> NativeQuery<T> setParameterList(final int p0, final P[] p1, final Class<P> p2);
    
     <P> NativeQuery<T> setParameterList(final int p0, final P[] p1, final BindableType<P> p2);
    
     <P> NativeQuery<T> setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1);
    
     <P> NativeQuery<T> setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> NativeQuery<T> setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
     <P> NativeQuery<T> setParameterList(final QueryParameter<P> p0, final P[] p1);
    
     <P> NativeQuery<T> setParameterList(final QueryParameter<P> p0, final P[] p1, final Class<P> p2);
    
     <P> NativeQuery<T> setParameterList(final QueryParameter<P> p0, final P[] p1, final BindableType<P> p2);
    
    NativeQuery<T> setProperties(final Object p0);
    
    NativeQuery<T> setProperties(final Map p0);
    
    public interface InstantiationResultNode<J> extends ReturnableResultNode
    {
        default InstantiationResultNode<J> addBasicArgument(final String columnAlias) {
            return this.addBasicArgument(columnAlias, null);
        }
        
        InstantiationResultNode<J> addBasicArgument(final String p0, final String p1);
    }
    
    public interface FetchReturn extends ResultNode
    {
        String getTableAlias();
        
        String getOwnerAlias();
        
        String getFetchableName();
        
        FetchReturn setLockMode(final LockMode p0);
        
        FetchReturn addProperty(final String p0, final String p1);
        
        ReturnProperty addProperty(final String p0);
    }
    
    public interface ResultNode
    {
    }
    
    public interface ReturnProperty extends ResultNode
    {
        ReturnProperty addColumnAlias(final String p0);
    }
    
    public interface CollectionReturn extends ReturnableResultNode
    {
        String getTableAlias();
        
        PluralAttributeMapping getPluralAttribute();
        
        NavigablePath getNavigablePath();
    }
    
    public interface RootReturn extends ReturnableResultNode
    {
        String getTableAlias();
        
        String getDiscriminatorAlias();
        
        EntityMappingType getEntityMapping();
        
        NavigablePath getNavigablePath();
        
        LockMode getLockMode();
        
        RootReturn setLockMode(final LockMode p0);
        
        RootReturn addIdColumnAliases(final String... p0);
        
        RootReturn setDiscriminatorAlias(final String p0);
        
        RootReturn addProperty(final String p0, final String p1);
        
        ReturnProperty addProperty(final String p0);
    }
    
    public interface ReturnableResultNode extends ResultNode
    {
    }
}
