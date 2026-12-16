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
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Short2ShortSortedMap extends Short2ShortMap, SortedMap<Short, Short>
{
    Short2ShortSortedMap subMap(final short p0, final short p1);
    
    Short2ShortSortedMap headMap(final short p0);
    
    Short2ShortSortedMap tailMap(final short p0);
    
    short firstShortKey();
    
    short lastShortKey();
    
    @Deprecated
    default Short2ShortSortedMap subMap(final Short from, final Short to) {
        return this.subMap((short)from, (short)to);
    }
    
    @Deprecated
    default Short2ShortSortedMap headMap(final Short to) {
        return this.headMap((short)to);
    }
    
    @Deprecated
    default Short2ShortSortedMap tailMap(final Short from) {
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
    default ObjectSortedSet<Map.Entry<Short, Short>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Short, Short>>)this.short2ShortEntrySet();
    }
    
    ObjectSortedSet<Short2ShortMap.Entry> short2ShortEntrySet();
    
    ShortSortedSet keySet();
    
    ShortCollection values();
    
    ShortComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Short2ShortMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Short2ShortMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Short2ShortMap.Entry> fastIterator(final Short2ShortMap.Entry p0);
    }
}
