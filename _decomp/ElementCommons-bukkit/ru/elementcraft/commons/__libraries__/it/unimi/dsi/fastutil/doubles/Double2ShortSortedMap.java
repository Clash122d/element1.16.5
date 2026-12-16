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
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.ShortCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Double2ShortSortedMap extends Double2ShortMap, SortedMap<Double, Short>
{
    Double2ShortSortedMap subMap(final double p0, final double p1);
    
    Double2ShortSortedMap headMap(final double p0);
    
    Double2ShortSortedMap tailMap(final double p0);
    
    double firstDoubleKey();
    
    double lastDoubleKey();
    
    @Deprecated
    default Double2ShortSortedMap subMap(final Double from, final Double to) {
        return this.subMap((double)from, (double)to);
    }
    
    @Deprecated
    default Double2ShortSortedMap headMap(final Double to) {
        return this.headMap((double)to);
    }
    
    @Deprecated
    default Double2ShortSortedMap tailMap(final Double from) {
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
    default ObjectSortedSet<Map.Entry<Double, Short>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Double, Short>>)this.double2ShortEntrySet();
    }
    
    ObjectSortedSet<Double2ShortMap.Entry> double2ShortEntrySet();
    
    DoubleSortedSet keySet();
    
    ShortCollection values();
    
    DoubleComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Double2ShortMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Double2ShortMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Double2ShortMap.Entry> fastIterator(final Double2ShortMap.Entry p0);
    }
}
