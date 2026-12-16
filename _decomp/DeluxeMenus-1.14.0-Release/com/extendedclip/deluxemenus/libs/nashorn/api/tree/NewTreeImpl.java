// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.parser.TokenType;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.UnaryNode;

final class NewTreeImpl extends ExpressionTreeImpl implements NewTree
{
    private final ExpressionTree constrExpr;
    
    NewTreeImpl(final UnaryNode node, final ExpressionTree constrExpr) {
        super(node);
        assert node.isTokenType(TokenType.NEW) : "new expected";
        this.constrExpr = constrExpr;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.NEW;
    }
    
    @Override
    public ExpressionTree getConstructorExpression() {
        return this.constrExpr;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitNew(this, data);
    }
}
