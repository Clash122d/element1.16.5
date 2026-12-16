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
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Float2FloatSortedMap extends Float2FloatMap, SortedMap<Float, Float>
{
    Float2FloatSortedMap subMap(final float p0, final float p1);
    
    Float2FloatSortedMap headMap(final float p0);
    
    Float2FloatSortedMap tailMap(final float p0);
    
    float firstFloatKey();
    
    float lastFloatKey();
    
    @Deprecated
    default Float2FloatSortedMap subMap(final Float from, final Float to) {
        return this.subMap((float)from, (float)to);
    }
    
    @Deprecated
    default Float2FloatSortedMap headMap(final Float to) {
        return this.headMap((float)to);
    }
    
    @Deprecated
    default Float2FloatSortedMap tailMap(final Float from) {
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
    default ObjectSortedSet<Map.Entry<Float, Float>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Float, Float>>)this.float2FloatEntrySet();
    }
    
    ObjectSortedSet<Float2FloatMap.Entry> float2FloatEntrySet();
    
    FloatSortedSet keySet();
    
    FloatCollection values();
    
    FloatComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Float2FloatMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Float2FloatMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Float2FloatMap.Entry> fastIterator(final Float2FloatMap.Entry p0);
    }
}
