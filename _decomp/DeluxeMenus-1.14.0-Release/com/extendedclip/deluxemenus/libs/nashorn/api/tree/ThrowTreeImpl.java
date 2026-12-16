// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ThrowNode;

final class ThrowTreeImpl extends StatementTreeImpl implements ThrowTree
{
    private final ExpressionTree expr;
    
    ThrowTreeImpl(final ThrowNode node, final ExpressionTree expr) {
        super(node);
        this.expr = expr;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.THROW;
    }
    
    @Override
    public ExpressionTree getExpression() {
        return this.expr;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitThrow(this, data);
    }
}
