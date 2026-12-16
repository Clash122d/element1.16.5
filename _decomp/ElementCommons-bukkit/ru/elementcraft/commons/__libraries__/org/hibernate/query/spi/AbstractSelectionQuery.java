// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollableResults;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.CommonQueryContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.Collection;
import java.util.Date;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AppliedGraph;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.LockModeTypeHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.UnknownProfileException;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.CallbackImpl;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.org.hibernate.NonUniqueResultException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NoResultException;
import java.util.Objects;
import java.util.Spliterator;
import java.util.stream.StreamSupport;
import java.util.Iterator;
import java.util.Spliterators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ScrollableResultsIterator;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.IllegalQueryOperationException;
import java.util.List;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.Callback;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SelectionQuery;

public abstract class AbstractSelectionQuery<R> extends AbstractCommonQueryContract implements SelectionQuery<R>, DomainQueryExecutionContext
{
    public static final String CRITERIA_HQL_STRING = "<criteria>";
    private Callback callback;
    private FlushMode sessionFlushMode;
    private CacheMode sessionCacheMode;
    
    public AbstractSelectionQuery(final SharedSessionContractImplementor session) {
        super(session);
    }
    
    protected AbstractSelectionQuery(final AbstractSelectionQuery<?> original) {
        super(original);
        this.sessionFlushMode = original.sessionFlushMode;
        this.sessionCacheMode = original.sessionCacheMode;
    }
    
    protected void applyOptions(final NamedQueryMemento memento) {
        if (memento.getHints() != null) {
            memento.getHints().forEach(this::applyHint);
        }
        if (memento.getCacheable() != null) {
            this.setCacheable(memento.getCacheable());
        }
        if (memento.getCacheRegion() != null) {
            this.setCacheRegion(memento.getCacheRegion());
        }
        if (memento.getCacheMode() != null) {
            this.setCacheMode(memento.getCacheMode());
        }
        if (memento.getFlushMode() != null) {
            this.setHibernateFlushMode(memento.getFlushMode());
        }
        if (memento.getReadOnly() != null) {
            this.setReadOnly(memento.getReadOnly());
        }
        if (memento.getTimeout() != null) {
            this.setTimeout(memento.getTimeout());
        }
        if (memento.getFetchSize() != null) {
            this.setFetchSize(memento.getFetchSize());
        }
        if (memento.getComment() != null) {
            this.setComment(memento.getComment());
        }
    }
    
    protected abstract String getQueryString();
    
    @Override
    public List<R> list() {
        final HashSet<String> fetchProfiles = this.beforeQueryHandlingFetchProfiles();
        boolean success = false;
        try {
            final List<R> result = this.doList();
            success = true;
            return result;
        }
        catch (final IllegalQueryOperationException e) {
            throw new IllegalStateException(e);
        }
        catch (final HibernateException he) {
            throw this.getSession().getExceptionConverter().convert(he, this.getQueryOptions().getLockOptions());
        }
        finally {
            this.afterQueryHandlingFetchProfiles(success, fetchProfiles);
        }
    }
    
    protected HashSet<String> beforeQueryHandlingFetchProfiles() {
        this.beforeQuery();
        final MutableQueryOptions options = this.getQueryOptions();
        return this.getSession().getLoadQueryInfluencers().adjustFetchProfiles(options.getDisabledFetchProfiles(), options.getEnabledFetchProfiles());
    }
    
    protected void beforeQuery() {
        this.getQueryParameterBindings().validate();
        final SharedSessionContractImplementor session = this.getSession();
        final MutableQueryOptions options = this.getQueryOptions();
        session.prepareForQueryExecution(this.requiresTxn(options.getLockOptions().findGreatestLockMode()));
        this.prepareForExecution();
        assert this.sessionFlushMode == null;
        assert this.sessionCacheMode == null;
        final FlushMode effectiveFlushMode = this.getHibernateFlushMode();
        if (effectiveFlushMode != null) {
            this.sessionFlushMode = session.getHibernateFlushMode();
            session.setHibernateFlushMode(effectiveFlushMode);
        }
        final CacheMode effectiveCacheMode = this.getCacheMode();
        if (effectiveCacheMode != null) {
            this.sessionCacheMode = session.getCacheMode();
            session.setCacheMode(effectiveCacheMode);
        }
    }
    
