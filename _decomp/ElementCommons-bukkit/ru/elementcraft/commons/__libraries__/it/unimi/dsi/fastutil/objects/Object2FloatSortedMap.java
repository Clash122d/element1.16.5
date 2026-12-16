// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.util.Collection;
import java.util.Set;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.FloatCollection;
import java.util.Map;
import java.util.SortedMap;

public interface Object2FloatSortedMap<K> extends Object2FloatMap<K>, SortedMap<K, Float>
{
    Object2FloatSortedMap<K> subMap(final K p0, final K p1);
    
    Object2FloatSortedMap<K> headMap(final K p0);
    
    Object2FloatSortedMap<K> tailMap(final K p0);
    
    @Deprecated
    default ObjectSortedSet<Map.Entry<K, Float>> entrySet() {
        return (ObjectSortedSet<Map.Entry<K, Float>>)this.object2FloatEntrySet();
    }
    
    ObjectSortedSet<Object2FloatMap.Entry<K>> object2FloatEntrySet();
    
    ObjectSortedSet<K> keySet();
    
    FloatCollection values();
    
    Comparator<? super K> comparator();
    
    public interface FastSortedEntrySet<K> extends ObjectSortedSet<Object2FloatMap.Entry<K>>, FastEntrySet<K>
    {
        ObjectBidirectionalIterator<Object2FloatMap.Entry<K>> fastIterator();
        
        ObjectBidirectionalIterator<Object2FloatMap.Entry<K>> fastIterator(final Object2FloatMap.Entry<K> p0);
    }
}
