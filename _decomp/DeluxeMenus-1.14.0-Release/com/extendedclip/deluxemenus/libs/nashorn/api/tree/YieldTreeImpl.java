// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.parser.TokenType;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Node;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;

final class YieldTreeImpl extends ExpressionTreeImpl implements YieldTree
{
    private final ExpressionTree expr;
    
    YieldTreeImpl(final Expression exprNode, final ExpressionTree expr) {
        super(exprNode);
        this.expr = expr;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.YIELD;
    }
    
    @Override
    public ExpressionTree getExpression() {
        return this.expr;
    }
    
    @Override
    public boolean isStar() {
        return this.node.isTokenType(TokenType.YIELD_STAR);
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitYield(this, data);
    }
}
