// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.LiteralNode;

final class LiteralTreeImpl extends ExpressionTreeImpl implements LiteralTree
{
    private final Object value;
    private final Tree.Kind kind;
    
    LiteralTreeImpl(final LiteralNode<?> node) {
        super(node);
        this.kind = literalKind(node);
        this.value = node.getValue();
    }
    
    @Override
    public Tree.Kind getKind() {
        return this.kind;
    }
    
    @Override
    public Object getValue() {
        return this.value;
    }
    
    private static Tree.Kind literalKind(final LiteralNode<?> node) {
        if (node.isBoolean()) {
            return Tree.Kind.BOOLEAN_LITERAL;
        }
        if (node.isNumeric()) {
            return Tree.Kind.NUMBER_LITERAL;
        }
        if (node.isString()) {
            return Tree.Kind.STRING_LITERAL;
        }
        if (node.isNull()) {
            return Tree.Kind.NULL_LITERAL;
        }
        throw new AssertionError("should not reach here: " + node.getValue());
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitLiteral(this, data);
    }
}
