// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math.func;

import com.graphbuilder.math.PascalsTriangle;

public class CombinFunction implements Function
{
    private final PascalsTriangle pascalsTriangle;
    
    public CombinFunction() {
        this.pascalsTriangle = new PascalsTriangle();
    }
    
    public double of(final double[] d, final int numParam) {
        final int n = (int)d[0];
        final int r = (int)d[1];
        return this.pascalsTriangle.nCr(n, r);
    }
    
    public boolean acceptNumParam(final int numParam) {
        return numParam == 2;
    }
    
    @Override
    public String toString() {
        return "combin(n, r)";
    }
}