    protected abstract void prepareForExecution();
    
    protected void afterQueryHandlingFetchProfiles(final boolean success, final HashSet<String> fetchProfiles) {
        this.resetFetchProfiles(fetchProfiles);
        this.afterQuery(success);
    }
    
    private void afterQueryHandlingFetchProfiles(final HashSet<String> fetchProfiles) {
        this.resetFetchProfiles(fetchProfiles);
        this.afterQuery();
    }
    
    private void resetFetchProfiles(final HashSet<String> fetchProfiles) {
        this.getSession().getLoadQueryInfluencers().setEnabledFetchProfileNames(fetchProfiles);
    }
    
    protected void afterQuery(final boolean success) {
        this.afterQuery();
        final SharedSessionContractImplementor session = this.getSession();
        if (!session.isTransactionInProgress()) {
            session.getJdbcCoordinator().getLogicalConnection().afterTransaction();
        }
        session.afterOperation(success);
    }
    
    protected void afterQuery() {
        if (this.sessionFlushMode != null) {
            this.getSession().setHibernateFlushMode(this.sessionFlushMode);
            this.sessionFlushMode = null;
        }
        if (this.sessionCacheMode != null) {
            this.getSession().setCacheMode(this.sessionCacheMode);
            this.sessionCacheMode = null;
        }
    }
    
    protected boolean requiresTxn(final LockMode lockMode) {
        return lockMode != null && lockMode.greaterThan(LockMode.READ);
    }
    
    protected abstract List<R> doList();
    
    @Override
    public ScrollableResultsImplementor<R> scroll() {
        return this.scroll(this.getSessionFactory().getJdbcServices().getDialect().defaultScrollMode());
    }
    
    @Override
    public ScrollableResultsImplementor<R> scroll(final ScrollMode scrollMode) {
        final HashSet<String> fetchProfiles = this.beforeQueryHandlingFetchProfiles();
        try {
            return this.doScroll(scrollMode);
        }
        finally {
            this.afterQueryHandlingFetchProfiles(fetchProfiles);
        }
    }
    
    protected abstract ScrollableResultsImplementor<R> doScroll(final ScrollMode p0);
    
    @Override
    public Stream<R> getResultStream() {
        return this.stream();
    }
    
    @Override
    public Stream stream() {
        final ScrollableResultsImplementor scrollableResults = this.scroll(ScrollMode.FORWARD_ONLY);
        final ScrollableResultsIterator iterator = new ScrollableResultsIterator(scrollableResults);
        final Spliterator spliterator = Spliterators.spliteratorUnknownSize((Iterator<?>)iterator, 256);
        final Stream<Object> stream2;
        final Stream stream = stream2 = StreamSupport.stream((Spliterator<Object>)spliterator, false);
        final ScrollableResultsImplementor obj = scrollableResults;
        Objects.requireNonNull(obj);
        return stream2.onClose(obj::close);
    }
    
    @Override
    public R uniqueResult() {
        return uniqueElement(this.list());
    }
    
    @Override
    public R getSingleResult() {
        try {
            final List<R> list = this.list();
            if (list.isEmpty()) {
                throw new NoResultException(String.format("No result found for query [%s]", this.getQueryString()));
            }
            return uniqueElement(list);
        }
        catch (final HibernateException e) {
            throw this.getSession().getExceptionConverter().convert(e, this.getQueryOptions().getLockOptions());
        }
    }
    
    protected static <T> T uniqueElement(final List<T> list) throws NonUniqueResultException {
        final int size = list.size();
        if (size == 0) {
            return null;
        }
        final T first = list.get(0);
        for (int i = 1; i < size; ++i) {
            if (list.get(i) != first) {
                throw new NonUniqueResultException(list.size());
            }
        }
        return first;
    }
    
    @Override
    public Optional<R> uniqueResultOptional() {
        return Optional.ofNullable(this.uniqueResult());
    }
    
