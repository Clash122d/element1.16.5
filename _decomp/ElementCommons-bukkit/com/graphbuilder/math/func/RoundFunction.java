// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math.func;

public class RoundFunction implements Function
{
    public double of(final double[] d, final int numParam) {
        if (d[0] >= 9.223372036854776E18 || d[0] <= -9.223372036854776E18) {
            return d[0];
        }
        return (double)Math.round(d[0]);
    }
    
    public boolean acceptNumParam(final int numParam) {
        return numParam == 1;
    }
    
    @Override
    public String toString() {
        return "round(x)";
    }
}
