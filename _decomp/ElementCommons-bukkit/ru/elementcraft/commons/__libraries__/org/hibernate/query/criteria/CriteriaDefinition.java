// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Subquery;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.AbstractQuery;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.ParameterExpression;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Order;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TypedQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SelectionQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryProducer;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityManagerFactory;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.spi.HibernateCriteriaBuilderDelegate;

@Incubating
public abstract class CriteriaDefinition<R> extends HibernateCriteriaBuilderDelegate implements JpaCriteriaQuery<R>
{
    private final JpaCriteriaQuery<R> query;
    
    public CriteriaDefinition(final SessionFactory factory, final Class<R> resultType) {
        super(factory.getCriteriaBuilder());
        this.query = this.createQuery(resultType);
    }
    
    public CriteriaDefinition(final SessionFactory factory, final Class<R> resultType, final String baseHql) {
        super(factory.getCriteriaBuilder());
        this.query = this.createQuery(baseHql, resultType);
    }
    
    public CriteriaDefinition(final SessionFactory factory, final CriteriaQuery<R> baseQuery) {
        super(factory.getCriteriaBuilder());
        this.query = (JpaCriteriaQuery)baseQuery;
    }
    
    public CriteriaDefinition(final EntityManagerFactory factory, final Class<R> resultType) {
        super(factory.getCriteriaBuilder());
        this.query = this.createQuery(resultType);
    }
    
    public CriteriaDefinition(final EntityManagerFactory factory, final Class<R> resultType, final String baseHql) {
        super(factory.getCriteriaBuilder());
        this.query = this.createQuery(baseHql, resultType);
    }
    
    public CriteriaDefinition(final EntityManagerFactory factory, final CriteriaQuery<R> baseQuery) {
        super(factory.getCriteriaBuilder());
        this.query = (JpaCriteriaQuery)baseQuery;
    }
    
    public CriteriaDefinition(final SharedSessionContract session, final Class<R> resultType) {
        this(session.getFactory(), resultType);
    }
    
    public CriteriaDefinition(final SharedSessionContract session, final Class<R> resultType, final String baseHql) {
        this(session.getFactory(), resultType, baseHql);
    }
    
    public CriteriaDefinition(final SharedSessionContract session, final CriteriaQuery<R> baseQuery) {
        this(session.getFactory(), baseQuery);
    }
    
    public CriteriaDefinition(final EntityManager entityManager, final Class<R> resultType) {
        this(entityManager.getEntityManagerFactory(), resultType);
    }
    
    public CriteriaDefinition(final EntityManager entityManager, final Class<R> resultType, final String baseHql) {
        this(entityManager.getEntityManagerFactory(), resultType, baseHql);
    }
    
    public CriteriaDefinition(final EntityManager entityManager, final CriteriaQuery<R> baseQuery) {
        this(entityManager.getEntityManagerFactory(), baseQuery);
    }
    
    public SelectionQuery<R> createSelectionQuery(final QueryProducer session) {
        return session.createQuery(this.query);
    }
    
    public TypedQuery<R> createQuery(final EntityManager entityManager) {
        return entityManager.createQuery(this.query);
    }
    
    @Incubating
    public JpaCriteriaQuery<R> restrict(final Predicate predicate) {
        final JpaPredicate existing = this.getRestriction();
        return (existing == null) ? this.where(predicate) : this.where(existing, predicate);
    }
    
    @Override
    public JpaCriteriaQuery<R> select(final Selection<? extends R> selection) {
        return this.query.select(selection);
    }
    
    @Override
    public JpaCriteriaQuery<R> multiselect(final Selection<?>... selections) {
        return this.query.multiselect(selections);
    }
    
    @Override
    public JpaCriteriaQuery<R> multiselect(final List<Selection<?>> list) {
        return this.query.multiselect(list);
    }
    
    @Override
    public JpaCriteriaQuery<R> where(final Expression<Boolean> restriction) {
        return this.query.where(restriction);
    }
    
    @Override
    public JpaCriteriaQuery<R> where(final Predicate... restrictions) {
        return this.query.where(restrictions);
    }
    
    @Override
    public JpaCriteriaQuery<R> groupBy(final Expression... grouping) {
        return this.query.groupBy((Expression<?>[])grouping);
    }
    
    @Override
    public JpaCriteriaQuery<R> groupBy(final List<Expression<?>> grouping) {
        return this.query.groupBy(grouping);
    }
    
    @Override
    public JpaCriteriaQuery<R> having(final Expression<Boolean> restriction) {
        return this.query.having(restriction);
    }
    
    @Override
    public JpaCriteriaQuery<R> having(final Predicate... restrictions) {
        return this.query.having(restrictions);
    }
    
    @Override
    public JpaCriteriaQuery<R> orderBy(final Order... o) {
        return this.query.orderBy(o);
    }
    
    @Override
    public JpaCriteriaQuery<R> orderBy(final List<Order> o) {
        return this.query.orderBy(o);
    }
    
    @Override
    public JpaCriteriaQuery<R> distinct(final boolean distinct) {
        return this.query.distinct(distinct);
    }
    
    @Override
    public List<Order> getOrderList() {
        return this.query.getOrderList();
    }
    
    @Override
    public Set<ParameterExpression<?>> getParameters() {
        return this.query.getParameters();
    }
    
