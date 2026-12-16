// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CommonAbstractCriteria;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCollectionJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSetJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaListJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaMapJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelectCriteria;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Subquery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.math.BigInteger;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmInPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelation;
import java.util.HashSet;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedEntityJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmEntityJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaEntityJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedCrossJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmCrossJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCrossJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedMapJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmMapJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedListJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmListJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedSetJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmSetJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedBagJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmBagJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedSingularJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmSingularJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.MapJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.SetJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.ListJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CollectionJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.PluralJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Order;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaOrder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Tuple;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.AbstractQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCteContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCteCriteria;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteContainer;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSubQuery;

public class SqmSubQuery<T> extends AbstractSqmSelectQuery<T> implements SqmSelectQuery<T>, JpaSubQuery<T>, SqmExpression<T>
{
    private final SqmQuery<?> parent;
    private SqmExpressible<T> expressibleType;
    private String alias;
    
    public SqmSubQuery(final SqmQuery<?> parent, final SqmQueryPart<T> queryPart, final Class<T> resultType, final NodeBuilder builder) {
        super(queryPart, resultType, builder);
        this.parent = parent;
        this.applyInferableType(resultType);
    }
    
    public SqmSubQuery(final SqmQuery<?> parent, final SqmQueryPart<T> queryPart, final Class<T> resultType, final Map<String, SqmCteStatement<?>> cteStatements, final NodeBuilder builder) {
        super(builder, cteStatements, resultType);
        this.parent = parent;
        this.setQueryPart(queryPart);
        this.applyInferableType(resultType);
    }
    
    public SqmSubQuery(final SqmQuery<?> parent, final Class<T> resultType, final NodeBuilder builder) {
        super(resultType, builder);
        this.parent = parent;
        this.applyInferableType(resultType);
    }
    
    public SqmSubQuery(final SqmQuery<?> parent, final NodeBuilder builder) {
        super(null, builder);
        this.parent = parent;
    }
    
    private SqmSubQuery(final NodeBuilder builder, final Map<String, SqmCteStatement<?>> cteStatements, final Class<T> resultType, final SqmQuery<?> parent, final SqmExpressible<T> expressibleType, final String alias) {
        super(builder, cteStatements, resultType);
        this.parent = parent;
        this.expressibleType = expressibleType;
        this.alias = alias;
    }
    
    @Override
    public SqmSubQuery<T> copy(final SqmCopyContext context) {
        final SqmSubQuery<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmSubQuery<T> statement = context.registerCopy(this, new SqmSubQuery(this.nodeBuilder(), this.copyCteStatements(context), this.getResultType(), this.parent.copy(context), this.getExpressible(), this.getAlias()));
        statement.setQueryPart(this.getQueryPart().copy(context));
        return statement;
    }
    
    @Override
    public Integer getTupleLength() {
        final SqmSelectClause selectClause = this.getQuerySpec().getSelectClause();
        return (selectClause != null) ? Integer.valueOf(this.getTupleLength(selectClause.getSelectionItems())) : null;
    }
    
    private int getTupleLength(final List<SqmSelectableNode<?>> selectionItems) {
        int count = 0;
        for (final SqmSelectableNode<?> selection : selectionItems) {
            count += selection.getTupleLength();
        }
        return count;
    }
    
    @Override
    public SqmCteStatement<?> getCteStatement(final String cteLabel) {
        final SqmCteStatement<?> cteCriteria = super.getCteStatement(cteLabel);
        if (cteCriteria != null || !(this.parent instanceof SqmCteContainer)) {
            return cteCriteria;
        }
        return ((SqmCteContainer)this.parent).getCteStatement(cteLabel);
    }
    
    @Override
    public <X> JpaCteCriteria<X> getCteCriteria(final String cteName) {
        final JpaCteCriteria<X> cteCriteria = super.getCteCriteria(cteName);
        if (cteCriteria != null || !(this.parent instanceof JpaCteContainer)) {
            return cteCriteria;
        }
        return ((JpaCteContainer)this.parent).getCteCriteria(cteName);
    }
    
    @Override
    public SqmQuery<?> getContainingQuery() {
        return this.parent;
    }
    
