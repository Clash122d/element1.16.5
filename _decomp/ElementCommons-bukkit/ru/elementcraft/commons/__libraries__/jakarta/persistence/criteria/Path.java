// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

import java.util.Map;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.MapAttribute;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;

public interface Path<X> extends Expression<X>
{
    Bindable<X> getModel();
    
    Path<?> getParentPath();
    
     <Y> Path<Y> get(final SingularAttribute<? super X, Y> p0);
    
     <E, C extends Collection<E>> Expression<C> get(final PluralAttribute<X, C, E> p0);
    
     <K, V, M extends Map<K, V>> Expression<M> get(final MapAttribute<X, K, V> p0);
    
    Expression<Class<? extends X>> type();
    
     <Y> Path<Y> get(final String p0);
}
