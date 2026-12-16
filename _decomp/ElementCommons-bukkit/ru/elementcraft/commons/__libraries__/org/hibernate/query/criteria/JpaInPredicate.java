// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;

public interface JpaInPredicate<T> extends JpaPredicate, CriteriaBuilder.In<T>
{
    JpaExpression<T> getExpression();
    
    JpaInPredicate<T> value(final T p0);
    
    JpaInPredicate<T> value(final JpaExpression<? extends T> p0);
}
