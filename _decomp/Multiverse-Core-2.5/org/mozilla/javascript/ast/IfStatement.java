// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class IfStatement extends AstNode
{
    private AstNode condition;
    private AstNode thenPart;
    private int elsePosition;
    private AstNode elsePart;
    private int lp;
    private int rp;
    
    public IfStatement() {
        this.elsePosition = -1;
        this.lp = -1;
        this.rp = -1;
        this.type = 113;
    }
    
    public IfStatement(final int pos) {
        super(pos);
        this.elsePosition = -1;
        this.lp = -1;
        this.rp = -1;
        this.type = 113;
    }
    
    public IfStatement(final int pos, final int len) {
        super(pos, len);
        this.elsePosition = -1;
        this.lp = -1;
        this.rp = -1;
        this.type = 113;
    }
    
    public AstNode getCondition() {
        return this.condition;
    }
    
    public void setCondition(final AstNode condition) {
        this.assertNotNull(condition);
        (this.condition = condition).setParent(this);
    }
    
    public AstNode getThenPart() {
        return this.thenPart;
    }
    
    public void setThenPart(final AstNode thenPart) {
        this.assertNotNull(thenPart);
        (this.thenPart = thenPart).setParent(this);
    }
    
    public AstNode getElsePart() {
        return this.elsePart;
    }
    
    public void setElsePart(final AstNode elsePart) {
        this.elsePart = elsePart;
        if (elsePart != null) {
            elsePart.setParent(this);
        }
    }
    
    public int getElsePosition() {
        return this.elsePosition;
    }
    
    public void setElsePosition(final int elsePosition) {
        this.elsePosition = elsePosition;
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
        final String pad = this.makeIndent(depth);
        final StringBuilder sb = new StringBuilder(32);
        sb.append(pad);
        sb.append("if (");
        sb.append(this.condition.toSource(0));
        sb.append(") ");
        if (this.thenPart.getType() != 130) {
            sb.append("\n").append(this.makeIndent(depth + 1));
        }
        sb.append(this.thenPart.toSource(depth).trim());
        if (this.elsePart != null) {
            if (this.thenPart.getType() != 130) {
                sb.append("\n").append(pad).append("else ");
            }
            else {
                sb.append(" else ");
            }
            if (this.elsePart.getType() != 130 && this.elsePart.getType() != 113) {
                sb.append("\n").append(this.makeIndent(depth + 1));
            }
            sb.append(this.elsePart.toSource(depth).trim());
        }
        sb.append("\n");
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            this.condition.visit(v);
            this.thenPart.visit(v);
            if (this.elsePart != null) {
                this.elsePart.visit(v);
            }
        }
    }
}
