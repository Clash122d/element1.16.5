// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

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

public interface Byte2DoubleSortedMap extends Byte2DoubleMap, SortedMap<Byte, Double>
{
    Byte2DoubleSortedMap subMap(final byte p0, final byte p1);
    
    Byte2DoubleSortedMap headMap(final byte p0);
    
    Byte2DoubleSortedMap tailMap(final byte p0);
    
    byte firstByteKey();
    
    byte lastByteKey();
    
    @Deprecated
    default Byte2DoubleSortedMap subMap(final Byte from, final Byte to) {
        return this.subMap((byte)from, (byte)to);
    }
    
    @Deprecated
    default Byte2DoubleSortedMap headMap(final Byte to) {
        return this.headMap((byte)to);
    }
    
    @Deprecated
    default Byte2DoubleSortedMap tailMap(final Byte from) {
        return this.tailMap((byte)from);
    }
    
    @Deprecated
    default Byte firstKey() {
        return this.firstByteKey();
    }
    
    @Deprecated
    default Byte lastKey() {
        return this.lastByteKey();
    }
    
    @Deprecated
    default ObjectSortedSet<Map.Entry<Byte, Double>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Byte, Double>>)this.byte2DoubleEntrySet();
    }
    
    ObjectSortedSet<Byte2DoubleMap.Entry> byte2DoubleEntrySet();
    
    ByteSortedSet keySet();
    
    DoubleCollection values();
    
    ByteComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Byte2DoubleMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Byte2DoubleMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Byte2DoubleMap.Entry> fastIterator(final Byte2DoubleMap.Entry p0);
    }
}