    @Override
    public SqmSelectQuery<?> getParent() {
        final SqmQuery<?> containingQuery = this.getContainingQuery();
        if (!(containingQuery instanceof AbstractQuery)) {
            throw new IllegalStateException("Cannot call getParent on update/delete criterias");
        }
        return (SqmSelectQuery)containingQuery;
    }
    
    @Override
    public String getAlias() {
        return this.alias;
    }
    
    @Override
    public SqmSubQuery<T> alias(final String alias) {
        this.alias = alias;
        return this;
    }
    
    @Override
    public SqmSubQuery<T> select(final Expression<T> expression) {
        final SqmQuerySpec<T> querySpec = this.getQuerySpec();
        if (querySpec.getSelectClause() == null) {
            querySpec.setSelectClause(new SqmSelectClause(false, 1, this.nodeBuilder()));
        }
        querySpec.setSelection((JpaSelection)expression);
        return this;
    }
    
    @Override
    public SqmSubQuery<T> multiselect(final Selection<?>... selections) {
        this.validateComplianceMultiselect();
        final Selection<? extends T> resultSelection = this.getResultSelection(selections);
        final SqmQuerySpec<T> querySpec = this.getQuerySpec();
        if (querySpec.getSelectClause() == null) {
            querySpec.setSelectClause(new SqmSelectClause(false, 1, this.nodeBuilder()));
        }
        querySpec.setSelection((JpaSelection)resultSelection);
        return this;
    }
    
    @Override
    public SqmSubQuery<T> multiselect(final List<Selection<?>> selectionList) {
        this.validateComplianceMultiselect();
        final Class<T> resultType = this.getResultType();
        final List<? extends JpaSelection<?>> selections = (List<? extends JpaSelection<?>>)selectionList;
        Selection<? extends T> resultSelection = null;
        if (resultType == null || resultType == Object.class) {
            switch (selections.size()) {
                case 0: {
                    throw new IllegalArgumentException("empty selections passed to criteria query typed as Object");
                }
                case 1: {
                    resultSelection = (Selection)selections.get(0);
                    break;
                }
                default: {
                    resultSelection = (Selection<? extends T>)this.nodeBuilder().array(selections);
                    break;
                }
            }
        }
        else if (Tuple.class.isAssignableFrom(resultType)) {
            resultSelection = (Selection<? extends T>)this.nodeBuilder().tuple(selections);
        }
        else if (resultType.isArray()) {
            resultSelection = (Selection<? extends T>)this.nodeBuilder().array(resultType, selections);
        }
        else {
            resultSelection = (Selection<? extends T>)this.nodeBuilder().construct(resultType, selections);
        }
        final SqmQuerySpec<T> querySpec = this.getQuerySpec();
        if (querySpec.getSelectClause() == null) {
            querySpec.setSelectClause(new SqmSelectClause(false, 1, this.nodeBuilder()));
        }
        querySpec.setSelection((JpaSelection)resultSelection);
        return this;
    }
    
    @Override
    public SqmExpression<T> getSelection() {
        final SqmSelectClause selectClause = this.getQuerySpec().getSelectClause();
        if (selectClause == null) {
            return null;
        }
        return this;
    }
    
    @Override
    public boolean isCompoundSelection() {
        return this.getQuerySpec().getSelection().isCompoundSelection();
    }
    
    @Override
    public List<? extends JpaSelection<?>> getSelectionItems() {
        return null;
    }
    
    @Override
    public List<Selection<?>> getCompoundSelectionItems() {
        if (!this.isCompoundSelection()) {
            throw new IllegalStateException("JPA selection is not compound");
        }
        return this.getQuerySpec().getSelection().getCompoundSelectionItems();
    }
    
    @Override
    public SqmSubQuery<T> distinct(final boolean distinct) {
        return (SqmSubQuery)super.distinct(distinct);
    }
    
    @Override
    public SqmSubQuery<T> where(final Expression<Boolean> restriction) {
        return (SqmSubQuery)super.where(restriction);
    }
    
    @Override
    public SqmSubQuery<T> where(final Predicate... restrictions) {
        return (SqmSubQuery)super.where(restrictions);
    }
    
    @Override
    public SqmSubQuery<T> groupBy(final Expression<?>... expressions) {
        return (SqmSubQuery)super.groupBy(expressions);
    }
    
