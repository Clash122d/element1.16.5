// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math;

public class ValNode extends Expression
{
    protected double val;
    
    public ValNode(final double d) {
        this.val = 0.0;
        this.val = d;
    }
    
    @Override
    public double eval(final VarMap v, final FuncMap f) {
        return this.val;
    }
    
    public double getValue() {
        return this.val;
    }
    
    public void setValue(final double d) {
        this.val = d;
    }
}
