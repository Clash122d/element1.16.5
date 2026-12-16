// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.util.Collection;
import java.util.Set;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.DoubleCollection;
import java.util.Map;
import java.util.SortedMap;

public interface Reference2DoubleSortedMap<K> extends Reference2DoubleMap<K>, SortedMap<K, Double>
{
    Reference2DoubleSortedMap<K> subMap(final K p0, final K p1);
    
    Reference2DoubleSortedMap<K> headMap(final K p0);
    
    Reference2DoubleSortedMap<K> tailMap(final K p0);
    
    @Deprecated
    default ObjectSortedSet<Map.Entry<K, Double>> entrySet() {
        return (ObjectSortedSet<Map.Entry<K, Double>>)this.reference2DoubleEntrySet();
    }
    
    ObjectSortedSet<Reference2DoubleMap.Entry<K>> reference2DoubleEntrySet();
    
    ReferenceSortedSet<K> keySet();
    
    DoubleCollection values();
    
    Comparator<? super K> comparator();
    
    public interface FastSortedEntrySet<K> extends ObjectSortedSet<Reference2DoubleMap.Entry<K>>, FastEntrySet<K>
    {
        ObjectBidirectionalIterator<Reference2DoubleMap.Entry<K>> fastIterator();
        
        ObjectBidirectionalIterator<Reference2DoubleMap.Entry<K>> fastIterator(final Reference2DoubleMap.Entry<K> p0);
    }
}
