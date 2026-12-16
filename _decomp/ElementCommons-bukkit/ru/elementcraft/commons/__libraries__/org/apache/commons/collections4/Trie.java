// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4;

import java.util.SortedMap;

public interface Trie<K, V> extends IterableSortedMap<K, V>
{
    SortedMap<K, V> prefixMap(final K p0);
}
