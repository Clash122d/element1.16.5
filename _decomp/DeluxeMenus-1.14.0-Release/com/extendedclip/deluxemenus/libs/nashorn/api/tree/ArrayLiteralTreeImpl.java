// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.LiteralNode;
import java.util.List;

final class ArrayLiteralTreeImpl extends ExpressionTreeImpl implements ArrayLiteralTree
{
    private final List<? extends ExpressionTree> elements;
    
    ArrayLiteralTreeImpl(final LiteralNode<?> node, final List<? extends ExpressionTree> elements) {
        super(node);
        this.elements = elements;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.ARRAY_LITERAL;
    }
    
    @Override
    public List<? extends ExpressionTree> getElements() {
        return this.elements;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitArrayLiteral(this, data);
    }
}
