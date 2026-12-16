// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmTranslation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmParameterMappingModelResolutionAccess;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.EmptyScrollableResults;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerTupleTransformerAdapter;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmDynamicInstantiation;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryTypeMismatchException;
import ru.elementcraft.commons.__libraries__.org.hibernate.InstantiationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerCheckingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerConstructorImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerMapImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerJpaTupleImpl;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Tuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerListImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerArrayImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerSingularReturnImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.SqmParameterInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcSelectExecutor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SubselectFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.TupleMetadata;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ScrollableResultsImplementor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.SelectQueryPlan;

public class ConcreteSqmSelectQueryPlan<R> implements SelectQueryPlan<R>
{
    private final SqmSelectStatement<?> sqm;
    private final DomainParameterXref domainParameterXref;
    private final RowTransformer<R> rowTransformer;
    private final SqmInterpreter<Object, ResultsConsumer<?, R>> executeQueryInterpreter;
    private final SqmInterpreter<List<R>, Void> listInterpreter;
    private final SqmInterpreter<ScrollableResultsImplementor<R>, ScrollMode> scrollInterpreter;
    private volatile CacheableSqmInterpretation cacheableSqmInterpretation;
    private static final Map<Class<?>, Class<?>> WRAPPERS;
    
    public ConcreteSqmSelectQueryPlan(final SqmSelectStatement<?> sqm, final String hql, final DomainParameterXref domainParameterXref, final Class<R> resultType, final TupleMetadata tupleMetadata, final QueryOptions queryOptions) {
        this.sqm = sqm;
        this.domainParameterXref = domainParameterXref;
        this.rowTransformer = determineRowTransformer(sqm, resultType, tupleMetadata, queryOptions);
        ListResultsConsumer.UniqueSemantic uniqueSemantic;
        if (sqm.producesUniqueResults() && !AppliedGraphs.containsCollectionFetches(queryOptions)) {
            uniqueSemantic = ListResultsConsumer.UniqueSemantic.NONE;
        }
        else {
            uniqueSemantic = ListResultsConsumer.UniqueSemantic.ALLOW;
        }
        this.executeQueryInterpreter = (SqmInterpreter<Object, ResultsConsumer<?, R>>)((resultsConsumer, executionContext, sqmInterpretation, jdbcParameterBindings) -> {
            final SharedSessionContractImplementor session = executionContext.getSession();
            final JdbcOperationQuerySelect jdbcSelect = sqmInterpretation.getJdbcSelect();
            try {
                final SubselectFetch.RegistrationHandler subSelectFetchKeyHandler = SubselectFetch.createRegistrationHandler(session.getPersistenceContext().getBatchFetchQueue(), sqmInterpretation.selectStatement, JdbcParametersList.empty(), jdbcParameterBindings);
                session.autoFlushIfRequired(jdbcSelect.getAffectedTableNames(), true);
                final Expression fetchExpression = sqmInterpretation.selectStatement.getQueryPart().getFetchClauseExpression();
                final int resultCountEstimate = (fetchExpression != null) ? interpretIntExpression(fetchExpression, jdbcParameterBindings) : -1;
                return session.getFactory().getJdbcServices().getJdbcSelectExecutor().executeQuery(jdbcSelect, jdbcParameterBindings, listInterpreterExecutionContext(hql, executionContext, jdbcSelect, subSelectFetchKeyHandler), this.rowTransformer, null, resultCountEstimate, (ResultsConsumer<Object, R>)resultsConsumer);
            }
            finally {
                domainParameterXref.clearExpansions();
            }
        });
        this.listInterpreter = (SqmInterpreter<List<R>, Void>)((unused, executionContext, sqmInterpretation, jdbcParameterBindings) -> {
            final SharedSessionContractImplementor session2 = executionContext.getSession();
            final JdbcOperationQuerySelect jdbcSelect2 = sqmInterpretation.getJdbcSelect();
            try {
                final SubselectFetch.RegistrationHandler subSelectFetchKeyHandler2 = SubselectFetch.createRegistrationHandler(session2.getPersistenceContext().getBatchFetchQueue(), sqmInterpretation.selectStatement, JdbcParametersList.empty(), jdbcParameterBindings);
                session2.autoFlushIfRequired(jdbcSelect2.getAffectedTableNames(), true);
                final Expression fetchExpression2 = sqmInterpretation.selectStatement.getQueryPart().getFetchClauseExpression();
                final int resultCountEstimate2 = (fetchExpression2 != null) ? interpretIntExpression(fetchExpression2, jdbcParameterBindings) : -1;
                return session2.getFactory().getJdbcServices().getJdbcSelectExecutor().list(jdbcSelect2, jdbcParameterBindings, listInterpreterExecutionContext(hql, executionContext, jdbcSelect2, subSelectFetchKeyHandler2), this.rowTransformer, executionContext.getResultType(), uniqueSemantic, resultCountEstimate2);
            }
            finally {
                domainParameterXref.clearExpansions();
            }
        });
        this.scrollInterpreter = (SqmInterpreter<ScrollableResultsImplementor<R>, ScrollMode>)((scrollMode, executionContext, sqmInterpretation, jdbcParameterBindings) -> {
            final SharedSessionContractImplementor session3 = executionContext.getSession();
            final JdbcOperationQuerySelect jdbcSelect3 = sqmInterpretation.getJdbcSelect();
            try {
                final JdbcSelectExecutor jdbcSelectExecutor = session3.getFactory().getJdbcServices().getJdbcSelectExecutor();
                session3.autoFlushIfRequired(jdbcSelect3.getAffectedTableNames(), true);
                final Expression fetchExpression3 = sqmInterpretation.selectStatement.getQueryPart().getFetchClauseExpression();
                final int resultCountEstimate3 = (fetchExpression3 != null) ? interpretIntExpression(fetchExpression3, jdbcParameterBindings) : -1;
                return jdbcSelectExecutor.scroll(jdbcSelect3, scrollMode, jdbcParameterBindings, new SqmJdbcExecutionContextAdapter(executionContext, jdbcSelect3), this.rowTransformer, resultCountEstimate3);
            }
            finally {
                domainParameterXref.clearExpansions();
            }
        });
    }
    
