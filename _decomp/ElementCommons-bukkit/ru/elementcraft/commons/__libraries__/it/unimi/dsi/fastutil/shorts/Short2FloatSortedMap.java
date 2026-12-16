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
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.FloatCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Short2FloatSortedMap extends Short2FloatMap, SortedMap<Short, Float>
{
    Short2FloatSortedMap subMap(final short p0, final short p1);
    
    Short2FloatSortedMap headMap(final short p0);
    
    Short2FloatSortedMap tailMap(final short p0);
    
    short firstShortKey();
    
    short lastShortKey();
    
    @Deprecated
    default Short2FloatSortedMap subMap(final Short from, final Short to) {
        return this.subMap((short)from, (short)to);
    }
    
    @Deprecated
    default Short2FloatSortedMap headMap(final Short to) {
        return this.headMap((short)to);
    }
    
    @Deprecated
    default Short2FloatSortedMap tailMap(final Short from) {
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
    default ObjectSortedSet<Map.Entry<Short, Float>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Short, Float>>)this.short2FloatEntrySet();
    }
    
    ObjectSortedSet<Short2FloatMap.Entry> short2FloatEntrySet();
    
    ShortSortedSet keySet();
    
    FloatCollection values();
    
    ShortComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Short2FloatMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Short2FloatMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Short2FloatMap.Entry> fastIterator(final Short2FloatMap.Entry p0);
    }
}