    @Override
    public SqmSubQuery<T> groupBy(final List<Expression<?>> grouping) {
        return (SqmSubQuery)super.groupBy(grouping);
    }
    
    @Override
    public SqmSubQuery<T> having(final Expression<Boolean> booleanExpression) {
        return (SqmSubQuery)super.having(booleanExpression);
    }
    
    @Override
    public SqmSubQuery<T> having(final Predicate... predicates) {
        return (SqmSubQuery)super.having(predicates);
    }
    
    @Override
    public JpaExpression<Number> getOffset() {
        return (JpaExpression<Number>)this.getQueryPart().getOffset();
    }
    
    @Override
    public JpaSubQuery<T> offset(final JpaExpression<? extends Number> offset) {
        this.validateComplianceFetchOffset();
        this.getQueryPart().setOffset(offset);
        return this;
    }
    
    @Override
    public JpaSubQuery<T> offset(final Number offset) {
        this.validateComplianceFetchOffset();
        this.getQueryPart().setOffset(this.nodeBuilder().value(offset));
        return this;
    }
    
    @Override
    public JpaExpression<Number> getFetch() {
        return (JpaExpression<Number>)this.getQueryPart().getFetch();
    }
    
    @Override
    public JpaSubQuery<T> fetch(final JpaExpression<? extends Number> fetch) {
        this.validateComplianceFetchOffset();
        this.getQueryPart().setFetch(fetch);
        return this;
    }
    
    @Override
    public JpaSubQuery<T> fetch(final JpaExpression<? extends Number> fetch, final FetchClauseType fetchClauseType) {
        this.validateComplianceFetchOffset();
        this.getQueryPart().setFetch(fetch, fetchClauseType);
        return this;
    }
    
    @Override
    public JpaSubQuery<T> fetch(final Number fetch) {
        this.validateComplianceFetchOffset();
        this.getQueryPart().setFetch(this.nodeBuilder().value(fetch));
        return this;
    }
    
    @Override
    public JpaSubQuery<T> fetch(final Number fetch, final FetchClauseType fetchClauseType) {
        this.validateComplianceFetchOffset();
        this.getQueryPart().setFetch(this.nodeBuilder().value(fetch), fetchClauseType);
        return this;
    }
    
    @Override
    public FetchClauseType getFetchClauseType() {
        return this.getQueryPart().getFetchClauseType();
    }
    
    @Override
    public List<JpaOrder> getOrderList() {
        return (List<JpaOrder>)this.getQueryPart().getSortSpecifications();
    }
    
    @Override
    public JpaSubQuery<T> orderBy(final Order... orders) {
        this.validateComplianceOrderBy();
        final SqmOrderByClause sqmOrderByClause = new SqmOrderByClause(orders.length);
        for (final Order order : orders) {
            sqmOrderByClause.addSortSpecification((SqmSortSpecification)order);
        }
        this.getQueryPart().setOrderByClause(sqmOrderByClause);
        return this;
    }
    
    @Override
    public JpaSubQuery<T> orderBy(final List<Order> orders) {
        this.validateComplianceOrderBy();
        final SqmOrderByClause sqmOrderByClause = new SqmOrderByClause(orders.size());
        for (final Order order : orders) {
            sqmOrderByClause.addSortSpecification((SqmSortSpecification)order);
        }
        this.getQueryPart().setOrderByClause(sqmOrderByClause);
        return this;
    }
    
    private void validateComplianceMultiselect() {
        if (this.nodeBuilder().isJpaQueryComplianceEnabled()) {
            throw new IllegalStateException("The JPA specification does not support subqueries having multiple select items. Please disable the JPA query compliance if you want to use this feature.");
        }
    }
    
    private void validateComplianceOrderBy() {
        if (this.nodeBuilder().isJpaQueryComplianceEnabled()) {
            throw new IllegalStateException("The JPA specification does not support subqueries having an order by clause. Please disable the JPA query compliance if you want to use this feature.");
        }
    }
    
    private void validateComplianceFetchOffset() {
        if (this.nodeBuilder().isJpaQueryComplianceEnabled()) {
            throw new IllegalStateException("The JPA specification does not support subqueries having a fetch or offset clause. Please disable the JPA query compliance if you want to use this feature.");
        }
    }
    
