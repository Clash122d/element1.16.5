// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel;

import java.util.Map;

public interface MapAttribute<X, K, V> extends PluralAttribute<X, Map<K, V>, V>
{
    Class<K> getKeyJavaType();
    
    Type<K> getKeyType();
}
