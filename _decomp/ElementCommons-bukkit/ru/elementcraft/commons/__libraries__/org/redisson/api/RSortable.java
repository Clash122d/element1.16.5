// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;
import java.util.List;

public interface RSortable<V> extends RSortableAsync<V>
{
    V readSort(final SortOrder p0);
    
    V readSort(final SortOrder p0, final int p1, final int p2);
    
    V readSort(final String p0, final SortOrder p1);
    
    V readSort(final String p0, final SortOrder p1, final int p2, final int p3);
    
     <T> Collection<T> readSort(final String p0, final List<String> p1, final SortOrder p2);
    
     <T> Collection<T> readSort(final String p0, final List<String> p1, final SortOrder p2, final int p3, final int p4);
    
    V readSortAlpha(final SortOrder p0);
    
    V readSortAlpha(final SortOrder p0, final int p1, final int p2);
    
    V readSortAlpha(final String p0, final SortOrder p1);
    
    V readSortAlpha(final String p0, final SortOrder p1, final int p2, final int p3);
    
     <T> Collection<T> readSortAlpha(final String p0, final List<String> p1, final SortOrder p2);
    
     <T> Collection<T> readSortAlpha(final String p0, final List<String> p1, final SortOrder p2, final int p3, final int p4);
    
    int sortTo(final String p0, final SortOrder p1);
    
    int sortTo(final String p0, final SortOrder p1, final int p2, final int p3);
    
    int sortTo(final String p0, final String p1, final SortOrder p2);
    
    int sortTo(final String p0, final String p1, final SortOrder p2, final int p3, final int p4);
    
    int sortTo(final String p0, final String p1, final List<String> p2, final SortOrder p3);
    
    int sortTo(final String p0, final String p1, final List<String> p2, final SortOrder p3, final int p4, final int p5);
}
