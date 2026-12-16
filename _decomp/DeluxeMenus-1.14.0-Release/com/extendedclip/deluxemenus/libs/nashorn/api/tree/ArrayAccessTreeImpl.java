// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;

final class ArrayAccessTreeImpl extends ExpressionTreeImpl implements ArrayAccessTree
{
    private final ExpressionTree base;
    private final ExpressionTree index;
    
    ArrayAccessTreeImpl(final Expression node, final ExpressionTree base, final ExpressionTree index) {
        super(node);
        this.base = base;
        this.index = index;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.ARRAY_ACCESS;
    }
    
    @Override
    public ExpressionTree getExpression() {
        return this.base;
    }
    
    @Override
    public ExpressionTree getIndex() {
        return this.index;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitArrayAccess(this, data);
    }
}
