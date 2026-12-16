// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RSortableReactive<V>
{
    Mono<V> readSorted(final SortOrder p0);
    
    Mono<V> readSorted(final SortOrder p0, final int p1, final int p2);
    
    Mono<V> readSorted(final String p0, final SortOrder p1);
    
    Mono<V> readSorted(final String p0, final SortOrder p1, final int p2, final int p3);
    
     <T> Mono<Collection<T>> readSorted(final String p0, final List<String> p1, final SortOrder p2);
    
     <T> Mono<Collection<T>> readSorted(final String p0, final List<String> p1, final SortOrder p2, final int p3, final int p4);
    
    Mono<Integer> sortTo(final String p0, final SortOrder p1);
    
    Mono<Integer> sortTo(final String p0, final SortOrder p1, final int p2, final int p3);
    
    Mono<Integer> sortTo(final String p0, final String p1, final SortOrder p2);
    
    Mono<Integer> sortTo(final String p0, final String p1, final SortOrder p2, final int p3, final int p4);
    
    Mono<Integer> sortTo(final String p0, final String p1, final List<String> p2, final SortOrder p3);
    
    Mono<Integer> sortTo(final String p0, final String p1, final List<String> p2, final SortOrder p3, final int p4, final int p5);
}
