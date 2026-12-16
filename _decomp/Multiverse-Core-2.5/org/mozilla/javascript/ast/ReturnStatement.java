// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class ReturnStatement extends AstNode
{
    private AstNode returnValue;
    
    public ReturnStatement() {
        this.type = 4;
    }
    
    public ReturnStatement(final int pos) {
        super(pos);
        this.type = 4;
    }
    
    public ReturnStatement(final int pos, final int len) {
        super(pos, len);
        this.type = 4;
    }
    
    public ReturnStatement(final int pos, final int len, final AstNode returnValue) {
        super(pos, len);
        this.type = 4;
        this.setReturnValue(returnValue);
    }
    
    public AstNode getReturnValue() {
        return this.returnValue;
    }
    
    public void setReturnValue(final AstNode returnValue) {
        this.returnValue = returnValue;
        if (returnValue != null) {
            returnValue.setParent(this);
        }
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        sb.append("return");
        if (this.returnValue != null) {
            sb.append(" ");
            sb.append(this.returnValue.toSource(0));
        }
        sb.append(";\n");
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this) && this.returnValue != null) {
            this.returnValue.visit(v);
        }
    }
}
