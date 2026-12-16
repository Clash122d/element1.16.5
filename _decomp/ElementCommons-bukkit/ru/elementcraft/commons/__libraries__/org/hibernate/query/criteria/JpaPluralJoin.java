// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Join;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PluralPersistentAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.PluralJoin;

public interface JpaPluralJoin<O, C, E> extends JpaJoin<O, E>, PluralJoin<O, C, E>
{
    PluralPersistentAttribute<? super O, C, E> getAttribute();
    
    JpaPluralJoin<O, ? extends C, E> on(final JpaExpression<Boolean> p0);
    
    JpaPluralJoin<O, ? extends C, E> on(final Expression<Boolean> p0);
    
    JpaPluralJoin<O, ? extends C, E> on(final JpaPredicate... p0);
    
    JpaPluralJoin<O, ? extends C, E> on(final Predicate... p0);
    
     <S extends E> JpaPluralJoin<O, ?, S> treatAs(final Class<S> p0);
    
     <S extends E> JpaPluralJoin<O, ?, S> treatAs(final EntityDomainType<S> p0);
}
