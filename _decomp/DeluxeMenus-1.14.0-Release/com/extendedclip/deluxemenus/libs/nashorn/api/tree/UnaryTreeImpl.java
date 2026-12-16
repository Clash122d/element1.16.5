// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.UnaryNode;

class UnaryTreeImpl extends ExpressionTreeImpl implements UnaryTree
{
    private final ExpressionTree expr;
    private final Tree.Kind kind;
    
    UnaryTreeImpl(final UnaryNode node, final ExpressionTree expr) {
        super(node);
        this.expr = expr;
        this.kind = TreeImpl.getOperator(node.tokenType());
    }
    
    @Override
    public Tree.Kind getKind() {
        return this.kind;
    }
    
    @Override
    public ExpressionTree getExpression() {
        return this.expr;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitUnary(this, data);
    }
}
