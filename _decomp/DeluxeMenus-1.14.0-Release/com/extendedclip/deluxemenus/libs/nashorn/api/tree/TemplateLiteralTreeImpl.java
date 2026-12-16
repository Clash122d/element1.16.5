// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import java.util.List;

final class TemplateLiteralTreeImpl extends ExpressionTreeImpl implements TemplateLiteralTree
{
    private final List<? extends ExpressionTree> expressions;
    
    TemplateLiteralTreeImpl(final Expression node, final List<? extends ExpressionTree> expressions) {
        super(node);
        this.expressions = expressions;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.TEMPLATE_LITERAL;
    }
    
    @Override
    public List<? extends ExpressionTree> getExpressions() {
        return this.expressions;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitTemplateLiteral(this, data);
    }
}
