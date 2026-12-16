// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.ParameterMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.SqmQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.CommonQueryContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SelectionQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.KeyedResultList;
import java.util.Date;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AppliedGraph;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmSelectionQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryInterpretationCache;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.SelectQueryPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ScrollableResultsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.MutableQueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.SqlOmittingQueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.IdentitySet;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.SingleResultConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.DelegatingDomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.JpaCriteriaParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Page;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmQuerySource;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Order;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.KeyedPage;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmJpaCriteriaParameterWrapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ParameterMetadataImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.internal.NamedCriteriaQueryMementoImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.NamedSqmQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal.NamedHqlQueryMementoImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.HqlInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.TupleMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ParameterMetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmSelectionQueryImplementor;

public class SqmSelectionQueryImpl<R> extends AbstractSqmSelectionQuery<R> implements SqmSelectionQueryImplementor<R>, SqmInterpretationsKey.InterpretationsKeySource
{
    private final String hql;
    private SqmSelectStatement<R> sqm;
    private final ParameterMetadataImplementor parameterMetadata;
    private final DomainParameterXref domainParameterXref;
    private final QueryParameterBindings parameterBindings;
    private final Class<R> expectedResultType;
    private final Class<?> resultType;
    private final TupleMetadata tupleMetadata;
    
    public SqmSelectionQueryImpl(final String hql, final HqlInterpretation<R> hqlInterpretation, final Class<R> expectedResultType, final SharedSessionContractImplementor session) {
        super(session);
        this.hql = hql;
        SqmUtil.verifyIsSelectStatement(hqlInterpretation.getSqmStatement(), hql);
        this.sqm = (SqmSelectStatement)hqlInterpretation.getSqmStatement();
        this.parameterMetadata = hqlInterpretation.getParameterMetadata();
        this.domainParameterXref = hqlInterpretation.getDomainParameterXref();
        this.parameterBindings = this.parameterMetadata.createBindings(session.getFactory());
        this.expectedResultType = expectedResultType;
        this.resultType = determineResultType(this.sqm, expectedResultType);
        this.tupleMetadata = this.buildTupleMetadata(this.sqm, expectedResultType);
        hqlInterpretation.validateResultType(this.resultType);
        this.setComment(hql);
    }
    
    public SqmSelectionQueryImpl(final NamedHqlQueryMementoImpl memento, final Class<R> resultType, final SharedSessionContractImplementor session) {
        this(memento.getHqlString(), AbstractSqmSelectionQuery.interpretation(memento, resultType, session), resultType, session);
        this.applyOptions(memento);
    }
    
    public SqmSelectionQueryImpl(final NamedCriteriaQueryMementoImpl memento, final Class<R> expectedResultType, final SharedSessionContractImplementor session) {
        this((SqmSelectStatement)memento.getSqmStatement(), expectedResultType, session);
        this.applyOptions(memento);
    }
    
    public SqmSelectionQueryImpl(final SqmSelectStatement<R> criteria, final Class<R> expectedResultType, final SharedSessionContractImplementor session) {
        super(session);
        this.hql = "<criteria>";
        if (session.isCriteriaCopyTreeEnabled()) {
            this.sqm = criteria.copy(SqmCopyContext.simpleContext());
        }
        else {
            this.sqm = criteria;
            this.setQueryPlanCacheable(true);
        }
        this.domainParameterXref = DomainParameterXref.from(this.sqm);
        this.parameterMetadata = (this.domainParameterXref.hasParameters() ? new ParameterMetadataImpl(this.domainParameterXref.getQueryParameters()) : ParameterMetadataImpl.EMPTY);
        this.parameterBindings = this.parameterMetadata.createBindings(session.getFactory());
        for (final SqmParameter<?> sqmParameter : this.domainParameterXref.getParameterResolutions().getSqmParameters()) {
            if (sqmParameter instanceof SqmJpaCriteriaParameterWrapper) {
                this.bindCriteriaParameter((SqmJpaCriteriaParameterWrapper<Object>)(SqmJpaCriteriaParameterWrapper)sqmParameter);
            }
        }
        this.expectedResultType = expectedResultType;
        this.resultType = determineResultType(this.sqm, expectedResultType);
        final SqmQueryPart<R> queryPart = this.sqm.getQueryPart();
        queryPart.validateQueryStructureAndFetchOwners();
        AbstractSqmSelectionQuery.validateCriteriaQuery(queryPart);
        this.sqm.validateResultType(this.resultType);
        this.setComment(this.hql);
        this.tupleMetadata = this.buildTupleMetadata(this.sqm, expectedResultType);
    }
    
