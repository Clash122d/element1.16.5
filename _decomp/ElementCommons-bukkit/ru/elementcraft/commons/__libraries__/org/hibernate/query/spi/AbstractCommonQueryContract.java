// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.PropertyNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.BuiltInPropertyAccessStrategies;
import java.util.Arrays;
import java.util.Date;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.NullSqmExpressible;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TypedParameterValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ResultListTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.FlushModeTypeHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.LockModeTypeHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.JpaMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RuntimeMetamodels;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityManagerFactory;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.internal.RootGraphImpl;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.ConfigurationHelper;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AppliedGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.QueryOptionsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.CommonQueryContract;

public abstract class AbstractCommonQueryContract implements CommonQueryContract
{
    private final SharedSessionContractImplementor session;
    private final QueryOptionsImpl queryOptions;
    
    public AbstractCommonQueryContract(final SharedSessionContractImplementor session) {
        this.session = session;
        this.queryOptions = new QueryOptionsImpl();
    }
    
    protected AbstractCommonQueryContract(final AbstractCommonQueryContract original) {
        this.session = original.session;
        this.queryOptions = original.queryOptions;
    }
    
    public SharedSessionContractImplementor getSession() {
        return this.session;
    }
    
    protected int getIntegerLiteral(final JpaExpression<Number> expression, final int defaultValue) {
        if (expression == null) {
            return defaultValue;
        }
        if (expression instanceof SqmLiteral) {
            return ((SqmLiteral)expression).getLiteralValue().intValue();
        }
        if (expression instanceof Parameter) {
            final Number parameterValue = this.getParameterValue((Parameter<Number>)(Parameter)expression);
            return (parameterValue == null) ? defaultValue : parameterValue.intValue();
        }
        throw new IllegalArgumentException("Can't get integer literal value from: " + expression);
    }
    
    protected int getMaxRows(final SqmSelectStatement<?> selectStatement, final int size) {
        final JpaExpression<Number> expression = selectStatement.getFetch();
        if (expression == null) {
            return -1;
        }
        Number fetchValue;
        if (expression instanceof SqmLiteral) {
            fetchValue = ((SqmLiteral)expression).getLiteralValue();
        }
        else {
            if (!(expression instanceof SqmParameter)) {
                throw new IllegalArgumentException("Can't get max rows value from: " + expression);
            }
            fetchValue = this.getParameterValue((Parameter<Number>)(Parameter)expression);
            if (fetchValue == null) {
                return -1;
            }
        }
        switch (selectStatement.getFetchClauseType()) {
            case ROWS_ONLY:
            case ROWS_WITH_TIES: {
                return fetchValue.intValue();
            }
            case PERCENT_ONLY:
            case PERCENT_WITH_TIES: {
                return (int)Math.ceil(size * fetchValue.doubleValue() / 100.0);
            }
            default: {
                throw new UnsupportedOperationException("Unsupported fetch clause type: " + selectStatement.getFetchClauseType());
            }
        }
    }
    
    public Map<String, Object> getHints() {
        this.getSession().checkOpen(false);
        final Map<String, Object> hints = new HashMap<String, Object>();
        this.collectHints(hints);
        return hints;
    }
    
    protected void collectHints(final Map<String, Object> hints) {
        if (this.getQueryOptions().getTimeout() != null) {
            hints.put("ru.elementcraft.commons.__libraries__.org.hibernate.timeout", this.getQueryOptions().getTimeout());
            hints.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.query.timeout", this.getQueryOptions().getTimeout() * 1000);
        }
        this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.org.hibernate.comment", this.getComment());
        this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.org.hibernate.flushMode", this.getHibernateFlushMode());
        this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.org.hibernate.readOnly", this.getQueryOptions().isReadOnly());
        this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.org.hibernate.fetchSize", this.getQueryOptions().getFetchSize());
        this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.org.hibernate.cacheable", this.getQueryOptions().isResultCachingEnabled());
        this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.org.hibernate.cacheRegion", this.getQueryOptions().getResultCacheRegionName());
        this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.org.hibernate.cacheMode", this.getQueryOptions().getCacheMode());
        this.putIfNotNull(hints, "hibernate.query.plan.cacheable", this.getQueryOptions().getQueryPlanCachingEnabled());
        this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.retrieveMode", this.getQueryOptions().getCacheRetrieveMode());
        this.putIfNotNull(hints, "javax.persistence.cache.retrieveMode", this.getQueryOptions().getCacheRetrieveMode());
        this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.storeMode", this.getQueryOptions().getCacheStoreMode());
        this.putIfNotNull(hints, "javax.persistence.cache.storeMode", this.getQueryOptions().getCacheStoreMode());
        final AppliedGraph appliedGraph = this.getQueryOptions().getAppliedGraph();
        if (appliedGraph != null && appliedGraph.getSemantic() != null) {
            hints.put(appliedGraph.getSemantic().getJakartaHintName(), appliedGraph.getGraph());
            hints.put(appliedGraph.getSemantic().getJpaHintName(), appliedGraph.getGraph());
        }
        final LockOptions lockOptions = this.getQueryOptions().getLockOptions();
        if (!lockOptions.isEmpty()) {
            final LockMode lockMode = lockOptions.getLockMode();
            if (lockMode != null && lockMode != LockMode.NONE) {
                hints.put("ru.elementcraft.commons.__libraries__.org.hibernate.lockMode", lockMode);
            }
            if (lockOptions.hasAliasSpecificLockModes()) {
                for (Map.Entry<String, LockMode> entry : lockOptions.getAliasSpecificLocks()) {
                    hints.put("ru.elementcraft.commons.__libraries__.org.hibernate.lockMode." + (String)entry.getKey(), entry.getValue());
                }
            }
            if (lockOptions.getFollowOnLocking() == Boolean.TRUE) {
                hints.put("hibernate.query.followOnLocking", Boolean.TRUE);
            }
            if (lockOptions.getTimeOut() != -1) {
                hints.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.lock.timeout", lockOptions.getTimeOut());
                hints.put("javax.persistence.lock.timeout", lockOptions.getTimeOut());
            }
        }
    }
    
