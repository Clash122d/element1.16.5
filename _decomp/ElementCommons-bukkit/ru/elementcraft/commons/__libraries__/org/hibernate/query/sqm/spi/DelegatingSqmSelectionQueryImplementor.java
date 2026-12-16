// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.SelectionQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.CommonQueryContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.SqmQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmSelectionQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ResultsConsumer;
import java.util.Map;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;
import java.util.Date;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ParameterMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Order;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Page;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import java.util.Optional;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollableResults;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.KeyedResultList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.KeyedPage;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public abstract class DelegatingSqmSelectionQueryImplementor<R> implements SqmSelectionQueryImplementor<R>
{
    protected abstract SqmSelectionQueryImplementor<R> getDelegate();
    
    @Override
    public FlushModeType getFlushMode() {
        return this.getDelegate().getFlushMode();
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setFlushMode(final FlushModeType flushMode) {
        this.getDelegate().setFlushMode(flushMode);
        return this;
    }
    
    @Override
    public FlushMode getHibernateFlushMode() {
        return this.getDelegate().getHibernateFlushMode();
    }
    
    @Override
    public Integer getTimeout() {
        return this.getDelegate().getTimeout();
    }
    
    @Override
    public String getComment() {
        return this.getDelegate().getComment();
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setComment(final String comment) {
        this.getDelegate().setComment(comment);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setHint(final String hintName, final Object value) {
        this.getDelegate().setHint(hintName, value);
        return this;
    }
    
    @Override
    public List<R> list() {
        return this.getDelegate().list();
    }
    
    @Override
    public List<R> getResultList() {
        return this.getDelegate().getResultList();
    }
    
    @Override
    public long getResultCount() {
        return this.getDelegate().getResultCount();
    }
    
    @Override
    public KeyedResultList<R> getKeyedResultList(final KeyedPage<R> page) {
        return this.getDelegate().getKeyedResultList(page);
    }
    
    @Override
    public ScrollableResults<R> scroll() {
        return this.getDelegate().scroll();
    }
    
    @Override
    public ScrollableResults<R> scroll(final ScrollMode scrollMode) {
        return this.getDelegate().scroll(scrollMode);
    }
    
    @Override
    public Stream<R> getResultStream() {
        return this.getDelegate().getResultStream();
    }
    
    @Override
    public Stream<R> stream() {
        return this.getDelegate().stream();
    }
    
    @Override
    public R uniqueResult() {
        return this.getDelegate().uniqueResult();
    }
    
    @Override
    public R getSingleResult() {
        return this.getDelegate().getSingleResult();
    }
    
    @Override
    public R getSingleResultOrNull() {
        return this.getDelegate().getSingleResultOrNull();
    }
    
    @Override
    public Optional<R> uniqueResultOptional() {
        return this.getDelegate().uniqueResultOptional();
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setEntityGraph(final EntityGraph<R> graph, final GraphSemantic semantic) {
        this.getDelegate().setEntityGraph(graph, semantic);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> enableFetchProfile(final String profileName) {
        this.getDelegate().enableFetchProfile(profileName);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> disableFetchProfile(final String profileName) {
        this.getDelegate().disableFetchProfile(profileName);
        return this;
    }
    
    @Override
    public Integer getFetchSize() {
        return this.getDelegate().getFetchSize();
    }
    
    @Override
    public boolean isReadOnly() {
        return this.getDelegate().isReadOnly();
    }
    
    @Override
    public int getMaxResults() {
        return this.getDelegate().getMaxResults();
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setMaxResults(final int maxResult) {
        this.getDelegate().setMaxResults(maxResult);
        return this;
    }
    
    @Override
    public int getFirstResult() {
        return this.getDelegate().getFirstResult();
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setFirstResult(final int startPosition) {
        this.getDelegate().setFirstResult(startPosition);
        return this;
    }
    
    @Incubating
    @Override
    public SqmSelectionQueryImplementor<R> setPage(final Page page) {
        this.getDelegate().setPage(page);
        return this;
    }
    
    @Override
    public CacheMode getCacheMode() {
        return this.getDelegate().getCacheMode();
    }
    
    @Override
    public CacheStoreMode getCacheStoreMode() {
        return this.getDelegate().getCacheStoreMode();
    }
    
    @Override
    public CacheRetrieveMode getCacheRetrieveMode() {
        return this.getDelegate().getCacheRetrieveMode();
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setCacheStoreMode(final CacheStoreMode cacheStoreMode) {
        this.getDelegate().setCacheStoreMode(cacheStoreMode);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setCacheRetrieveMode(final CacheRetrieveMode cacheRetrieveMode) {
        this.getDelegate().setCacheRetrieveMode(cacheRetrieveMode);
        return this;
    }
    
    @Override
    public boolean isCacheable() {
        return this.getDelegate().isCacheable();
    }
    
    @Override
    public boolean isQueryPlanCacheable() {
        return this.getDelegate().isQueryPlanCacheable();
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setQueryPlanCacheable(final boolean queryPlanCacheable) {
        this.getDelegate().setQueryPlanCacheable(queryPlanCacheable);
        return this;
    }
    
    @Override
    public String getCacheRegion() {
        return this.getDelegate().getCacheRegion();
    }
    
    @Override
    public LockOptions getLockOptions() {
        return this.getDelegate().getLockOptions();
    }
    
    @Override
    public LockModeType getLockMode() {
        return this.getDelegate().getLockMode();
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setLockMode(final LockModeType lockMode) {
        this.getDelegate().setLockMode(lockMode);
        return this;
    }
    
    @Override
    public LockMode getHibernateLockMode() {
        return this.getDelegate().getHibernateLockMode();
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setHibernateLockMode(final LockMode lockMode) {
        this.getDelegate().setHibernateLockMode(lockMode);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setLockMode(final String alias, final LockMode lockMode) {
        this.getDelegate().setLockMode(alias, lockMode);
        return this;
    }
    
    @Incubating
    @Override
    public SqmSelectionQueryImplementor<R> setOrder(final List<Order<? super R>> orders) {
        this.getDelegate().setOrder((List<Order<? super Object>>)orders);
        return this;
    }
    
    @Incubating
    @Override
    public SqmSelectionQueryImplementor<R> setOrder(final Order<? super R> order) {
        this.getDelegate().setOrder(order);
        return this;
    }
    
    @Remove
    @Deprecated(since = "6.2")
    @Override
    public SqmSelectionQueryImplementor<R> setAliasSpecificLockMode(final String alias, final LockMode lockMode) {
        this.getDelegate().setAliasSpecificLockMode(alias, lockMode);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setFollowOnLocking(final boolean enable) {
        this.getDelegate().setFollowOnLocking(enable);
        return this;
    }
    
    @Override
    public String getQueryString() {
        return this.getDelegate().getQueryString();
    }
    
    @Override
    public SqmStatement getSqmStatement() {
        return this.getDelegate().getSqmStatement();
    }
    
    @Override
    public ParameterMetadata getParameterMetadata() {
        return this.getDelegate().getParameterMetadata();
    }
    
    @Override
    public QueryOptions getQueryOptions() {
        return this.getDelegate().getQueryOptions();
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setParameter(final String name, final Object value) {
        this.getDelegate().setParameter(name, value);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQueryImplementor<R> setParameter(final String name, final P value, final Class<P> type) {
        this.getDelegate().setParameter(name, value, type);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQueryImplementor<R> setParameter(final String name, final P value, final BindableType<P> type) {
        this.getDelegate().setParameter(name, value, type);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setParameter(final String name, final Instant value, final TemporalType temporalType) {
        this.getDelegate().setParameter(name, value, temporalType);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setParameter(final String name, final Calendar value, final TemporalType temporalType) {
        this.getDelegate().setParameter(name, value, temporalType);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setParameter(final String name, final Date value, final TemporalType temporalType) {
        this.getDelegate().setParameter(name, value, temporalType);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setParameter(final int position, final Object value) {
        this.getDelegate().setParameter(position, value);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQueryImplementor<R> setParameter(final int position, final P value, final Class<P> type) {
        this.getDelegate().setParameter(position, value, type);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQueryImplementor<R> setParameter(final int position, final P value, final BindableType<P> type) {
        this.getDelegate().setParameter(position, value, type);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setParameter(final int position, final Instant value, final TemporalType temporalType) {
        this.getDelegate().setParameter(position, value, temporalType);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setParameter(final int position, final Date value, final TemporalType temporalType) {
        this.getDelegate().setParameter(position, value, temporalType);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setParameter(final int position, final Calendar value, final TemporalType temporalType) {
        this.getDelegate().setParameter(position, value, temporalType);
        return this;
    }
    
    @Override
    public <T> SqmSelectionQueryImplementor<R> setParameter(final QueryParameter<T> parameter, final T value) {
        this.getDelegate().setParameter(parameter, value);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQueryImplementor<R> setParameter(final QueryParameter<P> parameter, final P value, final Class<P> type) {
        this.getDelegate().setParameter(parameter, value, type);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQueryImplementor<R> setParameter(final QueryParameter<P> parameter, final P val, final BindableType<P> type) {
        this.getDelegate().setParameter(parameter, val, type);
        return this;
    }
    
    @Override
    public <T> SqmSelectionQueryImplementor<R> setParameter(final Parameter<T> param, final T value) {
        this.getDelegate().setParameter(param, value);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setParameter(final Parameter<Calendar> param, final Calendar value, final TemporalType temporalType) {
        this.getDelegate().setParameter(param, value, temporalType);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setParameter(final Parameter<Date> param, final Date value, final TemporalType temporalType) {
        this.getDelegate().setParameter(param, value, temporalType);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setParameterList(final String name, final Collection values) {
        this.getDelegate().setParameterList(name, values);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQueryImplementor<R> setParameterList(final String name, final Collection<? extends P> values, final Class<P> javaType) {
        this.getDelegate().setParameterList(name, values, javaType);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQueryImplementor<R> setParameterList(final String name, final Collection<? extends P> values, final BindableType<P> type) {
        this.getDelegate().setParameterList(name, values, type);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setParameterList(final String name, final Object[] values) {
        this.getDelegate().setParameterList(name, values);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQueryImplementor<R> setParameterList(final String name, final P[] values, final Class<P> javaType) {
        this.getDelegate().setParameterList(name, values, javaType);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQueryImplementor<R> setParameterList(final String name, final P[] values, final BindableType<P> type) {
        this.getDelegate().setParameterList(name, values, type);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setParameterList(final int position, final Collection values) {
        this.getDelegate().setParameterList(position, values);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQueryImplementor<R> setParameterList(final int position, final Collection<? extends P> values, final Class<P> javaType) {
        this.getDelegate().setParameterList(position, values, javaType);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQueryImplementor<R> setParameterList(final int position, final Collection<? extends P> values, final BindableType<P> type) {
        this.getDelegate().setParameterList(position, values, type);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setParameterList(final int position, final Object[] values) {
        this.getDelegate().setParameterList(position, values);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQueryImplementor<R> setParameterList(final int position, final P[] values, final Class<P> javaType) {
        this.getDelegate().setParameterList(position, values, javaType);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQueryImplementor<R> setParameterList(final int position, final P[] values, final BindableType<P> type) {
        this.getDelegate().setParameterList(position, values, type);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final Collection<? extends P> values) {
        this.getDelegate().setParameterList(parameter, values);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final Collection<? extends P> values, final Class<P> javaType) {
        this.getDelegate().setParameterList(parameter, values, javaType);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final Collection<? extends P> values, final BindableType<P> type) {
        this.getDelegate().setParameterList(parameter, values, type);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final P[] values) {
        this.getDelegate().setParameterList(parameter, values);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final P[] values, final Class<P> javaType) {
        this.getDelegate().setParameterList(parameter, values, javaType);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final P[] values, final BindableType<P> type) {
        this.getDelegate().setParameterList(parameter, values, type);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setProperties(final Object bean) {
        this.getDelegate().setProperties(bean);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setProperties(final Map bean) {
        this.getDelegate().setProperties(bean);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setHibernateFlushMode(final FlushMode flushMode) {
        this.getDelegate().setHibernateFlushMode(flushMode);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setCacheMode(final CacheMode cacheMode) {
        this.getDelegate().setCacheMode(cacheMode);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setCacheable(final boolean cacheable) {
        this.getDelegate().setCacheable(cacheable);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setCacheRegion(final String cacheRegion) {
        this.getDelegate().setCacheRegion(cacheRegion);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setTimeout(final int timeout) {
        this.getDelegate().setTimeout(timeout);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setFetchSize(final int fetchSize) {
        this.getDelegate().setFetchSize(fetchSize);
        return this;
    }
    
    @Override
    public SqmSelectionQueryImplementor<R> setReadOnly(final boolean readOnly) {
        this.getDelegate().setReadOnly(readOnly);
        return this;
    }
    
    @Override
    public <T> T executeQuery(final ResultsConsumer<T, R> resultsConsumer) {
        return this.getDelegate().executeQuery(resultsConsumer);
    }
}
