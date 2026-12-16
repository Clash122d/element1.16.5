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
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.ByteCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Long2ByteSortedMap extends Long2ByteMap, SortedMap<Long, Byte>
{
    Long2ByteSortedMap subMap(final long p0, final long p1);
    
    Long2ByteSortedMap headMap(final long p0);
    
    Long2ByteSortedMap tailMap(final long p0);
    
    long firstLongKey();
    
    long lastLongKey();
    
    @Deprecated
    default Long2ByteSortedMap subMap(final Long from, final Long to) {
        return this.subMap((long)from, (long)to);
    }
    
    @Deprecated
    default Long2ByteSortedMap headMap(final Long to) {
        return this.headMap((long)to);
    }
    
    @Deprecated
    default Long2ByteSortedMap tailMap(final Long from) {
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
    default ObjectSortedSet<Map.Entry<Long, Byte>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Long, Byte>>)this.long2ByteEntrySet();
    }
    
    ObjectSortedSet<Long2ByteMap.Entry> long2ByteEntrySet();
    
    LongSortedSet keySet();
    
    ByteCollection values();
    
    LongComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Long2ByteMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Long2ByteMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Long2ByteMap.Entry> fastIterator(final Long2ByteMap.Entry p0);
    }
}
