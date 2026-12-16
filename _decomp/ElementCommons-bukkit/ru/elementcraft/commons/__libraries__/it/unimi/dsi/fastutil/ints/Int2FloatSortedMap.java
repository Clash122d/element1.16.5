// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
import java.util.Comparator;
import java.util.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSet;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.FloatCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Int2FloatSortedMap extends Int2FloatMap, SortedMap<Integer, Float>
{
    Int2FloatSortedMap subMap(final int p0, final int p1);
    
    Int2FloatSortedMap headMap(final int p0);
    
    Int2FloatSortedMap tailMap(final int p0);
    
    int firstIntKey();
    
    int lastIntKey();
    
    @Deprecated
    default Int2FloatSortedMap subMap(final Integer from, final Integer to) {
        return this.subMap((int)from, (int)to);
    }
    
    @Deprecated
    default Int2FloatSortedMap headMap(final Integer to) {
        return this.headMap((int)to);
    }
    
    @Deprecated
    default Int2FloatSortedMap tailMap(final Integer from) {
        return this.tailMap((int)from);
    }
    
    @Deprecated
    default Integer firstKey() {
        return this.firstIntKey();
    }
    
    @Deprecated
    default Integer lastKey() {
        return this.lastIntKey();
    }
    
    @Deprecated
    default ObjectSortedSet<Map.Entry<Integer, Float>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Integer, Float>>)this.int2FloatEntrySet();
    }
    
    ObjectSortedSet<Int2FloatMap.Entry> int2FloatEntrySet();
    
    IntSortedSet keySet();
    
    FloatCollection values();
    
    IntComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Int2FloatMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Int2FloatMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Int2FloatMap.Entry> fastIterator(final Int2FloatMap.Entry p0);
    }
}
