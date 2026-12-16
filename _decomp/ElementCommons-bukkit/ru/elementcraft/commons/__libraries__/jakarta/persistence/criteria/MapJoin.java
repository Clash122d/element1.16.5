// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.MapAttribute;
import java.util.Map;

public interface MapJoin<Z, K, V> extends PluralJoin<Z, Map<K, V>, V>
{
    MapJoin<Z, K, V> on(final Expression<Boolean> p0);
    
    MapJoin<Z, K, V> on(final Predicate... p0);
    
    MapAttribute<? super Z, K, V> getModel();
    
    Path<K> key();
    
    Path<V> value();
    
    Expression<Map.Entry<K, V>> entry();
}
