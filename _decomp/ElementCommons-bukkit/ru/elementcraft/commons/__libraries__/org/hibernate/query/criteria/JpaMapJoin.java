// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.MapJoin;
import java.util.Map;

public interface JpaMapJoin<O, K, V> extends JpaPluralJoin<O, Map<K, V>, V>, MapJoin<O, K, V>
{
    JpaMapJoin<O, K, V> on(final JpaExpression<Boolean> p0);
    
    JpaMapJoin<O, K, V> on(final Expression<Boolean> p0);
    
    JpaMapJoin<O, K, V> on(final JpaPredicate... p0);
    
    JpaMapJoin<O, K, V> on(final Predicate... p0);
    
     <S extends V> JpaMapJoin<O, K, S> treatAs(final Class<S> p0);
    
     <S extends V> JpaMapJoin<O, K, S> treatAs(final EntityDomainType<S> p0);
}
