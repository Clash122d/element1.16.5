// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RLexSortedSetRx extends RScoredSortedSetRx<String>, RCollectionRx<String>
{
    Single<Integer> removeRange(final String p0, final boolean p1, final String p2, final boolean p3);
    
    Single<Integer> removeRangeTail(final String p0, final boolean p1);
    
    Single<Integer> removeRangeHead(final String p0, final boolean p1);
    
    Single<Integer> countTail(final String p0, final boolean p1);
    
    Single<Integer> countHead(final String p0, final boolean p1);
    
    Single<Collection<String>> rangeTail(final String p0, final boolean p1);
    
    Single<Collection<String>> rangeHead(final String p0, final boolean p1);
    
    Single<Collection<String>> range(final String p0, final boolean p1, final String p2, final boolean p3);
    
    Single<Collection<String>> rangeTail(final String p0, final boolean p1, final int p2, final int p3);
    
    Single<Collection<String>> rangeHead(final String p0, final boolean p1, final int p2, final int p3);
    
    Single<Collection<String>> range(final String p0, final boolean p1, final String p2, final boolean p3, final int p4, final int p5);
    
    Single<Integer> count(final String p0, final boolean p1, final String p2, final boolean p3);
}
