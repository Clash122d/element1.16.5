// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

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

public interface Long2DoubleSortedMap extends Long2DoubleMap, SortedMap<Long, Double>
{
    Long2DoubleSortedMap subMap(final long p0, final long p1);
    
    Long2DoubleSortedMap headMap(final long p0);
    
    Long2DoubleSortedMap tailMap(final long p0);
    
    long firstLongKey();
    
    long lastLongKey();
    
    @Deprecated
    default Long2DoubleSortedMap subMap(final Long from, final Long to) {
        return this.subMap((long)from, (long)to);
    }
    
    @Deprecated
    default Long2DoubleSortedMap headMap(final Long to) {
        return this.headMap((long)to);
    }
    
    @Deprecated
    default Long2DoubleSortedMap tailMap(final Long from) {
        return this.tailMap((long)from);
    }
    
    @Deprecated
    default Long firstKey() {
        return this.firstLongKey();
    }
    
    @Deprecated
    default Long lastKey() {
        return this.lastLongKey();
    }
    
    @Deprecated
    default ObjectSortedSet<Map.Entry<Long, Double>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Long, Double>>)this.long2DoubleEntrySet();
    }
    
    ObjectSortedSet<Long2DoubleMap.Entry> long2DoubleEntrySet();
    
    LongSortedSet keySet();
    
    DoubleCollection values();
    
    LongComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Long2DoubleMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Long2DoubleMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Long2DoubleMap.Entry> fastIterator(final Long2DoubleMap.Entry p0);
    }
}
