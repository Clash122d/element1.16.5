// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math.func;

public class LgFunction implements Function
{
    public double of(final double[] d, final int numParam) {
        return Math.log(d[0]) / Math.log(2.0);
    }
    
    public boolean acceptNumParam(final int numParam) {
        return numParam == 1;
    }
    
    @Override
    public String toString() {
        return "lg(x)";
    }
}
