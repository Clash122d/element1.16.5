// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.ArrayList;
import java.util.List;

class NearestNeighbour<T>
{
    private final MBRConverter<T> converter;
    private final NodeFilter<T> filter;
    private final int maxHits;
    private final Node<T> root;
    private final DistanceCalculator<T> dc;
    private final PointND p;
    
    public NearestNeighbour(final MBRConverter<T> converter, final NodeFilter<T> filter, final int maxHits, final Node<T> root, final DistanceCalculator<T> dc, final PointND p) {
        this.converter = converter;
        this.filter = filter;
        this.maxHits = maxHits;
        this.root = root;
        this.dc = dc;
        this.p = p;
    }
    
    public List<DistanceResult<T>> find() {
        final List<DistanceResult<T>> ret = new ArrayList<DistanceResult<T>>(this.maxHits);
        final MinDistComparator<T, Node<T>> nc = new MinDistComparator<T, Node<T>>(this.converter, this.p);
        final PriorityQueue<Node<T>> queue = new PriorityQueue<Node<T>>(20, nc);
        queue.add(this.root);
        while (!queue.isEmpty()) {
            final Node<T> n = queue.remove();
            n.nnExpand(this.dc, this.filter, ret, this.maxHits, queue, nc);
        }
        return ret;
    }
}
