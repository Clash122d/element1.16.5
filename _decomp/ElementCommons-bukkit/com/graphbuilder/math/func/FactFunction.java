// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math.func;

public class FactFunction implements Function
{
    public double of(final double[] d, final int numParam) {
        final int n = (int)d[0];
        double result = 1.0;
        for (int i = n; i > 1; --i) {
            result *= i;
        }
        return result;
    }
    
    public boolean acceptNumParam(final int numParam) {
        return numParam == 1;
    }
    
    @Override
    public String toString() {
        return "fact(n)";
    }
}
