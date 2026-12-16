// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.ListJoin;
import java.util.List;

public interface JpaListJoin<O, T> extends JpaPluralJoin<O, List<T>, T>, ListJoin<O, T>
{
    JpaListJoin<O, T> on(final JpaExpression<Boolean> p0);
    
    JpaListJoin<O, T> on(final Expression<Boolean> p0);
    
    JpaListJoin<O, T> on(final JpaPredicate... p0);
    
    JpaListJoin<O, T> on(final Predicate... p0);
    
     <S extends T> JpaListJoin<O, S> treatAs(final Class<S> p0);
    
     <S extends T> JpaListJoin<O, S> treatAs(final EntityDomainType<S> p0);
}
