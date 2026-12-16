// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.AbstractQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.ParameterExpression;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Order;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;

public interface JpaCriteriaQuery<T> extends CriteriaQuery<T>, JpaQueryableCriteria<T>, JpaSelectCriteria<T>
{
    JpaCriteriaQuery<Long> createCountQuery();
    
    JpaExpression<Number> getOffset();
    
    JpaCriteriaQuery<T> offset(final JpaExpression<? extends Number> p0);
    
    JpaCriteriaQuery<T> offset(final Number p0);
    
    JpaExpression<Number> getFetch();
    
    JpaCriteriaQuery<T> fetch(final JpaExpression<? extends Number> p0);
    
    JpaCriteriaQuery<T> fetch(final JpaExpression<? extends Number> p0, final FetchClauseType p1);
    
    JpaCriteriaQuery<T> fetch(final Number p0);
    
    JpaCriteriaQuery<T> fetch(final Number p0, final FetchClauseType p1);
    
    FetchClauseType getFetchClauseType();
    
    List<Root<?>> getRootList();
    
    default List<Order> getOrderList() {
        return (List<Order>)this.getQueryPart().getSortSpecifications();
    }
    
    Set<ParameterExpression<?>> getParameters();
    
     <X> JpaRoot<X> from(final Class<X> p0);
    
     <X> JpaRoot<X> from(final EntityType<X> p0);
    
    JpaCriteriaQuery<T> distinct(final boolean p0);
    
    JpaCriteriaQuery<T> select(final Selection<? extends T> p0);
    
    JpaCriteriaQuery<T> multiselect(final Selection<?>... p0);
    
    JpaCriteriaQuery<T> multiselect(final List<Selection<?>> p0);
    
    JpaCriteriaQuery<T> where(final Expression<Boolean> p0);
    
    JpaCriteriaQuery<T> where(final Predicate... p0);
    
    JpaCriteriaQuery<T> groupBy(final Expression<?>... p0);
    
    JpaCriteriaQuery<T> groupBy(final List<Expression<?>> p0);
    
    JpaCriteriaQuery<T> having(final Expression<Boolean> p0);
    
    JpaCriteriaQuery<T> having(final Predicate... p0);
    
    JpaCriteriaQuery<T> orderBy(final Order... p0);
    
    JpaCriteriaQuery<T> orderBy(final List<Order> p0);
}
