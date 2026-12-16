// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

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

public interface Long2BooleanSortedMap extends Long2BooleanMap, SortedMap<Long, Boolean>
{
    Long2BooleanSortedMap subMap(final long p0, final long p1);
    
    Long2BooleanSortedMap headMap(final long p0);
    
    Long2BooleanSortedMap tailMap(final long p0);
    
    long firstLongKey();
    
    long lastLongKey();
    
    @Deprecated
    default Long2BooleanSortedMap subMap(final Long from, final Long to) {
        return this.subMap((long)from, (long)to);
    }
    
    @Deprecated
    default Long2BooleanSortedMap headMap(final Long to) {
        return this.headMap((long)to);
    }
    
    @Deprecated
    default Long2BooleanSortedMap tailMap(final Long from) {
        return this.tailMap((long)from);
    }
    
    @Deprecated
    default Long firstKey() {
        return this.firstLongKey();
    }
    
    @Deprecated
    default Long lastKey() {
        return this.lastLongKey();
    }
    
    @Deprecated
    default ObjectSortedSet<Map.Entry<Long, Boolean>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Long, Boolean>>)this.long2BooleanEntrySet();
    }
    
    ObjectSortedSet<Long2BooleanMap.Entry> long2BooleanEntrySet();
    
    LongSortedSet keySet();
    
    BooleanCollection values();
    
    LongComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Long2BooleanMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Long2BooleanMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Long2BooleanMap.Entry> fastIterator(final Long2BooleanMap.Entry p0);
    }
}
