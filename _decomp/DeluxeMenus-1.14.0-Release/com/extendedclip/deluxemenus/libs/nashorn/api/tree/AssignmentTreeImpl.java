// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.BinaryNode;

final class AssignmentTreeImpl extends ExpressionTreeImpl implements AssignmentTree
{
    private final Tree.Kind kind;
    private final ExpressionTree var;
    private final ExpressionTree expr;
    
    AssignmentTreeImpl(final BinaryNode node, final ExpressionTree left, final ExpressionTree right) {
        super(node);
        assert node.isAssignment() : "assignment node expected";
        this.var = left;
        this.expr = right;
        this.kind = TreeImpl.getOperator(node.tokenType());
    }
    
    @Override
    public Tree.Kind getKind() {
        return this.kind;
    }
    
    @Override
    public ExpressionTree getVariable() {
        return this.var;
    }
    
    @Override
    public ExpressionTree getExpression() {
        return this.expr;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitAssignment(this, data);
    }
}
