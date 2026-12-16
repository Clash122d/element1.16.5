// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaInPredicate;

public interface SqmInPredicate<T> extends SqmNegatablePredicate, JpaInPredicate<T>
{
    SqmExpression<T> getTestExpression();
}
