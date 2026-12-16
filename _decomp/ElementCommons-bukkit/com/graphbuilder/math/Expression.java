// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math;

import com.graphbuilder.struc.Bag;

public abstract class Expression
{
    protected Expression parent;
    
    public Expression() {
        this.parent = null;
    }
    
    public abstract double eval(final VarMap p0, final FuncMap p1);
    
    public boolean isDescendent(final Expression x) {
        for (Expression y = this; y != null; y = y.parent) {
            if (y == x) {
                return true;
            }
        }
        return false;
    }
    
    public Expression getParent() {
        return this.parent;
    }
    
    protected void checkBeforeAccept(final Expression x) {
        if (x == null) {
            throw new IllegalArgumentException("expression cannot be null");
        }
        if (x.parent != null) {
            throw new IllegalArgumentException("expression must be removed parent");
        }
        if (this.isDescendent(x)) {
            throw new IllegalArgumentException("cyclic reference");
        }
    }
    
    public String[] getVariableNames() {
        return this.getTermNames(true);
    }
    
    public String[] getFunctionNames() {
        return this.getTermNames(false);
    }
    
    private String[] getTermNames(final boolean varNames) {
        final Bag b = new Bag();
        getTermNames(this, b, varNames);
        final String[] arr = new String[b.size()];
        for (int i = 0; i < arr.length; ++i) {
            arr[i] = (String)b.get(i);
        }
        return arr;
    }
    
    private static void getTermNames(final Expression x, final Bag b, final boolean varNames) {
        if (x instanceof OpNode) {
            final OpNode o = (OpNode)x;
            getTermNames(o.leftChild, b, varNames);
            getTermNames(o.rightChild, b, varNames);
        }
        else if (x instanceof VarNode) {
            if (varNames) {
                final VarNode v = (VarNode)x;
                if (!b.contains(v.name)) {
                    b.add(v.name);
                }
            }
        }
        else if (x instanceof FuncNode) {
            final FuncNode f = (FuncNode)x;
            if (!varNames && !b.contains(f.name)) {
                b.add(f.name);
            }
            for (int i = 0; i < f.numChildren(); ++i) {
                getTermNames(f.child(i), b, varNames);
            }
        }
    }
    
    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer();
        toString(this, sb);
        return sb.toString();
    }
    
    private static void toString(final Expression x, final StringBuffer sb) {
        if (x instanceof OpNode) {
            final OpNode o = (OpNode)x;
            sb.append("(");
            toString(o.leftChild, sb);
            sb.append(o.getSymbol());
            toString(o.rightChild, sb);
            sb.append(")");
        }
        else if (x instanceof TermNode) {
            final TermNode t = (TermNode)x;
            if (t.getNegate()) {
                sb.append("(");
                sb.append("-");
            }
            sb.append(t.getName());
            if (t instanceof FuncNode) {
                final FuncNode f = (FuncNode)t;
                sb.append("(");
                if (f.numChildren() > 0) {
                    toString(f.child(0), sb);
                }
                for (int i = 1; i < f.numChildren(); ++i) {
                    sb.append(", ");
                    toString(f.child(i), sb);
                }
                sb.append(")");
            }
            if (t.getNegate()) {
                sb.append(")");
            }
        }
        else if (x instanceof ValNode) {
            sb.append(((ValNode)x).val);
        }
    }
}