    protected void putIfNotNull(final Map<String, Object> hints, final String hintName, final Enum<?> hintValue) {
        if (hintValue != null) {
            hints.put(hintName, hintValue);
        }
    }
    
    protected void putIfNotNull(final Map<String, Object> hints, final String hintName, final Object hintValue) {
        if (hintValue != null) {
            hints.put(hintName, hintValue);
        }
    }
    
    @Override
    public CommonQueryContract setHint(final String hintName, final Object value) {
        this.applyHint(hintName, value);
        return this;
    }
    
    public final boolean applyHint(final String hintName, final Object value) {
        this.getSession().checkOpen(true);
        try {
            switch (hintName) {
                case "ru.elementcraft.commons.__libraries__.org.hibernate.flushMode": {
                    this.applyFlushModeHint(ConfigurationHelper.getFlushMode(value));
                    return true;
                }
                case "ru.elementcraft.commons.__libraries__.org.hibernate.timeout": {
                    this.applyTimeoutHint(ConfigurationHelper.getInteger(value));
                    return true;
                }
                case "javax.persistence.query.timeout": {
                    DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.query.timeout", "ru.elementcraft.commons.__libraries__.jakarta.persistence.query.timeout");
                }
                case "ru.elementcraft.commons.__libraries__.jakarta.persistence.query.timeout": {
                    final int timeout = (int)Math.round(ConfigurationHelper.getInteger(value) / 1000.0);
                    this.applyTimeoutHint(timeout);
                    return true;
                }
                case "ru.elementcraft.commons.__libraries__.org.hibernate.comment": {
                    this.applyCommentHint((String)value);
                    return true;
                }
                case "ru.elementcraft.commons.__libraries__.org.hibernate.query.native.spaces": {
                    this.applySynchronizeSpacesHint(value);
                    return true;
                }
                case "hibernate.query.database": {
                    this.applyDatabaseHint((String)value);
                    return true;
                }
                default: {
                    if (this.applySelectionHint(hintName, value) || this.applyAdditionalPossibleHints(hintName, value)) {
                        return true;
                    }
                    QueryLogging.QUERY_MESSAGE_LOGGER.ignoringUnrecognizedQueryHint(hintName);
                    return false;
                }
            }
        }
        catch (final ClassCastException e) {
            throw new IllegalArgumentException("Incorrect value for query hint: " + hintName, (Throwable)e);
        }
    }
    
    protected void applySynchronizeSpacesHint(final Object value) {
        QueryLogging.QUERY_LOGGER.debug("Query spaces hint was specified for non-native query; ignoring");
    }
    
