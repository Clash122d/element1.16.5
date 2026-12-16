// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math.func;

public class AcosFunction implements Function
{
    public double of(final double[] d, final int numParam) {
        return Math.acos(d[0]);
    }
    
    public boolean acceptNumParam(final int numParam) {
        return numParam == 1;
    }
    
    @Override
    public String toString() {
        return "acos(x)";
    }
}
