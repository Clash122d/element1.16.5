// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaOrder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryInterpretationCache;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.HqlInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal.NamedHqlQueryMementoImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CompoundSelection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.NamedSqmQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal.QuerySplitter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.SelectQueryPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.KeyedResultList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.KeyedPage;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Page;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SelectionQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Order;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.IllegalSelectQueryException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.TupleMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AppliedGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.MutableQueryOptions;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.AbstractSelectionQuery;

abstract class AbstractSqmSelectionQuery<R> extends AbstractSelectionQuery<R>
{
    AbstractSqmSelectionQuery(final SharedSessionContractImplementor session) {
        super(session);
    }
    
    AbstractSqmSelectionQuery(final AbstractSqmSelectionQuery<?> original) {
        super(original);
    }
    
    protected int max(final boolean hasLimit, final SqmSelectStatement<?> sqmStatement, final List<R> list) {
        return (!hasLimit || this.getQueryOptions().getLimit().getMaxRows() == null) ? this.getMaxRows(sqmStatement, list.size()) : this.getQueryOptions().getLimit().getMaxRows();
    }
    
    protected int first(final boolean hasLimit, final SqmSelectStatement<?> sqmStatement) {
        return (!hasLimit || this.getQueryOptions().getLimit().getFirstRow() == null) ? this.getIntegerLiteral(sqmStatement.getOffset(), 0) : this.getQueryOptions().getLimit().getFirstRow();
    }
    
    protected static boolean hasLimit(final SqmSelectStatement<?> sqm, final MutableQueryOptions queryOptions) {
        return queryOptions.hasLimit() || sqm.getFetch() != null || sqm.getOffset() != null;
    }
    
    protected boolean needsDistinct(final boolean containsCollectionFetches, final boolean hasLimit, final SqmSelectStatement<?> sqmStatement) {
        return containsCollectionFetches && (hasLimit || sqmStatement.usesDistinct() || hasAppliedGraph(this.getQueryOptions()));
    }
    
    protected static boolean hasAppliedGraph(final MutableQueryOptions queryOptions) {
        final AppliedGraph appliedGraph = queryOptions.getAppliedGraph();
        return appliedGraph != null && appliedGraph.getSemantic() != null;
    }
    
    protected void errorOrLogForPaginationWithCollectionFetch() {
        if (this.getSessionFactory().getSessionFactoryOptions().isFailOnPaginationOverCollectionFetchEnabled()) {
            throw new HibernateException("setFirstResult() or setMaxResults() specified with collection fetch join (in-memory pagination was about to be applied, but 'hibernate.query.fail_on_pagination_over_collection_fetch' is enabled)");
        }
        QueryLogging.QUERY_MESSAGE_LOGGER.firstOrMaxResultsSpecifiedWithCollectionFetch();
    }
    
    public abstract SqmStatement<R> getSqmStatement();
    
    protected abstract void setSqmStatement(final SqmSelectStatement<R> p0);
    
    public abstract DomainParameterXref getDomainParameterXref();
    
    public abstract TupleMetadata getTupleMetadata();
    
    private SqmSelectStatement<R> getSqmSelectStatement() {
        final SqmStatement<R> sqmStatement = this.getSqmStatement();
        if (sqmStatement instanceof SqmSelectStatement) {
            return (SqmSelectStatement)sqmStatement;
        }
        throw new IllegalSelectQueryException("Not a select query");
    }
    
