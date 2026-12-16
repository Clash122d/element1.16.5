// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math;

public class MultNode extends OpNode
{
    public MultNode(final Expression leftChild, final Expression rightChild) {
        super(leftChild, rightChild);
    }
    
    @Override
    public double eval(final VarMap v, final FuncMap f) {
        final double a = this.leftChild.eval(v, f);
        final double b = this.rightChild.eval(v, f);
        return a * b;
    }
    
    @Override
    public String getSymbol() {
        return "*";
    }
}
