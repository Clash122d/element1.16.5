// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
import java.util.Comparator;
import java.util.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSet;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.ShortCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Int2ShortSortedMap extends Int2ShortMap, SortedMap<Integer, Short>
{
    Int2ShortSortedMap subMap(final int p0, final int p1);
    
    Int2ShortSortedMap headMap(final int p0);
    
    Int2ShortSortedMap tailMap(final int p0);
    
    int firstIntKey();
    
    int lastIntKey();
    
    @Deprecated
    default Int2ShortSortedMap subMap(final Integer from, final Integer to) {
        return this.subMap((int)from, (int)to);
    }
    
    @Deprecated
    default Int2ShortSortedMap headMap(final Integer to) {
        return this.headMap((int)to);
    }
    
    @Deprecated
    default Int2ShortSortedMap tailMap(final Integer from) {
        return this.tailMap((int)from);
    }
    
    @Deprecated
    default Integer firstKey() {
        return this.firstIntKey();
    }
    
    @Deprecated
    default Integer lastKey() {
        return this.lastIntKey();
    }
    
    @Deprecated
    default ObjectSortedSet<Map.Entry<Integer, Short>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Integer, Short>>)this.int2ShortEntrySet();
    }
    
    ObjectSortedSet<Int2ShortMap.Entry> int2ShortEntrySet();
    
    IntSortedSet keySet();
    
    ShortCollection values();
    
    IntComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Int2ShortMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Int2ShortMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Int2ShortMap.Entry> fastIterator(final Int2ShortMap.Entry p0);
    }
}
