// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

import java.util.Collections;
import java.util.PriorityQueue;
import java.util.List;
import java.util.Comparator;

class LeafNode<T> extends NodeBase<T, T>
{
    private static final Comparator<DistanceResult<?>> comp;
    
    public LeafNode(final Object[] data) {
        super(data);
    }
    
    public MBR getMBR(final T t, final MBRConverter<T> converter) {
        return new SimpleMBR((T)t, (MBRConverter<T>)converter);
    }
    
    @Override
    public MBR computeMBR(final MBRConverter<T> converter) {
        MBR ret = null;
        for (int i = 0, s = this.size(); i < s; ++i) {
            ret = this.getUnion(ret, this.getMBR(this.get(i), converter));
        }
        return ret;
    }
    
    @Override
    public void expand(final MBR mbr, final MBRConverter<T> converter, final List<T> found, final List<Node<T>> nodesToExpand) {
        this.find(mbr, converter, found);
    }
    
    @Override
    public void find(final MBR mbr, final MBRConverter<T> converter, final List<T> result) {
        for (int i = 0, s = this.size(); i < s; ++i) {
            final T t = this.get(i);
            if (mbr.intersects(t, converter)) {
                result.add(t);
            }
        }
    }
    
    @Override
    public void nnExpand(final DistanceCalculator<T> dc, final NodeFilter<T> filter, final List<DistanceResult<T>> drs, final int maxHits, final PriorityQueue<Node<T>> queue, final MinDistComparator<T, Node<T>> mdc) {
        for (int i = 0, s = this.size(); i < s; ++i) {
            final T t = this.get(i);
            if (filter.accept(t)) {
                final double dist = dc.distanceTo(t, mdc.p);
                final int n = drs.size();
                if (n < maxHits || dist < drs.get(n - 1).getDistance()) {
                    this.add(drs, new DistanceResult<T>(t, dist), maxHits);
                }
            }
        }
    }
    
    private void add(final List<DistanceResult<T>> drs, final DistanceResult<T> dr, final int maxHits) {
        final int n = drs.size();
        if (n == maxHits) {
            drs.remove(n - 1);
        }
        int pos = Collections.binarySearch(drs, dr, LeafNode.comp);
        if (pos < 0) {
            pos = -(pos + 1);
        }
        drs.add(pos, dr);
    }
    
    static {
        comp = new Comparator<DistanceResult<?>>() {
            @Override
            public int compare(final DistanceResult<?> d1, final DistanceResult<?> d2) {
                return Double.compare(d1.getDistance(), d2.getDistance());
            }
        };
    }
}
