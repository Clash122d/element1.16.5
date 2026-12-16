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
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.FloatCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Byte2FloatSortedMap extends Byte2FloatMap, SortedMap<Byte, Float>
{
    Byte2FloatSortedMap subMap(final byte p0, final byte p1);
    
    Byte2FloatSortedMap headMap(final byte p0);
    
    Byte2FloatSortedMap tailMap(final byte p0);
    
    byte firstByteKey();
    
    byte lastByteKey();
    
    @Deprecated
    default Byte2FloatSortedMap subMap(final Byte from, final Byte to) {
        return this.subMap((byte)from, (byte)to);
    }
    
    @Deprecated
    default Byte2FloatSortedMap headMap(final Byte to) {
        return this.headMap((byte)to);
    }
    
    @Deprecated
    default Byte2FloatSortedMap tailMap(final Byte from) {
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
    default ObjectSortedSet<Map.Entry<Byte, Float>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Byte, Float>>)this.byte2FloatEntrySet();
    }
    
    ObjectSortedSet<Byte2FloatMap.Entry> byte2FloatEntrySet();
    
    ByteSortedSet keySet();
    
    FloatCollection values();
    
    ByteComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Byte2FloatMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Byte2FloatMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Byte2FloatMap.Entry> fastIterator(final Byte2FloatMap.Entry p0);
    }
}
