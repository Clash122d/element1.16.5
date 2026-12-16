// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.AbstractQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaQueryStructure;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelectCriteria;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSubQuery;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Subquery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Order;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Tuple;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.ValueBindJpaCriteriaParameter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.ParameterExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmUtil;
import java.util.Iterator;
import java.util.LinkedHashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmQuerySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.ParameterCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaQuery;

public class SqmSelectStatement<T> extends AbstractSqmSelectQuery<T> implements JpaCriteriaQuery<T>, SqmStatement<T>, ParameterCollector
{
    private final SqmQuerySource querySource;
    private Set<SqmParameter<?>> parameters;
    
    public SqmSelectStatement(final NodeBuilder nodeBuilder) {
        this(SqmQuerySource.HQL, nodeBuilder);
    }
    
    public SqmSelectStatement(final SqmQuerySource querySource, final NodeBuilder nodeBuilder) {
        super(null, nodeBuilder);
        this.querySource = querySource;
    }
    
    public SqmSelectStatement(final Class<T> resultJavaType, final SqmQuerySource querySource, final NodeBuilder nodeBuilder) {
        super(resultJavaType, nodeBuilder);
        this.querySource = querySource;
    }
    
    public SqmSelectStatement(final SqmQueryPart<T> queryPart, final Class<T> resultType, final SqmQuerySource querySource, final NodeBuilder builder) {
        super(queryPart, resultType, builder);
        this.querySource = querySource;
    }
    
    public SqmSelectStatement(final SqmQueryPart<T> queryPart, final Class<T> resultType, final Map<String, SqmCteStatement<?>> cteStatements, final SqmQuerySource querySource, final NodeBuilder builder) {
        super(queryPart, cteStatements, resultType, builder);
        this.querySource = querySource;
    }
    
    public SqmSelectStatement(final Class<T> resultJavaType, final NodeBuilder nodeBuilder) {
        super(resultJavaType, nodeBuilder);
        this.querySource = SqmQuerySource.CRITERIA;
        this.getQuerySpec().setSelectClause(new SqmSelectClause(false, nodeBuilder));
        this.getQuerySpec().setFromClause(new SqmFromClause());
    }
    
    public SqmSelectStatement(final SqmSelectStatement<T> original) {
        super(original.getQueryPart(), original.getCteStatementMap(), original.getResultType(), original.nodeBuilder());
        this.querySource = SqmQuerySource.CRITERIA;
    }
    
    private SqmSelectStatement(final NodeBuilder builder, final Map<String, SqmCteStatement<?>> cteStatements, final Class<T> resultType, final SqmQuerySource querySource, final Set<SqmParameter<?>> parameters) {
        super(builder, cteStatements, resultType);
        this.querySource = querySource;
        this.parameters = parameters;
    }
    
    @Override
    public SqmSelectStatement<T> copy(final SqmCopyContext context) {
        final SqmSelectStatement<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        return this.createCopy(context, this.getResultType());
    }
    
    private <X> SqmSelectStatement<X> createCopy(final SqmCopyContext context, final Class<X> resultType) {
        Set<SqmParameter<?>> parameters;
        if (this.parameters == null) {
            parameters = null;
        }
        else {
            parameters = new LinkedHashSet<SqmParameter<?>>(this.parameters.size());
            for (final SqmParameter<?> parameter : this.parameters) {
                parameters.add(parameter.copy(context));
            }
        }
        final SqmSelectStatement<X> statement = context.registerCopy(this, new SqmSelectStatement<X>(this.nodeBuilder(), this.copyCteStatements(context), resultType, (context.getQuerySource() == null) ? this.getQuerySource() : context.getQuerySource(), parameters));
        statement.setQueryPart((SqmQueryPart<X>)this.getQueryPart().copy(context));
        return statement;
    }
    
    public void validateResultType(final Class<?> resultType) {
        SqmUtil.validateQueryReturnType(this.getQueryPart(), resultType);
    }
    
    @Override
    public SqmQuerySource getQuerySource() {
        return this.querySource;
    }
    
