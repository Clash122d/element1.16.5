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
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.DoubleCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Float2DoubleSortedMap extends Float2DoubleMap, SortedMap<Float, Double>
{
    Float2DoubleSortedMap subMap(final float p0, final float p1);
    
    Float2DoubleSortedMap headMap(final float p0);
    
    Float2DoubleSortedMap tailMap(final float p0);
    
    float firstFloatKey();
    
    float lastFloatKey();
    
    @Deprecated
    default Float2DoubleSortedMap subMap(final Float from, final Float to) {
        return this.subMap((float)from, (float)to);
    }
    
    @Deprecated
    default Float2DoubleSortedMap headMap(final Float to) {
        return this.headMap((float)to);
    }
    
    @Deprecated
    default Float2DoubleSortedMap tailMap(final Float from) {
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
    default ObjectSortedSet<Map.Entry<Float, Double>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Float, Double>>)this.float2DoubleEntrySet();
    }
    
    ObjectSortedSet<Float2DoubleMap.Entry> float2DoubleEntrySet();
    
    FloatSortedSet keySet();
    
    DoubleCollection values();
    
    FloatComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Float2DoubleMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Float2DoubleMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Float2DoubleMap.Entry> fastIterator(final Float2DoubleMap.Entry p0);
    }
}
