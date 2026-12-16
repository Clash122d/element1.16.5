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

public interface Reference2LongSortedMap<K> extends Reference2LongMap<K>, SortedMap<K, Long>
{
    Reference2LongSortedMap<K> subMap(final K p0, final K p1);
    
    Reference2LongSortedMap<K> headMap(final K p0);
    
    Reference2LongSortedMap<K> tailMap(final K p0);
    
    @Deprecated
    default ObjectSortedSet<Map.Entry<K, Long>> entrySet() {
        return (ObjectSortedSet<Map.Entry<K, Long>>)this.reference2LongEntrySet();
    }
    
    ObjectSortedSet<Reference2LongMap.Entry<K>> reference2LongEntrySet();
    
    ReferenceSortedSet<K> keySet();
    
    LongCollection values();
    
    Comparator<? super K> comparator();
    
    public interface FastSortedEntrySet<K> extends ObjectSortedSet<Reference2LongMap.Entry<K>>, FastEntrySet<K>
    {
        ObjectBidirectionalIterator<Reference2LongMap.Entry<K>> fastIterator();
        
        ObjectBidirectionalIterator<Reference2LongMap.Entry<K>> fastIterator(final Reference2LongMap.Entry<K> p0);
    }
}
