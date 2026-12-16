// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

import java.util.Set;
import java.util.List;

public interface Subquery<T> extends AbstractQuery<T>, Expression<T>
{
    Subquery<T> select(final Expression<T> p0);
    
    Subquery<T> where(final Expression<Boolean> p0);
    
    Subquery<T> where(final Predicate... p0);
    
    Subquery<T> groupBy(final Expression<?>... p0);
    
    Subquery<T> groupBy(final List<Expression<?>> p0);
    
    Subquery<T> having(final Expression<Boolean> p0);
    
    Subquery<T> having(final Predicate... p0);
    
    Subquery<T> distinct(final boolean p0);
    
     <Y> Root<Y> correlate(final Root<Y> p0);
    
     <X, Y> Join<X, Y> correlate(final Join<X, Y> p0);
    
     <X, Y> CollectionJoin<X, Y> correlate(final CollectionJoin<X, Y> p0);
    
     <X, Y> SetJoin<X, Y> correlate(final SetJoin<X, Y> p0);
    
     <X, Y> ListJoin<X, Y> correlate(final ListJoin<X, Y> p0);
    
     <X, K, V> MapJoin<X, K, V> correlate(final MapJoin<X, K, V> p0);
    
    AbstractQuery<?> getParent();
    
    CommonAbstractCriteria getContainingQuery();
    
    Expression<T> getSelection();
    
    Set<Join<?, ?>> getCorrelatedJoins();
}
