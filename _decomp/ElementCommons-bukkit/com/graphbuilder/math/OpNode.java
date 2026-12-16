// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math;

public abstract class OpNode extends Expression
{
    protected Expression leftChild;
    protected Expression rightChild;
    
    public OpNode(final Expression leftChild, final Expression rightChild) {
        this.leftChild = null;
        this.rightChild = null;
        this.setLeftChild(leftChild);
        this.setRightChild(rightChild);
    }
    
    public void setLeftChild(final Expression x) {
        this.checkBeforeAccept(x);
        if (this.leftChild != null) {
            this.leftChild.parent = null;
        }
        x.parent = this;
        this.leftChild = x;
    }
    
    public void setRightChild(final Expression x) {
        this.checkBeforeAccept(x);
        if (this.rightChild != null) {
            this.rightChild.parent = null;
        }
        x.parent = this;
        this.rightChild = x;
    }
    
    public Expression getLeftChild() {
        return this.leftChild;
    }
    
    public Expression getRightChild() {
        return this.rightChild;
    }
    
    public abstract String getSymbol();
}
