// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math.func;

public class PowFunction implements Function
{
    public double of(final double[] d, final int numParam) {
        return Math.pow(d[0], d[1]);
    }
    
    public boolean acceptNumParam(final int numParam) {
        return numParam == 2;
    }
    
    @Override
    public String toString() {
        return "pow(x, y)";
    }
}
