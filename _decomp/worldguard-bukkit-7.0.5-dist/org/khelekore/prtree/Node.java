// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

import java.util.PriorityQueue;
import java.util.List;

interface Node<T>
{
    int size();
    
    MBR getMBR(final MBRConverter<T> p0);
    
    void expand(final MBR p0, final MBRConverter<T> p1, final List<T> p2, final List<Node<T>> p3);
    
    void find(final MBR p0, final MBRConverter<T> p1, final List<T> p2);
    
    void nnExpand(final DistanceCalculator<T> p0, final NodeFilter<T> p1, final List<DistanceResult<T>> p2, final int p3, final PriorityQueue<Node<T>> p4, final MinDistComparator<T, Node<T>> p5);
}
