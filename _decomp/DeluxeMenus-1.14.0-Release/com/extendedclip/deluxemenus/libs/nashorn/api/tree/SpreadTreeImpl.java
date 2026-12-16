// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;

final class SpreadTreeImpl extends ExpressionTreeImpl implements SpreadTree
{
    private final ExpressionTree expr;
    
    SpreadTreeImpl(final Expression exprNode, final ExpressionTree expr) {
        super(exprNode);
        this.expr = expr;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.SPREAD;
    }
    
    @Override
    public ExpressionTree getExpression() {
        return this.expr;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitSpread(this, data);
    }
}
