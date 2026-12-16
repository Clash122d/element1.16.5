// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math.func;

public class SinhFunction implements Function
{
    public double of(final double[] d, final int numParam) {
        return (Math.pow(2.718281828459045, d[0]) - Math.pow(2.718281828459045, -d[0])) / 2.0;
    }
    
    public boolean acceptNumParam(final int numParam) {
        return numParam == 1;
    }
    
    @Override
    public String toString() {
        return "sinh(x)";
    }
}
