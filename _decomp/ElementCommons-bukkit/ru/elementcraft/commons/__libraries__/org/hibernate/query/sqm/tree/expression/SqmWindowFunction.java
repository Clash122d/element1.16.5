// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaFunction;

public interface SqmWindowFunction<T> extends JpaFunction<T>, SqmExpression<T>
{
    SqmPredicate getFilter();
    
    Boolean getRespectNulls();
    
    Boolean getFromFirst();
}
