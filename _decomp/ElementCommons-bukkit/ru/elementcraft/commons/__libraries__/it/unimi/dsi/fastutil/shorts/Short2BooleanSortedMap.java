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
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.BooleanCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Short2BooleanSortedMap extends Short2BooleanMap, SortedMap<Short, Boolean>
{
    Short2BooleanSortedMap subMap(final short p0, final short p1);
    
    Short2BooleanSortedMap headMap(final short p0);
    
    Short2BooleanSortedMap tailMap(final short p0);
    
    short firstShortKey();
    
    short lastShortKey();
    
    @Deprecated
    default Short2BooleanSortedMap subMap(final Short from, final Short to) {
        return this.subMap((short)from, (short)to);
    }
    
    @Deprecated
    default Short2BooleanSortedMap headMap(final Short to) {
        return this.headMap((short)to);
    }
    
    @Deprecated
    default Short2BooleanSortedMap tailMap(final Short from) {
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
    default ObjectSortedSet<Map.Entry<Short, Boolean>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Short, Boolean>>)this.short2BooleanEntrySet();
    }
    
    ObjectSortedSet<Short2BooleanMap.Entry> short2BooleanEntrySet();
    
    ShortSortedSet keySet();
    
    BooleanCollection values();
    
    ShortComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Short2BooleanMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Short2BooleanMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Short2BooleanMap.Entry> fastIterator(final Short2BooleanMap.Entry p0);
    }
}
