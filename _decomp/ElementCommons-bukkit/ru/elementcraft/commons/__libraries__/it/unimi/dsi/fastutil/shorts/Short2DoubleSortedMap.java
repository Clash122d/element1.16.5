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
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.DoubleCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Short2DoubleSortedMap extends Short2DoubleMap, SortedMap<Short, Double>
{
    Short2DoubleSortedMap subMap(final short p0, final short p1);
    
    Short2DoubleSortedMap headMap(final short p0);
    
    Short2DoubleSortedMap tailMap(final short p0);
    
    short firstShortKey();
    
    short lastShortKey();
    
    @Deprecated
    default Short2DoubleSortedMap subMap(final Short from, final Short to) {
        return this.subMap((short)from, (short)to);
    }
    
    @Deprecated
    default Short2DoubleSortedMap headMap(final Short to) {
        return this.headMap((short)to);
    }
    
    @Deprecated
    default Short2DoubleSortedMap tailMap(final Short from) {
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
    default ObjectSortedSet<Map.Entry<Short, Double>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Short, Double>>)this.short2DoubleEntrySet();
    }
    
    ObjectSortedSet<Short2DoubleMap.Entry> short2DoubleEntrySet();
    
    ShortSortedSet keySet();
    
    DoubleCollection values();
    
    ShortComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Short2DoubleMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Short2DoubleMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Short2DoubleMap.Entry> fastIterator(final Short2DoubleMap.Entry p0);
    }
}
