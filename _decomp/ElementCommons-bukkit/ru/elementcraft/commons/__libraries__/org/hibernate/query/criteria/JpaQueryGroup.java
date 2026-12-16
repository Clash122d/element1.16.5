// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SetOperator;
import java.util.List;

public interface JpaQueryGroup<T> extends JpaQueryPart<T>
{
    List<? extends JpaQueryPart<T>> getQueryParts();
    
    SetOperator getSetOperator();
    
    void setSetOperator(final SetOperator p0);
    
    JpaQueryGroup<T> setSortSpecifications(final List<? extends JpaOrder> p0);
    
    JpaQueryGroup<T> setOffset(final JpaExpression<? extends Number> p0);
    
    JpaQueryGroup<T> setFetch(final JpaExpression<? extends Number> p0);
    
    JpaQueryGroup<T> setFetch(final JpaExpression<? extends Number> p0, final FetchClauseType p1);
}
