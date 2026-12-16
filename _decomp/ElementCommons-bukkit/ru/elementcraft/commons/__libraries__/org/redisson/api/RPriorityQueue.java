// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import java.util.Comparator;

public interface RPriorityQueue<V> extends RQueue<V>, RObject
{
    Comparator<? super V> comparator();
    
    List<V> readAll();
    
    V pollLastAndOfferFirstTo(final String p0);
    
    boolean trySetComparator(final Comparator<? super V> p0);
}
