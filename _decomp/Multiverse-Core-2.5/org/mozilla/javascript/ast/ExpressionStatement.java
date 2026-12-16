// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class ExpressionStatement extends AstNode
{
    private AstNode expr;
    
    public void setHasResult() {
        this.type = 135;
    }
    
    public ExpressionStatement() {
        this.type = 134;
    }
    
    public ExpressionStatement(final AstNode expr, final boolean hasResult) {
        this(expr);
        if (hasResult) {
            this.setHasResult();
        }
    }
    
    public ExpressionStatement(final AstNode expr) {
        this(expr.getPosition(), expr.getLength(), expr);
    }
    
    public ExpressionStatement(final int pos, final int len) {
        super(pos, len);
        this.type = 134;
    }
    
    public ExpressionStatement(final int pos, final int len, final AstNode expr) {
        super(pos, len);
        this.type = 134;
        this.setExpression(expr);
    }
    
    public AstNode getExpression() {
        return this.expr;
    }
    
    public void setExpression(final AstNode expression) {
        this.assertNotNull(expression);
        (this.expr = expression).setParent(this);
        this.setLineno(expression.getLineno());
    }
    
    @Override
    public boolean hasSideEffects() {
        return this.type == 135 || this.expr.hasSideEffects();
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.expr.toSource(depth));
        sb.append(";\n");
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            this.expr.visit(v);
        }
    }
}