    @Override
    public SelectionQuery<R> setOrder(final List<Order<? super R>> orderList) {
        SqmSelectStatement<R> sqm = this.getSqmSelectStatement();
        final SqmSelectStatement<R> select;
        sqm = (select = sqm.copy(SqmCopyContext.noParamCopyContext()));
        sqm.orderBy(orderList.stream().map(order -> SqmUtil.sortSpecification(select, order)).collect((Collector<? super Object, ?, List<ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Order>>)Collectors.toList()));
        this.getQueryOptions().setQueryPlanCachingEnabled(false);
        this.setSqmStatement(sqm);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setOrder(final Order<? super R> order) {
        SqmSelectStatement<R> sqm = this.getSqmSelectStatement();
        sqm = sqm.copy(SqmCopyContext.noParamCopyContext());
        sqm.orderBy(SqmUtil.sortSpecification(sqm, order));
        this.getQueryOptions().setQueryPlanCachingEnabled(false);
        this.setSqmStatement(sqm);
        return this;
    }
    
    @Override
    public SelectionQuery<R> setPage(final Page page) {
        this.setMaxResults(page.getMaxResults());
        this.setFirstResult(page.getFirstResult());
        return this;
    }
    
    @Override
    public KeyedResultList<R> getKeyedResultList(final KeyedPage<R> keyedPage) {
        if (keyedPage == null) {
            throw new IllegalArgumentException("KeyedPage was null");
        }
        final List<KeyedResult<R>> results = new SqmSelectionQueryImpl<KeyedResult<R>>(this, (KeyedPage<E>)keyedPage).getResultList();
        final Page page = keyedPage.getPage();
        return new KeyedResultList<R>(KeyedResult.collectResults(results, page.getSize(), keyedPage.getKeyInterpretation()), KeyedResult.collectKeys(results, page.getSize()), keyedPage, nextPage(keyedPage, results), previousPage(keyedPage, results));
    }
    
    private static <R> KeyedPage<R> nextPage(final KeyedPage<R> keyedPage, final List<KeyedResult<R>> results) {
        if (keyedPage.getKeyInterpretation() == KeyedPage.KeyInterpretation.KEY_OF_FIRST_ON_NEXT_PAGE) {
            return results.isEmpty() ? null : keyedPage.nextPage(results.get(0).getKey());
        }
        final int pageSize = keyedPage.getPage().getSize();
        return (results.size() == pageSize + 1) ? keyedPage.nextPage(results.get(pageSize - 1).getKey()) : null;
    }
    
    private static <R> KeyedPage<R> previousPage(final KeyedPage<R> keyedPage, final List<KeyedResult<R>> results) {
        if (keyedPage.getKeyInterpretation() == KeyedPage.KeyInterpretation.KEY_OF_FIRST_ON_NEXT_PAGE) {
            final int pageSize = keyedPage.getPage().getSize();
            return (results.size() == pageSize + 1) ? keyedPage.previousPage(results.get(pageSize - 1).getKey()) : null;
        }
        return results.isEmpty() ? null : keyedPage.previousPage(results.get(0).getKey());
    }
    
    public abstract Class<R> getExpectedResultType();
    
    protected SelectQueryPlan<R> buildSelectQueryPlan() {
        final SqmSelectStatement<R> statement = (SqmSelectStatement)this.getSqmStatement();
        final SqmSelectStatement<R>[] concreteSqmStatements = QuerySplitter.split(statement);
        return (concreteSqmStatements.length > 1) ? this.buildAggregatedQueryPlan(concreteSqmStatements) : this.buildConcreteQueryPlan(concreteSqmStatements[0]);
    }
    
    private SelectQueryPlan<R> buildAggregatedQueryPlan(final SqmSelectStatement<R>[] concreteSqmStatements) {
        final SelectQueryPlan<R>[] aggregatedQueryPlans = new SelectQueryPlan[concreteSqmStatements.length];
        for (int i = 0, length = concreteSqmStatements.length; i < length; ++i) {
            aggregatedQueryPlans[i] = this.buildConcreteQueryPlan(concreteSqmStatements[i]);
        }
        return new AggregatedSelectQueryPlanImpl<R>(aggregatedQueryPlans);
    }
    
    protected SelectQueryPlan<R> buildConcreteQueryPlan(final SqmSelectStatement<R> concreteSqmStatement) {
        return this.buildConcreteQueryPlan(concreteSqmStatement, this.getExpectedResultType(), this.getTupleMetadata(), this.getQueryOptions());
    }
    
    protected <T> ConcreteSqmSelectQueryPlan<T> buildConcreteQueryPlan(final SqmSelectStatement<T> concreteSqmStatement, final Class<T> expectedResultType, final TupleMetadata tupleMetadata, final QueryOptions queryOptions) {
        return new ConcreteSqmSelectQueryPlan<T>(concreteSqmStatement, this.getQueryString(), this.getDomainParameterXref(), expectedResultType, tupleMetadata, queryOptions);
    }
    
    protected void applyOptions(final NamedSqmQueryMemento memento) {
        this.applyOptions(memento);
        if (memento.getFirstResult() != null) {
            this.setFirstResult(memento.getFirstResult());
        }
        if (memento.getMaxResults() != null) {
            this.setMaxResults(memento.getMaxResults());
        }
        if (memento.getParameterTypes() != null) {
            final BasicTypeRegistry basicTypeRegistry = this.getSessionFactory().getTypeConfiguration().getBasicTypeRegistry();
            for (final Map.Entry<String, String> entry : memento.getParameterTypes().entrySet()) {
                final BasicType<?> type = basicTypeRegistry.getRegisteredType(entry.getValue());
                this.getParameterMetadata().getQueryParameter((String)entry.getKey()).applyAnticipatedType(type);
            }
        }
    }
    
    protected TupleMetadata buildTupleMetadata(final SqmStatement<?> statement, final Class<R> resultType) {
        if (statement instanceof SqmSelectStatement) {
            final SqmSelectStatement<?> select = (SqmSelectStatement)statement;
            final SqmSelectClause selectClause = select.getQueryPart().getFirstQuerySpec().getSelectClause();
            final List<SqmSelection<?>> selections = selectClause.getSelections();
            return isTupleMetadataRequired(resultType, selections.get(0)) ? this.getTupleMetadata(selections) : null;
        }
        return null;
    }
    
    private static <R> boolean isTupleMetadataRequired(final Class<R> resultType, final SqmSelection<?> selection) {
        return SqmUtil.isHqlTuple(selection) || (!isInstantiableWithoutMetadata(resultType) && !SqmUtil.isSelectionAssignableToResultType(selection, resultType));
    }
    
    private static boolean isInstantiableWithoutMetadata(final Class<?> resultType) {
        return resultType == null || resultType.isArray() || Object.class == resultType || List.class == resultType;
    }
    
    private TupleMetadata getTupleMetadata(final List<SqmSelection<?>> selections) {
        if (this.getQueryOptions().getTupleTransformer() == null) {
            return new TupleMetadata(buildTupleElementArray(selections), buildTupleAliasArray(selections));
        }
        throw new IllegalArgumentException("Illegal combination of Tuple resultType and (non-JpaTupleBuilder) TupleTransformer: " + this.getQueryOptions().getTupleTransformer());
    }
    
    private static TupleElement<?>[] buildTupleElementArray(final List<SqmSelection<?>> selections) {
        if (selections.size() != 1) {
            final TupleElement<?>[] elements = new TupleElement[selections.size()];
            for (int i = 0; i < selections.size(); ++i) {
                elements[i] = selections.get(i).getSelectableNode();
            }
            return elements;
        }
        final SqmSelectableNode<?> selectableNode = selections.get(0).getSelectableNode();
        if (selectableNode instanceof CompoundSelection) {
            final List<? extends JpaSelection<?>> selectionItems = selectableNode.getSelectionItems();
            final TupleElement<?>[] elements2 = new TupleElement[selectionItems.size()];
            for (int j = 0; j < selectionItems.size(); ++j) {
                elements2[j] = (TupleElement)selectionItems.get(j);
            }
            return elements2;
        }
        return new TupleElement[] { selectableNode };
    }
    
    private static String[] buildTupleAliasArray(final List<SqmSelection<?>> selections) {
        if (selections.size() != 1) {
            final String[] elements = new String[selections.size()];
            for (int i = 0; i < selections.size(); ++i) {
                elements[i] = selections.get(i).getAlias();
            }
            return elements;
        }
        final SqmSelectableNode<?> selectableNode = selections.get(0).getSelectableNode();
        if (selectableNode instanceof CompoundSelection) {
            final List<? extends JpaSelection<?>> selectionItems = selectableNode.getSelectionItems();
            final String[] elements2 = new String[selectionItems.size()];
            for (int j = 0; j < selectionItems.size(); ++j) {
                elements2[j] = ((JpaSelection)selectionItems.get(j)).getAlias();
            }
            return elements2;
        }
        return new String[] { selectableNode.getAlias() };
    }
    
    protected static void validateCriteriaQuery(final SqmQueryPart<?> queryPart) {
        if (queryPart instanceof SqmQuerySpec) {
            final SqmQuerySpec<?> sqmQuerySpec = (SqmQuerySpec)queryPart;
            final List<SqmSelection<?>> selections = sqmQuerySpec.getSelectClause().getSelections();
            if (selections.isEmpty()) {
                final List<SqmRoot<?>> sqmRoots = sqmQuerySpec.getFromClause().getRoots();
                if (sqmRoots == null || sqmRoots.isEmpty()) {
                    throw new IllegalArgumentException("Criteria did not define any query roots");
                }
                if (sqmRoots.size() != 1) {
                    throw new IllegalArgumentException("Criteria has multiple query roots");
                }
                sqmQuerySpec.getSelectClause().add(sqmRoots.get(0), null);
            }
        }
        else {
            final SqmQueryGroup<?> queryGroup = (SqmQueryGroup)queryPart;
            for (final SqmQueryPart<?> part : queryGroup.getQueryParts()) {
                validateCriteriaQuery(part);
            }
        }
    }
    
    protected static <T> HqlInterpretation<T> interpretation(final NamedHqlQueryMementoImpl memento, final Class<T> expectedResultType, final SharedSessionContractImplementor session) {
        final QueryEngine queryEngine = session.getFactory().getQueryEngine();
        final QueryInterpretationCache interpretationCache = queryEngine.getInterpretationCache();
        final HqlInterpretation<T> interpretation = interpretationCache.resolveHqlInterpretation(memento.getHqlString(), expectedResultType, queryEngine.getHqlTranslator());
        return interpretation;
    }
}
