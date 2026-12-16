// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4;

import java.util.Collection;
import java.util.Set;

public interface SetValuedMap<K, V> extends MultiValuedMap<K, V>
{
    Set<V> get(final K p0);
    
    Set<V> remove(final Object p0);
}
