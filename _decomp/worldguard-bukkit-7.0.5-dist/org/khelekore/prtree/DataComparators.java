// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

import java.util.Comparator;

class DataComparators<T> implements NodeComparators<T>
{
    private final MBRConverter<T> converter;
    
    public DataComparators(final MBRConverter<T> converter) {
        this.converter = converter;
    }
    
    @Override
    public Comparator<T> getMinComparator(final int axis) {
        return new Comparator<T>() {
            @Override
            public int compare(final T t1, final T t2) {
                final double d1 = DataComparators.this.converter.getMin(axis, t1);
                final double d2 = DataComparators.this.converter.getMin(axis, t2);
                return Double.compare(d1, d2);
            }
        };
    }
    
    @Override
    public Comparator<T> getMaxComparator(final int axis) {
        return new Comparator<T>() {
            @Override
            public int compare(final T t1, final T t2) {
                final double d1 = DataComparators.this.converter.getMax(axis, t1);
                final double d2 = DataComparators.this.converter.getMax(axis, t2);
                return Double.compare(d1, d2);
            }
        };
    }
}