     <E> SqmSelectionQueryImpl(final AbstractSqmSelectionQuery<?> original, final KeyedPage<E> keyedPage) {
        super(original);
        final Page page = keyedPage.getPage();
        final List<Comparable<?>> key = keyedPage.getKey();
        final List<Order<? super E>> keyDefinition = keyedPage.getKeyDefinition();
        final List<Order<? super E>> appliedKeyDefinition = (List<Order<? super E>>)((keyedPage.getKeyInterpretation() == KeyedPage.KeyInterpretation.KEY_OF_FIRST_ON_NEXT_PAGE) ? Order.reverse((List<Order<? super Object>>)keyDefinition) : keyDefinition);
        this.sqm = (SqmSelectStatement<R>)KeyBasedPagination.paginate((List<Order<? super Object>>)appliedKeyDefinition, key, (SqmSelectStatement<KeyedResult<Object>>)(SqmSelectStatement)original.getSqmStatement().copy(SqmCopyContext.noParamCopyContext(SqmQuerySource.CRITERIA)), original.getSqmStatement().nodeBuilder());
        this.hql = "<criteria>";
        this.domainParameterXref = DomainParameterXref.from(this.sqm);
        this.parameterMetadata = (this.domainParameterXref.hasParameters() ? new ParameterMetadataImpl(this.domainParameterXref.getQueryParameters()) : ParameterMetadataImpl.EMPTY);
        this.parameterBindings = this.parameterMetadata.createBindings(original.getSession().getSessionFactory());
        original.getQueryParameterBindings().visitBindings((parameter, binding) -> {
            final QueryParameterBinding<Object> parameterBinding = this.parameterBindings.getBinding((QueryParameterImplementor<Object>)parameter);
            final BindableType<Object> bindType = binding.getBindType();
            final TemporalType explicitTemporalPrecision = binding.getExplicitTemporalPrecision();
            if (explicitTemporalPrecision != null) {
                if (binding.isMultiValued()) {
                    parameterBinding.setBindValues(binding.getBindValues(), explicitTemporalPrecision, this.getSessionFactory().getTypeConfiguration());
                }
                else {
                    parameterBinding.setBindValue(binding.getBindValue(), explicitTemporalPrecision);
                }
            }
            else if (binding.isMultiValued()) {
                parameterBinding.setBindValues(binding.getBindValues(), bindType);
            }
            else {
                parameterBinding.setBindValue(binding.getBindValue(), bindType);
            }
            parameterBinding.setType(binding.getType());
            return;
        });
        for (final SqmParameter<?> sqmParameter : this.domainParameterXref.getParameterResolutions().getSqmParameters()) {
            if (sqmParameter instanceof SqmJpaCriteriaParameterWrapper) {
                this.bindCriteriaParameter((SqmJpaCriteriaParameterWrapper<Object>)(SqmJpaCriteriaParameterWrapper)sqmParameter);
            }
        }
        this.expectedResultType = (Class<R>)KeyedResult.class;
        this.resultType = determineResultType(this.sqm, this.expectedResultType);
        this.tupleMetadata = null;
        this.setMaxResults(page.getMaxResults() + 1);
        if (key == null) {
            this.setFirstResult(page.getFirstResult());
        }
    }
    
    private static Class<?> determineResultType(final SqmSelectStatement<?> sqm, final Class<?> expectedResultType) {
        final List<SqmSelection<?>> selections = sqm.getQuerySpec().getSelectClause().getSelections();
        if (selections.size() == 1) {
            if (Object[].class.equals(expectedResultType)) {
                return Object[].class;
            }
            final SqmSelection<?> selection = selections.get(0);
            if (SqmUtil.isSelectionAssignableToResultType(selection, expectedResultType)) {
                final JavaType<?> nodeJavaType = selection.getNodeJavaType();
                if (nodeJavaType != null) {
                    return nodeJavaType.getJavaTypeClass();
                }
            }
            return expectedResultType;
        }
        else {
            if (expectedResultType != null) {
                return expectedResultType;
            }
            return Object[].class;
        }
    }
    
