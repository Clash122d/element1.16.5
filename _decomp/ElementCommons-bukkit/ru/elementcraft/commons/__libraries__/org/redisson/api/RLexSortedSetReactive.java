// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RLexSortedSetReactive extends RScoredSortedSetReactive<String>, RCollectionReactive<String>
{
    Mono<Integer> removeRange(final String p0, final boolean p1, final String p2, final boolean p3);
    
    Mono<Integer> removeRangeTail(final String p0, final boolean p1);
    
    Mono<Integer> removeRangeHead(final String p0, final boolean p1);
    
    Mono<Integer> countTail(final String p0, final boolean p1);
    
    Mono<Integer> countHead(final String p0, final boolean p1);
    
    Mono<Collection<String>> rangeTail(final String p0, final boolean p1);
    
    Mono<Collection<String>> rangeHead(final String p0, final boolean p1);
    
    Mono<Collection<String>> range(final String p0, final boolean p1, final String p2, final boolean p3);
    
    Mono<Collection<String>> rangeTail(final String p0, final boolean p1, final int p2, final int p3);
    
    Mono<Collection<String>> rangeHead(final String p0, final boolean p1, final int p2, final int p3);
    
    Mono<Collection<String>> range(final String p0, final boolean p1, final String p2, final boolean p3, final int p4, final int p5);
    
    Mono<Integer> count(final String p0, final boolean p1, final String p2, final boolean p3);
}
