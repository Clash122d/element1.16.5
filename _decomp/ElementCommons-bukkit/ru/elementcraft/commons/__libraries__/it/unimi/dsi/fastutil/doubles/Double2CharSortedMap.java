// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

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

public interface Double2CharSortedMap extends Double2CharMap, SortedMap<Double, Character>
{
    Double2CharSortedMap subMap(final double p0, final double p1);
    
    Double2CharSortedMap headMap(final double p0);
    
    Double2CharSortedMap tailMap(final double p0);
    
    double firstDoubleKey();
    
    double lastDoubleKey();
    
    @Deprecated
    default Double2CharSortedMap subMap(final Double from, final Double to) {
        return this.subMap((double)from, (double)to);
    }
    
    @Deprecated
    default Double2CharSortedMap headMap(final Double to) {
        return this.headMap((double)to);
    }
    
    @Deprecated
    default Double2CharSortedMap tailMap(final Double from) {
        return this.tailMap((double)from);
    }
    
    @Deprecated
    default Double firstKey() {
        return this.firstDoubleKey();
    }
    
    @Deprecated
    default Double lastKey() {
        return this.lastDoubleKey();
    }
    
    @Deprecated
    default ObjectSortedSet<Map.Entry<Double, Character>> entrySet() {
        return (ObjectSortedSet<Map.Entry<Double, Character>>)this.double2CharEntrySet();
    }
    
    ObjectSortedSet<Double2CharMap.Entry> double2CharEntrySet();
    
    DoubleSortedSet keySet();
    
    CharCollection values();
    
    DoubleComparator comparator();
    
    public interface FastSortedEntrySet extends ObjectSortedSet<Double2CharMap.Entry>, FastEntrySet
    {
        ObjectBidirectionalIterator<Double2CharMap.Entry> fastIterator();
        
        ObjectBidirectionalIterator<Double2CharMap.Entry> fastIterator(final Double2CharMap.Entry p0);
    }
}
