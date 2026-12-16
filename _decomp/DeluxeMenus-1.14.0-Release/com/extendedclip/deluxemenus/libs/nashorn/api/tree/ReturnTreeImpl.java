// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ReturnNode;

final class ReturnTreeImpl extends StatementTreeImpl implements ReturnTree
{
    private final ExpressionTree expr;
    
    ReturnTreeImpl(final ReturnNode returnNode, final ExpressionTree expr) {
        super(returnNode);
        this.expr = expr;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.RETURN;
    }
    
    @Override
    public ExpressionTree getExpression() {
        return this.expr;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitReturn(this, data);
    }
}
