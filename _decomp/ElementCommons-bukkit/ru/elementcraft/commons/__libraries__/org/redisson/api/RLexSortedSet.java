// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;

public interface RLexSortedSet extends RLexSortedSetAsync, RSortedSet<String>, RExpirable
{
    String pollFirst();
    
    String pollLast();
    
    Integer revRank(final String p0);
    
    int removeRangeTail(final String p0, final boolean p1);
    
    int removeRangeHead(final String p0, final boolean p1);
    
    int removeRange(final String p0, final boolean p1, final String p2, final boolean p3);
    
    int countTail(final String p0, final boolean p1);
    
    int countHead(final String p0, final boolean p1);
    
    Collection<String> rangeTail(final String p0, final boolean p1);
    
    Collection<String> rangeHead(final String p0, final boolean p1);
    
    Collection<String> range(final String p0, final boolean p1, final String p2, final boolean p3);
    
    Collection<String> rangeTail(final String p0, final boolean p1, final int p2, final int p3);
    
    Collection<String> rangeHead(final String p0, final boolean p1, final int p2, final int p3);
    
    Collection<String> range(final String p0, final boolean p1, final String p2, final boolean p3, final int p4, final int p5);
    
    Collection<String> rangeTailReversed(final String p0, final boolean p1);
    
    Collection<String> rangeHeadReversed(final String p0, final boolean p1);
    
    Collection<String> rangeReversed(final String p0, final boolean p1, final String p2, final boolean p3);
    
    Collection<String> rangeTailReversed(final String p0, final boolean p1, final int p2, final int p3);
    
    Collection<String> rangeHeadReversed(final String p0, final boolean p1, final int p2, final int p3);
    
    Collection<String> rangeReversed(final String p0, final boolean p1, final String p2, final boolean p3, final int p4, final int p5);
    
    int count(final String p0, final boolean p1, final String p2, final boolean p3);
    
    Integer rank(final String p0);
    
    Collection<String> range(final int p0, final int p1);
    
    String random();
    
    Collection<String> random(final int p0);
    
    int addListener(final ObjectListener p0);
}