    @Override
    public <Y> SqmRoot<Y> correlate(final Root<Y> parentRoot) {
        final SqmCorrelatedRoot<Y> correlated = ((SqmRoot)parentRoot).createCorrelation();
        this.getQuerySpec().addRoot(correlated);
        return correlated;
    }
    
    @Override
    public <X, Y> SqmAttributeJoin<X, Y> correlate(final Join<X, Y> join) {
        if (join instanceof PluralJoin) {
            final PluralJoin<?, ?, ?> pluralJoin = (PluralJoin)join;
            switch (pluralJoin.getModel().getCollectionType()) {
                case COLLECTION: {
                    return (SqmAttributeJoin<X, Y>)this.correlate((CollectionJoin<Object, Object>)(CollectionJoin)join);
                }
                case LIST: {
                    return (SqmAttributeJoin<X, Y>)this.correlate((ListJoin<Object, Object>)(ListJoin)join);
                }
                case SET: {
                    return (SqmAttributeJoin<X, Y>)this.correlate((SetJoin<Object, Object>)(SetJoin)join);
                }
                case MAP: {
                    return (SqmAttributeJoin<X, Y>)this.correlate((MapJoin<Object, Object, Object>)(MapJoin)join);
                }
            }
        }
        final SqmCorrelatedSingularJoin<X, Y> correlated = ((SqmSingularJoin)join).createCorrelation();
        this.getQuerySpec().addRoot(correlated.getCorrelatedRoot());
        return correlated;
    }
    
    @Override
    public <X, Y> SqmBagJoin<X, Y> correlate(final CollectionJoin<X, Y> parentCollection) {
        final SqmCorrelatedBagJoin<X, Y> correlated = ((SqmBagJoin)parentCollection).createCorrelation();
        this.getQuerySpec().addRoot(correlated.getCorrelatedRoot());
        return correlated;
    }
    
    @Override
    public <X, Y> SqmSetJoin<X, Y> correlate(final SetJoin<X, Y> parentSet) {
        final SqmCorrelatedSetJoin<X, Y> correlated = ((SqmSetJoin)parentSet).createCorrelation();
        this.getQuerySpec().addRoot(correlated.getCorrelatedRoot());
        return correlated;
    }
    
    @Override
    public <X, Y> SqmListJoin<X, Y> correlate(final ListJoin<X, Y> parentList) {
        final SqmCorrelatedListJoin<X, Y> correlated = ((SqmListJoin)parentList).createCorrelation();
        this.getQuerySpec().addRoot(correlated.getCorrelatedRoot());
        return correlated;
    }
    
    @Override
    public <X, K, V> SqmMapJoin<X, K, V> correlate(final MapJoin<X, K, V> parentMap) {
        final SqmCorrelatedMapJoin<X, K, V> correlated = ((SqmMapJoin)parentMap).createCorrelation();
        this.getQuerySpec().addRoot(correlated.getCorrelatedRoot());
        return correlated;
    }
    
    @Override
    public <X> SqmCrossJoin<X> correlate(final JpaCrossJoin<X> parentCrossJoin) {
        final SqmCorrelatedCrossJoin<X> correlated = ((SqmCrossJoin)parentCrossJoin).createCorrelation();
        this.getQuerySpec().addRoot(correlated.getCorrelatedRoot());
        return correlated;
    }
    
    @Override
    public <X> SqmEntityJoin<X> correlate(final JpaEntityJoin<X> parentEntityJoin) {
        final SqmCorrelatedEntityJoin<X> correlated = ((SqmEntityJoin)parentEntityJoin).createCorrelation();
        this.getQuerySpec().addRoot(correlated.getCorrelatedRoot());
        return correlated;
    }
    
    @Override
    public Set<Join<?, ?>> getCorrelatedJoins() {
        final Set<Join<?, ?>> correlatedJoins = new HashSet<Join<?, ?>>();
        final SqmFromClause fromClause = this.getQuerySpec().getFromClause();
        if (fromClause == null) {
            return correlatedJoins;
        }
        for (final SqmRoot<?> root : fromClause.getRoots()) {
            if (root instanceof SqmCorrelation) {
                for (final SqmJoin<?, ?> sqmJoin : root.getSqmJoins()) {
                    if (sqmJoin instanceof SqmCorrelation && sqmJoin instanceof Join) {
                        correlatedJoins.add((Join)sqmJoin);
                    }
                }
            }
        }
        return correlatedJoins;
    }
    
