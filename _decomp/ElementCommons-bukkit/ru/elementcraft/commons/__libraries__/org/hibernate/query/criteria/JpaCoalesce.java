// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;

public interface JpaCoalesce<T> extends JpaExpression<T>, CriteriaBuilder.Coalesce<T>
{
    JpaCoalesce<T> value(final T p0);
    
    JpaCoalesce<T> value(final Expression<? extends T> p0);
    
    JpaCoalesce<T> value(final JpaExpression<? extends T> p0);
    
    JpaCoalesce<T> values(final T... p0);
}
