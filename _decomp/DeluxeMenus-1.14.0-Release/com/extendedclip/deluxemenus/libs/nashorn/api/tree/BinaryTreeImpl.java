// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.BinaryNode;

class BinaryTreeImpl extends ExpressionTreeImpl implements BinaryTree
{
    private final Tree.Kind kind;
    private final ExpressionTree left;
    private final ExpressionTree right;
    
    BinaryTreeImpl(final BinaryNode node, final ExpressionTree left, final ExpressionTree right) {
        super(node);
        assert !node.isAssignment() : "assignment node";
        this.left = left;
        this.right = right;
        this.kind = TreeImpl.getOperator(node.tokenType());
    }
    
    @Override
    public Tree.Kind getKind() {
        return this.kind;
    }
    
    @Override
    public ExpressionTree getLeftOperand() {
        return this.left;
    }
    
    @Override
    public ExpressionTree getRightOperand() {
        return this.right;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitBinary(this, data);
    }
}
