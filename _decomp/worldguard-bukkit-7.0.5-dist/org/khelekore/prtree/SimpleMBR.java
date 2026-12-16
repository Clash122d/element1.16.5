// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

import java.util.Arrays;

public class SimpleMBR implements MBR
{
    private final double[] values;
    
    private SimpleMBR(final int dimensions) {
        this.values = new double[dimensions * 2];
    }
    
    public SimpleMBR(final double... values) {
        this.values = values.clone();
    }
    
    public <T> SimpleMBR(final T t, final MBRConverter<T> converter) {
        final int dims = converter.getDimensions();
        this.values = new double[dims * 2];
        int p = 0;
        for (int i = 0; i < dims; ++i) {
            this.values[p++] = converter.getMin(i, t);
            this.values[p++] = converter.getMax(i, t);
        }
    }
    
    @Override
    public int getDimensions() {
        return this.values.length / 2;
    }
    
    @Override
    public double getMin(final int axis) {
        return this.values[axis * 2];
    }
    
    @Override
    public double getMax(final int axis) {
        return this.values[axis * 2 + 1];
    }
    
    @Override
    public MBR union(final MBR mbr) {
        final int dims = this.getDimensions();
        final SimpleMBR n = new SimpleMBR(dims);
        int p = 0;
        for (int i = 0; i < dims; ++i) {
            n.values[p] = Math.min(this.getMin(i), mbr.getMin(i));
            ++p;
            n.values[p] = Math.max(this.getMax(i), mbr.getMax(i));
            ++p;
        }
        return n;
    }
    
    @Override
    public boolean intersects(final MBR other) {
        for (int i = 0; i < this.getDimensions(); ++i) {
            if (other.getMax(i) < this.getMin(i) || other.getMin(i) > this.getMax(i)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public <T> boolean intersects(final T t, final MBRConverter<T> converter) {
        for (int i = 0; i < this.getDimensions(); ++i) {
            if (converter.getMax(i, t) < this.getMin(i) || converter.getMin(i, t) > this.getMax(i)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "{values: " + Arrays.toString(this.values) + "}";
    }
}
