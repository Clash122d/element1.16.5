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
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.DoubleCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Char2DoubleSortedMap extends Char2DoubleMap, SortedMap<Character, Double>
{
    Char2DoubleSortedMap subMap(final char p0, final char p1);
    
    Char2DoubleSortedMap headMap(final char p0);
    
    Char2DoubleSortedMap tailMap(final char p0);
    
    char firstCharKey();
    
    char lastCharKey();
    
    @Deprecated
    default Char2DoubleSortedMap subMap(final Character from, final Character to) {
        return this.subMap((char)from, (char)to);
    }
    
    @Deprecated
    default Char2DoubleSortedMap headMap(final Character to) {
        return this.headMap((char)to);
    }
    
    @Deprecated
    default Char2DoubleSortedMap tailMap(final Character from) {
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
    default ObjectSortedSet<Map.Entry<Character, Double>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Character, Double>>)this.char2DoubleEntrySet();
    }
    
    ObjectSortedSet<Char2DoubleMap.Entry> char2DoubleEntrySet();
    
    CharSortedSet keySet();
    
    DoubleCollection values();
    
    CharComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Char2DoubleMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Char2DoubleMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Char2DoubleMap.Entry> fastIterator(final Char2DoubleMap.Entry p0);
    }
}