    @Override
    public SqmQuerySpec<T> getQuerySpec() {
        if (this.querySource != SqmQuerySource.CRITERIA) {
            return super.getQuerySpec();
        }
        final SqmQueryPart<T> queryPart = this.getQueryPart();
        if (queryPart instanceof SqmQuerySpec) {
            return (SqmQuerySpec)queryPart;
        }
        throw new IllegalStateException("Query group can't be treated as query spec. Use JpaSelectCriteria#getQueryPart to access query group details");
    }
    
    public boolean producesUniqueResults() {
        return this.producesUniqueResults(this.getQueryPart());
    }
    
    private boolean producesUniqueResults(final SqmQueryPart<?> queryPart) {
        return !(queryPart instanceof SqmQuerySpec) || ((SqmQuerySpec)queryPart).producesUniqueResults();
    }
    
    public boolean containsCollectionFetches() {
        return this.containsCollectionFetches(this.getQueryPart());
    }
    
    private boolean containsCollectionFetches(final SqmQueryPart<?> queryPart) {
        if (queryPart instanceof SqmQuerySpec) {
            return ((SqmQuerySpec)queryPart).containsCollectionFetches();
        }
        final SqmQueryGroup<?> queryGroup = (SqmQueryGroup)queryPart;
        return this.containsCollectionFetches(queryGroup.getQueryParts().get(0));
    }
    
    public boolean usesDistinct() {
        return this.usesDistinct(this.getQueryPart());
    }
    
    private boolean usesDistinct(final SqmQueryPart<?> queryPart) {
        if (queryPart instanceof SqmQuerySpec) {
            return ((SqmQuerySpec)queryPart).getSelectClause().isDistinct();
        }
        final SqmQueryGroup<?> queryGroup = (SqmQueryGroup)queryPart;
        return this.usesDistinct(queryGroup.getQueryParts().get(0));
    }
    
    @Override
    public Set<SqmParameter<?>> getSqmParameters() {
        if (this.querySource != SqmQuerySource.CRITERIA) {
            return (this.parameters == null) ? Collections.emptySet() : Collections.unmodifiableSet((Set<? extends SqmParameter<?>>)this.parameters);
        }
        assert this.parameters == null : "SqmSelectStatement (as Criteria) should not have collected parameters";
        return ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.ParameterCollector.collectParameters(this);
    }
    
    @Override
    public ParameterResolutions resolveParameters() {
        return SqmUtil.resolveParameters(this);
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitSelectStatement(this);
    }
    
    @Override
    public void addParameter(final SqmParameter<?> parameter) {
        if (this.parameters == null) {
            this.parameters = new LinkedHashSet<SqmParameter<?>>();
        }
        this.parameters.add(parameter);
    }
    
    @Override
    public SqmSelectStatement<T> distinct(final boolean distinct) {
        return (SqmSelectStatement)super.distinct(distinct);
    }
    
    @Override
    public Set<ParameterExpression<?>> getParameters() {
        assert this.querySource == SqmQuerySource.CRITERIA;
        return this.getSqmParameters().stream().filter(parameterExpression -> !(parameterExpression instanceof ValueBindJpaCriteriaParameter)).collect((Collector<? super Object, ?, Set<ParameterExpression<?>>>)Collectors.toSet());
    }
    
    @Override
    public SqmSelectStatement<T> select(final Selection<? extends T> selection) {
        if (this.nodeBuilder().isJpaQueryComplianceEnabled()) {
            this.checkSelectionIsJpaCompliant(selection);
        }
        this.getQuerySpec().setSelection((JpaSelection)selection);
        return this;
    }
    
    @Override
    public SqmSelectStatement<T> multiselect(final Selection<?>... selections) {
        if (this.nodeBuilder().isJpaQueryComplianceEnabled()) {
            for (final Selection<?> selection : selections) {
                this.checkSelectionIsJpaCompliant(selection);
            }
        }
        final Selection<? extends T> resultSelection = this.getResultSelection(selections);
        this.getQuerySpec().getSelectClause().setSelection((SqmSelectableNode)resultSelection);
        return this;
    }
    
