// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.TernaryNode;

final class ConditionalExpressionTreeImpl extends ExpressionTreeImpl implements ConditionalExpressionTree
{
    private final ExpressionTree condExpr;
    private final ExpressionTree trueExpr;
    private final ExpressionTree falseExpr;
    
    ConditionalExpressionTreeImpl(final TernaryNode node, final ExpressionTree condExpr, final ExpressionTree trueExpr, final ExpressionTree falseExpr) {
        super(node);
        this.condExpr = condExpr;
        this.trueExpr = trueExpr;
        this.falseExpr = falseExpr;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.CONDITIONAL_EXPRESSION;
    }
    
    @Override
    public ExpressionTree getCondition() {
        return this.condExpr;
    }
    
    @Override
    public ExpressionTree getTrueExpression() {
        return this.trueExpr;
    }
    
    @Override
    public ExpressionTree getFalseExpression() {
        return this.falseExpr;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitConditionalExpression(this, data);
    }
}
