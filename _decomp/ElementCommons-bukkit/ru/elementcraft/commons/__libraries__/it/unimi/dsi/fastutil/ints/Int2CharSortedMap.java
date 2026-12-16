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
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.CharCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Int2CharSortedMap extends Int2CharMap, SortedMap<Integer, Character>
{
    Int2CharSortedMap subMap(final int p0, final int p1);
    
    Int2CharSortedMap headMap(final int p0);
    
    Int2CharSortedMap tailMap(final int p0);
    
    int firstIntKey();
    
    int lastIntKey();
    
    @Deprecated
    default Int2CharSortedMap subMap(final Integer from, final Integer to) {
        return this.subMap((int)from, (int)to);
    }
    
    @Deprecated
    default Int2CharSortedMap headMap(final Integer to) {
        return this.headMap((int)to);
    }
    
    @Deprecated
    default Int2CharSortedMap tailMap(final Integer from) {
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
    default ObjectSortedSet<Map.Entry<Integer, Character>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Integer, Character>>)this.int2CharEntrySet();
    }
    
    ObjectSortedSet<Int2CharMap.Entry> int2CharEntrySet();
    
    IntSortedSet keySet();
    
    CharCollection values();
    
    IntComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Int2CharMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Int2CharMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Int2CharMap.Entry> fastIterator(final Int2CharMap.Entry p0);
    }
}
