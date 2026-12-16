// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Iterator;
import java.util.Comparator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollectionMapReduce;
import java.util.SortedSet;

public interface RSortedSet<V> extends SortedSet<V>, RExpirable
{
     <KOut, VOut> RCollectionMapReduce<V, KOut, VOut> mapReduce();
    
    Collection<V> readAll();
    
    RFuture<Collection<V>> readAllAsync();
    
    RFuture<Boolean> addAsync(final V p0);
    
    RFuture<Boolean> removeAsync(final Object p0);
    
    boolean trySetComparator(final Comparator<? super V> p0);
    
    Iterator<V> distributedIterator(final int p0);
    
    Iterator<V> distributedIterator(final String p0, final int p1);
}
