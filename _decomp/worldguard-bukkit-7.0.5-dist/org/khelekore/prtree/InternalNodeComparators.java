// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

import java.util.Comparator;

class InternalNodeComparators<T> implements NodeComparators<Node<T>>
{
    private final MBRConverter<T> converter;
    
    public InternalNodeComparators(final MBRConverter<T> converter) {
        this.converter = converter;
    }
    
    @Override
    public Comparator<Node<T>> getMinComparator(final int axis) {
        return new Comparator<Node<T>>() {
            @Override
            public int compare(final Node<T> n1, final Node<T> n2) {
                final double d1 = n1.getMBR(InternalNodeComparators.this.converter).getMin(axis);
                final double d2 = n2.getMBR(InternalNodeComparators.this.converter).getMin(axis);
                return Double.compare(d1, d2);
            }
        };
    }
    
    @Override
    public Comparator<Node<T>> getMaxComparator(final int axis) {
        return new Comparator<Node<T>>() {
            @Override
            public int compare(final Node<T> n1, final Node<T> n2) {
                final double d1 = n1.getMBR(InternalNodeComparators.this.converter).getMax(axis);
                final double d2 = n2.getMBR(InternalNodeComparators.this.converter).getMax(axis);
                return Double.compare(d1, d2);
            }
        };
    }
}
