// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

import java.util.Iterator;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public class FunctionCall extends AstNode
{
    protected static final List<AstNode> NO_ARGS;
    protected AstNode target;
    protected List<AstNode> arguments;
    protected int lp;
    protected int rp;
    
    static {
        NO_ARGS = Collections.unmodifiableList((List<? extends AstNode>)new ArrayList<AstNode>());
    }
    
    public FunctionCall() {
        this.lp = -1;
        this.rp = -1;
        this.type = 38;
    }
    
    public FunctionCall(final int pos) {
        super(pos);
        this.lp = -1;
        this.rp = -1;
        this.type = 38;
    }
    
    public FunctionCall(final int pos, final int len) {
        super(pos, len);
        this.lp = -1;
        this.rp = -1;
        this.type = 38;
    }
    
    public AstNode getTarget() {
        return this.target;
    }
    
    public void setTarget(final AstNode target) {
        this.assertNotNull(target);
        (this.target = target).setParent(this);
    }
    
    public List<AstNode> getArguments() {
        return (this.arguments != null) ? this.arguments : FunctionCall.NO_ARGS;
    }
    
    public void setArguments(final List<AstNode> arguments) {
        if (arguments == null) {
            this.arguments = null;
        }
        else {
            if (this.arguments != null) {
                this.arguments.clear();
            }
            for (final AstNode arg : arguments) {
                this.addArgument(arg);
            }
        }
    }
    
    public void addArgument(final AstNode arg) {
        this.assertNotNull(arg);
        if (this.arguments == null) {
            this.arguments = new ArrayList<AstNode>();
        }
        this.arguments.add(arg);
        arg.setParent(this);
    }
    
    public int getLp() {
        return this.lp;
    }
    
    public void setLp(final int lp) {
        this.lp = lp;
    }
    
    public int getRp() {
        return this.rp;
    }
    
    public void setRp(final int rp) {
        this.rp = rp;
    }
    
    public void setParens(final int lp, final int rp) {
        this.lp = lp;
        this.rp = rp;
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        sb.append(this.target.toSource(0));
        sb.append("(");
        if (this.arguments != null) {
            this.printList(this.arguments, sb);
        }
        sb.append(")");
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            this.target.visit(v);
            for (final AstNode arg : this.getArguments()) {
                arg.visit(v);
            }
        }
    }
}
