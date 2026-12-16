// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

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

public interface Char2LongSortedMap extends Char2LongMap, SortedMap<Character, Long>
{
    Char2LongSortedMap subMap(final char p0, final char p1);
    
    Char2LongSortedMap headMap(final char p0);
    
    Char2LongSortedMap tailMap(final char p0);
    
    char firstCharKey();
    
    char lastCharKey();
    
    @Deprecated
    default Char2LongSortedMap subMap(final Character from, final Character to) {
        return this.subMap((char)from, (char)to);
    }
    
    @Deprecated
    default Char2LongSortedMap headMap(final Character to) {
        return this.headMap((char)to);
    }
    
    @Deprecated
    default Char2LongSortedMap tailMap(final Character from) {
        return this.tailMap((char)from);
    }
    
    @Deprecated
    default Character firstKey() {
        return this.firstCharKey();
    }
    
    @Deprecated
    default Character lastKey() {
        return this.lastCharKey();
    }
    
    @Deprecated
    default ObjectSortedSet<Map.Entry<Character, Long>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Character, Long>>)this.char2LongEntrySet();
    }
    
    ObjectSortedSet<Char2LongMap.Entry> char2LongEntrySet();
    
    CharSortedSet keySet();
    
    LongCollection values();
    
    CharComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Char2LongMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Char2LongMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Char2LongMap.Entry> fastIterator(final Char2LongMap.Entry p0);
    }
}
