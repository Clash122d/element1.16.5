// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4;

import java.util.Collection;
import java.util.List;

public interface ListValuedMap<K, V> extends MultiValuedMap<K, V>
{
    List<V> get(final K p0);
    
    List<V> remove(final Object p0);
}
