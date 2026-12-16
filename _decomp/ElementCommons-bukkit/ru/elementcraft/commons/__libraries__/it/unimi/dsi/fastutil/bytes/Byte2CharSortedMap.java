// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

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

public interface Byte2CharSortedMap extends Byte2CharMap, SortedMap<Byte, Character>
{
    Byte2CharSortedMap subMap(final byte p0, final byte p1);
    
    Byte2CharSortedMap headMap(final byte p0);
    
    Byte2CharSortedMap tailMap(final byte p0);
    
    byte firstByteKey();
    
    byte lastByteKey();
    
    @Deprecated
    default Byte2CharSortedMap subMap(final Byte from, final Byte to) {
        return this.subMap((byte)from, (byte)to);
    }
    
    @Deprecated
    default Byte2CharSortedMap headMap(final Byte to) {
        return this.headMap((byte)to);
    }
    
    @Deprecated
    default Byte2CharSortedMap tailMap(final Byte from) {
        return this.tailMap((byte)from);
    }
    
    @Deprecated
    default Byte firstKey() {
        return this.firstByteKey();
    }
    
    @Deprecated
    default Byte lastKey() {
        return this.lastByteKey();
    }
    
    @Deprecated
    default ObjectSortedSet<Map.Entry<Byte, Character>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Byte, Character>>)this.byte2CharEntrySet();
    }
    
    ObjectSortedSet<Byte2CharMap.Entry> byte2CharEntrySet();
    
    ByteSortedSet keySet();
    
    CharCollection values();
    
    ByteComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Byte2CharMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Byte2CharMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Byte2CharMap.Entry> fastIterator(final Byte2CharMap.Entry p0);
    }
}