    protected static SqmJdbcExecutionContextAdapter listInterpreterExecutionContext(final String hql, final DomainQueryExecutionContext executionContext, final JdbcOperationQuerySelect jdbcSelect, final SubselectFetch.RegistrationHandler subSelectFetchKeyHandler) {
        return new MySqmJdbcExecutionContextAdapter(executionContext, jdbcSelect, subSelectFetchKeyHandler, hql);
    }
    
    protected static int interpretIntExpression(final Expression expression, final JdbcParameterBindings jdbcParameterBindings) {
        if (expression instanceof Literal) {
            return ((Number)((Literal)expression).getLiteralValue()).intValue();
        }
        if (expression instanceof JdbcParameter) {
            return (int)jdbcParameterBindings.getBinding((JdbcParameter)expression).getBindValue();
        }
        if (expression instanceof SqmParameterInterpretation) {
            return (int)jdbcParameterBindings.getBinding((JdbcParameter)((SqmParameterInterpretation)expression).getResolvedExpression()).getBindValue();
        }
        return -1;
    }
    
    private static List<SqmSelection<?>> selections(final SqmSelectStatement<?> sqm) {
        return sqm.getQueryPart().getFirstQuerySpec().getSelectClause().getSelections();
    }
    
    protected static <T> RowTransformer<T> determineRowTransformer(final SqmSelectStatement<?> sqm, final Class<T> resultClass, final TupleMetadata tupleMetadata, final QueryOptions queryOptions) {
        if (queryOptions.getTupleTransformer() != null) {
            return makeRowTransformerTupleTransformerAdapter(sqm, queryOptions);
        }
        if (resultClass == null || resultClass == Object.class) {
            return RowTransformerStandardImpl.instance();
        }
        final Class<T> resultType = (Class<T>)ConcreteSqmSelectQueryPlan.WRAPPERS.getOrDefault(resultClass, resultClass);
        final List<SqmSelection<?>> selections = selections(sqm);
        if (selections == null) {
            throw new AssertionFailure("No selections");
        }
        switch (selections.size()) {
            case 0: {
                throw new AssertionFailure("No selections");
            }
            case 1: {
                final SqmSelection<?> selection = selections.get(0);
                if (SqmUtil.isSelectionAssignableToResultType(selection, resultType)) {
                    return RowTransformerSingularReturnImpl.instance();
                }
                if (resultType.isArray()) {
                    return (RowTransformer<T>)RowTransformerArrayImpl.instance();
                }
                if (List.class.equals(resultType)) {
                    return (RowTransformer<T>)RowTransformerListImpl.instance();
                }
                if (Tuple.class.equals(resultType)) {
                    return (RowTransformer<T>)new RowTransformerJpaTupleImpl(tupleMetadata);
                }
                if (Map.class.equals(resultType)) {
                    return (RowTransformer<T>)new RowTransformerMapImpl(tupleMetadata);
                }
                if (ReflectHelper.isClass(resultType)) {
                    try {
                        return new RowTransformerConstructorImpl<T>(resultType, tupleMetadata);
                    }
                    catch (final InstantiationException ie) {
                        return new RowTransformerCheckingImpl<T>(resultType);
                    }
                }
                return new RowTransformerCheckingImpl<T>(resultType);
            }
            default: {
                if (resultType.isArray()) {
                    return (RowTransformer<T>)RowTransformerArrayImpl.instance();
                }
                if (List.class.equals(resultType)) {
                    return (RowTransformer<T>)RowTransformerListImpl.instance();
                }
                if (Tuple.class.equals(resultType)) {
                    return (RowTransformer<T>)new RowTransformerJpaTupleImpl(tupleMetadata);
                }
                if (Map.class.equals(resultType)) {
                    return (RowTransformer<T>)new RowTransformerMapImpl(tupleMetadata);
                }
                if (ReflectHelper.isClass(resultType)) {
                    return new RowTransformerConstructorImpl<T>(resultType, tupleMetadata);
                }
                throw new QueryTypeMismatchException("Result type '" + resultType.getSimpleName() + "' cannot be used to package the selected expressions");
            }
        }
    }
    
