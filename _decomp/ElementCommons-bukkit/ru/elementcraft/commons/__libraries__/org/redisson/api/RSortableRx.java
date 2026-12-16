// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RSortableRx<V>
{
    Single<V> readSorted(final SortOrder p0);
    
    Single<V> readSorted(final SortOrder p0, final int p1, final int p2);
    
    Single<V> readSorted(final String p0, final SortOrder p1);
    
    Single<V> readSorted(final String p0, final SortOrder p1, final int p2, final int p3);
    
     <T> Single<Collection<T>> readSorted(final String p0, final List<String> p1, final SortOrder p2);
    
     <T> Single<Collection<T>> readSorted(final String p0, final List<String> p1, final SortOrder p2, final int p3, final int p4);
    
    Single<Integer> sortTo(final String p0, final SortOrder p1);
    
    Single<Integer> sortTo(final String p0, final SortOrder p1, final int p2, final int p3);
    
    Single<Integer> sortTo(final String p0, final String p1, final SortOrder p2);
    
    Single<Integer> sortTo(final String p0, final String p1, final SortOrder p2, final int p3, final int p4);
    
    Single<Integer> sortTo(final String p0, final String p1, final List<String> p2, final SortOrder p3);
    
    Single<Integer> sortTo(final String p0, final String p1, final List<String> p2, final SortOrder p3, final int p4, final int p5);
}
