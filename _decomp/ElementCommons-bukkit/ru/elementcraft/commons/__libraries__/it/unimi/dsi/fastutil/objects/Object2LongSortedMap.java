// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.util.Collection;
import java.util.Set;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.LongCollection;
import java.util.Map;
import java.util.SortedMap;

public interface Object2LongSortedMap<K> extends Object2LongMap<K>, SortedMap<K, Long>
{
    Object2LongSortedMap<K> subMap(final K p0, final K p1);
    
    Object2LongSortedMap<K> headMap(final K p0);
    
    Object2LongSortedMap<K> tailMap(final K p0);
    
    @Deprecated
    default ObjectSortedSet<Map.Entry<K, Long>> entrySet() {
        return (ObjectSortedSet<Map.Entry<K, Long>>)this.object2LongEntrySet();
    }
    
    ObjectSortedSet<Object2LongMap.Entry<K>> object2LongEntrySet();
    
    ObjectSortedSet<K> keySet();
    
    LongCollection values();
    
    Comparator<? super K> comparator();
    
    public interface FastSortedEntrySet<K> extends ObjectSortedSet<Object2LongMap.Entry<K>>, FastEntrySet<K>
    {
        ObjectBidirectionalIterator<Object2LongMap.Entry<K>> fastIterator();
        
        ObjectBidirectionalIterator<Object2LongMap.Entry<K>> fastIterator(final Object2LongMap.Entry<K> p0);
    }
}
