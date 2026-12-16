// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import java.util.List;
import java.util.Set;

public interface JpaQueryStructure<T> extends JpaQueryPart<T>
{
    boolean isDistinct();
    
    JpaQueryStructure<T> setDistinct(final boolean p0);
    
    JpaSelection<T> getSelection();
    
    JpaQueryStructure<T> setSelection(final JpaSelection<T> p0);
    
    Set<? extends JpaRoot<?>> getRoots();
    
    List<? extends JpaRoot<?>> getRootList();
    
    JpaQueryStructure<T> addRoot(final JpaRoot<?> p0);
    
    JpaPredicate getRestriction();
    
    JpaQueryStructure<T> setRestriction(final JpaPredicate p0);
    
    JpaQueryStructure<T> setRestriction(final Expression<Boolean> p0);
    
    JpaQueryStructure<T> setRestriction(final Predicate... p0);
    
    List<? extends JpaExpression<?>> getGroupingExpressions();
    
    JpaQueryStructure<T> setGroupingExpressions(final List<? extends JpaExpression<?>> p0);
    
    JpaQueryStructure<T> setGroupingExpressions(final JpaExpression<?>... p0);
    
    JpaPredicate getGroupRestriction();
    
    JpaQueryStructure<T> setGroupRestriction(final JpaPredicate p0);
    
    JpaQueryStructure<T> setGroupRestriction(final Expression<Boolean> p0);
    
    JpaQueryStructure<T> setGroupRestriction(final Predicate... p0);
    
    JpaQueryStructure<T> setSortSpecifications(final List<? extends JpaOrder> p0);
    
    JpaQueryStructure<T> setOffset(final JpaExpression<? extends Number> p0);
    
    JpaQueryStructure<T> setFetch(final JpaExpression<? extends Number> p0);
    
    JpaQueryStructure<T> setFetch(final JpaExpression<? extends Number> p0, final FetchClauseType p1);
}
