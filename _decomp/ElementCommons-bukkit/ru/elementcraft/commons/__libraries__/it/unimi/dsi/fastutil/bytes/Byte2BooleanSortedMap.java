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
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.BooleanCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Byte2BooleanSortedMap extends Byte2BooleanMap, SortedMap<Byte, Boolean>
{
    Byte2BooleanSortedMap subMap(final byte p0, final byte p1);
    
    Byte2BooleanSortedMap headMap(final byte p0);
    
    Byte2BooleanSortedMap tailMap(final byte p0);
    
    byte firstByteKey();
    
    byte lastByteKey();
    
    @Deprecated
    default Byte2BooleanSortedMap subMap(final Byte from, final Byte to) {
        return this.subMap((byte)from, (byte)to);
    }
    
    @Deprecated
    default Byte2BooleanSortedMap headMap(final Byte to) {
        return this.headMap((byte)to);
    }
    
    @Deprecated
    default Byte2BooleanSortedMap tailMap(final Byte from) {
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
    default ObjectSortedSet<Map.Entry<Byte, Boolean>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Byte, Boolean>>)this.byte2BooleanEntrySet();
    }
    
    ObjectSortedSet<Byte2BooleanMap.Entry> byte2BooleanEntrySet();
    
    ByteSortedSet keySet();
    
    BooleanCollection values();
    
    ByteComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Byte2BooleanMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Byte2BooleanMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Byte2BooleanMap.Entry> fastIterator(final Byte2BooleanMap.Entry p0);
    }
}
