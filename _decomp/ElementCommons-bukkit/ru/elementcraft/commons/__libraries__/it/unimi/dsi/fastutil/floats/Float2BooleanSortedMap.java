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
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.BooleanCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Float2BooleanSortedMap extends Float2BooleanMap, SortedMap<Float, Boolean>
{
    Float2BooleanSortedMap subMap(final float p0, final float p1);
    
    Float2BooleanSortedMap headMap(final float p0);
    
    Float2BooleanSortedMap tailMap(final float p0);
    
    float firstFloatKey();
    
    float lastFloatKey();
    
    @Deprecated
    default Float2BooleanSortedMap subMap(final Float from, final Float to) {
        return this.subMap((float)from, (float)to);
    }
    
    @Deprecated
    default Float2BooleanSortedMap headMap(final Float to) {
        return this.headMap((float)to);
    }
    
    @Deprecated
    default Float2BooleanSortedMap tailMap(final Float from) {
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
    default ObjectSortedSet<Map.Entry<Float, Boolean>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Float, Boolean>>)this.float2BooleanEntrySet();
    }
    
    ObjectSortedSet<Float2BooleanMap.Entry> float2BooleanEntrySet();
    
    FloatSortedSet keySet();
    
    BooleanCollection values();
    
    FloatComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Float2BooleanMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Float2BooleanMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Float2BooleanMap.Entry> fastIterator(final Float2BooleanMap.Entry p0);
    }
}
