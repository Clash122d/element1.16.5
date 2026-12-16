// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DelegatingQueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.SqmQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TypedQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.MutationQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ParameterMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.CommonQueryContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SelectionQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.KeyedResultList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.KeyedPage;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.query.spi.EntityGraphQueryHint;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AppliedGraph;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Page;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Query;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Order;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ResultListTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.SingleAttributeIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced.Optimizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertValuesStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.OptimizableGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.BulkInsertionCapableIdentifierGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal.QuerySplitter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.NonSelectQueryPlan;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryInterpretationCache;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.SelectQueryPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ScrollableResultsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.MutableQueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.SqlOmittingQueryOptions;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.SingleResultConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.DelegatingDomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.JpaCriteriaParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.AbstractSqmDmlStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmJpaCriteriaParameterWrapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ParameterMetadataImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.IllegalQueryOperationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.internal.NamedCriteriaQueryMementoImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.NamedSqmQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.HqlInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal.NamedHqlQueryMementoImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.TupleMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ParameterMetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmQueryImplementor;

public class QuerySqmImpl<R> extends AbstractSqmSelectionQuery<R> implements SqmQueryImplementor<R>, SqmInterpretationsKey.InterpretationsKeySource, DomainQueryExecutionContext
{
    private static final CoreMessageLogger LOG;
    private final String hql;
    private SqmStatement<R> sqm;
    private final ParameterMetadataImplementor parameterMetadata;
    private final DomainParameterXref domainParameterXref;
    private final QueryParameterBindings parameterBindings;
    private final Class<R> resultType;
    private final TupleMetadata tupleMetadata;
    
    public QuerySqmImpl(final NamedHqlQueryMementoImpl memento, final Class<R> expectedResultType, final SharedSessionContractImplementor session) {
        this(memento.getHqlString(), AbstractSqmSelectionQuery.interpretation(memento, expectedResultType, session), expectedResultType, session);
        this.applyOptions(memento);
    }
    
    public QuerySqmImpl(final NamedCriteriaQueryMementoImpl memento, final Class<R> resultType, final SharedSessionContractImplementor session) {
        this(memento.getSqmStatement(), resultType, session);
        this.applyOptions(memento);
    }
    
    public QuerySqmImpl(final String hql, final HqlInterpretation<R> hqlInterpretation, final Class<R> resultType, final SharedSessionContractImplementor session) {
        super(session);
        this.hql = hql;
        this.resultType = resultType;
        this.sqm = hqlInterpretation.getSqmStatement();
        this.parameterMetadata = hqlInterpretation.getParameterMetadata();
        this.domainParameterXref = hqlInterpretation.getDomainParameterXref();
        this.parameterBindings = this.parameterMetadata.createBindings(session.getFactory());
        if (this.sqm instanceof SqmSelectStatement) {
            hqlInterpretation.validateResultType(resultType);
        }
        else if (resultType != null) {
            throw new IllegalQueryOperationException("Result type given for a non-SELECT Query", hql, null);
        }
        this.setComment(hql);
        this.tupleMetadata = this.buildTupleMetadata(this.sqm, resultType);
    }
    
