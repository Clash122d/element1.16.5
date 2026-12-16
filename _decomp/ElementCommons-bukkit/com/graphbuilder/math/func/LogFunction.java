// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math.func;

public class LogFunction implements Function
{
    public double of(final double[] d, final int numParam) {
        if (numParam == 1) {
            return Math.log(d[0]) / Math.log(10.0);
        }
        return Math.log(d[0]) / Math.log(d[1]);
    }
    
    public boolean acceptNumParam(final int numParam) {
        return numParam == 1 || numParam == 2;
    }
    
    @Override
    public String toString() {
        return "log(x):log(x, y)";
    }
}
