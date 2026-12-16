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
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Byte2IntSortedMap extends Byte2IntMap, SortedMap<Byte, Integer>
{
    Byte2IntSortedMap subMap(final byte p0, final byte p1);
    
    Byte2IntSortedMap headMap(final byte p0);
    
    Byte2IntSortedMap tailMap(final byte p0);
    
    byte firstByteKey();
    
    byte lastByteKey();
    
    @Deprecated
    default Byte2IntSortedMap subMap(final Byte from, final Byte to) {
        return this.subMap((byte)from, (byte)to);
    }
    
    @Deprecated
    default Byte2IntSortedMap headMap(final Byte to) {
        return this.headMap((byte)to);
    }
    
    @Deprecated
    default Byte2IntSortedMap tailMap(final Byte from) {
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
    default ObjectSortedSet<Map.Entry<Byte, Integer>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Byte, Integer>>)this.byte2IntEntrySet();
    }
    
    ObjectSortedSet<Byte2IntMap.Entry> byte2IntEntrySet();
    
    ByteSortedSet keySet();
    
    IntCollection values();
    
    ByteComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Byte2IntMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Byte2IntMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Byte2IntMap.Entry> fastIterator(final Byte2IntMap.Entry p0);
    }
}