    private <T> void bindCriteriaParameter(final SqmJpaCriteriaParameterWrapper<T> sqmParameter) {
        final JpaCriteriaParameter<T> jpaCriteriaParameter = sqmParameter.getJpaCriteriaParameter();
        final T value = jpaCriteriaParameter.getValue();
        if (value != null || jpaCriteriaParameter.getNodeType() == null) {
            this.getQueryParameterBindings().getBinding(jpaCriteriaParameter).setBindValue(value, jpaCriteriaParameter.getAnticipatedType());
        }
    }
    
    @Override
    public TupleMetadata getTupleMetadata() {
        return this.tupleMetadata;
    }
    
    @Override
    public SqmSelectStatement<R> getSqmStatement() {
        return this.sqm;
    }
    
    @Override
    protected void setSqmStatement(final SqmSelectStatement<R> sqm) {
        this.sqm = sqm;
    }
    
    @Override
    public DomainParameterXref getDomainParameterXref() {
        return this.domainParameterXref;
    }
    
    @Override
    public ParameterMetadataImplementor getParameterMetadata() {
        return this.parameterMetadata;
    }
    
    @Override
    public QueryParameterBindings getQueryParameterBindings() {
        return this.parameterBindings;
    }
    
    @Override
    public String getQueryString() {
        return this.hql;
    }
    
    @Override
    protected void prepareForExecution() {
        this.resetCallback();
    }
    
    @Override
    public long getResultCount() {
        final DelegatingDomainQueryExecutionContext context = new DelegatingDomainQueryExecutionContext(this) {
            @Override
            public QueryOptions getQueryOptions() {
                return QueryOptions.NONE;
            }
        };
        return this.buildConcreteQueryPlan(this.getSqmStatement().createCountQuery(), Long.class, null, this.getQueryOptions()).executeQuery(context, (ResultsConsumer<Long, Long>)SingleResultConsumer.instance());
    }
    
    @Override
    protected List<R> doList() {
        final SqmSelectStatement<?> statement = this.getSqmStatement();
        final boolean containsCollectionFetches = statement.containsCollectionFetches();
        final boolean hasLimit = AbstractSqmSelectionQuery.hasLimit(statement, this.getQueryOptions());
        final boolean needsDistinct = this.needsDistinct(containsCollectionFetches, hasLimit, statement);
        final List<R> list = this.resolveQueryPlan().performList(this.executionContext(hasLimit, containsCollectionFetches));
        return needsDistinct ? this.handleDistinct(hasLimit, statement, list) : list;
    }
    
    private List<R> handleDistinct(final boolean hasLimit, final SqmSelectStatement<?> statement, final List<R> list) {
        int includedCount = -1;
        final int first = this.first(hasLimit, statement);
        final int max = this.max(hasLimit, statement, list);
        final List<R> distinctList = new ArrayList<R>(list.size());
        final IdentitySet<Object> distinction = new IdentitySet<Object>(list.size());
        for (final R result : list) {
            if (distinction.add(result) && ++includedCount >= first) {
                distinctList.add(result);
                if (max >= 0 && includedCount - first >= max - 1) {
                    break;
                }
                continue;
            }
        }
        return distinctList;
    }
    
    private DomainQueryExecutionContext executionContext(final boolean hasLimit, final boolean containsCollectionFetches) {
        if (!hasLimit || !containsCollectionFetches) {
            return this;
        }
        this.errorOrLogForPaginationWithCollectionFetch();
        final MutableQueryOptions originalQueryOptions = this.getQueryOptions();
        final QueryOptions normalizedQueryOptions = SqlOmittingQueryOptions.omitSqlQueryOptions(originalQueryOptions, true, false);
        if (originalQueryOptions == normalizedQueryOptions) {
            return this;
        }
        return new DelegatingDomainQueryExecutionContext(this) {
            @Override
            public QueryOptions getQueryOptions() {
                return normalizedQueryOptions;
            }
        };
    }
    
