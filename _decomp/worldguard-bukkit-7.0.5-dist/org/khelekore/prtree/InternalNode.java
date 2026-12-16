// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

import java.util.PriorityQueue;
import java.util.List;

class InternalNode<T> extends NodeBase<Node<T>, T>
{
    public InternalNode(final Object[] data) {
        super(data);
    }
    
    @Override
    public MBR computeMBR(final MBRConverter<T> converter) {
        MBR ret = null;
        for (int i = 0, s = this.size(); i < s; ++i) {
            ret = this.getUnion(ret, this.get(i).getMBR(converter));
        }
        return ret;
    }
    
    @Override
    public void expand(final MBR mbr, final MBRConverter<T> converter, final List<T> found, final List<Node<T>> nodesToExpand) {
        for (int i = 0, s = this.size(); i < s; ++i) {
            final Node<T> n = this.get(i);
            if (mbr.intersects(n.getMBR(converter))) {
                nodesToExpand.add(n);
            }
        }
    }
    
    @Override
    public void find(final MBR mbr, final MBRConverter<T> converter, final List<T> result) {
        for (int i = 0, s = this.size(); i < s; ++i) {
            final Node<T> n = this.get(i);
            if (mbr.intersects(n.getMBR(converter))) {
                n.find(mbr, converter, result);
            }
        }
    }
    
    @Override
    public void nnExpand(final DistanceCalculator<T> dc, final NodeFilter<T> filter, final List<DistanceResult<T>> drs, final int maxHits, final PriorityQueue<Node<T>> queue, final MinDistComparator<T, Node<T>> mdc) {
        for (int s = this.size(), i = 0; i < s; ++i) {
            final Node<T> n = this.get(i);
            final MBR mbr = n.getMBR(mdc.converter);
            final double minDist = MinDist.get(mbr, mdc.p);
            final int t = drs.size();
            if (t < maxHits || minDist <= drs.get(t - 1).getDistance()) {
                queue.add(n);
            }
        }
    }
}
