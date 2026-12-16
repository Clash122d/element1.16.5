// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.MapAttribute;

public interface MapPersistentAttribute<D, K, V> extends MapAttribute<D, K, V>, PluralPersistentAttribute<D, Map<K, V>, V>
{
    SqmPathSource<K> getKeyPathSource();
    
    SimpleDomainType<K> getKeyType();
}
