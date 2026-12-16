// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;

public interface JpaSimpleCase<C, R> extends JpaExpression<R>, CriteriaBuilder.SimpleCase<C, R>
{
    JpaExpression<C> getExpression();
    
    JpaSimpleCase<C, R> when(final C p0, final R p1);
    
    JpaSimpleCase<C, R> when(final C p0, final Expression<? extends R> p1);
    
    JpaSimpleCase<C, R> when(final Expression<? extends C> p0, final R p1);
    
    JpaSimpleCase<C, R> when(final Expression<? extends C> p0, final Expression<? extends R> p1);
    
    JpaSimpleCase<C, R> otherwise(final R p0);
    
    JpaSimpleCase<C, R> otherwise(final Expression<? extends R> p0);
}
