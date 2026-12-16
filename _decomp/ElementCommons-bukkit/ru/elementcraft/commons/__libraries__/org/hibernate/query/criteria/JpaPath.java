// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.MapAttribute;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;

public interface JpaPath<T> extends JpaExpression<T>, Path<T>
{
    NavigablePath getNavigablePath();
    
    JpaPath<?> getLhs();
    
     <S extends T> JpaPath<S> treatAs(final Class<S> p0);
    
     <S extends T> JpaPath<S> treatAs(final EntityDomainType<S> p0);
    
    default JpaPath<?> getParentPath() {
        return this.getLhs();
    }
    
     <Y> JpaPath<Y> get(final SingularAttribute<? super T, Y> p0);
    
     <E, C extends Collection<E>> JpaExpression<C> get(final PluralAttribute<T, C, E> p0);
    
     <K, V, M extends Map<K, V>> JpaExpression<M> get(final MapAttribute<T, K, V> p0);
    
    JpaExpression<Class<? extends T>> type();
    
     <Y> JpaPath<Y> get(final String p0);
}