    private static <T> RowTransformer<T> makeRowTransformerTupleTransformerAdapter(final SqmSelectStatement<?> sqm, final QueryOptions queryOptions) {
        final List<String> aliases = new ArrayList<String>();
        for (final SqmSelection<?> sqmSelection : sqm.getQuerySpec().getSelectClause().getSelections()) {
            if (sqmSelection.getSelectableNode() instanceof SqmDynamicInstantiation) {
                aliases.add(sqmSelection.getAlias());
            }
            else {
                sqmSelection.getSelectableNode().visitSubSelectableNodes(subSelection -> aliases.add(subSelection.getAlias()));
            }
        }
        final TupleTransformer<T> tupleTransformer = (TupleTransformer<T>)queryOptions.getTupleTransformer();
        return new RowTransformerTupleTransformerAdapter<T>(ArrayHelper.toStringArray(aliases), tupleTransformer);
    }
    
    @Override
    public <T> T executeQuery(final DomainQueryExecutionContext executionContext, final ResultsConsumer<T, R> resultsConsumer) {
        return this.withCacheableSqmInterpretation(executionContext, resultsConsumer, (SqmInterpreter<T, ResultsConsumer<T, R>>)this.executeQueryInterpreter);
    }
    
    @Override
    public List<R> performList(final DomainQueryExecutionContext executionContext) {
        if (executionContext.getQueryOptions().getEffectiveLimit().getMaxRowsJpa() == 0) {
            return Collections.emptyList();
        }
        return this.withCacheableSqmInterpretation(executionContext, null, this.listInterpreter);
    }
    
    @Override
    public ScrollableResultsImplementor<R> performScroll(final ScrollMode scrollMode, final DomainQueryExecutionContext executionContext) {
        if (executionContext.getQueryOptions().getEffectiveLimit().getMaxRowsJpa() == 0) {
            return EmptyScrollableResults.INSTANCE;
        }
        return this.withCacheableSqmInterpretation(executionContext, scrollMode, this.scrollInterpreter);
    }
    
    private <T, X> T withCacheableSqmInterpretation(final DomainQueryExecutionContext executionContext, final X context, final SqmInterpreter<T, X> interpreter) {
        CacheableSqmInterpretation localCopy = this.cacheableSqmInterpretation;
        JdbcParameterBindings jdbcParameterBindings = null;
        executionContext.getSession().autoPreFlush();
        if (localCopy == null) {
            synchronized (this) {
                localCopy = this.cacheableSqmInterpretation;
                if (localCopy == null) {
                    localCopy = buildCacheableSqmInterpretation(this.sqm, this.domainParameterXref, executionContext);
                    jdbcParameterBindings = localCopy.firstParameterBindings;
                    localCopy.firstParameterBindings = null;
                    this.cacheableSqmInterpretation = localCopy;
                }
                else {
                    if (localCopy.jdbcSelect.dependsOnParameterBindings()) {
                        jdbcParameterBindings = this.createJdbcParameterBindings(localCopy, executionContext);
                    }
                    if (!localCopy.jdbcSelect.isCompatibleWith(jdbcParameterBindings, executionContext.getQueryOptions())) {
                        localCopy = buildCacheableSqmInterpretation(this.sqm, this.domainParameterXref, executionContext);
                        jdbcParameterBindings = localCopy.firstParameterBindings;
                        localCopy.firstParameterBindings = null;
                        this.cacheableSqmInterpretation = localCopy;
                    }
                }
            }
        }
        else {
            if (localCopy.jdbcSelect.dependsOnParameterBindings()) {
                jdbcParameterBindings = this.createJdbcParameterBindings(localCopy, executionContext);
            }
            if (!localCopy.jdbcSelect.isCompatibleWith(jdbcParameterBindings, executionContext.getQueryOptions())) {
                localCopy = buildCacheableSqmInterpretation(this.sqm, this.domainParameterXref, executionContext);
                jdbcParameterBindings = localCopy.firstParameterBindings;
                localCopy.firstParameterBindings = null;
                this.cacheableSqmInterpretation = localCopy;
            }
        }
        if (jdbcParameterBindings == null) {
            jdbcParameterBindings = this.createJdbcParameterBindings(localCopy, executionContext);
        }
        return interpreter.interpret(context, executionContext, localCopy, jdbcParameterBindings);
    }
    
