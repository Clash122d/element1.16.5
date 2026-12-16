// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.parser.TokenType;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.BinaryNode;

final class InstanceOfTreeImpl extends BinaryTreeImpl implements InstanceOfTree
{
    InstanceOfTreeImpl(final BinaryNode node, final ExpressionTree expr, final ExpressionTree type) {
        super(node, expr, type);
        assert node.isTokenType(TokenType.INSTANCEOF) : "instanceof expected";
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.INSTANCE_OF;
    }
    
    @Override
    public ExpressionTree getExpression() {
        return this.getLeftOperand();
    }
    
    @Override
    public Tree getType() {
        return this.getRightOperand();
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitInstanceOf(this, data);
    }
}
