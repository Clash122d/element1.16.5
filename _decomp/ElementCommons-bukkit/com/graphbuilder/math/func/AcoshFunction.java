// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math.func;

public class AcoshFunction implements Function
{
    public double of(final double[] d, final int numParam) {
        final double a = Math.sqrt((d[0] + 1.0) / 2.0);
        final double b = Math.sqrt((d[0] - 1.0) / 2.0);
        return 2.0 * Math.log(a + b);
    }
    
    public boolean acceptNumParam(final int numParam) {
        return numParam == 1;
    }
    
    @Override
    public String toString() {
        return "acosh(x)";
    }
}
