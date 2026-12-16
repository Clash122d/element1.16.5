// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4;

public interface OrderedBidiMap<K, V> extends BidiMap<K, V>, OrderedMap<K, V>
{
    OrderedBidiMap<V, K> inverseBidiMap();
}
