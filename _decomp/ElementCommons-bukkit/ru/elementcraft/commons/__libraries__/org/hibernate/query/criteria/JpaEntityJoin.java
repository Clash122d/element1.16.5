// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;

public interface JpaEntityJoin<T> extends JpaJoinedFrom<T, T>
{
    EntityDomainType<T> getModel();
    
    JpaEntityJoin<T> on(final JpaExpression<Boolean> p0);
    
    JpaEntityJoin<T> on(final Expression<Boolean> p0);
    
    JpaEntityJoin<T> on(final JpaPredicate... p0);
    
    JpaEntityJoin<T> on(final Predicate... p0);
}
