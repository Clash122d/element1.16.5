// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.util.Collection;
import java.util.Set;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.CharCollection;
import java.util.Map;
import java.util.SortedMap;

public interface Object2CharSortedMap<K> extends Object2CharMap<K>, SortedMap<K, Character>
{
    Object2CharSortedMap<K> subMap(final K p0, final K p1);
    
    Object2CharSortedMap<K> headMap(final K p0);
    
    Object2CharSortedMap<K> tailMap(final K p0);
    
    @Deprecated
    default ObjectSortedSet<Map.Entry<K, Character>> entrySet() {
        return (ObjectSortedSet<Map.Entry<K, Character>>)this.object2CharEntrySet();
    }
    
    ObjectSortedSet<Object2CharMap.Entry<K>> object2CharEntrySet();
    
    ObjectSortedSet<K> keySet();
    
    CharCollection values();
    
    Comparator<? super K> comparator();
    
    public interface FastSortedEntrySet<K> extends ObjectSortedSet<Object2CharMap.Entry<K>>, FastEntrySet<K>
    {
        ObjectBidirectionalIterator<Object2CharMap.Entry<K>> fastIterator();
        
        ObjectBidirectionalIterator<Object2CharMap.Entry<K>> fastIterator(final Object2CharMap.Entry<K> p0);
    }
}
