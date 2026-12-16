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
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.ByteCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Double2ByteSortedMap extends Double2ByteMap, SortedMap<Double, Byte>
{
    Double2ByteSortedMap subMap(final double p0, final double p1);
    
    Double2ByteSortedMap headMap(final double p0);
    
    Double2ByteSortedMap tailMap(final double p0);
    
    double firstDoubleKey();
    
    double lastDoubleKey();
    
    @Deprecated
    default Double2ByteSortedMap subMap(final Double from, final Double to) {
        return this.subMap((double)from, (double)to);
    }
    
    @Deprecated
    default Double2ByteSortedMap headMap(final Double to) {
        return this.headMap((double)to);
    }
    
    @Deprecated
    default Double2ByteSortedMap tailMap(final Double from) {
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
    default ObjectSortedSet<Map.Entry<Double, Byte>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Double, Byte>>)this.double2ByteEntrySet();
    }
    
    ObjectSortedSet<Double2ByteMap.Entry> double2ByteEntrySet();
    
    DoubleSortedSet keySet();
    
    ByteCollection values();
    
    DoubleComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Double2ByteMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Double2ByteMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Double2ByteMap.Entry> fastIterator(final Double2ByteMap.Entry p0);
    }
}
