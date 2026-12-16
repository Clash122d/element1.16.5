// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math;

public class VarNode extends TermNode
{
    public VarNode(final String name, final boolean negate) {
        super(name, negate);
    }
    
    @Override
    public double eval(final VarMap v, final FuncMap f) {
        double val = v.getValue(this.name);
        if (this.negate) {
            val = -val;
        }
        return val;
    }
}
