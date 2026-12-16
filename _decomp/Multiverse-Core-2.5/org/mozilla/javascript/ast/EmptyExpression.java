// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class EmptyExpression extends AstNode
{
    public EmptyExpression() {
        this.type = 129;
    }
    
    public EmptyExpression(final int pos) {
        super(pos);
        this.type = 129;
    }
    
    public EmptyExpression(final int pos, final int len) {
        super(pos, len);
        this.type = 129;
    }
    
    @Override
    public String toSource(final int depth) {
        return this.makeIndent(depth);
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        v.visit(this);
    }
}
