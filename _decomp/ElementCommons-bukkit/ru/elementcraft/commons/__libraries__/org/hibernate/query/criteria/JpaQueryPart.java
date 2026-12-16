// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import java.util.List;

public interface JpaQueryPart<T> extends JpaCriteriaNode
{
    List<? extends JpaOrder> getSortSpecifications();
    
    JpaQueryPart<T> setSortSpecifications(final List<? extends JpaOrder> p0);
    
    JpaExpression<? extends Number> getOffset();
    
    JpaQueryPart<T> setOffset(final JpaExpression<? extends Number> p0);
    
    JpaExpression<? extends Number> getFetch();
    
    JpaQueryPart<T> setFetch(final JpaExpression<? extends Number> p0);
    
    JpaQueryPart<T> setFetch(final JpaExpression<? extends Number> p0, final FetchClauseType p1);
    
    FetchClauseType getFetchClauseType();
}
