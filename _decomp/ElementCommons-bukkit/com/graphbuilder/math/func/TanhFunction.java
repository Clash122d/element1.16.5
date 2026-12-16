// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math.func;

public class TanhFunction implements Function
{
    public double of(final double[] d, final int numParam) {
        final double e = Math.pow(2.718281828459045, 2.0 * d[0]);
        return (e - 1.0) / (e + 1.0);
    }
    
    public boolean acceptNumParam(final int numParam) {
        return numParam == 1;
    }
    
    @Override
    public String toString() {
        return "tanh(x)";
    }
}
