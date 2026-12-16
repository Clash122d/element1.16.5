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
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.LongCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Short2LongSortedMap extends Short2LongMap, SortedMap<Short, Long>
{
    Short2LongSortedMap subMap(final short p0, final short p1);
    
    Short2LongSortedMap headMap(final short p0);
    
    Short2LongSortedMap tailMap(final short p0);
    
    short firstShortKey();
    
    short lastShortKey();
    
    @Deprecated
    default Short2LongSortedMap subMap(final Short from, final Short to) {
        return this.subMap((short)from, (short)to);
    }
    
    @Deprecated
    default Short2LongSortedMap headMap(final Short to) {
        return this.headMap((short)to);
    }
    
    @Deprecated
    default Short2LongSortedMap tailMap(final Short from) {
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
    default ObjectSortedSet<Map.Entry<Short, Long>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Short, Long>>)this.short2LongEntrySet();
    }
    
    ObjectSortedSet<Short2LongMap.Entry> short2LongEntrySet();
    
    ShortSortedSet keySet();
    
    LongCollection values();
    
    ShortComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Short2LongMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Short2LongMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Short2LongMap.Entry> fastIterator(final Short2LongMap.Entry p0);
    }
}