    private JdbcParameterBindings createJdbcParameterBindings(final CacheableSqmInterpretation sqmInterpretation, final DomainQueryExecutionContext executionContext) {
        final SharedSessionContractImplementor session = executionContext.getSession();
        final QueryParameterBindings queryParameterBindings = executionContext.getQueryParameterBindings();
        final DomainParameterXref domainParameterXref = this.domainParameterXref;
        final Map<QueryParameterImplementor<?>, Map<SqmParameter<?>, List<JdbcParametersList>>> jdbcParamsXref = sqmInterpretation.getJdbcParamsXref();
        final MappingMetamodelImplementor mappingMetamodel = session.getFactory().getRuntimeMetamodels().getMappingMetamodel();
        final FromClauseAccess tableGroupAccess = sqmInterpretation.getTableGroupAccess();
        Objects.requireNonNull(tableGroupAccess);
        return SqmUtil.createJdbcParameterBindings(queryParameterBindings, domainParameterXref, jdbcParamsXref, mappingMetamodel, tableGroupAccess::findTableGroup, new SqmParameterMappingModelResolutionAccess() {
            @Override
            public <T> MappingModelExpressible<T> getResolvedMappingModelType(final SqmParameter<T> parameter) {
                return (MappingModelExpressible)sqmInterpretation.getSqmParameterMappingModelTypes().get(parameter);
            }
        }, session);
    }
    
    private static CacheableSqmInterpretation buildCacheableSqmInterpretation(final SqmSelectStatement<?> sqm, final DomainParameterXref domainParameterXref, final DomainQueryExecutionContext executionContext) {
        final SharedSessionContractImplementor session = executionContext.getSession();
        final SessionFactoryImplementor sessionFactory = session.getFactory();
        final SqmTranslation<SelectStatement> sqmInterpretation = sessionFactory.getQueryEngine().getSqmTranslatorFactory().createSelectTranslator(sqm, executionContext.getQueryOptions(), domainParameterXref, executionContext.getQueryParameterBindings(), executionContext.getSession().getLoadQueryInfluencers(), sessionFactory, true).translate();
        final FromClauseAccess tableGroupAccess = sqmInterpretation.getFromClauseAccess();
        final SqlAstTranslator<JdbcOperationQuerySelect> selectTranslator = sessionFactory.getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory().buildSelectTranslator(sessionFactory, sqmInterpretation.getSqlAst());
        final SqmTranslation<SelectStatement> obj = sqmInterpretation;
        Objects.requireNonNull(obj);
        final Map<QueryParameterImplementor<?>, Map<SqmParameter<?>, List<JdbcParametersList>>> jdbcParamsXref = SqmUtil.generateJdbcParamsXref(domainParameterXref, obj::getJdbcParamsBySqmParam);
        final QueryParameterBindings queryParameterBindings = executionContext.getQueryParameterBindings();
        final Map<QueryParameterImplementor<?>, Map<SqmParameter<?>, List<JdbcParametersList>>> jdbcParamXref = jdbcParamsXref;
        final MappingMetamodelImplementor mappingMetamodel = session.getFactory().getRuntimeMetamodels().getMappingMetamodel();
        final FromClauseAccess obj2 = tableGroupAccess;
        Objects.requireNonNull(obj2);
        final JdbcParameterBindings jdbcParameterBindings = SqmUtil.createJdbcParameterBindings(queryParameterBindings, domainParameterXref, jdbcParamXref, mappingMetamodel, obj2::findTableGroup, new SqmParameterMappingModelResolutionAccess() {
            @Override
            public <T> MappingModelExpressible<T> getResolvedMappingModelType(final SqmParameter<T> parameter) {
                return (MappingModelExpressible)sqmInterpretation.getSqmParameterMappingModelTypeResolutions().get(parameter);
            }
        }, session);
        return new CacheableSqmInterpretation(sqmInterpretation.getSqlAst(), selectTranslator.translate(jdbcParameterBindings, executionContext.getQueryOptions()), tableGroupAccess, jdbcParamsXref, sqmInterpretation.getSqmParameterMappingModelTypeResolutions(), jdbcParameterBindings);
    }
    
