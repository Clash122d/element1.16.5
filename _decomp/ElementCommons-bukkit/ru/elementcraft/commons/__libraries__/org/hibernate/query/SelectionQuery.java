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
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import java.util.Optional;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollableResults;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface SelectionQuery<R> extends CommonQueryContract
{
    List<R> list();
    
    default List<R> getResultList() {
        return this.list();
    }
    
    ScrollableResults<R> scroll();
    
    ScrollableResults<R> scroll(final ScrollMode p0);
    
    default Stream<R> getResultStream() {
        return this.stream();
    }
    
    default Stream<R> stream() {
        return this.list().stream();
    }
    
    R uniqueResult();
    
    R getSingleResult();
    
    R getSingleResultOrNull();
    
    Optional<R> uniqueResultOptional();
    
    @Incubating
    long getResultCount();
    
    @Incubating
    KeyedResultList<R> getKeyedResultList(final KeyedPage<R> p0);
    
    SelectionQuery<R> setHint(final String p0, final Object p1);
    
    SelectionQuery<R> setEntityGraph(final EntityGraph<R> p0, final GraphSemantic p1);
    
    SelectionQuery<R> enableFetchProfile(final String p0);
    
    SelectionQuery<R> disableFetchProfile(final String p0);
    
    SelectionQuery<R> setFlushMode(final FlushModeType p0);
    
    SelectionQuery<R> setHibernateFlushMode(final FlushMode p0);
    
    SelectionQuery<R> setTimeout(final int p0);
    
    SelectionQuery<R> setComment(final String p0);
    
    Integer getFetchSize();
    
    SelectionQuery<R> setFetchSize(final int p0);
    
    boolean isReadOnly();
    
    SelectionQuery<R> setReadOnly(final boolean p0);
    
    int getMaxResults();
    
    SelectionQuery<R> setMaxResults(final int p0);
    
    int getFirstResult();
    
    SelectionQuery<R> setFirstResult(final int p0);
    
    @Incubating
    SelectionQuery<R> setPage(final Page p0);
    
    CacheMode getCacheMode();
    
    CacheStoreMode getCacheStoreMode();
    
    CacheRetrieveMode getCacheRetrieveMode();
    
    SelectionQuery<R> setCacheMode(final CacheMode p0);
    
    SelectionQuery<R> setCacheStoreMode(final CacheStoreMode p0);
    
    SelectionQuery<R> setCacheRetrieveMode(final CacheRetrieveMode p0);
    
    boolean isCacheable();
    
    SelectionQuery<R> setCacheable(final boolean p0);
    
    boolean isQueryPlanCacheable();
    
    SelectionQuery<R> setQueryPlanCacheable(final boolean p0);
    
    String getCacheRegion();
    
    SelectionQuery<R> setCacheRegion(final String p0);
    
    LockOptions getLockOptions();
    
    LockModeType getLockMode();
    
    SelectionQuery<R> setLockMode(final LockModeType p0);
    
    LockMode getHibernateLockMode();
    
    SelectionQuery<R> setHibernateLockMode(final LockMode p0);
    
    SelectionQuery<R> setLockMode(final String p0, final LockMode p1);
    
    @Incubating
    SelectionQuery<R> setOrder(final List<Order<? super R>> p0);
    
    @Incubating
    SelectionQuery<R> setOrder(final Order<? super R> p0);
    
    @Deprecated(since = "6.2")
    @Remove
    SelectionQuery<R> setAliasSpecificLockMode(final String p0, final LockMode p1);
    
    SelectionQuery<R> setFollowOnLocking(final boolean p0);
    
    SelectionQuery<R> setParameter(final String p0, final Object p1);
    
     <P> SelectionQuery<R> setParameter(final String p0, final P p1, final Class<P> p2);
    
     <P> SelectionQuery<R> setParameter(final String p0, final P p1, final BindableType<P> p2);
    
    SelectionQuery<R> setParameter(final String p0, final Instant p1, final TemporalType p2);
    
    SelectionQuery<R> setParameter(final String p0, final Calendar p1, final TemporalType p2);
    
    SelectionQuery<R> setParameter(final String p0, final Date p1, final TemporalType p2);
    
    SelectionQuery<R> setParameter(final int p0, final Object p1);
    
     <P> SelectionQuery<R> setParameter(final int p0, final P p1, final Class<P> p2);
    
     <P> SelectionQuery<R> setParameter(final int p0, final P p1, final BindableType<P> p2);
    
    SelectionQuery<R> setParameter(final int p0, final Instant p1, final TemporalType p2);
    
    SelectionQuery<R> setParameter(final int p0, final Date p1, final TemporalType p2);
    
    SelectionQuery<R> setParameter(final int p0, final Calendar p1, final TemporalType p2);
    
     <T> SelectionQuery<R> setParameter(final QueryParameter<T> p0, final T p1);
    
     <P> SelectionQuery<R> setParameter(final QueryParameter<P> p0, final P p1, final Class<P> p2);
    
     <P> SelectionQuery<R> setParameter(final QueryParameter<P> p0, final P p1, final BindableType<P> p2);
    
     <T> SelectionQuery<R> setParameter(final Parameter<T> p0, final T p1);
    
    SelectionQuery<R> setParameter(final Parameter<Calendar> p0, final Calendar p1, final TemporalType p2);
    
    SelectionQuery<R> setParameter(final Parameter<Date> p0, final Date p1, final TemporalType p2);
    
    SelectionQuery<R> setParameterList(final String p0, final Collection p1);
    
     <P> SelectionQuery<R> setParameterList(final String p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> SelectionQuery<R> setParameterList(final String p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
    SelectionQuery<R> setParameterList(final String p0, final Object[] p1);
    
     <P> SelectionQuery<R> setParameterList(final String p0, final P[] p1, final Class<P> p2);
    
     <P> SelectionQuery<R> setParameterList(final String p0, final P[] p1, final BindableType<P> p2);
    
    SelectionQuery<R> setParameterList(final int p0, final Collection p1);
    
     <P> SelectionQuery<R> setParameterList(final int p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> SelectionQuery<R> setParameterList(final int p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
    SelectionQuery<R> setParameterList(final int p0, final Object[] p1);
    
     <P> SelectionQuery<R> setParameterList(final int p0, final P[] p1, final Class<P> p2);
    
     <P> SelectionQuery<R> setParameterList(final int p0, final P[] p1, final BindableType<P> p2);
    
     <P> SelectionQuery<R> setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1);
    
     <P> SelectionQuery<R> setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> SelectionQuery<R> setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
     <P> SelectionQuery<R> setParameterList(final QueryParameter<P> p0, final P[] p1);
    
     <P> SelectionQuery<R> setParameterList(final QueryParameter<P> p0, final P[] p1, final Class<P> p2);
    
     <P> SelectionQuery<R> setParameterList(final QueryParameter<P> p0, final P[] p1, final BindableType<P> p2);
    
    SelectionQuery<R> setProperties(final Object p0);
    
    SelectionQuery<R> setProperties(final Map p0);
}