    @Override
    public SqmSelectStatement<T> multiselect(final List<Selection<?>> selectionList) {
        if (this.nodeBuilder().isJpaQueryComplianceEnabled()) {
            for (final Selection<?> selection : selectionList) {
                this.checkSelectionIsJpaCompliant(selection);
            }
        }
        final Selection<? extends T> resultSelection = this.getResultSelection(selectionList);
        this.getQuerySpec().getSelectClause().setSelection((SqmSelectableNode)resultSelection);
        return this;
    }
    
    private Selection<? extends T> getResultSelection(final List<?> selectionList) {
        final Class<T> resultType = this.getResultType();
        final List<? extends JpaSelection<?>> selections = (List<? extends JpaSelection<?>>)selectionList;
        if (resultType == null || resultType == Object.class) {
            switch (selectionList.size()) {
                case 0: {
                    throw new IllegalArgumentException("empty selections passed to criteria query typed as Object");
                }
                case 1: {
                    return (Selection)selectionList.get(0);
                }
                default: {
                    return (Selection<? extends T>)this.nodeBuilder().array(selections);
                }
            }
        }
        else {
            if (Tuple.class.isAssignableFrom(resultType)) {
                return (Selection<? extends T>)this.nodeBuilder().tuple(selections);
            }
            if (resultType.isArray()) {
                return (Selection<? extends T>)this.nodeBuilder().array(resultType, selections);
            }
            return (Selection<? extends T>)this.nodeBuilder().construct(resultType, selections);
        }
    }
    
    private void checkSelectionIsJpaCompliant(final Selection<?> selection) {
        if (selection instanceof SqmSubQuery) {
            throw new IllegalStateException("The JPA specification does not support subqueries in select clauses. Please disable the JPA query compliance if you want to use this feature.");
        }
    }
    
    @Override
    public SqmSelectStatement<T> orderBy(final Order... orders) {
        final SqmOrderByClause sqmOrderByClause = new SqmOrderByClause(orders.length);
        for (final Order order : orders) {
            sqmOrderByClause.addSortSpecification((SqmSortSpecification)order);
        }
        this.getQueryPart().setOrderByClause(sqmOrderByClause);
        return this;
    }
    
    @Override
    public SqmSelectStatement<T> orderBy(final List<Order> orders) {
        final SqmOrderByClause sqmOrderByClause = new SqmOrderByClause(orders.size());
        for (final Order order : orders) {
            sqmOrderByClause.addSortSpecification((SqmSortSpecification)order);
        }
        this.getQueryPart().setOrderByClause(sqmOrderByClause);
        return this;
    }
    
    @Override
    public <U> SqmSubQuery<U> subquery(final Class<U> type) {
        return new SqmSubQuery<U>(this, type, this.nodeBuilder());
    }
    
    @Override
    public SqmSelectStatement<T> where(final Expression<Boolean> restriction) {
        return (SqmSelectStatement)super.where(restriction);
    }
    
    @Override
    public SqmSelectStatement<T> where(final Predicate... restrictions) {
        return (SqmSelectStatement)super.where(restrictions);
    }
    
    @Override
    public SqmSelectStatement<T> groupBy(final Expression<?>... expressions) {
        return (SqmSelectStatement)super.groupBy(expressions);
    }
    
    @Override
    public SqmSelectStatement<T> groupBy(final List<Expression<?>> grouping) {
        return (SqmSelectStatement)super.groupBy(grouping);
    }
    
    @Override
    public SqmSelectStatement<T> having(final Expression<Boolean> booleanExpression) {
        return (SqmSelectStatement)super.having(booleanExpression);
    }
    
    @Override
    public SqmSelectStatement<T> having(final Predicate... predicates) {
        return (SqmSelectStatement)super.having(predicates);
    }
    
    @Override
    public JpaExpression<Number> getOffset() {
        return (JpaExpression<Number>)this.getQueryPart().getOffset();
    }
    
    @Override
    public JpaCriteriaQuery<T> offset(final JpaExpression<? extends Number> offset) {
        this.validateComplianceFetchOffset();
        this.getQueryPart().setOffset(offset);
        return this;
    }
    
    @Override
    public JpaCriteriaQuery<T> offset(final Number offset) {
        this.validateComplianceFetchOffset();
        this.getQueryPart().setOffset(this.nodeBuilder().value(offset));
        return this;
    }
    