    @Override
    public R getSingleResultOrNull() {
        try {
            return uniqueElement(this.list());
        }
        catch (final HibernateException e) {
            throw this.getSession().getExceptionConverter().convert(e, this.getLockOptions());
        }
    }
    
    @Override
    public Callback getCallback() {
        if (this.callback == null) {
            this.callback = new CallbackImpl();
        }
        return this.callback;
    }
    
    @Override
    public boolean hasCallbackActions() {
        return this.callback != null && this.callback.hasAfterLoadActions();
    }
    
    protected void resetCallback() {
        this.callback = null;
    }
    
    @Override
    public FlushModeType getFlushMode() {
        return this.getQueryOptions().getFlushMode().toJpaFlushMode();
    }
    
    @Override
    public SelectionQuery<R> setFlushMode(final FlushModeType flushMode) {
        this.getQueryOptions().setFlushMode(FlushMode.fromJpaFlushMode(flushMode));
        return this;
    }
    
    @Override
    public SelectionQuery<R> setMaxResults(final int maxResult) {
        super.applyMaxResults(maxResult);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setFirstResult(final int startPosition) {
        this.getSession().checkOpen();
        if (startPosition < 0) {
            throw new IllegalArgumentException("first-result value cannot be negative : " + startPosition);
        }
        this.getQueryOptions().getLimit().setFirstRow(startPosition);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setHint(final String hintName, final Object value) {
        super.setHint(hintName, value);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setEntityGraph(final EntityGraph<R> graph, final GraphSemantic semantic) {
        this.applyGraph((RootGraphImplementor)graph, semantic);
        return this;
    }
    
    @Override
    public SelectionQuery<R> enableFetchProfile(final String profileName) {
        if (!this.getSession().getFactory().containsFetchProfileDefinition(profileName)) {
            throw new UnknownProfileException(profileName);
        }
        this.getQueryOptions().enableFetchProfile(profileName);
        return this;
    }
    
    @Override
    public SelectionQuery<R> disableFetchProfile(final String profileName) {
        this.getQueryOptions().disableFetchProfile(profileName);
        return this;
    }
    
    @Override
    public LockOptions getLockOptions() {
        return this.getQueryOptions().getLockOptions();
    }
    
    @Override
    public LockModeType getLockMode() {
        return LockModeTypeHelper.getLockModeType(this.getHibernateLockMode());
    }
    
    @Override
    public SelectionQuery<R> setLockMode(final LockModeType lockMode) {
        this.setHibernateLockMode(LockModeTypeHelper.getLockMode(lockMode));
        return this;
    }
    
    @Override
    public SelectionQuery<R> setLockMode(final String alias, final LockMode lockMode) {
        this.getQueryOptions().getLockOptions().setAliasSpecificLockMode(alias, lockMode);
        return this;
    }
    
    @Override
    public LockMode getHibernateLockMode() {
        return this.getLockOptions().getLockMode();
    }
    
    @Override
    public SelectionQuery<R> setHibernateLockMode(final LockMode lockMode) {
        this.getLockOptions().setLockMode(lockMode);
        return this;
    }
    
    @Deprecated
    @Override
    public SelectionQuery<R> setAliasSpecificLockMode(final String alias, final LockMode lockMode) {
        this.getLockOptions().setAliasSpecificLockMode(alias, lockMode);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setFollowOnLocking(final boolean enable) {
        this.getLockOptions().setFollowOnLocking(enable);
        return this;
    }
    
    @Override
    protected void collectHints(final Map<String, Object> hints) {
        super.collectHints(hints);
        if (this.isReadOnly()) {
            hints.put("ru.elementcraft.commons.__libraries__.org.hibernate.readOnly", true);
        }
        this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.org.hibernate.fetchSize", this.getFetchSize());
        if (this.isCacheable()) {
            hints.put("ru.elementcraft.commons.__libraries__.org.hibernate.cacheable", true);
            this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.org.hibernate.cacheRegion", this.getCacheRegion());
            this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.org.hibernate.cacheMode", this.getCacheMode());
            this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.retrieveMode", this.getQueryOptions().getCacheRetrieveMode());
            this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.storeMode", this.getQueryOptions().getCacheStoreMode());
            this.putIfNotNull(hints, "javax.persistence.cache.retrieveMode", this.getQueryOptions().getCacheRetrieveMode());
            this.putIfNotNull(hints, "javax.persistence.cache.storeMode", this.getQueryOptions().getCacheStoreMode());
        }
        final AppliedGraph appliedGraph = this.getQueryOptions().getAppliedGraph();
        if (appliedGraph != null && appliedGraph.getSemantic() != null) {
            hints.put(appliedGraph.getSemantic().getJakartaHintName(), appliedGraph);
            hints.put(appliedGraph.getSemantic().getJpaHintName(), appliedGraph);
        }
        this.putIfNotNull(hints, "hibernate.query.followOnLocking", this.getQueryOptions().getLockOptions().getFollowOnLocking());
    }
    
    @Override
    public Integer getFetchSize() {
        return this.getQueryOptions().getFetchSize();
    }
    
    @Override
    public SelectionQuery<R> setFetchSize(final int fetchSize) {
        this.getQueryOptions().setFetchSize(fetchSize);
        return this;
    }
    
    @Override
    public boolean isReadOnly() {
        return (this.getQueryOptions().isReadOnly() == null) ? this.getSession().isDefaultReadOnly() : this.getQueryOptions().isReadOnly();
    }
    
    @Override
    public SelectionQuery<R> setReadOnly(final boolean readOnly) {
        this.getQueryOptions().setReadOnly(readOnly);
        return this;
    }
    
    @Override
    public CacheMode getCacheMode() {
        return this.getQueryOptions().getCacheMode();
    }
    
    @Override
    public CacheStoreMode getCacheStoreMode() {
        return this.getCacheMode().getJpaStoreMode();
    }
    
    @Override
    public CacheRetrieveMode getCacheRetrieveMode() {
        return this.getCacheMode().getJpaRetrieveMode();
    }
    
    @Override
    public SelectionQuery<R> setCacheMode(final CacheMode cacheMode) {
        this.getQueryOptions().setCacheMode(cacheMode);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setCacheRetrieveMode(final CacheRetrieveMode cacheRetrieveMode) {
        return this.setCacheMode(CacheMode.fromJpaModes(cacheRetrieveMode, this.getQueryOptions().getCacheMode().getJpaStoreMode()));
    }
    
    @Override
    public SelectionQuery<R> setCacheStoreMode(final CacheStoreMode cacheStoreMode) {
        return this.setCacheMode(CacheMode.fromJpaModes(this.getQueryOptions().getCacheMode().getJpaRetrieveMode(), cacheStoreMode));
    }
    
    @Override
    public boolean isCacheable() {
        return this.getQueryOptions().isResultCachingEnabled() == Boolean.TRUE;
    }
    
    @Override
    public SelectionQuery<R> setCacheable(final boolean cacheable) {
        this.getQueryOptions().setResultCachingEnabled(cacheable);
        return this;
    }
    
    @Override
    public boolean isQueryPlanCacheable() {
        return this.getQueryOptions().getQueryPlanCachingEnabled() != Boolean.FALSE;
    }
    
    @Override
    public SelectionQuery<R> setQueryPlanCacheable(final boolean queryPlanCacheable) {
        this.getQueryOptions().setQueryPlanCachingEnabled(queryPlanCacheable);
        return this;
    }
    
    @Override
    public String getCacheRegion() {
        return this.getQueryOptions().getResultCacheRegionName();
    }
    
    @Override
    public SelectionQuery<R> setCacheRegion(final String regionName) {
        this.getQueryOptions().setResultCacheRegionName(regionName);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setHibernateFlushMode(final FlushMode flushMode) {
        super.setHibernateFlushMode(flushMode);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setTimeout(final int timeout) {
        super.setTimeout(timeout);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setComment(final String comment) {
        super.setComment(comment);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setParameter(final String name, final Object value) {
        super.setParameter(name, value);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameter(final String name, final P value, final Class<P> javaType) {
        super.setParameter(name, value, javaType);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameter(final String name, final P value, final BindableType<P> type) {
        super.setParameter(name, value, type);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setParameter(final String name, final Instant value, final TemporalType temporalType) {
        super.setParameter(name, value, temporalType);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setParameter(final int position, final Object value) {
        super.setParameter(position, value);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameter(final int position, final P value, final Class<P> javaType) {
        super.setParameter(position, value, javaType);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameter(final int position, final P value, final BindableType<P> type) {
        super.setParameter(position, value, type);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setParameter(final int position, final Instant value, final TemporalType temporalType) {
        super.setParameter(position, value, temporalType);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameter(final QueryParameter<P> parameter, final P value) {
        super.setParameter(parameter, value);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameter(final QueryParameter<P> parameter, final P value, final Class<P> javaType) {
        super.setParameter(parameter, value, javaType);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameter(final QueryParameter<P> parameter, final P value, final BindableType<P> type) {
        super.setParameter(parameter, value, type);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameter(final Parameter<P> parameter, final P value) {
        super.setParameter(parameter, value);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setParameter(final Parameter<Calendar> param, final Calendar value, final TemporalType temporalType) {
        super.setParameter(param, value, temporalType);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setParameter(final Parameter<Date> param, final Date value, final TemporalType temporalType) {
        super.setParameter(param, value, temporalType);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setParameter(final String name, final Calendar value, final TemporalType temporalType) {
        super.setParameter(name, value, temporalType);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setParameter(final String name, final Date value, final TemporalType temporalType) {
        super.setParameter(name, value, temporalType);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setParameter(final int position, final Calendar value, final TemporalType temporalType) {
        super.setParameter(position, value, temporalType);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setParameter(final int position, final Date value, final TemporalType temporalType) {
        super.setParameter(position, value, temporalType);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setParameterList(final String name, final Collection values) {
        super.setParameterList(name, values);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameterList(final String name, final Collection<? extends P> values, final Class<P> javaType) {
        super.setParameterList(name, values, javaType);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameterList(final String name, final Collection<? extends P> values, final BindableType<P> type) {
        super.setParameterList(name, values, type);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setParameterList(final String name, final Object[] values) {
        super.setParameterList(name, values);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameterList(final String name, final P[] values, final Class<P> javaType) {
        super.setParameterList(name, values, javaType);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameterList(final String name, final P[] values, final BindableType<P> type) {
        super.setParameterList(name, values, type);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setParameterList(final int position, final Collection values) {
        super.setParameterList(position, values);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameterList(final int position, final Collection<? extends P> values, final Class<P> javaType) {
        super.setParameterList(position, values, javaType);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameterList(final int position, final Collection<? extends P> values, final BindableType<P> type) {
        super.setParameterList(position, values, type);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setParameterList(final int position, final Object[] values) {
        super.setParameterList(position, values);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameterList(final int position, final P[] values, final Class<P> javaType) {
        super.setParameterList(position, values, javaType);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameterList(final int position, final P[] values, final BindableType<P> type) {
        super.setParameterList(position, values, type);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameterList(final QueryParameter<P> parameter, final Collection<? extends P> values) {
        super.setParameterList(parameter, values);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameterList(final QueryParameter<P> parameter, final Collection<? extends P> values, final Class<P> javaType) {
        super.setParameterList(parameter, values, javaType);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameterList(final QueryParameter<P> parameter, final Collection<? extends P> values, final BindableType<P> type) {
        super.setParameterList(parameter, values, type);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameterList(final QueryParameter<P> parameter, final P[] values) {
        super.setParameterList(parameter, values);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameterList(final QueryParameter<P> parameter, final P[] values, final Class<P> javaType) {
        super.setParameterList(parameter, values, javaType);
        return this;
    }
    
    @Override
    public <P> SelectionQuery<R> setParameterList(final QueryParameter<P> parameter, final P[] values, final BindableType<P> type) {
        super.setParameterList(parameter, values, type);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setProperties(final Map map) {
        super.setProperties(map);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setProperties(final Object bean) {
        super.setProperties(bean);
        return this;
    }
    
    public SessionFactoryImplementor getSessionFactory() {
        return this.getSession().getFactory();
    }
}
