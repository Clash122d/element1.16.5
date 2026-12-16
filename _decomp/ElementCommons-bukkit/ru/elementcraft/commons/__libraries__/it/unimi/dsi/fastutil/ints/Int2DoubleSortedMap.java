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
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.DoubleCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Int2DoubleSortedMap extends Int2DoubleMap, SortedMap<Integer, Double>
{
    Int2DoubleSortedMap subMap(final int p0, final int p1);
    
    Int2DoubleSortedMap headMap(final int p0);
    
    Int2DoubleSortedMap tailMap(final int p0);
    
    int firstIntKey();
    
    int lastIntKey();
    
    @Deprecated
    default Int2DoubleSortedMap subMap(final Integer from, final Integer to) {
        return this.subMap((int)from, (int)to);
    }
    
    @Deprecated
    default Int2DoubleSortedMap headMap(final Integer to) {
        return this.headMap((int)to);
    }
    
    @Deprecated
    default Int2DoubleSortedMap tailMap(final Integer from) {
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
    default ObjectSortedSet<Map.Entry<Integer, Double>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Integer, Double>>)this.int2DoubleEntrySet();
    }
    
    ObjectSortedSet<Int2DoubleMap.Entry> int2DoubleEntrySet();
    
    IntSortedSet keySet();
    
    DoubleCollection values();
    
    IntComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Int2DoubleMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Int2DoubleMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Int2DoubleMap.Entry> fastIterator(final Int2DoubleMap.Entry p0);
    }
}
