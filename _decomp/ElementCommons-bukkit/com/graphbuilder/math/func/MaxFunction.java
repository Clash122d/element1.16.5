// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math.func;

public class MaxFunction implements Function
{
    public double of(final double[] d, final int numParam) {
        if (numParam == 0) {
            return Double.MAX_VALUE;
        }
        double max = -1.7976931348623157E308;
        for (int i = 0; i < numParam; ++i) {
            if (d[i] > max) {
                max = d[i];
            }
        }
        return max;
    }
    
    public boolean acceptNumParam(final int numParam) {
        return numParam >= 0;
    }
    
    @Override
    public String toString() {
        return "max(x1, x2, ..., xn)";
    }
}
