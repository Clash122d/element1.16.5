// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.curve;

public abstract class ParametricCurve extends Curve
{
    public ParametricCurve(final ControlPath cp, final GroupIterator gp) {
        super(cp, gp);
    }
    
    protected abstract void eval(final double[] p0);
    
    public abstract int getSampleLimit();
}
