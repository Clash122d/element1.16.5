// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

import org.mozilla.javascript.Token;

public class UnaryExpression extends AstNode
{
    private AstNode operand;
    private boolean isPostfix;
    
    public UnaryExpression() {
    }
    
    public UnaryExpression(final int pos) {
        super(pos);
    }
    
    public UnaryExpression(final int pos, final int len) {
        super(pos, len);
    }
    
    public UnaryExpression(final int operator, final int operatorPosition, final AstNode operand) {
        this(operator, operatorPosition, operand, false);
    }
    
    public UnaryExpression(final int operator, final int operatorPosition, final AstNode operand, final boolean postFix) {
        this.assertNotNull(operand);
        final int beg = postFix ? operand.getPosition() : operatorPosition;
        final int end = postFix ? (operatorPosition + 2) : (operand.getPosition() + operand.getLength());
        this.setBounds(beg, end);
        this.setOperator(operator);
        this.setOperand(operand);
        this.isPostfix = postFix;
    }
    
    public int getOperator() {
        return this.type;
    }
    
    public void setOperator(final int operator) {
        if (!Token.isValidToken(operator)) {
            throw new IllegalArgumentException("Invalid token: " + operator);
        }
        this.setType(operator);
    }
    
    public AstNode getOperand() {
        return this.operand;
    }
    
    public void setOperand(final AstNode operand) {
        this.assertNotNull(operand);
        (this.operand = operand).setParent(this);
    }
    
    public boolean isPostfix() {
        return this.isPostfix;
    }
    
    public boolean isPrefix() {
        return !this.isPostfix;
    }
    
    public void setIsPostfix(final boolean isPostfix) {
        this.isPostfix = isPostfix;
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        final int type = this.getType();
        if (!this.isPostfix) {
            sb.append(AstNode.operatorToString(type));
            if (type == 32 || type == 31 || type == 127) {
                sb.append(" ");
            }
        }
        sb.append(this.operand.toSource());
        if (this.isPostfix) {
            sb.append(AstNode.operatorToString(type));
        }
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            this.operand.visit(v);
        }
    }
}
