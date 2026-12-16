// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CollectionJoin;
import java.util.Collection;

public interface JpaCollectionJoin<O, T> extends JpaPluralJoin<O, Collection<T>, T>, CollectionJoin<O, T>
{
    JpaCollectionJoin<O, T> on(final JpaExpression<Boolean> p0);
    
    JpaCollectionJoin<O, T> on(final Expression<Boolean> p0);
    
    JpaCollectionJoin<O, T> on(final JpaPredicate... p0);
    
    JpaCollectionJoin<O, T> on(final Predicate... p0);
    
     <S extends T> JpaCollectionJoin<O, S> treatAs(final Class<S> p0);
    
     <S extends T> JpaCollectionJoin<O, S> treatAs(final EntityDomainType<S> p0);
}
