// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math.func;

public class RandFunction implements Function
{
    public double of(final double[] d, final int numParam) {
        return Math.random();
    }
    
    public boolean acceptNumParam(final int numParam) {
        return numParam == 0;
    }
    
    @Override
    public String toString() {
        return "rand()";
    }
}
