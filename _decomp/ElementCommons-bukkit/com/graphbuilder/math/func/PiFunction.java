// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math.func;

public class PiFunction implements Function
{
    public double of(final double[] d, final int numParam) {
        return 3.141592653589793;
    }
    
    public boolean acceptNumParam(final int numParam) {
        return numParam == 0;
    }
    
    @Override
    public String toString() {
        return "pi()";
    }
}
