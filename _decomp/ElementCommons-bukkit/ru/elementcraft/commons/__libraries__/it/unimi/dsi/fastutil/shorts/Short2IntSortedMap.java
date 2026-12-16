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
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Short2IntSortedMap extends Short2IntMap, SortedMap<Short, Integer>
{
    Short2IntSortedMap subMap(final short p0, final short p1);
    
    Short2IntSortedMap headMap(final short p0);
    
    Short2IntSortedMap tailMap(final short p0);
    
    short firstShortKey();
    
    short lastShortKey();
    
    @Deprecated
    default Short2IntSortedMap subMap(final Short from, final Short to) {
        return this.subMap((short)from, (short)to);
    }
    
    @Deprecated
    default Short2IntSortedMap headMap(final Short to) {
        return this.headMap((short)to);
    }
    
    @Deprecated
    default Short2IntSortedMap tailMap(final Short from) {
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
    default ObjectSortedSet<Map.Entry<Short, Integer>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Short, Integer>>)this.short2IntEntrySet();
    }
    
    ObjectSortedSet<Short2IntMap.Entry> short2IntEntrySet();
    
    ShortSortedSet keySet();
    
    IntCollection values();
    
    ShortComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Short2IntMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Short2IntMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Short2IntMap.Entry> fastIterator(final Short2IntMap.Entry p0);
    }
}
