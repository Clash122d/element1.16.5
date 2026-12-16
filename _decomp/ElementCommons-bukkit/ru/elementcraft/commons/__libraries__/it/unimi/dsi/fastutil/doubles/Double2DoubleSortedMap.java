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
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Double2DoubleSortedMap extends Double2DoubleMap, SortedMap<Double, Double>
{
    Double2DoubleSortedMap subMap(final double p0, final double p1);
    
    Double2DoubleSortedMap headMap(final double p0);
    
    Double2DoubleSortedMap tailMap(final double p0);
    
    double firstDoubleKey();
    
    double lastDoubleKey();
    
    @Deprecated
    default Double2DoubleSortedMap subMap(final Double from, final Double to) {
        return this.subMap((double)from, (double)to);
    }
    
    @Deprecated
    default Double2DoubleSortedMap headMap(final Double to) {
        return this.headMap((double)to);
    }
    
    @Deprecated
    default Double2DoubleSortedMap tailMap(final Double from) {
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
    default ObjectSortedSet<Map.Entry<Double, Double>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Double, Double>>)this.double2DoubleEntrySet();
    }
    
    ObjectSortedSet<Double2DoubleMap.Entry> double2DoubleEntrySet();
    
    DoubleSortedSet keySet();
    
    DoubleCollection values();
    
    DoubleComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Double2DoubleMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Double2DoubleMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Double2DoubleMap.Entry> fastIterator(final Double2DoubleMap.Entry p0);
    }
}
