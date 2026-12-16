// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;
import java.util.List;

public interface RSortableAsync<V>
{
    RFuture<V> readSortAsync(final SortOrder p0);
    
    RFuture<V> readSortAsync(final SortOrder p0, final int p1, final int p2);
    
    RFuture<V> readSortAsync(final String p0, final SortOrder p1);
    
    RFuture<V> readSortAsync(final String p0, final SortOrder p1, final int p2, final int p3);
    
     <T> RFuture<Collection<T>> readSortAsync(final String p0, final List<String> p1, final SortOrder p2);
    
     <T> RFuture<Collection<T>> readSortAsync(final String p0, final List<String> p1, final SortOrder p2, final int p3, final int p4);
    
    RFuture<V> readSortAlphaAsync(final SortOrder p0);
    
    RFuture<V> readSortAlphaAsync(final SortOrder p0, final int p1, final int p2);
    
    RFuture<V> readSortAlphaAsync(final String p0, final SortOrder p1);
    
    RFuture<V> readSortAlphaAsync(final String p0, final SortOrder p1, final int p2, final int p3);
    
     <T> RFuture<Collection<T>> readSortAlphaAsync(final String p0, final List<String> p1, final SortOrder p2);
    
     <T> RFuture<Collection<T>> readSortAlphaAsync(final String p0, final List<String> p1, final SortOrder p2, final int p3, final int p4);
    
    RFuture<Integer> sortToAsync(final String p0, final SortOrder p1);
    
    RFuture<Integer> sortToAsync(final String p0, final SortOrder p1, final int p2, final int p3);
    
    RFuture<Integer> sortToAsync(final String p0, final String p1, final SortOrder p2);
    
    RFuture<Integer> sortToAsync(final String p0, final String p1, final SortOrder p2, final int p3, final int p4);
    
    RFuture<Integer> sortToAsync(final String p0, final String p1, final List<String> p2, final SortOrder p3);
    
    RFuture<Integer> sortToAsync(final String p0, final String p1, final List<String> p2, final SortOrder p3, final int p4, final int p5);
}
