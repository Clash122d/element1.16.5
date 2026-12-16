// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math.func;

public class AvgFunction implements Function
{
    public double of(final double[] d, final int numParam) {
        double sum = 0.0;
        for (int i = 0; i < numParam; ++i) {
            sum += d[i];
        }
        return sum / numParam;
    }
    
    public boolean acceptNumParam(final int numParam) {
        return numParam > 0;
    }
    
    @Override
    public String toString() {
        return "avg(x1, x2, ..., xn)";
    }
}
