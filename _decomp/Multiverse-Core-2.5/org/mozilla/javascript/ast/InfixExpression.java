// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

import org.mozilla.javascript.Token;

public class InfixExpression extends AstNode
{
    protected AstNode left;
    protected AstNode right;
    protected int operatorPosition;
    
    public InfixExpression() {
        this.operatorPosition = -1;
    }
    
    public InfixExpression(final int pos) {
        super(pos);
        this.operatorPosition = -1;
    }
    
    public InfixExpression(final int pos, final int len) {
        super(pos, len);
        this.operatorPosition = -1;
    }
    
    public InfixExpression(final int pos, final int len, final AstNode left, final AstNode right) {
        super(pos, len);
        this.operatorPosition = -1;
        this.setLeft(left);
        this.setRight(right);
    }
    
    public InfixExpression(final AstNode left, final AstNode right) {
        this.operatorPosition = -1;
        this.setLeftAndRight(left, right);
    }
    
    public InfixExpression(final int operator, final AstNode left, final AstNode right, final int operatorPos) {
        this.operatorPosition = -1;
        this.setType(operator);
        this.setOperatorPosition(operatorPos - left.getPosition());
        this.setLeftAndRight(left, right);
    }
    
    public void setLeftAndRight(final AstNode left, final AstNode right) {
        this.assertNotNull(left);
        this.assertNotNull(right);
        final int beg = left.getPosition();
        final int end = right.getPosition() + right.getLength();
        this.setBounds(beg, end);
        this.setLeft(left);
        this.setRight(right);
    }
    
    public int getOperator() {
        return this.getType();
    }
    
    public void setOperator(final int operator) {
        if (!Token.isValidToken(operator)) {
            throw new IllegalArgumentException("Invalid token: " + operator);
        }
        this.setType(operator);
    }
    
    public AstNode getLeft() {
        return this.left;
    }
    
    public void setLeft(final AstNode left) {
        this.assertNotNull(left);
        this.left = left;
        this.setLineno(left.getLineno());
        left.setParent(this);
    }
    
    public AstNode getRight() {
        return this.right;
    }
    
    public void setRight(final AstNode right) {
        this.assertNotNull(right);
        (this.right = right).setParent(this);
    }
    
    public int getOperatorPosition() {
        return this.operatorPosition;
    }
    
    public void setOperatorPosition(final int operatorPosition) {
        this.operatorPosition = operatorPosition;
    }
    
    @Override
    public boolean hasSideEffects() {
        switch (this.getType()) {
            case 90: {
                return this.right != null && this.right.hasSideEffects();
            }
            case 105:
            case 106: {
                return (this.left != null && this.left.hasSideEffects()) || (this.right != null && this.right.hasSideEffects());
            }
            default: {
                return super.hasSideEffects();
            }
        }
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        sb.append(this.left.toSource());
        sb.append(" ");
        sb.append(AstNode.operatorToString(this.getType()));
        sb.append(" ");
        sb.append(this.right.toSource());
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            this.left.visit(v);
            this.right.visit(v);
        }
    }
}
