// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ExpressionStatement;

final class ExpressionStatementTreeImpl extends StatementTreeImpl implements ExpressionStatementTree
{
    private final ExpressionTree expr;
    
    ExpressionStatementTreeImpl(final ExpressionStatement es, final ExpressionTree expr) {
        super(es);
        this.expr = expr;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.EXPRESSION_STATEMENT;
    }
    
    @Override
    public ExpressionTree getExpression() {
        return this.expr;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitExpressionStatement(this, data);
    }
}