    @Override
    public SqmPredicate isNull() {
        return this.nodeBuilder().isNull((Expression<?>)this);
    }
    
    @Override
    public SqmPredicate isNotNull() {
        return this.nodeBuilder().isNotNull((Expression<?>)this);
    }
    
    @Override
    public SqmPredicate equalTo(final Expression<T> that) {
        return this.nodeBuilder().equal((Expression<?>)this, (Expression<?>)that);
    }
    
    @Override
    public SqmPredicate equalTo(final T that) {
        return this.nodeBuilder().equal((Expression<?>)this, (Object)that);
    }
    
    @Override
    public SqmInPredicate<?> in(final Object... values) {
        return this.nodeBuilder().in((Expression<?>)this, (Object[])values);
    }
    
    @Override
    public SqmInPredicate<?> in(final Expression<?>... values) {
        return this.nodeBuilder().in((Expression<?>)this, values);
    }
    
    @Override
    public SqmInPredicate<?> in(final Collection<?> values) {
        return this.nodeBuilder().in((Expression<?>)this, values);
    }
    
    @Override
    public SqmInPredicate<?> in(final Expression<Collection<?>> values) {
        return this.nodeBuilder().in((Expression<?>)this, (Expression<?>[])new Expression[] { values });
    }
    
    @Override
    public SqmExpressible<T> getNodeType() {
        return this.expressibleType;
    }
    
    @Override
    public void applyInferableType(final SqmExpressible<?> type) {
        this.expressibleType = (SqmExpressible<T>)type;
    }
    
    private void applyInferableType(final Class<T> type) {
        if (type != null) {
            final EntityDomainType<T> entityDescriptor = this.nodeBuilder().getDomainModel().findEntityType(type);
            if (entityDescriptor != null) {
                this.expressibleType = entityDescriptor;
            }
            else {
                this.expressibleType = this.nodeBuilder().getTypeConfiguration().getBasicTypeForJavaType(type);
            }
        }
    }
    
    @Override
    public SqmExpression<Long> asLong() {
        return this.castAs(this.nodeBuilder().getTypeConfiguration().getBasicTypeForJavaType(Long.class));
    }
    
    @Override
    public SqmExpression<Integer> asInteger() {
        return this.castAs(this.nodeBuilder().getTypeConfiguration().getBasicTypeForJavaType(Integer.class));
    }
    
    @Override
    public SqmExpression<Float> asFloat() {
        return this.castAs(this.nodeBuilder().getTypeConfiguration().getBasicTypeForJavaType(Float.class));
    }
    
    @Override
    public SqmExpression<Double> asDouble() {
        return this.castAs(this.nodeBuilder().getTypeConfiguration().getBasicTypeForJavaType(Double.class));
    }
    
    @Override
    public SqmExpression<BigDecimal> asBigDecimal() {
        return this.castAs(this.nodeBuilder().getTypeConfiguration().getBasicTypeForJavaType(BigDecimal.class));
    }
    
    @Override
    public SqmExpression<BigInteger> asBigInteger() {
        return this.castAs(this.nodeBuilder().getTypeConfiguration().getBasicTypeForJavaType(BigInteger.class));
    }
    
    @Override
    public SqmExpression<String> asString() {
        return this.castAs(this.nodeBuilder().getTypeConfiguration().getBasicTypeForJavaType(String.class));
    }
    
    @Override
    public <X> SqmExpression<X> as(final Class<X> type) {
        return this.nodeBuilder().cast((JpaExpression<Object>)this, type);
    }
    
    @Override
    public JavaType<T> getJavaTypeDescriptor() {
        if (this.getNodeType() == null) {
            return null;
        }
        return this.getNodeType().getExpressibleJavaType();
    }
    
    @Override
    public Class<? extends T> getJavaType() {
        return this.getResultType();
    }
    
    @Override
    public <U> SqmSubQuery<U> subquery(final Class<U> type) {
        return new SqmSubQuery<U>(this, type, this.nodeBuilder());
    }
    
    @Override
    public String asLoggableText() {
        return "<sub-query>";
    }
    
    @Override
    public <T1> T1 accept(final SemanticQueryWalker<T1> walker) {
        return walker.visitSubQueryExpression(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append('(');
        super.appendHqlString(sb);
        sb.append(')');
    }
}
