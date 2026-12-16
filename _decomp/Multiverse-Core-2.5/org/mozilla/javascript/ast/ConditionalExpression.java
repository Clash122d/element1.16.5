// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class ConditionalExpression extends AstNode
{
    private AstNode testExpression;
    private AstNode trueExpression;
    private AstNode falseExpression;
    private int questionMarkPosition;
    private int colonPosition;
    
    public ConditionalExpression() {
        this.questionMarkPosition = -1;
        this.colonPosition = -1;
        this.type = 103;
    }
    
    public ConditionalExpression(final int pos) {
        super(pos);
        this.questionMarkPosition = -1;
        this.colonPosition = -1;
        this.type = 103;
    }
    
    public ConditionalExpression(final int pos, final int len) {
        super(pos, len);
        this.questionMarkPosition = -1;
        this.colonPosition = -1;
        this.type = 103;
    }
    
    public AstNode getTestExpression() {
        return this.testExpression;
    }
    
    public void setTestExpression(final AstNode testExpression) {
        this.assertNotNull(testExpression);
        (this.testExpression = testExpression).setParent(this);
    }
    
    public AstNode getTrueExpression() {
        return this.trueExpression;
    }
    
    public void setTrueExpression(final AstNode trueExpression) {
        this.assertNotNull(trueExpression);
        (this.trueExpression = trueExpression).setParent(this);
    }
    
    public AstNode getFalseExpression() {
        return this.falseExpression;
    }
    
    public void setFalseExpression(final AstNode falseExpression) {
        this.assertNotNull(falseExpression);
        (this.falseExpression = falseExpression).setParent(this);
    }
    
    public int getQuestionMarkPosition() {
        return this.questionMarkPosition;
    }
    
    public void setQuestionMarkPosition(final int questionMarkPosition) {
        this.questionMarkPosition = questionMarkPosition;
    }
    
    public int getColonPosition() {
        return this.colonPosition;
    }
    
    public void setColonPosition(final int colonPosition) {
        this.colonPosition = colonPosition;
    }
    
    @Override
    public boolean hasSideEffects() {
        if (this.testExpression == null || this.trueExpression == null || this.falseExpression == null) {
            codeBug();
        }
        return this.trueExpression.hasSideEffects() && this.falseExpression.hasSideEffects();
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        sb.append(this.testExpression.toSource(depth));
        sb.append(" ? ");
        sb.append(this.trueExpression.toSource(0));
        sb.append(" : ");
        sb.append(this.falseExpression.toSource(0));
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            this.testExpression.visit(v);
            this.trueExpression.visit(v);
            this.falseExpression.visit(v);
        }
    }
}
