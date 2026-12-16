// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math;

import com.graphbuilder.struc.Bag;

public class FuncNode extends TermNode
{
    private Bag bag;
    private double[] of;
    
    public FuncNode(final String name, final boolean negate) {
        super(name, negate);
        this.bag = new Bag(1);
        this.of = new double[1];
    }
    
    public void add(final Expression x) {
        this.insert(x, this.bag.size());
    }
    
    public void insert(final Expression x, final int i) {
        this.checkBeforeAccept(x);
        final int oldCap = this.bag.getCapacity();
        this.bag.insert(x, i);
        final int newCap = this.bag.getCapacity();
        if (oldCap != newCap) {
            this.of = new double[newCap];
        }
        x.parent = this;
    }
    
    public void remove(final Expression x) {
        final int size = this.bag.size();
        this.bag.remove(x);
        if (size != this.bag.size()) {
            x.parent = null;
        }
    }
    
    public int numChildren() {
        return this.bag.size();
    }
    
    public Expression child(final int i) {
        return (Expression)this.bag.get(i);
    }
    
    @Override
    public double eval(final VarMap v, final FuncMap f) {
        final int numParam = this.bag.size();
        for (int i = 0; i < numParam; ++i) {
            this.of[i] = this.child(i).eval(v, f);
        }
        double result = f.getFunction(this.name, numParam).of(this.of, numParam);
        if (this.negate) {
            result = -result;
        }
        return result;
    }
}