    @Override
    public JpaExpression<Number> getFetch() {
        return (JpaExpression<Number>)this.getQueryPart().getFetch();
    }
    
    @Override
    public JpaCriteriaQuery<T> fetch(final JpaExpression<? extends Number> fetch) {
        this.validateComplianceFetchOffset();
        this.getQueryPart().setFetch(fetch);
        return this;
    }
    
    @Override
    public JpaCriteriaQuery<T> fetch(final JpaExpression<? extends Number> fetch, final FetchClauseType fetchClauseType) {
        this.validateComplianceFetchOffset();
        this.getQueryPart().setFetch(fetch, fetchClauseType);
        return this;
    }
    
    @Override
    public JpaCriteriaQuery<T> fetch(final Number fetch) {
        this.validateComplianceFetchOffset();
        this.getQueryPart().setFetch(this.nodeBuilder().value(fetch));
        return this;
    }
    
    @Override
    public JpaCriteriaQuery<T> fetch(final Number fetch, final FetchClauseType fetchClauseType) {
        this.validateComplianceFetchOffset();
        this.getQueryPart().setFetch(this.nodeBuilder().value(fetch), fetchClauseType);
        return this;
    }
    
    @Override
    public FetchClauseType getFetchClauseType() {
        return this.getQueryPart().getFetchClauseType();
    }
    
    private void validateComplianceFetchOffset() {
        if (this.nodeBuilder().isJpaQueryComplianceEnabled()) {
            throw new IllegalStateException("The JPA specification does not support the fetch or offset clause. Please disable the JPA query compliance if you want to use this feature.");
        }
    }
    
    @Override
    public SqmSelectStatement<Long> createCountQuery() {
        final SqmSelectStatement<?> copy = this.createCopy(SqmCopyContext.noParamCopyContext(), (Class<?>)Object.class);
        final SqmQueryPart<?> queryPart = copy.getQueryPart();
        final SqmQuerySpec<?> querySpec;
        if (queryPart.isSimpleQueryPart() && !(querySpec = (SqmQuerySpec)queryPart).isDistinct() && querySpec.getGroupingExpressions().isEmpty()) {
            for (final SqmRoot<?> root : querySpec.getRootList()) {
                root.removeLeftFetchJoins();
            }
            querySpec.getSelectClause().setSelection(this.nodeBuilder().count());
            if (querySpec.getFetch() == null && querySpec.getOffset() == null) {
                querySpec.setOrderByClause(null);
            }
            return (SqmSelectStatement<Long>)copy;
        }
        this.aliasSelections(queryPart);
        final SqmSubQuery<?> subquery = new SqmSubQuery<Object>(copy, queryPart, null, this.nodeBuilder());
        final SqmSelectStatement<Long> query = this.nodeBuilder().createQuery(Long.class);
        query.from(subquery);
        query.select(this.nodeBuilder().count());
        if (subquery.getFetch() == null && subquery.getOffset() == null) {
            subquery.getQueryPart().setOrderByClause(null);
        }
        return query;
    }
    
    private <S> void aliasSelections(final SqmQueryPart<S> queryPart) {
        if (queryPart.isSimpleQueryPart()) {
            final SqmQuerySpec<S> querySpec = queryPart.getFirstQuerySpec();
            final LinkedHashSet<JpaSelection<?>> newSelections = new LinkedHashSet<JpaSelection<?>>();
            this.aliasSelection(querySpec.getSelection(), newSelections);
            querySpec.setSelection((JpaSelection<S>)((newSelections.size() == 1) ? newSelections.iterator().next() : this.nodeBuilder().tuple(newSelections.toArray(new JpaSelection[0]))));
        }
        else {
            ((SqmQueryGroup)queryPart).getQueryParts().forEach(this::aliasSelections);
        }
    }
    
    private void aliasSelection(final JpaSelection<?> selection, final LinkedHashSet<JpaSelection<?>> newSelections) {
        if (selection.isCompoundSelection() || selection instanceof SqmDynamicInstantiation) {
            for (final JpaSelection<?> selectionItem : selection.getSelectionItems()) {
                this.aliasSelection(selectionItem, newSelections);
            }
        }
        else {
            newSelections.add(selection.alias("c" + newSelections.size()));
        }
    }
}
