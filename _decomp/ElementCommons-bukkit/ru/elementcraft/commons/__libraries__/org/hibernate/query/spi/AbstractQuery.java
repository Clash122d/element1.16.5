// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.HEMLogging;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TypedQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.MutationQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.CommonQueryContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SelectionQuery;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.KeyedResultList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.KeyedPage;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.IllegalQueryOperationException;
import java.util.Date;
import java.util.Calendar;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import java.util.Iterator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.AvailableHints;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Query;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Order;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.LockModeTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.FlushModeTypeHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ResultListTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.EntityManagerMessageLogger;

public abstract class AbstractQuery<R> extends AbstractSelectionQuery<R> implements QueryImplementor<R>
{
    protected static final EntityManagerMessageLogger log;
    
    public AbstractQuery(final SharedSessionContractImplementor session) {
        super(session);
    }
    
    @Override
    protected void applyOptions(final NamedQueryMemento memento) {
        if (memento.getHints() != null) {
            memento.getHints().forEach(this::setHint);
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
    
    @Override
    public QueryImplementor<R> setHint(final String hintName, final Object value) {
        super.setHint(hintName, value);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setEntityGraph(final EntityGraph<R> graph, final GraphSemantic semantic) {
        super.setEntityGraph(graph, semantic);
        return this;
    }
    
    @Override
    public QueryImplementor<R> enableFetchProfile(final String profileName) {
        super.enableFetchProfile(profileName);
        return this;
    }
    
    @Override
    public QueryImplementor<R> disableFetchProfile(final String profileName) {
        super.disableFetchProfile(profileName);
        return this;
    }
    
    @Override
    public MutableQueryOptions getQueryOptions() {
        return super.getQueryOptions();
    }
    
    @Override
    public int getMaxResults() {
        return super.getMaxResults();
    }
    
    @Override
    public QueryImplementor<R> setMaxResults(final int maxResult) {
        super.setMaxResults(maxResult);
        return this;
    }
    
    @Override
    public int getFirstResult() {
        return super.getFirstResult();
    }
    
    @Override
    public QueryImplementor<R> setFirstResult(final int startPosition) {
        super.setFirstResult(startPosition);
        return this;
    }
    
    @Override
    public <T> QueryImplementor<T> setTupleTransformer(final TupleTransformer<T> transformer) {
        this.getQueryOptions().setTupleTransformer(transformer);
        return (QueryImplementor<T>)this;
    }
    
    @Override
    public QueryImplementor<R> setResultListTransformer(final ResultListTransformer<R> transformer) {
        this.getQueryOptions().setResultListTransformer(transformer);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setHibernateFlushMode(final FlushMode flushMode) {
        super.setHibernateFlushMode(flushMode);
        return this;
    }
    
    @Override
    public FlushModeType getFlushMode() {
        this.getSession().checkOpen();
        final FlushMode flushMode = (this.getQueryOptions().getFlushMode() == null) ? this.getSession().getHibernateFlushMode() : this.getQueryOptions().getFlushMode();
        return FlushModeTypeHelper.getFlushModeType(flushMode);
    }
    
    @Override
    public QueryImplementor<R> setFlushMode(final FlushModeType flushModeType) {
        this.getSession().checkOpen();
        this.setHibernateFlushMode(FlushModeTypeHelper.getFlushMode(flushModeType));
        return this;
    }
    
    @Override
    public QueryImplementor<R> setCacheMode(final CacheMode cacheMode) {
        super.setCacheMode(cacheMode);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setCacheRetrieveMode(final CacheRetrieveMode cacheRetrieveMode) {
        super.setCacheRetrieveMode(cacheRetrieveMode);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setCacheStoreMode(final CacheStoreMode cacheStoreMode) {
        super.setCacheStoreMode(cacheStoreMode);
        return this;
    }
    
    @Override
    public boolean isCacheable() {
        return super.isCacheable();
    }
    
    @Override
    public QueryImplementor<R> setCacheable(final boolean cacheable) {
        super.setCacheable(cacheable);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setCacheRegion(final String cacheRegion) {
        super.setCacheRegion(cacheRegion);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setQueryPlanCacheable(final boolean queryPlanCacheable) {
        super.setQueryPlanCacheable(queryPlanCacheable);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setTimeout(final int timeout) {
        super.setTimeout(timeout);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setFetchSize(final int fetchSize) {
        super.setFetchSize(fetchSize);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setReadOnly(final boolean readOnly) {
        super.setReadOnly(readOnly);
        return this;
    }
    
    @Override
    public LockOptions getLockOptions() {
        return this.getQueryOptions().getLockOptions();
    }
    
    @Override
    public LockModeType getLockMode() {
        this.getSession().checkOpen(false);
        return super.getLockMode();
    }
    
    @Override
    public QueryImplementor<R> setLockOptions(final LockOptions lockOptions) {
        this.getQueryOptions().getLockOptions().overlay(lockOptions);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setLockMode(final String alias, final LockMode lockMode) {
        super.setLockMode(alias, lockMode);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setLockMode(final LockModeType lockModeType) {
        this.getSession().checkOpen();
        super.setHibernateLockMode(LockModeTypeHelper.getLockMode(lockModeType));
        return this;
    }
    
    @Override
    public Query<R> setOrder(final List<Order<? super R>> orders) {
        throw new UnsupportedOperationException("Should be implemented by " + this.getClass().getName());
    }
    
    @Override
    public Query<R> setOrder(final Order<? super R> order) {
        throw new UnsupportedOperationException("Should be implemented by " + this.getClass().getName());
    }
    
    @Override
    public String getComment() {
        return super.getComment();
    }
    
    @Override
    public QueryImplementor<R> setComment(final String comment) {
        super.setComment(comment);
        return this;
    }
    
    @Override
    public QueryImplementor<R> addQueryHint(final String hint) {
        this.getQueryOptions().addDatabaseHint(hint);
        return this;
    }
    
    public Set<String> getSupportedHints() {
        return AvailableHints.getDefinedHints();
    }
    
    @Override
    protected void collectHints(final Map<String, Object> hints) {
        if (this.getQueryOptions().getTimeout() != null) {
            hints.put("ru.elementcraft.commons.__libraries__.org.hibernate.timeout", this.getQueryOptions().getTimeout());
            hints.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.query.timeout", this.getQueryOptions().getTimeout() * 1000);
            hints.put("javax.persistence.query.timeout", this.getQueryOptions().getTimeout() * 1000);
        }
        if (this.getLockOptions().getTimeOut() != -1) {
            hints.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.lock.timeout", this.getLockOptions().getTimeOut());
            hints.put("javax.persistence.lock.timeout", this.getLockOptions().getTimeOut());
        }
        if (this.getLockOptions().getScope()) {
            hints.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.lock.scope", this.getLockOptions().getLockScope());
            hints.put("javax.persistence.lock.scope", this.getLockOptions().getLockScope());
        }
        if (this.getLockOptions().hasAliasSpecificLockModes()) {
            for (Map.Entry<String, LockMode> entry : this.getLockOptions().getAliasSpecificLocks()) {
                hints.put("ru.elementcraft.commons.__libraries__.org.hibernate.lockMode." + (String)entry.getKey(), entry.getValue().name());
            }
        }
        this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.org.hibernate.comment", this.getComment());
        this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.org.hibernate.fetchSize", this.getQueryOptions().getFetchSize());
        this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.org.hibernate.flushMode", this.getHibernateFlushMode());
        if (this.getCacheMode() != null) {
            this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.org.hibernate.cacheMode", this.getCacheMode());
            this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.retrieveMode", this.getQueryOptions().getCacheRetrieveMode());
            this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.storeMode", this.getQueryOptions().getCacheStoreMode());
            this.putIfNotNull(hints, "javax.persistence.cache.retrieveMode", this.getQueryOptions().getCacheRetrieveMode());
            this.putIfNotNull(hints, "javax.persistence.cache.storeMode", this.getQueryOptions().getCacheStoreMode());
        }
        if (this.isCacheable()) {
            hints.put("ru.elementcraft.commons.__libraries__.org.hibernate.cacheable", true);
            this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.org.hibernate.cacheRegion", this.getCacheRegion());
        }
        if (this.isReadOnly()) {
            hints.put("ru.elementcraft.commons.__libraries__.org.hibernate.readOnly", true);
        }
    }
    
    @Override
    protected boolean resolveJdbcParameterTypeIfNecessary() {
        return true;
    }
    
    @Override
    public Set<Parameter<?>> getParameters() {
        return super.getParameters();
    }
    
    @Override
    public QueryImplementor<R> setParameter(final String name, final Object value) {
        super.setParameter(name, value);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameter(final String name, final P value, final Class<P> javaTypeClass) {
        super.setParameter(name, value, javaTypeClass);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameter(final String name, final P value, final BindableType<P> type) {
        super.setParameter(name, value, type);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setParameter(final String name, final Instant value, final TemporalType temporalType) {
        super.setParameter(name, value, temporalType);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setParameter(final int position, final Object value) {
        super.setParameter(position, value);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameter(final int position, final P value, final Class<P> javaTypeClass) {
        super.setParameter(position, value, javaTypeClass);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameter(final int position, final P value, final BindableType<P> type) {
        super.setParameter(position, value, type);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setParameter(final int position, final Instant value, final TemporalType temporalType) {
        super.setParameter(position, value, temporalType);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameter(final QueryParameter<P> parameter, final P value) {
        super.setParameter(parameter, value);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameter(final QueryParameter<P> parameter, final P value, final Class<P> javaTypeClass) {
        super.setParameter(parameter, value, javaTypeClass);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameter(final QueryParameter<P> parameter, final P value, final BindableType<P> type) {
        super.setParameter(parameter, value, type);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameter(final Parameter<P> parameter, final P value) {
        super.setParameter(parameter, value);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setParameterList(final String name, final Collection values) {
        super.setParameterList(name, values);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameterList(final String name, final Collection<? extends P> values, final Class<P> javaTypeClass) {
        super.setParameterList(name, values, javaTypeClass);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameterList(final String name, final Collection<? extends P> values, final BindableType<P> type) {
        super.setParameterList(name, values, type);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setParameterList(final String name, final Object[] values) {
        super.setParameterList(name, values);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameterList(final String name, final P[] values, final Class<P> javaTypeClass) {
        super.setParameterList(name, values, javaTypeClass);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameterList(final String name, final P[] values, final BindableType<P> type) {
        super.setParameterList(name, values, type);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setParameterList(final int position, final Collection values) {
        super.setParameterList(position, values);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameterList(final int position, final Collection<? extends P> values, final Class<P> javaTypeClass) {
        super.setParameterList(position, values, javaTypeClass);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameterList(final int position, final Collection<? extends P> values, final BindableType<P> type) {
        super.setParameterList(position, values, type);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setParameterList(final int position, final Object[] values) {
        super.setParameterList(position, values);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameterList(final int position, final P[] values, final Class<P> javaTypeClass) {
        super.setParameterList(position, values, javaTypeClass);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameterList(final int position, final P[] values, final BindableType<P> type) {
        super.setParameterList(position, values, type);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final Collection<? extends P> values) {
        super.setParameterList(parameter, values);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final Collection<? extends P> values, final Class<P> javaTypeClass) {
        super.setParameterList(parameter, values, javaTypeClass);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final Collection<? extends P> values, final BindableType<P> type) {
        super.setParameterList(parameter, values, type);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final P[] values) {
        super.setParameterList(parameter, values);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final P[] values, final Class<P> javaTypeClass) {
        super.setParameterList(parameter, values, javaTypeClass);
        return this;
    }
    
    @Override
    public <P> QueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final P[] values, final BindableType<P> type) {
        super.setParameterList(parameter, values, type);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setParameter(final Parameter<Calendar> param, final Calendar value, final TemporalType temporalType) {
        super.setParameter(param, value, temporalType);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setParameter(final Parameter<Date> param, final Date value, final TemporalType temporalType) {
        super.setParameter(param, value, temporalType);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setParameter(final String name, final Calendar value, final TemporalType temporalType) {
        super.setParameter(name, value, temporalType);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setParameter(final String name, final Date value, final TemporalType temporalType) {
        super.setParameter(name, value, temporalType);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setParameter(final int position, final Calendar value, final TemporalType temporalType) {
        super.setParameter(position, value, temporalType);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setParameter(final int position, final Date value, final TemporalType temporalType) {
        super.setParameter(position, value, temporalType);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setProperties(final Object bean) {
        super.setProperties(bean);
        return this;
    }
    
    @Override
    public QueryImplementor<R> setProperties(final Map map) {
        super.setProperties(map);
        return this;
    }
    
    @Override
    protected void prepareForExecution() {
    }
    
    @Override
    public int executeUpdate() throws HibernateException {
        this.getSession().checkTransactionNeededForUpdateOperation("Executing an update/delete query");
        final HashSet<String> fetchProfiles = this.beforeQueryHandlingFetchProfiles();
        boolean success = false;
        try {
            final int result = this.doExecuteUpdate();
            success = true;
            return result;
        }
        catch (final IllegalQueryOperationException e) {
            throw new IllegalStateException(e);
        }
        catch (final HibernateException e2) {
            throw this.getSession().getExceptionConverter().convert(e2);
        }
        finally {
            this.afterQueryHandlingFetchProfiles(success, fetchProfiles);
        }
    }
    
    protected abstract int doExecuteUpdate();
    
    @Override
    public KeyedResultList<R> getKeyedResultList(final KeyedPage<R> keyedPage) {
        throw new UnsupportedOperationException("Getting keyed result list is not supported by this query.");
    }
    
    @Override
    public void setOptionalId(final Serializable id) {
        throw new UnsupportedOperationException("Not sure yet how to handle this in SQM based queries, but for sure it will be different");
    }
    
    @Override
    public void setOptionalEntityName(final String entityName) {
        throw new UnsupportedOperationException("Not sure yet how to handle this in SQM based queries, but for sure it will be different");
    }
    
    @Override
    public void setOptionalObject(final Object optionalObject) {
        throw new UnsupportedOperationException("Not sure yet how to handle this in SQM based queries, but for sure it will be different");
    }
    
    static {
        log = HEMLogging.messageLogger(AbstractQuery.class);
    }
}
