// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface JpaDerivedJoin<T> extends JpaDerivedFrom<T>, JpaJoinedFrom<T, T>
{
    boolean isLateral();
    
    JpaDerivedJoin<T> on(final JpaExpression<Boolean> p0);
    
    JpaDerivedJoin<T> on(final Expression<Boolean> p0);
    
    JpaDerivedJoin<T> on(final JpaPredicate... p0);
    
    JpaDerivedJoin<T> on(final Predicate... p0);
}