    protected final boolean applySelectionHint(final String hintName, final Object value) {
        if (this.applyLockingHint(hintName, value)) {
            return true;
        }
        switch (hintName) {
            case "ru.elementcraft.commons.__libraries__.org.hibernate.readOnly": {
                this.applyReadOnlyHint(ConfigurationHelper.getBoolean(value));
                return true;
            }
            case "ru.elementcraft.commons.__libraries__.org.hibernate.fetchSize": {
                this.applyFetchSizeHint(ConfigurationHelper.getInteger(value));
                return true;
            }
            case "hibernate.query.plan.cacheable": {
                this.applyQueryPlanCacheableHint(ConfigurationHelper.getBoolean(value));
                return true;
            }
            case "ru.elementcraft.commons.__libraries__.org.hibernate.cacheable": {
                this.applyCacheableHint(ConfigurationHelper.getBoolean(value));
                return true;
            }
            case "ru.elementcraft.commons.__libraries__.org.hibernate.cacheRegion": {
                this.applyCacheRegionHint((String)value);
                return true;
            }
            case "ru.elementcraft.commons.__libraries__.org.hibernate.cacheMode": {
                this.applyCacheModeHint(ConfigurationHelper.getCacheMode(value));
                return true;
            }
            case "javax.persistence.cache.retrieveMode": {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.cache.retrieveMode", "ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.retrieveMode");
            }
            case "ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.retrieveMode": {
                this.applyJpaCacheRetrieveModeHint((value != null) ? CacheRetrieveMode.valueOf(value.toString()) : null);
                return true;
            }
            case "javax.persistence.cache.storeMode": {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.cache.storeMode", "ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.storeMode");
            }
            case "ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.storeMode": {
                this.applyJpaCacheStoreModeHint((value != null) ? CacheStoreMode.valueOf(value.toString()) : null);
                return true;
            }
            case "javax.persistence.fetchgraph": {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.fetchgraph", "ru.elementcraft.commons.__libraries__.jakarta.persistence.fetchgraph");
            }
            case "ru.elementcraft.commons.__libraries__.jakarta.persistence.fetchgraph": {
                this.applyEntityGraphHint(hintName, value);
                return true;
            }
            case "javax.persistence.loadgraph": {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.loadgraph", "ru.elementcraft.commons.__libraries__.jakarta.persistence.loadgraph");
            }
            case "ru.elementcraft.commons.__libraries__.jakarta.persistence.loadgraph": {
                this.applyEntityGraphHint(hintName, value);
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    protected void applyFetchSizeHint(final int fetchSize) {
        this.getQueryOptions().setFetchSize(fetchSize);
    }
    
    protected void applyQueryPlanCacheableHint(final boolean isCacheable) {
        this.getQueryOptions().setQueryPlanCachingEnabled(isCacheable);
    }
    
    protected void applyCacheModeHint(final CacheMode cacheMode) {
        this.getQueryOptions().setCacheMode(cacheMode);
    }
    
    protected void applyCacheableHint(final boolean isCacheable) {
        this.getQueryOptions().setResultCachingEnabled(isCacheable);
    }
    
    protected void applyCacheRegionHint(final String regionName) {
        this.getQueryOptions().setResultCacheRegionName(regionName);
    }
    
    private void applyReadOnlyHint(final Boolean readOnly) {
        this.getQueryOptions().setReadOnly(readOnly);
    }
    
    protected void applyEntityGraphHint(final String hintName, final Object value) {
        final GraphSemantic graphSemantic = GraphSemantic.fromHintName(hintName);
        if (value instanceof RootGraphImplementor) {
            this.applyGraph((RootGraphImplementor<?>)value, graphSemantic);
        }
        else {
            if (!(value instanceof String)) {
                throw new IllegalArgumentException("The value of the hint '" + hintName + "' must be an instance of EntityGraph or the string name of a named EntityGraph");
            }
            this.applyGraph((String)value, graphSemantic);
        }
    }
    
    protected void applyGraph(final String graphString, final GraphSemantic graphSemantic) {
        final int separatorPosition = graphString.indexOf(40);
        final int terminatorPosition = graphString.lastIndexOf(41);
        if (separatorPosition < 0 || terminatorPosition < 0) {
            throw new IllegalArgumentException(String.format(Locale.ROOT, "Invalid entity-graph definition `%s`; expected form `${EntityName}( ${property1} ... )", graphString));
        }
        final RuntimeMetamodels runtimeMetamodels = this.getSession().getFactory().getRuntimeMetamodels();
        final JpaMetamodel jpaMetamodel = runtimeMetamodels.getJpaMetamodel();
        final String entityName = runtimeMetamodels.getImportedName(graphString.substring(0, separatorPosition).trim());
        final String graphNodes = graphString.substring(separatorPosition + 1, terminatorPosition);
        final RootGraphImpl<?> rootGraph = new RootGraphImpl<Object>(null, jpaMetamodel.entity(entityName));
        GraphParser.parseInto((EntityGraph<?>)rootGraph, graphNodes, this.getSession().getSessionFactory());
        this.applyGraph(rootGraph, graphSemantic);
    }
    
    protected void applyGraph(final RootGraphImplementor<?> entityGraph, final GraphSemantic graphSemantic) {
        this.getQueryOptions().applyGraph(entityGraph, graphSemantic);
    }
    
    private boolean applyLockingHint(final String hintName, final Object value) {
        switch (hintName) {
            case "javax.persistence.lock.timeout": {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.lock.timeout", "ru.elementcraft.commons.__libraries__.jakarta.persistence.lock.timeout");
            }
            case "ru.elementcraft.commons.__libraries__.jakarta.persistence.lock.timeout": {
                if (value != null) {
                    this.applyLockTimeoutHint(ConfigurationHelper.getInteger(value));
                    return true;
                }
                return false;
            }
            case "hibernate.query.followOnLocking": {
                this.applyFollowOnLockingHint(ConfigurationHelper.getBoolean(value));
                return true;
            }
            case "ru.elementcraft.commons.__libraries__.org.hibernate.lockMode": {
                this.applyLockModeHint(value);
                return true;
            }
            default: {
                if (hintName.startsWith("ru.elementcraft.commons.__libraries__.org.hibernate.lockMode")) {
                    this.applyAliasSpecificLockModeHint(hintName, value);
                    return true;
                }
                return false;
            }
        }
    }
    
    protected void applyLockTimeoutHint(final Integer timeout) {
        if (timeout != null) {
            this.applyLockTimeoutHint((int)timeout);
        }
    }
    
    protected void applyLockTimeoutHint(final int timeout) {
        this.getQueryOptions().getLockOptions().setTimeOut(timeout);
    }
    
    protected void applyHibernateLockMode(final LockMode value) {
        this.getQueryOptions().getLockOptions().setLockMode(value);
    }
    
    protected void applyLockModeType(final LockModeType value) {
        this.applyHibernateLockMode(LockMode.fromJpaLockMode(value));
    }
    
    protected final void applyLockModeHint(final Object value) {
        if (value instanceof LockMode) {
            this.applyHibernateLockMode((LockMode)value);
        }
        else if (value instanceof LockModeType) {
            this.applyLockModeType((LockModeType)value);
        }
        else {
            if (!(value instanceof String)) {
                throw new IllegalArgumentException(String.format("Native lock-mode hint [%s] must specify %s or %s.  Encountered type : %s", "ru.elementcraft.commons.__libraries__.org.hibernate.lockMode", LockMode.class.getName(), LockModeType.class.getName(), value.getClass().getName()));
            }
            this.applyHibernateLockMode(LockModeTypeHelper.interpretLockMode(value));
        }
    }
    
    protected void applyAliasSpecificLockModeHint(final String hintName, final Object value) {
        final String alias = hintName.substring("ru.elementcraft.commons.__libraries__.org.hibernate.lockMode".length() + 1);
        try {
            this.getQueryOptions().getLockOptions().setAliasSpecificLockMode(alias, LockModeTypeHelper.interpretLockMode(value));
        }
        catch (final Exception e) {
            QueryLogging.QUERY_MESSAGE_LOGGER.unableToDetermineLockModeValue(hintName, value);
        }
    }
    
    protected void applyFollowOnLockingHint(final Boolean followOnLocking) {
        this.getQueryOptions().getLockOptions().setFollowOnLocking(followOnLocking);
    }
    
    protected boolean applyAdditionalPossibleHints(final String hintName, final Object value) {
        return false;
    }
    
    @Override
    public String getComment() {
        return this.getQueryOptions().getComment();
    }
    
    @Override
    public CommonQueryContract setComment(final String comment) {
        this.getQueryOptions().setComment(comment);
        return this;
    }
    
    @Override
    public FlushMode getHibernateFlushMode() {
        return this.getQueryOptions().getFlushMode();
    }
    
    @Override
    public CommonQueryContract setHibernateFlushMode(final FlushMode flushMode) {
        this.getQueryOptions().setFlushMode(flushMode);
        return this;
    }
    
    protected boolean applyJpaCacheRetrieveModeHint(final CacheRetrieveMode retrieveMode) {
        this.getQueryOptions().setCacheRetrieveMode(retrieveMode);
        return true;
    }
    
    protected boolean applyJpaCacheStoreModeHint(final CacheStoreMode storeMode) {
        this.getQueryOptions().setCacheStoreMode(storeMode);
        return true;
    }
    
    protected void applyTimeoutHint(final int timeout) {
        this.setTimeout(timeout);
    }
    
    protected void applyCommentHint(final String comment) {
        this.setComment(comment);
    }
    
    protected void applyFlushModeHint(final FlushMode flushMode) {
        this.setHibernateFlushMode(flushMode);
    }
    
    protected void applyDatabaseHint(final String hint) {
        this.getQueryOptions().addDatabaseHint(hint);
    }
    
    public MutableQueryOptions getQueryOptions() {
        return this.queryOptions;
    }
    
    @Override
    public Integer getTimeout() {
        return this.getQueryOptions().getTimeout();
    }
    
    @Override
    public CommonQueryContract setTimeout(final int timeout) {
        this.getQueryOptions().setTimeout(timeout);
        return this;
    }
    
    public int getMaxResults() {
        this.getSession().checkOpen();
        return this.getQueryOptions().getLimit().getMaxRowsJpa();
    }
    
    public void applyMaxResults(final int maxResult) {
        if (maxResult < 0) {
            throw new IllegalArgumentException("max-results cannot be negative");
        }
        this.getSession().checkOpen();
        this.getQueryOptions().getLimit().setMaxRows(maxResult);
    }
    
    public int getFirstResult() {
        this.getSession().checkOpen();
        return this.getQueryOptions().getLimit().getFirstRowJpa();
    }
    
    public void applyFirstResult(final int startPosition) {
        if (startPosition < 0) {
            throw new IllegalArgumentException("first-result value cannot be negative : " + startPosition);
        }
        this.getSession().checkOpen();
        this.getQueryOptions().getLimit().setFirstRow(startPosition);
    }
    
    protected FlushModeType getJpaFlushMode() {
        this.getSession().checkOpen();
        final FlushMode flushMode = (this.getQueryOptions().getFlushMode() == null) ? this.getSession().getHibernateFlushMode() : this.getQueryOptions().getFlushMode();
        return FlushModeTypeHelper.getFlushModeType(flushMode);
    }
    
    protected void applyJpaFlushMode(final FlushModeType flushModeType) {
        this.getSession().checkOpen();
        this.setHibernateFlushMode(FlushModeTypeHelper.getFlushMode(flushModeType));
    }
    
    public boolean applyTupleTransformer(final TupleTransformer<?> transformer) {
        this.getQueryOptions().setTupleTransformer(transformer);
        return true;
    }
    
    public boolean applyResultListTransformer(final ResultListTransformer<?> transformer) {
        this.getQueryOptions().setResultListTransformer(transformer);
        return true;
    }
    
    protected abstract ParameterMetadataImplementor getParameterMetadata();
    
    public Set<Parameter<?>> getParameters() {
        this.getSession().checkOpen(false);
        return (Set<Parameter<?>>)this.getParameterMetadata().getRegistrations();
    }
    
    public QueryParameterImplementor<?> getParameter(final String name) {
        this.getSession().checkOpen(false);
        try {
            return this.getParameterMetadata().getQueryParameter(name);
        }
        catch (final HibernateException e) {
            throw this.getSession().getExceptionConverter().convert(e);
        }
    }
    
    public <T> QueryParameterImplementor<T> getParameter(final String name, final Class<T> type) {
        this.getSession().checkOpen(false);
        try {
            final QueryParameterImplementor parameter = this.getParameterMetadata().getQueryParameter(name);
            if (!type.isAssignableFrom(parameter.getParameterType())) {
                throw new IllegalArgumentException("The type [" + parameter.getParameterType().getName() + "] associated with the parameter corresponding to name [" + name + "] is not assignable to requested Java type [" + type.getName());
            }
            return parameter;
        }
        catch (final HibernateException e) {
            throw this.getSession().getExceptionConverter().convert(e);
        }
    }
    
    public QueryParameterImplementor<?> getParameter(final int position) {
        this.getSession().checkOpen(false);
        try {
            return this.getParameterMetadata().getQueryParameter(position);
        }
        catch (final HibernateException e) {
            throw this.getSession().getExceptionConverter().convert(e);
        }
    }
    
    public <T> QueryParameterImplementor<T> getParameter(final int position, final Class<T> type) {
        this.getSession().checkOpen(false);
        try {
            final QueryParameterImplementor parameter = this.getParameterMetadata().getQueryParameter(position);
            if (!type.isAssignableFrom(parameter.getParameterType())) {
                throw new IllegalArgumentException("The type [" + parameter.getParameterType().getName() + "] associated with the parameter corresponding to position [" + position + "] is not assignable to requested Java type [" + type.getName());
            }
            return parameter;
        }
        catch (final HibernateException e) {
            throw this.getSession().getExceptionConverter().convert(e);
        }
    }
    
    protected abstract QueryParameterBindings getQueryParameterBindings();
    
    protected abstract boolean resolveJdbcParameterTypeIfNecessary();
    
    protected <P> QueryParameterBinding<P> locateBinding(final Parameter<P> parameter) {
        if (parameter instanceof QueryParameterImplementor) {
            return this.locateBinding((QueryParameterImplementor<P>)(QueryParameterImplementor)parameter);
        }
        if (parameter.getName() != null) {
            return this.locateBinding(parameter.getName());
        }
        if (parameter.getPosition() != null) {
            return this.locateBinding(parameter.getPosition());
        }
        throw this.getSession().getExceptionConverter().convert(new IllegalArgumentException("Could not resolve binding for given parameter reference [" + parameter));
    }
    
    protected <P> QueryParameterBinding<P> locateBinding(final QueryParameterImplementor<P> parameter) {
        this.getSession().checkOpen();
        return this.getQueryParameterBindings().getBinding(parameter);
    }
    
    protected <P> QueryParameterBinding<P> locateBinding(final String name) {
        this.getSession().checkOpen();
        return this.getQueryParameterBindings().getBinding(name);
    }
    
    protected <P> QueryParameterBinding<P> locateBinding(final int position) {
        this.getSession().checkOpen();
        return this.getQueryParameterBindings().getBinding(position);
    }
    
    public boolean isBound(final Parameter<?> param) {
        this.getSession().checkOpen();
        final QueryParameterImplementor<?> qp = this.getParameterMetadata().resolve(param);
        return qp != null && this.getQueryParameterBindings().isBound(qp);
    }
    
    public <T> T getParameterValue(final Parameter<T> param) {
        QueryLogging.QUERY_LOGGER.tracef("#getParameterValue(%s)", param);
        this.getSession().checkOpen(false);
        final QueryParameterImplementor<T> qp = this.getParameterMetadata().resolve(param);
        if (qp == null) {
            throw new IllegalArgumentException("The parameter [" + param + "] is not part of this Query");
        }
        final QueryParameterBinding<T> binding = this.getQueryParameterBindings().getBinding(qp);
        if (binding == null || !binding.isBound()) {
            throw new IllegalStateException("Parameter value not yet bound : " + param.toString());
        }
        if (binding.isMultiValued()) {
            return (T)binding.getBindValues();
        }
        return binding.getBindValue();
    }
    
    public Object getParameterValue(final String name) {
        this.getSession().checkOpen(false);
        final QueryParameterBinding<Object> binding = this.getQueryParameterBindings().getBinding(name);
        if (!binding.isBound()) {
            throw new IllegalStateException("The parameter [" + name + "] has not yet been bound");
        }
        if (binding.isMultiValued()) {
            return binding.getBindValues();
        }
        return binding.getBindValue();
    }
    
    public Object getParameterValue(final int position) {
        this.getSession().checkOpen(false);
        final QueryParameterBinding<Object> binding = this.getQueryParameterBindings().getBinding(position);
        if (!binding.isBound()) {
            throw new IllegalStateException("The parameter [" + position + "] has not yet been bound");
        }
        if (binding.isMultiValued()) {
            return binding.getBindValues();
        }
        return binding.getBindValue();
    }
    
    @Override
    public CommonQueryContract setParameter(final String name, final Object value) {
        this.getSession().checkOpen(false);
        if (!(value instanceof TypedParameterValue)) {
            final QueryParameterBinding<Object> binding = this.getQueryParameterBindings().getBinding(name);
            final QueryParameter<Object> param = binding.getQueryParameter();
            if (param.allowsMultiValuedBinding()) {
                final BindableType<?> hibernateType = param.getHibernateType();
                if ((hibernateType == null || this.isInstance(hibernateType, value)) && value instanceof Collection && !this.isRegisteredAsBasicType(value.getClass())) {
                    return this.setParameterList(name, (Collection)value);
                }
            }
            binding.setBindValue(value, this.resolveJdbcParameterTypeIfNecessary());
            return this;
        }
        final TypedParameterValue<Object> typedValue = (TypedParameterValue<Object>)value;
        final BindableType<Object> type = typedValue.getType();
        if (type != null) {
            return this.setParameter(name, typedValue.getValue(), type);
        }
        return this.setParameter(name, typedValue.getValue(), typedValue.getTypeReference());
    }
    
    private boolean isInstance(final BindableType<?> parameterType, final Object value) {
        final SqmExpressible<?> sqmExpressible = parameterType.resolveExpressible(this.getSession().getFactory());
        assert sqmExpressible != null;
        return sqmExpressible.getExpressibleJavaType().isInstance(value);
    }
    
    @Override
    public <P> CommonQueryContract setParameter(final String name, final P value, final Class<P> javaType) {
        final JavaType<P> javaDescriptor = this.getSession().getFactory().getTypeConfiguration().getJavaTypeRegistry().getDescriptor(javaType);
        if (javaDescriptor == null) {
            this.setParameter(name, value);
        }
        else {
            final BasicType<P> basicType = this.getSession().getFactory().getTypeConfiguration().standardBasicTypeForJavaType(javaType);
            BindableType<P> paramType;
            if (basicType != null) {
                paramType = basicType;
            }
            else {
                final ManagedDomainType<P> managedDomainType = this.getSession().getFactory().getRuntimeMetamodels().getJpaMetamodel().managedType(javaType);
                if (managedDomainType == null) {
                    throw new HibernateException("Unable to determine BindableType : " + javaType.getName());
                }
                paramType = managedDomainType;
            }
            this.setParameter(name, value, paramType);
        }
        return this;
    }
    
    @Override
    public <P> CommonQueryContract setParameter(final String name, final P value, final BindableType<P> type) {
        this.locateBinding(name).setBindValue(value, type);
        return this;
    }
    
    @Override
    public CommonQueryContract setParameter(final String name, final Instant value, final TemporalType temporalType) {
        this.locateBinding(name).setBindValue(value, temporalType);
        return this;
    }
    
    @Override
    public CommonQueryContract setParameter(final int position, final Object value) {
        this.getSession().checkOpen(false);
        if (!(value instanceof TypedParameterValue)) {
            final QueryParameterBinding<Object> binding = this.getQueryParameterBindings().getBinding(position);
            final QueryParameter<Object> param = binding.getQueryParameter();
            if (param.allowsMultiValuedBinding()) {
                final BindableType<?> hibernateType = param.getHibernateType();
                if ((hibernateType == null || hibernateType instanceof NullSqmExpressible || this.isInstance(hibernateType, value)) && value instanceof Collection && !this.isRegisteredAsBasicType(value.getClass())) {
                    return this.setParameterList(position, (Collection)value);
                }
            }
            binding.setBindValue(value, this.resolveJdbcParameterTypeIfNecessary());
            return this;
        }
        final TypedParameterValue<Object> typedValue = (TypedParameterValue<Object>)value;
        final BindableType<Object> type = typedValue.getType();
        if (type != null) {
            return this.setParameter(position, typedValue.getValue(), type);
        }
        return this.setParameter(position, typedValue.getValue(), typedValue.getTypeReference());
    }
    
    private boolean isRegisteredAsBasicType(final Class<?> valueClass) {
        return this.getSession().getTypeConfiguration().getBasicTypeForJavaType(valueClass) != null;
    }
    
    @Override
    public <P> CommonQueryContract setParameter(final int position, final P value, final Class<P> javaType) {
        final JavaType<P> javaDescriptor = this.getSession().getFactory().getTypeConfiguration().getJavaTypeRegistry().getDescriptor(javaType);
        if (javaDescriptor == null) {
            this.setParameter(position, value);
        }
        else {
            final BasicType<P> basicType = this.getSession().getFactory().getTypeConfiguration().standardBasicTypeForJavaType(javaType);
            BindableType<P> paramType;
            if (basicType != null) {
                paramType = basicType;
            }
            else {
                final ManagedDomainType<P> managedDomainType = this.getSession().getFactory().getRuntimeMetamodels().getJpaMetamodel().managedType(javaType);
                if (managedDomainType == null) {
                    throw new HibernateException("Unable to determine BindableType : " + javaType.getName());
                }
                paramType = managedDomainType;
            }
            this.setParameter(position, value, paramType);
        }
        return this;
    }
    
    @Override
    public <P> CommonQueryContract setParameter(final int position, final P value, final BindableType<P> type) {
        this.locateBinding(position).setBindValue(value, type);
        return this;
    }
    
    @Override
    public CommonQueryContract setParameter(final int position, final Instant value, final TemporalType temporalType) {
        this.locateBinding(position).setBindValue(value, temporalType);
        return this;
    }
    
    @Override
    public <P> CommonQueryContract setParameter(final QueryParameter<P> parameter, final P value) {
        this.locateBinding(parameter).setBindValue(value, this.resolveJdbcParameterTypeIfNecessary());
        return this;
    }
    
    @Override
    public <P> CommonQueryContract setParameter(final QueryParameter<P> parameter, final P value, final Class<P> javaType) {
        final JavaType<P> javaDescriptor = this.getSession().getFactory().getTypeConfiguration().getJavaTypeRegistry().getDescriptor(javaType);
        if (javaDescriptor == null) {
            this.setParameter(parameter, value);
        }
        else {
            final BasicType<P> basicType = this.getSession().getFactory().getTypeConfiguration().standardBasicTypeForJavaType(javaType);
            BindableType<P> paramType;
            if (basicType != null) {
                paramType = basicType;
            }
            else {
                final ManagedDomainType<P> managedDomainType = this.getSession().getFactory().getRuntimeMetamodels().getJpaMetamodel().managedType(javaType);
                if (managedDomainType == null) {
                    throw new HibernateException("Unable to determine BindableType : " + javaType.getName());
                }
                paramType = managedDomainType;
            }
            this.setParameter(parameter, value, paramType);
        }
        return this;
    }
    
    @Override
    public <P> CommonQueryContract setParameter(final QueryParameter<P> parameter, final P value, final BindableType<P> type) {
        this.locateBinding(parameter).setBindValue(value, type);
        return this;
    }
    
    @Override
    public <P> CommonQueryContract setParameter(final Parameter<P> parameter, final P value) {
        if (value instanceof TypedParameterValue) {
            final TypedParameterValue<P> typedValue = (TypedParameterValue<P>)value;
            final BindableType<P> type = typedValue.getType();
            if (type != null) {
                this.setParameter(parameter, typedValue.getValue(), type);
            }
            else {
                this.setParameter(parameter, typedValue.getValue(), typedValue.getTypeReference());
            }
        }
        else {
            this.locateBinding(parameter).setBindValue(value, this.resolveJdbcParameterTypeIfNecessary());
        }
        return this;
    }
    
    private <P> void setParameter(final Parameter<P> parameter, final P value, final BindableType<P> type) {
        if (parameter instanceof QueryParameter) {
            this.setParameter((QueryParameter)parameter, value, type);
        }
        else if (value == null) {
            this.locateBinding(parameter).setBindValue(null, type);
        }
        else if (value instanceof Collection) {
            this.locateBinding(parameter).setBindValues((Collection<? extends P>)value);
        }
        else {
            this.locateBinding(parameter).setBindValue(value, type);
        }
    }
    
    @Override
    public CommonQueryContract setParameter(final Parameter<Calendar> param, final Calendar value, final TemporalType temporalType) {
        this.locateBinding(param).setBindValue(value, temporalType);
        return this;
    }
    
    @Override
    public CommonQueryContract setParameter(final Parameter<Date> param, final Date value, final TemporalType temporalType) {
        this.locateBinding(param).setBindValue(value, temporalType);
        return this;
    }
    
    @Override
    public CommonQueryContract setParameter(final String name, final Calendar value, final TemporalType temporalType) {
        this.locateBinding(name).setBindValue(value, temporalType);
        return this;
    }
    
    @Override
    public CommonQueryContract setParameter(final String name, final Date value, final TemporalType temporalType) {
        this.locateBinding(name).setBindValue(value, temporalType);
        return this;
    }
    
    @Override
    public CommonQueryContract setParameter(final int position, final Calendar value, final TemporalType temporalType) {
        this.locateBinding(position).setBindValue(value, temporalType);
        return this;
    }
    
    @Override
    public CommonQueryContract setParameter(final int position, final Date value, final TemporalType temporalType) {
        this.locateBinding(position).setBindValue(value, temporalType);
        return this;
    }
    
    @Override
    public CommonQueryContract setParameterList(final String name, final Collection values) {
        this.locateBinding(name).setBindValues(values);
        return this;
    }
    
    @Override
    public <P> CommonQueryContract setParameterList(final String name, final Collection<? extends P> values, final Class<P> javaType) {
        final JavaType<P> javaDescriptor = this.getSession().getFactory().getTypeConfiguration().getJavaTypeRegistry().getDescriptor(javaType);
        if (javaDescriptor == null) {
            this.setParameterList(name, values);
        }
        else {
            final BasicType<P> basicType = this.getSession().getFactory().getTypeConfiguration().standardBasicTypeForJavaType(javaType);
            BindableType<P> paramType;
            if (basicType != null) {
                paramType = basicType;
            }
            else {
                final ManagedDomainType<P> managedDomainType = this.getSession().getFactory().getRuntimeMetamodels().getJpaMetamodel().managedType(javaType);
                if (managedDomainType == null) {
                    throw new HibernateException("Unable to determine BindableType : " + javaType.getName());
                }
                paramType = managedDomainType;
            }
            this.setParameterList(name, values, paramType);
        }
        return this;
    }
    
    @Override
    public <P> CommonQueryContract setParameterList(final String name, final Collection<? extends P> values, final BindableType<P> type) {
        this.locateBinding(name).setBindValues(values, type);
        return this;
    }
    
    @Override
    public CommonQueryContract setParameterList(final String name, final Object[] values) {
        this.locateBinding(name).setBindValues(Arrays.asList(values));
        return this;
    }
    
    @Override
    public <P> CommonQueryContract setParameterList(final String name, final P[] values, final Class<P> javaType) {
        final JavaType<P> javaDescriptor = this.getSession().getFactory().getTypeConfiguration().getJavaTypeRegistry().getDescriptor(javaType);
        if (javaDescriptor == null) {
            this.setParameterList(name, values);
        }
        else {
            final BasicType<P> basicType = this.getSession().getFactory().getTypeConfiguration().standardBasicTypeForJavaType(javaType);
            BindableType<P> paramType;
            if (basicType != null) {
                paramType = basicType;
            }
            else {
                final ManagedDomainType<P> managedDomainType = this.getSession().getFactory().getRuntimeMetamodels().getJpaMetamodel().managedType(javaType);
                if (managedDomainType == null) {
                    throw new HibernateException("Unable to determine BindableType : " + javaType.getName());
                }
                paramType = managedDomainType;
            }
            this.setParameterList(name, values, paramType);
        }
        return this;
    }
    
    @Override
    public <P> CommonQueryContract setParameterList(final String name, final P[] values, final BindableType<P> type) {
        this.locateBinding(name).setBindValues((Collection<? extends P>)Arrays.asList(values), type);
        return this;
    }
    
    @Override
    public CommonQueryContract setParameterList(final int position, final Collection values) {
        this.locateBinding(position).setBindValues(values);
        return this;
    }
    
    @Override
    public <P> CommonQueryContract setParameterList(final int position, final Collection<? extends P> values, final Class<P> javaType) {
        final JavaType<P> javaDescriptor = this.getSession().getFactory().getTypeConfiguration().getJavaTypeRegistry().getDescriptor(javaType);
        if (javaDescriptor == null) {
            this.setParameterList(position, values);
        }
        else {
            final BasicType<P> basicType = this.getSession().getFactory().getTypeConfiguration().standardBasicTypeForJavaType(javaType);
            BindableType<P> paramType;
            if (basicType != null) {
                paramType = basicType;
            }
            else {
                final ManagedDomainType<P> managedDomainType = this.getSession().getFactory().getRuntimeMetamodels().getJpaMetamodel().managedType(javaType);
                if (managedDomainType == null) {
                    throw new HibernateException("Unable to determine BindableType : " + javaType.getName());
                }
                paramType = managedDomainType;
            }
            this.setParameterList(position, values, paramType);
        }
        return this;
    }
    
    @Override
    public <P> CommonQueryContract setParameterList(final int position, final Collection<? extends P> values, final BindableType<P> type) {
        this.locateBinding(position).setBindValues(values, type);
        return this;
    }
    
    @Override
    public CommonQueryContract setParameterList(final int position, final Object[] values) {
        this.locateBinding(position).setBindValues(Arrays.asList(values));
        return this;
    }
    
    @Override
    public <P> CommonQueryContract setParameterList(final int position, final P[] values, final Class<P> javaType) {
        final JavaType<P> javaDescriptor = this.getSession().getFactory().getTypeConfiguration().getJavaTypeRegistry().getDescriptor(javaType);
        if (javaDescriptor == null) {
            this.setParameterList(position, values);
        }
        else {
            final BasicType<P> basicType = this.getSession().getFactory().getTypeConfiguration().standardBasicTypeForJavaType(javaType);
            BindableType<P> paramType;
            if (basicType != null) {
                paramType = basicType;
            }
            else {
                final ManagedDomainType<P> managedDomainType = this.getSession().getFactory().getRuntimeMetamodels().getJpaMetamodel().managedType(javaType);
                if (managedDomainType == null) {
                    throw new HibernateException("Unable to determine BindableType : " + javaType.getName());
                }
                paramType = managedDomainType;
            }
            this.setParameterList(position, values, paramType);
        }
        return this;
    }
    
    @Override
    public <P> CommonQueryContract setParameterList(final int position, final P[] values, final BindableType<P> type) {
        this.locateBinding(position).setBindValues((Collection<? extends P>)Arrays.asList(values), type);
        return this;
    }
    
    @Override
    public <P> CommonQueryContract setParameterList(final QueryParameter<P> parameter, final Collection<? extends P> values) {
        this.locateBinding(parameter).setBindValues(values);
        return this;
    }
    
    @Override
    public <P> CommonQueryContract setParameterList(final QueryParameter<P> parameter, final Collection<? extends P> values, final Class<P> javaType) {
        final JavaType<P> javaDescriptor = this.getSession().getFactory().getTypeConfiguration().getJavaTypeRegistry().getDescriptor(javaType);
        if (javaDescriptor == null) {
            this.setParameterList(parameter, values);
        }
        else {
            final BasicType<P> basicType = this.getSession().getFactory().getTypeConfiguration().standardBasicTypeForJavaType(javaType);
            BindableType<P> paramType;
            if (basicType != null) {
                paramType = basicType;
            }
            else {
                final ManagedDomainType<P> managedDomainType = this.getSession().getFactory().getRuntimeMetamodels().getJpaMetamodel().managedType(javaType);
                if (managedDomainType == null) {
                    throw new HibernateException("Unable to determine BindableType : " + javaType.getName());
                }
                paramType = managedDomainType;
            }
            this.setParameterList(parameter, values, paramType);
        }
        return this;
    }
    
    @Override
    public <P> CommonQueryContract setParameterList(final QueryParameter<P> parameter, final Collection<? extends P> values, final BindableType<P> type) {
        this.locateBinding(parameter).setBindValues(values, type);
        return this;
    }
    
    @Override
    public <P> CommonQueryContract setParameterList(final QueryParameter<P> parameter, final P[] values) {
        this.locateBinding(parameter).setBindValues((Collection<? extends P>)((values == null) ? null : Arrays.asList(values)));
        return this;
    }
    
    @Override
    public <P> CommonQueryContract setParameterList(final QueryParameter<P> parameter, final P[] values, final Class<P> javaType) {
        final JavaType<P> javaDescriptor = this.getSession().getFactory().getTypeConfiguration().getJavaTypeRegistry().getDescriptor(javaType);
        if (javaDescriptor == null) {
            this.setParameterList(parameter, values);
        }
        else {
            final BasicType<P> basicType = this.getSession().getFactory().getTypeConfiguration().standardBasicTypeForJavaType(javaType);
            BindableType<P> paramType;
            if (basicType != null) {
                paramType = basicType;
            }
            else {
                final ManagedDomainType<P> managedDomainType = this.getSession().getFactory().getRuntimeMetamodels().getJpaMetamodel().managedType(javaType);
                if (managedDomainType == null) {
                    throw new HibernateException("Unable to determine BindableType : " + javaType.getName());
                }
                paramType = managedDomainType;
            }
            this.setParameterList(parameter, values, paramType);
        }
        return this;
    }
    
    @Override
    public <P> CommonQueryContract setParameterList(final QueryParameter<P> parameter, final P[] values, final BindableType<P> type) {
        this.locateBinding(parameter).setBindValues((Collection<? extends P>)Arrays.asList(values), type);
        return this;
    }
    
    @Override
    public CommonQueryContract setProperties(final Map map) {
        for (final String paramName : this.getParameterMetadata().getNamedParameterNames()) {
            final Object object = map.get(paramName);
            if (object == null) {
                if (!map.containsKey(paramName)) {
                    continue;
                }
                this.setParameter(paramName, null, this.determineType(paramName, null));
            }
            else if (object instanceof Collection) {
                this.setParameterList(paramName, (Collection)object);
            }
            else if (object instanceof Object[]) {
                this.setParameterList(paramName, (Object[])object);
            }
            else {
                this.setParameter(paramName, object, this.determineType(paramName, object.getClass()));
            }
        }
        return this;
    }
    
    protected BindableType<Object> determineType(final String namedParam, final Class<?> retType) {
        BindableType<?> type = this.locateBinding(namedParam).getBindType();
        if (type == null) {
            type = this.getParameterMetadata().getQueryParameter(namedParam).getHibernateType();
        }
        if (type == null && retType != null) {
            type = this.getSession().getFactory().getMappingMetamodel().resolveParameterBindType(retType);
        }
        return (BindableType<Object>)type;
    }
    
    @Override
    public CommonQueryContract setProperties(final Object bean) {
        final Class<?> clazz = bean.getClass();
        for (final String paramName : this.getParameterMetadata().getNamedParameterNames()) {
            try {
                final PropertyAccess propertyAccess = BuiltInPropertyAccessStrategies.BASIC.getStrategy().buildPropertyAccess(clazz, paramName, true);
                final Getter getter = propertyAccess.getGetter();
                final Class<?> retType = getter.getReturnTypeClass();
                final Object object = getter.get(bean);
                if (Collection.class.isAssignableFrom(retType)) {
                    this.setParameterList(paramName, (Collection)object);
                }
                else if (retType.isArray()) {
                    this.setParameterList(paramName, (Object[])object);
                }
                else {
                    final BindableType<Object> type = this.determineType(paramName, retType);
                    this.setParameter(paramName, object, type);
                }
            }
            catch (final PropertyNotFoundException ex) {}
        }
        return this;
    }
}
