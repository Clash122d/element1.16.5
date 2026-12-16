// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.util.Collection;
import java.util.Set;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.BooleanCollection;
import java.util.Map;
import java.util.SortedMap;

public interface Reference2BooleanSortedMap<K> extends Reference2BooleanMap<K>, SortedMap<K, Boolean>
{
    Reference2BooleanSortedMap<K> subMap(final K p0, final K p1);
    
    Reference2BooleanSortedMap<K> headMap(final K p0);
    
    Reference2BooleanSortedMap<K> tailMap(final K p0);
    
    @Deprecated
    default ObjectSortedSet<Map.Entry<K, Boolean>> entrySet() {
        return (ObjectSortedSet<Map.Entry<K, Boolean>>)this.reference2BooleanEntrySet();
    }
    
    ObjectSortedSet<Reference2BooleanMap.Entry<K>> reference2BooleanEntrySet();
    
    ReferenceSortedSet<K> keySet();
    
    BooleanCollection values();
    
    Comparator<? super K> comparator();
    
    public interface FastSortedEntrySet<K> extends ObjectSortedSet<Reference2BooleanMap.Entry<K>>, FastEntrySet<K>
    {
        ObjectBidirectionalIterator<Reference2BooleanMap.Entry<K>> fastIterator();
        
        ObjectBidirectionalIterator<Reference2BooleanMap.Entry<K>> fastIterator(final Reference2BooleanMap.Entry<K> p0);
    }
}
