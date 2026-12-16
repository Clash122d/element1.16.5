// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;

public interface RLexSortedSetAsync extends RCollectionAsync<String>
{
    RFuture<String> pollLastAsync();
    
    RFuture<String> pollFirstAsync();
    
    RFuture<String> firstAsync();
    
    RFuture<String> lastAsync();
    
    RFuture<Collection<String>> readAllAsync();
    
    RFuture<Integer> removeRangeAsync(final String p0, final boolean p1, final String p2, final boolean p3);
    
    RFuture<Integer> removeRangeTailAsync(final String p0, final boolean p1);
    
    RFuture<Integer> removeRangeHeadAsync(final String p0, final boolean p1);
    
    RFuture<Integer> countTailAsync(final String p0, final boolean p1);
    
    RFuture<Integer> countHeadAsync(final String p0, final boolean p1);
    
    RFuture<Collection<String>> rangeTailAsync(final String p0, final boolean p1);
    
    RFuture<Collection<String>> rangeHeadAsync(final String p0, final boolean p1);
    
    RFuture<Collection<String>> rangeAsync(final String p0, final boolean p1, final String p2, final boolean p3);
    
    RFuture<Collection<String>> rangeTailAsync(final String p0, final boolean p1, final int p2, final int p3);
    
    RFuture<Collection<String>> rangeHeadAsync(final String p0, final boolean p1, final int p2, final int p3);
    
    RFuture<Collection<String>> rangeAsync(final String p0, final boolean p1, final String p2, final boolean p3, final int p4, final int p5);
    
    RFuture<Collection<String>> rangeTailReversedAsync(final String p0, final boolean p1);
    
    RFuture<Collection<String>> rangeHeadReversedAsync(final String p0, final boolean p1);
    
    RFuture<Collection<String>> rangeReversedAsync(final String p0, final boolean p1, final String p2, final boolean p3);
    
    RFuture<Collection<String>> rangeTailReversedAsync(final String p0, final boolean p1, final int p2, final int p3);
    
    RFuture<Collection<String>> rangeHeadReversedAsync(final String p0, final boolean p1, final int p2, final int p3);
    
    RFuture<Collection<String>> rangeReversedAsync(final String p0, final boolean p1, final String p2, final boolean p3, final int p4, final int p5);
    
    RFuture<Integer> countAsync(final String p0, final boolean p1, final String p2, final boolean p3);
    
    RFuture<Integer> rankAsync(final String p0);
    
    RFuture<Collection<String>> rangeAsync(final int p0, final int p1);
    
    RFuture<Integer> revRankAsync(final String p0);
    
    RFuture<String> randomAsync();
    
    RFuture<Collection<String>> randomAsync(final int p0);
    
    RFuture<Integer> addListenerAsync(final ObjectListener p0);
}
