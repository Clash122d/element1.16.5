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
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.ShortCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Char2ShortSortedMap extends Char2ShortMap, SortedMap<Character, Short>
{
    Char2ShortSortedMap subMap(final char p0, final char p1);
    
    Char2ShortSortedMap headMap(final char p0);
    
    Char2ShortSortedMap tailMap(final char p0);
    
    char firstCharKey();
    
    char lastCharKey();
    
    @Deprecated
    default Char2ShortSortedMap subMap(final Character from, final Character to) {
        return this.subMap((char)from, (char)to);
    }
    
    @Deprecated
    default Char2ShortSortedMap headMap(final Character to) {
        return this.headMap((char)to);
    }
    
    @Deprecated
    default Char2ShortSortedMap tailMap(final Character from) {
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
    default ObjectSortedSet<Map.Entry<Character, Short>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Character, Short>>)this.char2ShortEntrySet();
    }
    
    ObjectSortedSet<Char2ShortMap.Entry> char2ShortEntrySet();
    
    CharSortedSet keySet();
    
    ShortCollection values();
    
    CharComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Char2ShortMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Char2ShortMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Char2ShortMap.Entry> fastIterator(final Char2ShortMap.Entry p0);
    }
}
