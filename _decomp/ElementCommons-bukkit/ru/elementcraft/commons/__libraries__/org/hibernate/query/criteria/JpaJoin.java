// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Join;

public interface JpaJoin<O, T> extends JpaJoinedFrom<O, T>, Join<O, T>
{
    PersistentAttribute<? super O, ?> getAttribute();
    
    JpaJoin<O, T> on(final JpaExpression<Boolean> p0);
    
    JpaJoin<O, T> on(final Expression<Boolean> p0);
    
    JpaJoin<O, T> on(final JpaPredicate... p0);
    
    JpaJoin<O, T> on(final Predicate... p0);
    
     <S extends T> JpaJoin<O, S> treatAs(final Class<S> p0);
    
     <S extends T> JpaJoin<O, S> treatAs(final EntityDomainType<S> p0);
}
