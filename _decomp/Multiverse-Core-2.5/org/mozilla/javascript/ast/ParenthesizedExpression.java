// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class ParenthesizedExpression extends AstNode
{
    private AstNode expression;
    
    public ParenthesizedExpression() {
        this.type = 88;
    }
    
    public ParenthesizedExpression(final int pos) {
        super(pos);
        this.type = 88;
    }
    
    public ParenthesizedExpression(final int pos, final int len) {
        super(pos, len);
        this.type = 88;
    }
    
    public ParenthesizedExpression(final AstNode expr) {
        this((expr != null) ? expr.getPosition() : 0, (expr != null) ? expr.getLength() : 1, expr);
    }
    
    public ParenthesizedExpression(final int pos, final int len, final AstNode expr) {
        super(pos, len);
        this.type = 88;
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
        return String.valueOf(this.makeIndent(depth)) + "(" + this.expression.toSource(0) + ")";
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            this.expression.visit(v);
        }
    }
}
