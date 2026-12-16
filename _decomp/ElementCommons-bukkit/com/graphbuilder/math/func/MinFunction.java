// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math.func;

public class MinFunction implements Function
{
    public double of(final double[] d, final int numParam) {
        if (numParam == 0) {
            return Double.MIN_VALUE;
        }
        double min = Double.MAX_VALUE;
        for (int i = 0; i < numParam; ++i) {
            if (d[i] < min) {
                min = d[i];
            }
        }
        return min;
    }
    
    public boolean acceptNumParam(final int numParam) {
        return numParam >= 0;
    }
    
    @Override
    public String toString() {
        return "min(x1, x2, ..., xn)";
    }
}