    static {
        WRAPPERS = Map.of(Boolean.TYPE, Boolean.class, (Class<Boolean>)Integer.TYPE, (Class<Boolean>)Integer.class, (Class<Boolean>)Long.TYPE, (Class<Boolean>)Long.class, (Class<Boolean>)Short.TYPE, (Class<Boolean>)Short.class, (Class<Boolean>)Byte.TYPE, (Class<Boolean>)Byte.class, (Class<Boolean>)Float.TYPE, (Class<Boolean>)Float.class, (Class<Boolean>)Double.TYPE, (Class<Boolean>)Double.class, (Class<Boolean>)Character.TYPE, (Class<Boolean>)Character.class);
    }
    
    private static class CacheableSqmInterpretation
    {
        private final SelectStatement selectStatement;
        private final JdbcOperationQuerySelect jdbcSelect;
        private final FromClauseAccess tableGroupAccess;
        private final Map<QueryParameterImplementor<?>, Map<SqmParameter<?>, List<JdbcParametersList>>> jdbcParamsXref;
        private final Map<SqmParameter<?>, MappingModelExpressible<?>> sqmParameterMappingModelTypes;
        private transient JdbcParameterBindings firstParameterBindings;
        
        CacheableSqmInterpretation(final SelectStatement selectStatement, final JdbcOperationQuerySelect jdbcSelect, final FromClauseAccess tableGroupAccess, final Map<QueryParameterImplementor<?>, Map<SqmParameter<?>, List<JdbcParametersList>>> jdbcParamsXref, final Map<SqmParameter<?>, MappingModelExpressible<?>> sqmParameterMappingModelTypes, final JdbcParameterBindings firstParameterBindings) {
            this.selectStatement = selectStatement;
            this.jdbcSelect = jdbcSelect;
            this.tableGroupAccess = tableGroupAccess;
            this.jdbcParamsXref = jdbcParamsXref;
            this.sqmParameterMappingModelTypes = sqmParameterMappingModelTypes;
            this.firstParameterBindings = firstParameterBindings;
        }
        
        SelectStatement getSelectStatement() {
            return this.selectStatement;
        }
        
        JdbcOperationQuerySelect getJdbcSelect() {
            return this.jdbcSelect;
        }
        
        FromClauseAccess getTableGroupAccess() {
            return this.tableGroupAccess;
        }
        
        Map<QueryParameterImplementor<?>, Map<SqmParameter<?>, List<JdbcParametersList>>> getJdbcParamsXref() {
            return this.jdbcParamsXref;
        }
        
        public Map<SqmParameter<?>, MappingModelExpressible<?>> getSqmParameterMappingModelTypes() {
            return this.sqmParameterMappingModelTypes;
        }
        
        JdbcParameterBindings getFirstParameterBindings() {
            return this.firstParameterBindings;
        }
        
        void setFirstParameterBindings(final JdbcParameterBindings firstParameterBindings) {
            this.firstParameterBindings = firstParameterBindings;
        }
    }
    
    private static class MySqmJdbcExecutionContextAdapter extends SqmJdbcExecutionContextAdapter
    {
        private final SubselectFetch.RegistrationHandler subSelectFetchKeyHandler;
        private final String hql;
        
        public MySqmJdbcExecutionContextAdapter(final DomainQueryExecutionContext executionContext, final JdbcOperationQuerySelect jdbcSelect, final SubselectFetch.RegistrationHandler subSelectFetchKeyHandler, final String hql) {
            super(executionContext, jdbcSelect);
            this.subSelectFetchKeyHandler = subSelectFetchKeyHandler;
            this.hql = hql;
        }
        
        @Override
        public void registerLoadingEntityHolder(final EntityHolder holder) {
            this.subSelectFetchKeyHandler.addKey(holder);
        }
        
        @Override
        public String getQueryIdentifier(final String sql) {
            if ("<criteria>".equals(this.hql)) {
                return "[CRITERIA] " + sql;
            }
            return this.hql;
        }
    }
    
    private interface SqmInterpreter<T, X>
    {
        T interpret(final X p0, final DomainQueryExecutionContext p1, final CacheableSqmInterpretation p2, final JdbcParameterBindings p3);
    }
}
