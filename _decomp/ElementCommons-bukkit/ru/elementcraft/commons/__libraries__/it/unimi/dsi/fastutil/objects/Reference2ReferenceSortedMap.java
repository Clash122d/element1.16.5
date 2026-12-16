// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.util.Collection;
import java.util.Set;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;

public interface Reference2ReferenceSortedMap<K, V> extends Reference2ReferenceMap<K, V>, SortedMap<K, V>
{
    Reference2ReferenceSortedMap<K, V> subMap(final K p0, final K p1);
    
    Reference2ReferenceSortedMap<K, V> headMap(final K p0);
    
    Reference2ReferenceSortedMap<K, V> tailMap(final K p0);
    
    default ObjectSortedSet<Map.Entry<K, V>> entrySet() {
        return (ObjectSortedSet<Map.Entry<K, V>>)this.reference2ReferenceEntrySet();
    }
    
    ObjectSortedSet<Reference2ReferenceMap.Entry<K, V>> reference2ReferenceEntrySet();
    
    ReferenceSortedSet<K> keySet();
    
    ReferenceCollection<V> values();
    
    Comparator<? super K> comparator();
    
    public interface FastSortedEntrySet<K, V> extends ObjectSortedSet<Reference2ReferenceMap.Entry<K, V>>, FastEntrySet<K, V>
    {
        ObjectBidirectionalIterator<Reference2ReferenceMap.Entry<K, V>> fastIterator();
        
        ObjectBidirectionalIterator<Reference2ReferenceMap.Entry<K, V>> fastIterator(final Reference2ReferenceMap.Entry<K, V> p0);
    }
}
