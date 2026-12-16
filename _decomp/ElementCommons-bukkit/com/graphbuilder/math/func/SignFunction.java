// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math.func;

public class SignFunction implements Function
{
    public double of(final double[] d, final int numParam) {
        if (d[0] > 0.0) {
            return 1.0;
        }
        if (d[0] < 0.0) {
            return -1.0;
        }
        return 0.0;
    }
    
    public boolean acceptNumParam(final int numParam) {
        return numParam == 1;
    }
    
    @Override
    public String toString() {
        return "sign(x)";
    }
}
