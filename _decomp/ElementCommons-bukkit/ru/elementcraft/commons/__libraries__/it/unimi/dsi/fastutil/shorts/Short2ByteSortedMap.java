// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts;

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

public interface Short2ByteSortedMap extends Short2ByteMap, SortedMap<Short, Byte>
{
    Short2ByteSortedMap subMap(final short p0, final short p1);
    
    Short2ByteSortedMap headMap(final short p0);
    
    Short2ByteSortedMap tailMap(final short p0);
    
    short firstShortKey();
    
    short lastShortKey();
    
    @Deprecated
    default Short2ByteSortedMap subMap(final Short from, final Short to) {
        return this.subMap((short)from, (short)to);
    }
    
    @Deprecated
    default Short2ByteSortedMap headMap(final Short to) {
        return this.headMap((short)to);
    }
    
    @Deprecated
    default Short2ByteSortedMap tailMap(final Short from) {
        return this.tailMap((short)from);
    }
    
    @Deprecated
    default Short firstKey() {
        return this.firstShortKey();
    }
    
    @Deprecated
    default Short lastKey() {
        return this.lastShortKey();
    }
    
    @Deprecated
    default ObjectSortedSet<Map.Entry<Short, Byte>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Short, Byte>>)this.short2ByteEntrySet();
    }
    
    ObjectSortedSet<Short2ByteMap.Entry> short2ByteEntrySet();
    
    ShortSortedSet keySet();
    
    ByteCollection values();
    
    ShortComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Short2ByteMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Short2ByteMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Short2ByteMap.Entry> fastIterator(final Short2ByteMap.Entry p0);
    }
}