    @Override
    protected ScrollableResultsImplementor<R> doScroll(final ScrollMode scrollMode) {
        return this.resolveQueryPlan().performScroll(scrollMode, this);
    }
    
    @Override
    public <T> T executeQuery(final ResultsConsumer<T, R> resultsConsumer) {
        return this.resolveQueryPlan().executeQuery(this, resultsConsumer);
    }
    
    @Override
    public Class<R> getExpectedResultType() {
        return this.expectedResultType;
    }
    
    private SelectQueryPlan<R> resolveQueryPlan() {
        final QueryInterpretationCache.Key cacheKey = SqmInterpretationsKey.createInterpretationsKey(this);
        if (cacheKey != null) {
            return this.getSessionFactory().getQueryEngine().getInterpretationCache().resolveSelectQueryPlan(cacheKey, this::buildSelectQueryPlan);
        }
        return this.buildSelectQueryPlan();
    }
    
    @Override
    public Class<?> getResultType() {
        return this.resultType;
    }
    
    @Override
    public LoadQueryInfluencers getLoadQueryInfluencers() {
        return this.getSession().getLoadQueryInfluencers();
    }
    
    @Override
    public Supplier<Boolean> hasMultiValuedParameterBindingsChecker() {
        return this::hasMultiValuedParameterBindings;
    }
    
    protected boolean hasMultiValuedParameterBindings() {
        return this.getQueryParameterBindings().hasAnyMultiValuedBindings() || this.getParameterMetadata().hasAnyMatching(QueryParameter::allowsMultiValuedBinding);
    }
    
    @Override
    protected boolean resolveJdbcParameterTypeIfNecessary() {
        return false;
    }
    
