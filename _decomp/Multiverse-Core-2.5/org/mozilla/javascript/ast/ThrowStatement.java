// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class ThrowStatement extends AstNode
{
    private AstNode expression;
    
    public ThrowStatement() {
        this.type = 50;
    }
    
    public ThrowStatement(final int pos) {
        super(pos);
        this.type = 50;
    }
    
    public ThrowStatement(final int pos, final int len) {
        super(pos, len);
        this.type = 50;
    }
    
    public ThrowStatement(final AstNode expr) {
        this.type = 50;
        this.setExpression(expr);
    }
    
    public ThrowStatement(final int pos, final AstNode expr) {
        super(pos, expr.getLength());
        this.type = 50;
        this.setExpression(expr);
    }
    
    public ThrowStatement(final int pos, final int len, final AstNode expr) {
        super(pos, len);
        this.type = 50;
        this.setExpression(expr);
    }
    
    public AstNode getExpression() {
        return this.expression;
    }
    
    public void setExpression(final AstNode expression) {
        this.assertNotNull(expression);
        (this.expression = expression).setParent(this);
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        sb.append("throw");
        sb.append(" ");
        sb.append(this.expression.toSource(0));
        sb.append(";\n");
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            this.expression.visit(v);
        }
    }
}
