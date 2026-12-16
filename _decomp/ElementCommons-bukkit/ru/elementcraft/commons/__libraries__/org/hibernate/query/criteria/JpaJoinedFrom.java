// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;

public interface JpaJoinedFrom<O, T> extends JpaFrom<O, T>
{
    JpaJoinedFrom<O, T> on(final JpaExpression<Boolean> p0);
    
    JpaJoinedFrom<O, T> on(final Expression<Boolean> p0);
    
    JpaJoinedFrom<O, T> on(final JpaPredicate... p0);
    
    JpaJoinedFrom<O, T> on(final Predicate... p0);
    
    JpaPredicate getOn();
}