    @Override
    public <X> JpaRoot<X> from(final Class<X> entityClass) {
        return this.query.from(entityClass);
    }
    
    @Override
    public <X> JpaRoot<X> from(final EntityType<X> entity) {
        return this.query.from(entity);
    }
    
    @Override
    public <U> JpaSubQuery<U> subquery(final Class<U> type) {
        return this.query.subquery(type);
    }
    
    @Override
    public Set<Root<?>> getRoots() {
        return this.query.getRoots();
    }
    
    @Override
    public JpaSelection<R> getSelection() {
        return this.query.getSelection();
    }
    
    @Override
    public List<Expression<?>> getGroupList() {
        return this.query.getGroupList();
    }
    
    @Override
    public JpaPredicate getGroupRestriction() {
        return this.query.getGroupRestriction();
    }
    
    @Override
    public boolean isDistinct() {
        return this.query.isDistinct();
    }
    
    @Override
    public Class<R> getResultType() {
        return this.query.getResultType();
    }
    
    @Override
    public JpaPredicate getRestriction() {
        return this.query.getRestriction();
    }
    
    @Override
    public JpaExpression<Number> getOffset() {
        return this.query.getOffset();
    }
    
    @Override
    public JpaCriteriaQuery<R> offset(final JpaExpression<? extends Number> offset) {
        return this.query.offset(offset);
    }
    
    @Override
    public JpaCriteriaQuery<R> offset(final Number offset) {
        return this.query.offset(offset);
    }
    
    @Override
    public JpaExpression<Number> getFetch() {
        return this.query.getFetch();
    }
    
    @Override
    public JpaCriteriaQuery<R> fetch(final JpaExpression<? extends Number> fetch) {
        return this.query.fetch(fetch);
    }
    
    @Override
    public JpaCriteriaQuery<R> fetch(final JpaExpression<? extends Number> fetch, final FetchClauseType fetchClauseType) {
        return this.query.fetch(fetch, fetchClauseType);
    }
    
    @Override
    public JpaCriteriaQuery<R> fetch(final Number fetch) {
        return this.query.fetch(fetch);
    }
    
    @Override
    public JpaCriteriaQuery<R> fetch(final Number fetch, final FetchClauseType fetchClauseType) {
        return this.query.fetch(fetch, fetchClauseType);
    }
    
    @Override
    public FetchClauseType getFetchClauseType() {
        return this.query.getFetchClauseType();
    }
    
    @Override
    public List<Root<?>> getRootList() {
        return this.query.getRootList();
    }
    
    @Override
    public Collection<? extends JpaCteCriteria<?>> getCteCriterias() {
        return this.query.getCteCriterias();
    }
    
    @Override
    public <T> JpaCteCriteria<T> getCteCriteria(final String cteName) {
        return this.query.getCteCriteria(cteName);
    }
    
    @Override
    public <T> JpaCteCriteria<T> with(final AbstractQuery<T> criteria) {
        return this.query.with(criteria);
    }
    
    @Override
    public <T> JpaCteCriteria<T> withRecursiveUnionAll(final AbstractQuery<T> baseCriteria, final Function<JpaCteCriteria<T>, AbstractQuery<T>> recursiveCriteriaProducer) {
        return this.query.withRecursiveUnionAll(baseCriteria, recursiveCriteriaProducer);
    }
    
    @Override
    public <T> JpaCteCriteria<T> withRecursiveUnionDistinct(final AbstractQuery<T> baseCriteria, final Function<JpaCteCriteria<T>, AbstractQuery<T>> recursiveCriteriaProducer) {
        return this.query.withRecursiveUnionDistinct(baseCriteria, recursiveCriteriaProducer);
    }
    
    @Override
    public <T> JpaCteCriteria<T> with(final String name, final AbstractQuery<T> criteria) {
        return this.query.with(name, criteria);
    }
    
    @Override
    public <T> JpaCteCriteria<T> withRecursiveUnionAll(final String name, final AbstractQuery<T> baseCriteria, final Function<JpaCteCriteria<T>, AbstractQuery<T>> recursiveCriteriaProducer) {
        return this.query.withRecursiveUnionAll(name, baseCriteria, recursiveCriteriaProducer);
    }
    
    @Override
    public <T> JpaCteCriteria<T> withRecursiveUnionDistinct(final String name, final AbstractQuery<T> baseCriteria, final Function<JpaCteCriteria<T>, AbstractQuery<T>> recursiveCriteriaProducer) {
        return this.query.withRecursiveUnionDistinct(name, baseCriteria, recursiveCriteriaProducer);
    }
    
    @Override
    public JpaQueryStructure<R> getQuerySpec() {
        return this.query.getQuerySpec();
    }
    
    @Override
    public JpaQueryPart<R> getQueryPart() {
        return this.query.getQueryPart();
    }
    
    @Override
    public <X> JpaDerivedRoot<X> from(final Subquery<X> subquery) {
        return this.query.from(subquery);
    }
    
    @Override
    public <X> JpaRoot<X> from(final JpaCteCriteria<X> cte) {
        return this.query.from(cte);
    }
    
    @Override
    public JpaCriteriaQuery<Long> createCountQuery() {
        return this.query.createCountQuery();
    }
}
