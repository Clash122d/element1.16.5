// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

import java.util.Set;
import java.util.List;

public interface CriteriaQuery<T> extends AbstractQuery<T>
{
    CriteriaQuery<T> select(final Selection<? extends T> p0);
    
    CriteriaQuery<T> multiselect(final Selection<?>... p0);
    
    CriteriaQuery<T> multiselect(final List<Selection<?>> p0);
    
    CriteriaQuery<T> where(final Expression<Boolean> p0);
    
    CriteriaQuery<T> where(final Predicate... p0);
    
    CriteriaQuery<T> groupBy(final Expression<?>... p0);
    
    CriteriaQuery<T> groupBy(final List<Expression<?>> p0);
    
    CriteriaQuery<T> having(final Expression<Boolean> p0);
    
    CriteriaQuery<T> having(final Predicate... p0);
    
    CriteriaQuery<T> orderBy(final Order... p0);
    
    CriteriaQuery<T> orderBy(final List<Order> p0);
    
    CriteriaQuery<T> distinct(final boolean p0);
    
    List<Order> getOrderList();
    
    Set<ParameterExpression<?>> getParameters();
}
