// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
import java.util.Comparator;
import java.util.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSet;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Float2IntSortedMap extends Float2IntMap, SortedMap<Float, Integer>
{
    Float2IntSortedMap subMap(final float p0, final float p1);
    
    Float2IntSortedMap headMap(final float p0);
    
    Float2IntSortedMap tailMap(final float p0);
    
    float firstFloatKey();
    
    float lastFloatKey();
    
    @Deprecated
    default Float2IntSortedMap subMap(final Float from, final Float to) {
        return this.subMap((float)from, (float)to);
    }
    
    @Deprecated
    default Float2IntSortedMap headMap(final Float to) {
        return this.headMap((float)to);
    }
    
    @Deprecated
    default Float2IntSortedMap tailMap(final Float from) {
        return this.tailMap((float)from);
    }
    
    @Deprecated
    default Float firstKey() {
        return this.firstFloatKey();
    }
    
    @Deprecated
    default Float lastKey() {
        return this.lastFloatKey();
    }
    
    @Deprecated
    default ObjectSortedSet<Map.Entry<Float, Integer>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Float, Integer>>)this.float2IntEntrySet();
    }
    
    ObjectSortedSet<Float2IntMap.Entry> float2IntEntrySet();
    
    FloatSortedSet keySet();
    
    IntCollection values();
    
    FloatComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Float2IntMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Float2IntMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Float2IntMap.Entry> fastIterator(final Float2IntMap.Entry p0);
    }
}
