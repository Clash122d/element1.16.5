// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
import java.util.Comparator;
import java.util.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSet;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.LongCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Double2LongSortedMap extends Double2LongMap, SortedMap<Double, Long>
{
    Double2LongSortedMap subMap(final double p0, final double p1);
    
    Double2LongSortedMap headMap(final double p0);
    
    Double2LongSortedMap tailMap(final double p0);
    
    double firstDoubleKey();
    
    double lastDoubleKey();
    
    @Deprecated
    default Double2LongSortedMap subMap(final Double from, final Double to) {
        return this.subMap((double)from, (double)to);
    }
    
    @Deprecated
    default Double2LongSortedMap headMap(final Double to) {
        return this.headMap((double)to);
    }
    
    @Deprecated
    default Double2LongSortedMap tailMap(final Double from) {
        return this.tailMap((double)from);
    }
    
    @Deprecated
    default Double firstKey() {
        return this.firstDoubleKey();
    }
    
    @Deprecated
    default Double lastKey() {
        return this.lastDoubleKey();
    }
    
    @Deprecated
    default ObjectSortedSet<Map.Entry<Double, Long>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Double, Long>>)this.double2LongEntrySet();
    }
    
    ObjectSortedSet<Double2LongMap.Entry> double2LongEntrySet();
    
    DoubleSortedSet keySet();
    
    LongCollection values();
    
    DoubleComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Double2LongMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Double2LongMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Double2LongMap.Entry> fastIterator(final Double2LongMap.Entry p0);
    }
}
