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
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.BooleanCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Char2BooleanSortedMap extends Char2BooleanMap, SortedMap<Character, Boolean>
{
    Char2BooleanSortedMap subMap(final char p0, final char p1);
    
    Char2BooleanSortedMap headMap(final char p0);
    
    Char2BooleanSortedMap tailMap(final char p0);
    
    char firstCharKey();
    
    char lastCharKey();
    
    @Deprecated
    default Char2BooleanSortedMap subMap(final Character from, final Character to) {
        return this.subMap((char)from, (char)to);
    }
    
    @Deprecated
    default Char2BooleanSortedMap headMap(final Character to) {
        return this.headMap((char)to);
    }
    
    @Deprecated
    default Char2BooleanSortedMap tailMap(final Character from) {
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
    default ObjectSortedSet<Map.Entry<Character, Boolean>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Character, Boolean>>)this.char2BooleanEntrySet();
    }
    
    ObjectSortedSet<Char2BooleanMap.Entry> char2BooleanEntrySet();
    
    CharSortedSet keySet();
    
    BooleanCollection values();
    
    CharComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Char2BooleanMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Char2BooleanMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Char2BooleanMap.Entry> fastIterator(final Char2BooleanMap.Entry p0);
    }
}
