// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;

public interface JpaSearchedCase<T> extends JpaExpression<T>, CriteriaBuilder.Case<T>
{
    JpaSearchedCase<T> when(final Expression<Boolean> p0, final T p1);
    
    JpaSearchedCase<T> when(final Expression<Boolean> p0, final Expression<? extends T> p1);
    
    JpaExpression<T> otherwise(final T p0);
    
    JpaExpression<T> otherwise(final Expression<? extends T> p0);
}