    @Override
    public SqmSelectionQuery<R> setFlushMode(final FlushModeType flushMode) {
        super.setFlushMode(flushMode);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setLockMode(final LockModeType lockMode) {
        super.setLockMode(lockMode);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setHibernateLockMode(final LockMode lockMode) {
        super.setHibernateLockMode(lockMode);
        return this;
    }
    
    @Deprecated
    @Override
    public SqmSelectionQuery<R> setAliasSpecificLockMode(final String alias, final LockMode lockMode) {
        super.setAliasSpecificLockMode(alias, lockMode);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setLockMode(final String alias, final LockMode lockMode) {
        super.setLockMode(alias, lockMode);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setFollowOnLocking(final boolean enable) {
        this.getLockOptions().setFollowOnLocking(enable);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setFetchSize(final int fetchSize) {
        super.setFetchSize(fetchSize);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setReadOnly(final boolean readOnly) {
        super.setReadOnly(readOnly);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setCacheMode(final CacheMode cacheMode) {
        super.setCacheMode(cacheMode);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setCacheRetrieveMode(final CacheRetrieveMode cacheRetrieveMode) {
        super.setCacheRetrieveMode(cacheRetrieveMode);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setCacheStoreMode(final CacheStoreMode cacheStoreMode) {
        super.setCacheStoreMode(cacheStoreMode);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setCacheable(final boolean cacheable) {
        super.setCacheable(cacheable);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setCacheRegion(final String regionName) {
        super.setCacheRegion(regionName);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setQueryPlanCacheable(final boolean queryPlanCacheable) {
        super.setQueryPlanCacheable(queryPlanCacheable);
        return this;
    }
    
    @Override
    public boolean isQueryPlanCacheable() {
        return "<criteria>".equals(this.hql) ? (this.getQueryOptions().getQueryPlanCachingEnabled() == Boolean.TRUE) : super.isQueryPlanCacheable();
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
    public SqmSelectionQuery<R> setHibernateFlushMode(final FlushMode flushMode) {
        super.setHibernateFlushMode(flushMode);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setTimeout(final int timeout) {
        super.setTimeout(timeout);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setParameter(final String name, final Object value) {
        super.setParameter(name, value);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameter(final String name, final P value, final Class<P> javaType) {
        super.setParameter(name, value, javaType);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameter(final String name, final P value, final BindableType<P> type) {
        super.setParameter(name, value, type);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setParameter(final String name, final Instant value, final TemporalType temporalType) {
        super.setParameter(name, value, temporalType);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setParameter(final int position, final Object value) {
        super.setParameter(position, value);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameter(final int position, final P value, final Class<P> javaType) {
        super.setParameter(position, value, javaType);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameter(final int position, final P value, final BindableType<P> type) {
        super.setParameter(position, value, type);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setParameter(final int position, final Instant value, final TemporalType temporalType) {
        super.setParameter(position, value, temporalType);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameter(final QueryParameter<P> parameter, final P value) {
        super.setParameter(parameter, value);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameter(final QueryParameter<P> parameter, final P value, final Class<P> javaType) {
        super.setParameter(parameter, value, javaType);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameter(final QueryParameter<P> parameter, final P value, final BindableType<P> type) {
        super.setParameter(parameter, value, type);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameter(final Parameter<P> parameter, final P value) {
        super.setParameter(parameter, value);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setParameter(final Parameter<Calendar> param, final Calendar value, final TemporalType temporalType) {
        super.setParameter(param, value, temporalType);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setParameter(final Parameter<Date> param, final Date value, final TemporalType temporalType) {
        super.setParameter(param, value, temporalType);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setParameter(final String name, final Calendar value, final TemporalType temporalType) {
        super.setParameter(name, value, temporalType);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setParameter(final String name, final Date value, final TemporalType temporalType) {
        super.setParameter(name, value, temporalType);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setParameter(final int position, final Calendar value, final TemporalType temporalType) {
        super.setParameter(position, value, temporalType);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setParameter(final int position, final Date value, final TemporalType temporalType) {
        super.setParameter(position, value, temporalType);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setParameterList(final String name, final Collection values) {
        super.setParameterList(name, values);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameterList(final String name, final Collection<? extends P> values, final Class<P> javaType) {
        super.setParameterList(name, values, javaType);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameterList(final String name, final Collection<? extends P> values, final BindableType<P> type) {
        super.setParameterList(name, values, type);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setParameterList(final String name, final Object[] values) {
        super.setParameterList(name, values);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameterList(final String name, final P[] values, final Class<P> javaType) {
        super.setParameterList(name, values, javaType);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameterList(final String name, final P[] values, final BindableType<P> type) {
        super.setParameterList(name, values, type);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setParameterList(final int position, final Collection values) {
        super.setParameterList(position, values);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameterList(final int position, final Collection<? extends P> values, final Class<P> javaType) {
        super.setParameterList(position, values, javaType);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameterList(final int position, final Collection<? extends P> values, final BindableType<P> type) {
        super.setParameterList(position, values, type);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setParameterList(final int position, final Object[] values) {
        super.setParameterList(position, values);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameterList(final int position, final P[] values, final Class<P> javaType) {
        super.setParameterList(position, values, javaType);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameterList(final int position, final P[] values, final BindableType<P> type) {
        super.setParameterList(position, values, type);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameterList(final QueryParameter<P> parameter, final Collection<? extends P> values) {
        super.setParameterList(parameter, values);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameterList(final QueryParameter<P> parameter, final Collection<? extends P> values, final Class<P> javaType) {
        super.setParameterList(parameter, values, javaType);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameterList(final QueryParameter<P> parameter, final Collection<? extends P> values, final BindableType<P> type) {
        super.setParameterList(parameter, values, type);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameterList(final QueryParameter<P> parameter, final P[] values) {
        super.setParameterList(parameter, values);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameterList(final QueryParameter<P> parameter, final P[] values, final Class<P> javaType) {
        super.setParameterList(parameter, values, javaType);
        return this;
    }
    
    @Override
    public <P> SqmSelectionQuery<R> setParameterList(final QueryParameter<P> parameter, final P[] values, final BindableType<P> type) {
        super.setParameterList(parameter, values, type);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setProperties(final Map map) {
        super.setProperties(map);
        return this;
    }
    
    @Override
    public SqmSelectionQuery<R> setProperties(final Object bean) {
        super.setProperties(bean);
        return this;
    }
}
