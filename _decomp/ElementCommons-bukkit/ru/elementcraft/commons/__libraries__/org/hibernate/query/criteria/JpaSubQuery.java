// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.AbstractQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.MapJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.ListJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.SetJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CollectionJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Join;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Order;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Subquery;

public interface JpaSubQuery<T> extends Subquery<T>, JpaSelectCriteria<T>, JpaExpression<T>, JpaCteContainer
{
    JpaSubQuery<T> multiselect(final Selection<?>... p0);
    
    JpaSubQuery<T> multiselect(final List<Selection<?>> p0);
    
     <X> JpaCrossJoin<X> correlate(final JpaCrossJoin<X> p0);
    
     <X> JpaEntityJoin<X> correlate(final JpaEntityJoin<X> p0);
    
    JpaExpression<Number> getOffset();
    
    JpaSubQuery<T> offset(final JpaExpression<? extends Number> p0);
    
    JpaSubQuery<T> offset(final Number p0);
    
    JpaExpression<Number> getFetch();
    
    JpaSubQuery<T> fetch(final JpaExpression<? extends Number> p0);
    
    JpaSubQuery<T> fetch(final JpaExpression<? extends Number> p0, final FetchClauseType p1);
    
    JpaSubQuery<T> fetch(final Number p0);
    
    JpaSubQuery<T> fetch(final Number p0, final FetchClauseType p1);
    
    FetchClauseType getFetchClauseType();
    
    List<JpaOrder> getOrderList();
    
    JpaSubQuery<T> orderBy(final Order... p0);
    
    JpaSubQuery<T> orderBy(final List<Order> p0);
    
    JpaSubQuery<T> distinct(final boolean p0);
    
    JpaExpression<T> getSelection();
    
    JpaSubQuery<T> select(final Expression<T> p0);
    
    JpaSubQuery<T> where(final Expression<Boolean> p0);
    
    JpaSubQuery<T> where(final Predicate... p0);
    
    JpaSubQuery<T> groupBy(final Expression<?>... p0);
    
    JpaSubQuery<T> groupBy(final List<Expression<?>> p0);
    
    JpaSubQuery<T> having(final Expression<Boolean> p0);
    
    JpaSubQuery<T> having(final Predicate... p0);
    
     <Y> JpaRoot<Y> correlate(final Root<Y> p0);
    
     <X, Y> JpaJoin<X, Y> correlate(final Join<X, Y> p0);
    
     <X, Y> JpaCollectionJoin<X, Y> correlate(final CollectionJoin<X, Y> p0);
    
     <X, Y> JpaSetJoin<X, Y> correlate(final SetJoin<X, Y> p0);
    
     <X, Y> JpaListJoin<X, Y> correlate(final ListJoin<X, Y> p0);
    
     <X, K, V> JpaMapJoin<X, K, V> correlate(final MapJoin<X, K, V> p0);
}