    public QuerySqmImpl(final SqmStatement<R> criteria, final Class<R> expectedResultType, final SharedSessionContractImplementor producer) {
        super(producer);
        this.hql = "<criteria>";
        if (producer.isCriteriaCopyTreeEnabled()) {
            this.sqm = criteria.copy(SqmCopyContext.simpleContext());
        }
        else {
            this.sqm = criteria;
            this.setQueryPlanCacheable(true);
        }
        this.setComment(this.hql);
        this.domainParameterXref = DomainParameterXref.from(this.sqm);
        if (!this.domainParameterXref.hasParameters()) {
            this.parameterMetadata = ParameterMetadataImpl.EMPTY;
        }
        else {
            this.parameterMetadata = new ParameterMetadataImpl(this.domainParameterXref.getQueryParameters());
        }
        this.parameterBindings = this.parameterMetadata.createBindings(producer.getFactory());
        for (final SqmParameter<?> sqmParameter : this.domainParameterXref.getParameterResolutions().getSqmParameters()) {
            if (sqmParameter instanceof SqmJpaCriteriaParameterWrapper) {
                this.bindCriteriaParameter((SqmJpaCriteriaParameterWrapper<Object>)(SqmJpaCriteriaParameterWrapper)sqmParameter);
            }
        }
        if (this.sqm instanceof SqmSelectStatement) {
            final SqmSelectStatement<R> selectStatement = (SqmSelectStatement)this.sqm;
            final SqmQueryPart<R> queryPart = selectStatement.getQueryPart();
            queryPart.validateQueryStructureAndFetchOwners();
            AbstractSqmSelectionQuery.validateCriteriaQuery(queryPart);
            selectStatement.validateResultType(expectedResultType);
        }
        else {
            if (expectedResultType != null) {
                throw new IllegalQueryOperationException("Result type given for a non-SELECT Query", this.hql, null);
            }
            ((AbstractSqmDmlStatement)this.sqm).validate(this.hql);
        }
        this.resultType = expectedResultType;
        this.tupleMetadata = this.buildTupleMetadata(criteria, expectedResultType);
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
    public String getQueryString() {
        return this.hql;
    }
    
    @Override
    public SqmStatement<R> getSqmStatement() {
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
    public QueryParameterBindings getParameterBindings() {
        return this.getQueryParameterBindings();
    }
    
    @Override
    public Class<R> getResultType() {
        return this.resultType;
    }
    
    @Override
    public Class<R> getExpectedResultType() {
        return this.resultType;
    }
    
    @Override
    public LoadQueryInfluencers getLoadQueryInfluencers() {
        return this.getSession().getLoadQueryInfluencers();
    }
    
    @Override
    protected boolean resolveJdbcParameterTypeIfNecessary() {
        return false;
    }
    
    @Override
    public Supplier<Boolean> hasMultiValuedParameterBindingsChecker() {
        return this::hasMultiValuedParameterBindings;
    }
    
    protected boolean hasMultiValuedParameterBindings() {
        return this.getQueryParameterBindings().hasAnyMultiValuedBindings() || this.getParameterMetadata().hasAnyMatching(QueryParameter::allowsMultiValuedBinding);
    }
    
    @Override
    protected void prepareForExecution() {
        this.resetCallback();
    }
    
    protected void verifySelect() {
        try {
            SqmUtil.verifyIsSelectStatement(this.getSqmStatement(), this.hql);
        }
        catch (final IllegalQueryOperationException e) {
            throw new IllegalStateException("Query executed via 'getResultList()' or 'getSingleResult()' must be a 'select' query [" + this.hql, (Throwable)e);
        }
    }
    
    @Override
    public long getResultCount() {
        this.verifySelect();
        final DelegatingDomainQueryExecutionContext context = new DelegatingDomainQueryExecutionContext(this) {
            @Override
            public QueryOptions getQueryOptions() {
                return QueryOptions.NONE;
            }
        };
        final SqmSelectStatement<?> sqmStatement = (SqmSelectStatement)this.getSqmStatement();
        return this.buildConcreteQueryPlan(sqmStatement.createCountQuery(), Long.class, null, this.getQueryOptions()).executeQuery(context, (ResultsConsumer<Long, Long>)SingleResultConsumer.instance());
    }
    
    @Override
    protected List<R> doList() {
        this.verifySelect();
        final SqmSelectStatement<?> statement = (SqmSelectStatement)this.getSqmStatement();
        final boolean containsCollectionFetches = statement.containsCollectionFetches() || AppliedGraphs.containsCollectionFetches(this.getQueryOptions());
        final boolean hasLimit = AbstractSqmSelectionQuery.hasLimit(statement, this.getQueryOptions());
        final boolean needsDistinct = this.needsDistinct(containsCollectionFetches, hasLimit, statement);
        final List<R> list = this.resolveSelectQueryPlan().performList(this.executionContextForDoList(containsCollectionFetches, hasLimit, needsDistinct));
        return needsDistinct ? this.handleDistinct(hasLimit, statement, list) : list;
    }
    
    private List<R> handleDistinct(final boolean hasLimit, final SqmSelectStatement<?> statement, final List<R> list) {
        final int first = this.first(hasLimit, statement);
        final int max = this.max(hasLimit, statement, list);
        if (first <= 0 && max == -1) {
            return list;
        }
        final int resultSize = list.size();
        if (first > resultSize) {
            return new ArrayList<R>(0);
        }
        final int toIndex = (max != -1) ? (first + max) : resultSize;
        return list.subList(first, Math.min(toIndex, resultSize));
    }
    
    protected DomainQueryExecutionContext executionContextForDoList(final boolean containsCollectionFetches, final boolean hasLimit, final boolean needsDistinct) {
        MutableQueryOptions originalQueryOptions;
        QueryOptions normalizedQueryOptions;
        if (hasLimit && containsCollectionFetches) {
            this.errorOrLogForPaginationWithCollectionFetch();
            originalQueryOptions = this.getQueryOptions();
            normalizedQueryOptions = (needsDistinct ? SqlOmittingQueryOptions.omitSqlQueryOptionsWithUniqueSemanticFilter(originalQueryOptions, true, false) : SqlOmittingQueryOptions.omitSqlQueryOptions(originalQueryOptions, true, false));
        }
        else {
            if (!needsDistinct) {
                return this;
            }
            originalQueryOptions = this.getQueryOptions();
            normalizedQueryOptions = uniqueSemanticQueryOptions(originalQueryOptions);
        }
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
    
    public static QueryOptions uniqueSemanticQueryOptions(final QueryOptions originalOptions) {
        return (originalOptions.getUniqueSemantic() == ListResultsConsumer.UniqueSemantic.FILTER) ? originalOptions : new UniqueSemanticFilterQueryOption(originalOptions);
    }
    
    @Override
    protected ScrollableResultsImplementor<R> doScroll(final ScrollMode scrollMode) {
        return this.resolveSelectQueryPlan().performScroll(scrollMode, this);
    }
    
    @Override
    public boolean isQueryPlanCacheable() {
        return "<criteria>".equals(this.hql) ? (this.getQueryOptions().getQueryPlanCachingEnabled() == Boolean.TRUE) : super.isQueryPlanCacheable();
    }
    
    private SelectQueryPlan<R> resolveSelectQueryPlan() {
        final QueryInterpretationCache.Key cacheKey = SqmInterpretationsKey.createInterpretationsKey(this);
        if (cacheKey != null) {
            return this.getSession().getFactory().getQueryEngine().getInterpretationCache().resolveSelectQueryPlan(cacheKey, this::buildSelectQueryPlan);
        }
        return this.buildSelectQueryPlan();
    }
    
    @Override
    public int executeUpdate() {
        this.verifyUpdate();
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
    
    protected void verifyUpdate() {
        try {
            SqmUtil.verifyIsNonSelectStatement(this.getSqmStatement(), this.hql);
        }
        catch (final IllegalQueryOperationException e) {
            throw new IllegalStateException("Query executed via 'executeUpdate()' must be an 'insert', 'update', or 'delete' statement [" + this.hql, (Throwable)e);
        }
    }
    
    protected int doExecuteUpdate() {
        try {
            return this.resolveNonSelectQueryPlan().executeUpdate(this);
        }
        finally {
            this.domainParameterXref.clearExpansions();
        }
    }
    
    private NonSelectQueryPlan resolveNonSelectQueryPlan() {
        NonSelectQueryPlan queryPlan = null;
        final QueryInterpretationCache.Key cacheKey = SqmInterpretationsKey.generateNonSelectKey(this);
        final QueryInterpretationCache interpretationCache = this.getSessionFactory().getQueryEngine().getInterpretationCache();
        if (cacheKey != null) {
            queryPlan = interpretationCache.getNonSelectQueryPlan(cacheKey);
        }
        if (queryPlan == null) {
            queryPlan = this.buildNonSelectQueryPlan();
            if (cacheKey != null) {
                interpretationCache.cacheNonSelectQueryPlan(cacheKey, queryPlan);
            }
        }
        return queryPlan;
    }
    
    private NonSelectQueryPlan buildNonSelectQueryPlan() {
        if (this.getSqmStatement() instanceof SqmDeleteStatement) {
            return this.buildDeleteQueryPlan();
        }
        if (this.getSqmStatement() instanceof SqmUpdateStatement) {
            return this.buildUpdateQueryPlan();
        }
        if (this.getSqmStatement() instanceof SqmInsertStatement) {
            return this.buildInsertQueryPlan();
        }
        throw new UnsupportedOperationException("Query#executeUpdate for Statements of type [" + this.getSqmStatement() + "] not supported");
    }
    
    private NonSelectQueryPlan buildDeleteQueryPlan() {
        final SqmDeleteStatement<R>[] concreteSqmStatements = QuerySplitter.split((SqmDeleteStatement<R>)(SqmDeleteStatement)this.getSqmStatement());
        return (concreteSqmStatements.length > 1) ? this.buildAggregatedDeleteQueryPlan(concreteSqmStatements) : this.buildConcreteDeleteQueryPlan(concreteSqmStatements[0]);
    }
    
    private NonSelectQueryPlan buildConcreteDeleteQueryPlan(final SqmDeleteStatement<?> sqmDelete) {
        final EntityDomainType<?> entityDomainType = sqmDelete.getTarget().getModel();
        final String entityNameToDelete = entityDomainType.getHibernateEntityName();
        final EntityPersister persister = this.getSessionFactory().getMappingMetamodel().getEntityDescriptor(entityNameToDelete);
        final SqmMultiTableMutationStrategy multiTableStrategy = persister.getSqmMultiTableMutationStrategy();
        if (multiTableStrategy != null) {
            return new MultiTableDeleteQueryPlan(sqmDelete, this.domainParameterXref, multiTableStrategy);
        }
        return new SimpleDeleteQueryPlan(persister, sqmDelete, this.domainParameterXref);
    }
    
    private NonSelectQueryPlan buildAggregatedDeleteQueryPlan(final SqmDeleteStatement<?>[] concreteSqmStatements) {
        final NonSelectQueryPlan[] aggregatedQueryPlans = new NonSelectQueryPlan[concreteSqmStatements.length];
        for (int i = 0, x = concreteSqmStatements.length; i < x; ++i) {
            aggregatedQueryPlans[i] = this.buildConcreteDeleteQueryPlan(concreteSqmStatements[i]);
        }
        return new AggregatedNonSelectQueryPlanImpl(aggregatedQueryPlans);
    }
    
    private NonSelectQueryPlan buildUpdateQueryPlan() {
        final SqmUpdateStatement<R> sqmUpdate = (SqmUpdateStatement)this.getSqmStatement();
        final String entityNameToUpdate = sqmUpdate.getTarget().getModel().getHibernateEntityName();
        final EntityPersister persister = this.getSessionFactory().getMappingMetamodel().getEntityDescriptor(entityNameToUpdate);
        final SqmMultiTableMutationStrategy multiTableStrategy = persister.getSqmMultiTableMutationStrategy();
        return (multiTableStrategy == null) ? new SimpleUpdateQueryPlan(sqmUpdate, this.domainParameterXref) : new MultiTableUpdateQueryPlan(sqmUpdate, this.domainParameterXref, multiTableStrategy);
    }
    
    private NonSelectQueryPlan buildInsertQueryPlan() {
        final SqmInsertStatement<R> sqmInsert = (SqmInsertStatement)this.getSqmStatement();
        final String entityNameToInsert = sqmInsert.getTarget().getModel().getHibernateEntityName();
        final AbstractEntityPersister persister = (AbstractEntityPersister)this.getSessionFactory().getMappingMetamodel().getEntityDescriptor(entityNameToInsert);
        boolean useMultiTableInsert = persister.isMultiTable();
        if (!useMultiTableInsert && !this.isSimpleValuesInsert(sqmInsert, persister)) {
            final Generator identifierGenerator = persister.getGenerator();
            if (identifierGenerator instanceof BulkInsertionCapableIdentifierGenerator && identifierGenerator instanceof OptimizableGenerator) {
                final Optimizer optimizer = ((OptimizableGenerator)identifierGenerator).getOptimizer();
                if (optimizer != null && optimizer.getIncrementSize() > 1) {
                    useMultiTableInsert = !this.hasIdentifierAssigned(sqmInsert, persister);
                }
            }
        }
        if (useMultiTableInsert) {
            return new MultiTableInsertQueryPlan(sqmInsert, this.domainParameterXref, persister.getSqmMultiTableInsertStrategy());
        }
        if (sqmInsert instanceof SqmInsertValuesStatement && ((SqmInsertValuesStatement)sqmInsert).getValuesList().size() != 1 && !this.getSessionFactory().getJdbcServices().getDialect().supportsValuesListForInsert()) {
            final SqmInsertValuesStatement<R> insertValues = (SqmInsertValuesStatement)sqmInsert;
            final List<SqmValues> valuesList = insertValues.getValuesList();
            final NonSelectQueryPlan[] planParts = new NonSelectQueryPlan[valuesList.size()];
            for (int i = 0; i < valuesList.size(); ++i) {
                final SqmInsertValuesStatement<?> subInsert = insertValues.copyWithoutValues(SqmCopyContext.simpleContext());
                subInsert.values(valuesList.get(i));
                planParts[i] = new SimpleInsertQueryPlan(subInsert, this.domainParameterXref);
            }
            return new AggregatedNonSelectQueryPlanImpl(planParts);
        }
        return new SimpleInsertQueryPlan(sqmInsert, this.domainParameterXref);
    }
    
    protected boolean hasIdentifierAssigned(final SqmInsertStatement<?> sqmInsert, final EntityPersister entityDescriptor) {
        final EntityIdentifierMapping identifierMapping = entityDescriptor.getIdentifierMapping();
        final String partName = (identifierMapping instanceof SingleAttributeIdentifierMapping) ? identifierMapping.getAttributeName() : "{id}";
        for (final SqmPath<?> insertionTargetPath : sqmInsert.getInsertionTargetPaths()) {
            final SqmPath<?> lhs = insertionTargetPath.getLhs();
            if (!(lhs instanceof SqmRoot)) {
                continue;
            }
            final SqmPathSource<?> referencedPathSource = insertionTargetPath.getReferencedPathSource();
            if (referencedPathSource.getPathName().equals(partName)) {
                return true;
            }
        }
        return false;
    }
    
    protected boolean isSimpleValuesInsert(final SqmInsertStatement<?> sqmInsert, final EntityPersister entityDescriptor) {
        return sqmInsert instanceof SqmInsertValuesStatement && entityDescriptor.getSqmMultiTableMutationStrategy() == null;
    }
    
    @Override
    public SqmQueryImplementor<R> addQueryHint(final String hint) {
        this.getQueryOptions().addDatabaseHint(hint);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setLockOptions(final LockOptions lockOptions) {
        this.getQueryOptions().getLockOptions().overlay(lockOptions);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setLockMode(final String alias, final LockMode lockMode) {
        super.setLockMode(alias, lockMode);
        return this;
    }
    
    @Override
    public <T> SqmQueryImplementor<T> setTupleTransformer(final TupleTransformer<T> transformer) {
        this.applyTupleTransformer(transformer);
        return (SqmQueryImplementor<T>)this;
    }
    
    @Override
    public SqmQueryImplementor<R> setResultListTransformer(final ResultListTransformer<R> transformer) {
        this.applyResultListTransformer(transformer);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setMaxResults(final int maxResult) {
        this.applyMaxResults(maxResult);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setFirstResult(final int startPosition) {
        this.applyFirstResult(startPosition);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setHibernateFlushMode(final FlushMode flushMode) {
        super.setHibernateFlushMode(flushMode);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setFlushMode(final FlushModeType flushMode) {
        this.applyJpaFlushMode(flushMode);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setLockMode(final LockModeType lockMode) {
        if (lockMode != LockModeType.NONE) {
            this.verifySelect();
        }
        this.getSession().checkOpen(false);
        this.getQueryOptions().getLockOptions().setLockMode(LockMode.fromJpaLockMode(lockMode));
        return this;
    }
    
    @Override
    public LockModeType getLockMode() {
        this.verifySelect();
        this.getSession().checkOpen(false);
        return this.getLockOptions().getLockMode().toJpaLockMode();
    }
    
    @Override
    public FlushModeType getFlushMode() {
        return this.getJpaFlushMode();
    }
    
    @Override
    public Query<R> setOrder(final Order<? super R> order) {
        super.setOrder(order);
        return this;
    }
    
    @Override
    public Query<R> setOrder(final List<Order<? super R>> orders) {
        super.setOrder(orders);
        return this;
    }
    
    @Override
    public Query<R> setPage(final Page page) {
        super.setPage(page);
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
    public SqmQueryImplementor<R> setHint(final String hintName, final Object value) {
        this.applyHint(hintName, value);
        return this;
    }
    
    @Override
    public Query<R> setEntityGraph(final EntityGraph<R> graph, final GraphSemantic semantic) {
        super.setEntityGraph(graph, semantic);
        return this;
    }
    
    @Override
    public Query<R> enableFetchProfile(final String profileName) {
        super.enableFetchProfile(profileName);
        return this;
    }
    
    @Override
    public Query<R> disableFetchProfile(final String profileName) {
        super.disableFetchProfile(profileName);
        return this;
    }
    
    @Override
    protected void applyLockTimeoutHint(final Integer timeout) {
        if (SqmUtil.isSelect(this.sqm)) {
            super.applyLockTimeoutHint(timeout);
        }
    }
    
    @Override
    protected void applyLockTimeoutHint(final int timeout) {
        if (SqmUtil.isSelect(this.sqm)) {
            super.applyLockTimeoutHint(timeout);
        }
    }
    
    @Override
    protected void applyHibernateLockMode(final LockMode value) {
        if (SqmUtil.isSelect(this.sqm)) {
            super.applyHibernateLockMode(value);
        }
    }
    
    @Override
    protected void applyLockModeType(final LockModeType value) {
        if (SqmUtil.isSelect(this.sqm)) {
            super.applyLockModeType(value);
        }
    }
    
    @Override
    protected void applyAliasSpecificLockModeHint(final String hintName, final Object value) {
        if (SqmUtil.isSelect(this.sqm)) {
            super.applyAliasSpecificLockModeHint(hintName, value);
        }
    }
    
    @Override
    protected void applyFollowOnLockingHint(final Boolean followOnLocking) {
        if (SqmUtil.isSelect(this.sqm)) {
            super.applyFollowOnLockingHint(followOnLocking);
        }
    }
    
    @Override
    public SqmQueryImplementor<R> applyGraph(final RootGraph graph, final GraphSemantic semantic) {
        this.getQueryOptions().applyGraph((RootGraphImplementor<?>)graph, semantic);
        return this;
    }
    
    @Override
    public NamedQueryMemento toMemento(final String name) {
        if ("<criteria>".equals(this.getQueryString())) {
            SqmStatement<R> sqmStatement;
            if (!this.getSession().isCriteriaCopyTreeEnabled()) {
                sqmStatement = this.getSqmStatement().copy(SqmCopyContext.simpleContext());
            }
            else {
                sqmStatement = this.getSqmStatement();
            }
            return new NamedCriteriaQueryMementoImpl(name, this.getResultType(), sqmStatement, this.getQueryOptions().getLimit().getFirstRow(), this.getQueryOptions().getLimit().getMaxRows(), this.isCacheable(), this.getCacheRegion(), this.getCacheMode(), this.getHibernateFlushMode(), this.isReadOnly(), this.getLockOptions(), this.getTimeout(), this.getFetchSize(), this.getComment(), Collections.emptyMap(), this.getHints());
        }
        return new NamedHqlQueryMementoImpl(name, this.getResultType(), this.getQueryString(), this.getQueryOptions().getLimit().getFirstRow(), this.getQueryOptions().getLimit().getMaxRows(), this.isCacheable(), this.getCacheRegion(), this.getCacheMode(), this.getHibernateFlushMode(), this.isReadOnly(), this.getLockOptions(), this.getTimeout(), this.getFetchSize(), this.getComment(), Collections.emptyMap(), this.getHints());
    }
    
    @Override
    public <T> T unwrap(final Class<T> cls) {
        if (cls.isInstance(this)) {
            return (T)this;
        }
        if (cls.isInstance(this.parameterMetadata)) {
            return (T)this.parameterMetadata;
        }
        if (cls.isInstance(this.parameterBindings)) {
            return (T)this.parameterBindings;
        }
        if (cls.isInstance(this.sqm)) {
            return (T)this.sqm;
        }
        if (cls.isInstance(this.getQueryOptions())) {
            return (T)this.getQueryOptions();
        }
        if (cls.isInstance(this.getQueryOptions().getAppliedGraph())) {
            return (T)this.getQueryOptions().getAppliedGraph();
        }
        if (EntityGraphQueryHint.class.isAssignableFrom(cls)) {
            return (T)new EntityGraphQueryHint(this.getQueryOptions().getAppliedGraph());
        }
        throw new PersistenceException("Unrecognized unwrap type [" + cls.getName());
    }
    
    @Override
    public SqmQueryImplementor<R> setComment(final String comment) {
        super.setComment(comment);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setCacheMode(final CacheMode cacheMode) {
        super.setCacheMode(cacheMode);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setCacheRetrieveMode(final CacheRetrieveMode cacheRetrieveMode) {
        super.setCacheRetrieveMode(cacheRetrieveMode);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setCacheStoreMode(final CacheStoreMode cacheStoreMode) {
        super.setCacheStoreMode(cacheStoreMode);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setCacheable(final boolean cacheable) {
        super.setCacheable(cacheable);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setCacheRegion(final String cacheRegion) {
        super.setCacheRegion(cacheRegion);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setQueryPlanCacheable(final boolean queryPlanCacheable) {
        super.setQueryPlanCacheable(queryPlanCacheable);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setTimeout(final int timeout) {
        super.setTimeout(timeout);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setFetchSize(final int fetchSize) {
        super.setFetchSize(fetchSize);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setReadOnly(final boolean readOnly) {
        super.setReadOnly(readOnly);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setProperties(final Object bean) {
        super.setProperties(bean);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setProperties(final Map bean) {
        super.setProperties(bean);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setParameter(final String name, final Object value) {
        super.setParameter(name, value);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameter(final String name, final P value, final Class<P> javaType) {
        super.setParameter(name, value, javaType);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameter(final String name, final P value, final BindableType<P> type) {
        super.setParameter(name, value, type);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setParameter(final String name, final Instant value, final TemporalType temporalType) {
        super.setParameter(name, value, temporalType);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setParameter(final int position, final Object value) {
        super.setParameter(position, value);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameter(final int position, final P value, final Class<P> javaType) {
        super.setParameter(position, value, javaType);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameter(final int position, final P value, final BindableType<P> type) {
        super.setParameter(position, value, type);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setParameter(final int position, final Instant value, final TemporalType temporalType) {
        super.setParameter(position, value, temporalType);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameter(final QueryParameter<P> parameter, final P value) {
        super.setParameter(parameter, value);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameter(final QueryParameter<P> parameter, final P value, final Class<P> javaType) {
        super.setParameter(parameter, value, javaType);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameter(final QueryParameter<P> parameter, final P value, final BindableType<P> type) {
        super.setParameter(parameter, value, type);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameter(final Parameter<P> parameter, final P value) {
        super.setParameter(parameter, value);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setParameter(final Parameter<Calendar> param, final Calendar value, final TemporalType temporalType) {
        super.setParameter(param, value, temporalType);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setParameter(final Parameter<Date> param, final Date value, final TemporalType temporalType) {
        super.setParameter(param, value, temporalType);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setParameter(final String name, final Calendar value, final TemporalType temporalType) {
        super.setParameter(name, value, temporalType);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setParameter(final String name, final Date value, final TemporalType temporalType) {
        super.setParameter(name, value, temporalType);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setParameter(final int position, final Calendar value, final TemporalType temporalType) {
        super.setParameter(position, value, temporalType);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setParameter(final int position, final Date value, final TemporalType temporalType) {
        super.setParameter(position, value, temporalType);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setParameterList(final String name, final Collection values) {
        super.setParameterList(name, values);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameterList(final String name, final Collection<? extends P> values, final Class<P> javaType) {
        super.setParameterList(name, values, javaType);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameterList(final String name, final Collection<? extends P> values, final BindableType<P> type) {
        super.setParameterList(name, values, type);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setParameterList(final String name, final Object[] values) {
        super.setParameterList(name, values);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameterList(final String name, final P[] values, final Class<P> javaType) {
        super.setParameterList(name, values, javaType);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameterList(final String name, final P[] values, final BindableType<P> type) {
        super.setParameterList(name, values, type);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setParameterList(final int position, final Collection values) {
        super.setParameterList(position, values);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameterList(final int position, final Collection<? extends P> values, final Class<P> javaType) {
        super.setParameterList(position, values, javaType);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameterList(final int position, final Collection<? extends P> values, final BindableType<P> type) {
        super.setParameterList(position, values, type);
        return this;
    }
    
    @Override
    public SqmQueryImplementor<R> setParameterList(final int position, final Object[] values) {
        super.setParameterList(position, values);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameterList(final int position, final P[] values, final Class<P> javaType) {
        super.setParameterList(position, values, javaType);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameterList(final int position, final P[] values, final BindableType<P> type) {
        super.setParameterList(position, values, type);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final Collection<? extends P> values) {
        super.setParameterList(parameter, values);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final Collection<? extends P> values, final Class<P> javaType) {
        super.setParameterList(parameter, values, javaType);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final Collection<? extends P> values, final BindableType<P> type) {
        super.setParameterList(parameter, values, type);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final P[] values) {
        super.setParameterList(parameter, values);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final P[] values, final Class<P> javaType) {
        super.setParameterList(parameter, values, javaType);
        return this;
    }
    
    @Override
    public <P> SqmQueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final P[] values, final BindableType<P> type) {
        super.setParameterList(parameter, values, type);
        return this;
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
        LOG = CoreLogging.messageLogger(QuerySqmImpl.class);
    }
    
    private static class UniqueSemanticFilterQueryOption extends DelegatingQueryOptions
    {
        private UniqueSemanticFilterQueryOption(final QueryOptions queryOptions) {
            super(queryOptions);
        }
        
        @Override
        public ListResultsConsumer.UniqueSemantic getUniqueSemantic() {
            return ListResultsConsumer.UniqueSemantic.FILTER;
        }
    }
}
