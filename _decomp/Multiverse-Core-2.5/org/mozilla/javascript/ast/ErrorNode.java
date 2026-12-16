// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class ErrorNode extends AstNode
{
    private String message;
    
    public ErrorNode() {
        this.type = -1;
    }
    
    public ErrorNode(final int pos) {
        super(pos);
        this.type = -1;
    }
    
    public ErrorNode(final int pos, final int len) {
        super(pos, len);
        this.type = -1;
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public void setMessage(final String message) {
        this.message = message;
    }
    
    @Override
    public String toSource(final int depth) {
        return "";
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        v.visit(this);
    }
}
