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
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSortedSet;
import java.util.SortedMap;

public interface Char2ObjectSortedMap<V> extends Char2ObjectMap<V>, SortedMap<Character, V>
{
    Char2ObjectSortedMap<V> subMap(final char p0, final char p1);
    
    Char2ObjectSortedMap<V> headMap(final char p0);
    
    Char2ObjectSortedMap<V> tailMap(final char p0);
    
    char firstCharKey();
    
    char lastCharKey();
    
    @Deprecated
    default Char2ObjectSortedMap<V> subMap(final Character from, final Character to) {
        return this.subMap((char)from, (char)to);
    }
    
    @Deprecated
    default Char2ObjectSortedMap<V> headMap(final Character to) {
        return this.headMap((char)to);
    }
    
    @Deprecated
    default Char2ObjectSortedMap<V> tailMap(final Character from) {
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
    default ObjectSortedSet<Map.Entry<Character, V>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Character, V>>)this.char2ObjectEntrySet();
    }
    
    ObjectSortedSet<Char2ObjectMap.Entry<V>> char2ObjectEntrySet();
    
    CharSortedSet keySet();
    
    ObjectCollection<V> values();
    
    CharComparator comparator();
    
    public interface FastSortedEntrySet<V> extends ObjectSortedSet<Char2ObjectMap.Entry<V>>, FastEntrySet<V>
    {
        ObjectBidirectionalIterator<Char2ObjectMap.Entry<V>> fastIterator();
        
        ObjectBidirectionalIterator<Char2ObjectMap.Entry<V>> fastIterator(final Char2ObjectMap.Entry<V> p0);
    }
}
