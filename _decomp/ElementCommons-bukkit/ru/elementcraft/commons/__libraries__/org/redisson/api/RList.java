// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollectionMapReduce;
import java.util.Iterator;
import java.util.RandomAccess;
import java.util.List;

public interface RList<V> extends List<V>, RExpirable, RListAsync<V>, RSortable<List<V>>, RandomAccess
{
    List<V> get(final int... p0);
    
    Iterator<V> distributedIterator(final int p0);
    
    Iterator<V> distributedIterator(final String p0, final int p1);
    
     <KOut, VOut> RCollectionMapReduce<V, KOut, VOut> mapReduce();
    
    int addAfter(final V p0, final V p1);
    
    int addBefore(final V p0, final V p1);
    
    void fastSet(final int p0, final V p1);
    
    RList<V> subList(final int p0, final int p1);
    
    List<V> readAll();
    
    void trim(final int p0, final int p1);
    
    List<V> range(final int p0);
    
    List<V> range(final int p0, final int p1);
    
    void fastRemove(final int p0);
    
    boolean remove(final Object p0, final int p1);
    
    int addListener(final ObjectListener p0);
}
