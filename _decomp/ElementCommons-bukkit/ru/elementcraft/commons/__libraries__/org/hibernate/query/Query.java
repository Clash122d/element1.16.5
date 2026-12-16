// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.transform.ResultTransformer;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import java.util.Map;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import java.util.Date;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import java.util.Optional;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollableResults;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TypedQuery;

@Incubating
public interface Query<R> extends SelectionQuery<R>, MutationQuery, TypedQuery<R>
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
    
    Optional<R> uniqueResultOptional();
    
    int executeUpdate();
    
    SharedSessionContract getSession();
    
    String getQueryString();
    
    Query<R> applyGraph(final RootGraph p0, final GraphSemantic p1);
    
    default Query<R> applyFetchGraph(final RootGraph graph) {
        return this.applyGraph(graph, GraphSemantic.FETCH);
    }
    
    default Query<R> applyLoadGraph(final RootGraph graph) {
        return this.applyGraph(graph, GraphSemantic.LOAD);
    }
    
    String getComment();
    
    Query<R> setComment(final String p0);
    
    Query<R> addQueryHint(final String p0);
    
    LockOptions getLockOptions();
    
    Query<R> setLockOptions(final LockOptions p0);
    
    Query<R> setLockMode(final String p0, final LockMode p1);
    
     <T> Query<T> setTupleTransformer(final TupleTransformer<T> p0);
    
    Query<R> setResultListTransformer(final ResultListTransformer<R> p0);
    
    QueryOptions getQueryOptions();
    
    ParameterMetadata getParameterMetadata();
    
    Query<R> setParameter(final String p0, final Object p1);
    
     <P> Query<R> setParameter(final String p0, final P p1, final Class<P> p2);
    
     <P> Query<R> setParameter(final String p0, final P p1, final BindableType<P> p2);
    
    Query<R> setParameter(final String p0, final Instant p1, final TemporalType p2);
    
    Query<R> setParameter(final String p0, final Calendar p1, final TemporalType p2);
    
    Query<R> setParameter(final String p0, final Date p1, final TemporalType p2);
    
    Query<R> setParameter(final int p0, final Object p1);
    
     <P> Query<R> setParameter(final int p0, final P p1, final Class<P> p2);
    
     <P> Query<R> setParameter(final int p0, final P p1, final BindableType<P> p2);
    
    Query<R> setParameter(final int p0, final Instant p1, final TemporalType p2);
    
    Query<R> setParameter(final int p0, final Date p1, final TemporalType p2);
    
    Query<R> setParameter(final int p0, final Calendar p1, final TemporalType p2);
    
     <T> Query<R> setParameter(final QueryParameter<T> p0, final T p1);
    
     <P> Query<R> setParameter(final QueryParameter<P> p0, final P p1, final Class<P> p2);
    
     <P> Query<R> setParameter(final QueryParameter<P> p0, final P p1, final BindableType<P> p2);
    
     <T> Query<R> setParameter(final Parameter<T> p0, final T p1);
    
    Query<R> setParameter(final Parameter<Calendar> p0, final Calendar p1, final TemporalType p2);
    
    Query<R> setParameter(final Parameter<Date> p0, final Date p1, final TemporalType p2);
    
    Query<R> setParameterList(final String p0, final Collection p1);
    
     <P> Query<R> setParameterList(final String p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> Query<R> setParameterList(final String p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
    Query<R> setParameterList(final String p0, final Object[] p1);
    
     <P> Query<R> setParameterList(final String p0, final P[] p1, final Class<P> p2);
    
     <P> Query<R> setParameterList(final String p0, final P[] p1, final BindableType<P> p2);
    
    Query<R> setParameterList(final int p0, final Collection p1);
    
     <P> Query<R> setParameterList(final int p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> Query<R> setParameterList(final int p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
    Query<R> setParameterList(final int p0, final Object[] p1);
    
     <P> Query<R> setParameterList(final int p0, final P[] p1, final Class<P> p2);
    
     <P> Query<R> setParameterList(final int p0, final P[] p1, final BindableType<P> p2);
    
     <P> Query<R> setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1);
    
     <P> Query<R> setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> Query<R> setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
     <P> Query<R> setParameterList(final QueryParameter<P> p0, final P[] p1);
    
     <P> Query<R> setParameterList(final QueryParameter<P> p0, final P[] p1, final Class<P> p2);
    
     <P> Query<R> setParameterList(final QueryParameter<P> p0, final P[] p1, final BindableType<P> p2);
    
    Query<R> setProperties(final Object p0);
    
    Query<R> setProperties(final Map p0);
    
    Query<R> setHibernateFlushMode(final FlushMode p0);
    
    Query<R> setCacheable(final boolean p0);
    
    Query<R> setCacheRegion(final String p0);
    
    Query<R> setCacheMode(final CacheMode p0);
    
    Query<R> setCacheStoreMode(final CacheStoreMode p0);
    
    Query<R> setCacheRetrieveMode(final CacheRetrieveMode p0);
    
    Query<R> setTimeout(final int p0);
    
    Query<R> setFetchSize(final int p0);
    
    Query<R> setReadOnly(final boolean p0);
    
    Query<R> setMaxResults(final int p0);
    
    Query<R> setFirstResult(final int p0);
    
    @Incubating
    default Query<R> setPage(final Page page) {
        this.setMaxResults(page.getMaxResults());
        this.setFirstResult(page.getFirstResult());
        return this;
    }
    
    Query<R> setHint(final String p0, final Object p1);
    
    Query<R> setEntityGraph(final EntityGraph<R> p0, final GraphSemantic p1);
    
    Query<R> enableFetchProfile(final String p0);
    
    Query<R> disableFetchProfile(final String p0);
    
    Query<R> setFlushMode(final FlushModeType p0);
    
    Query<R> setLockMode(final LockModeType p0);
    
    @Incubating
    Query<R> setOrder(final List<Order<? super R>> p0);
    
    @Incubating
    Query<R> setOrder(final Order<? super R> p0);
    
    @Deprecated(since = "5.2")
    default <T> Query<T> setResultTransformer(final ResultTransformer<T> transformer) {
        return this.setTupleTransformer(transformer).setResultListTransformer(transformer);
    }
}
