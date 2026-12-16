// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.BinaryNode;

final class CompoundAssignmentTreeImpl extends ExpressionTreeImpl implements CompoundAssignmentTree
{
    private final ExpressionTree var;
    private final ExpressionTree expr;
    private final Tree.Kind kind;
    
    CompoundAssignmentTreeImpl(final BinaryNode node, final ExpressionTree left, final ExpressionTree right) {
        super(node);
        assert node.isAssignment() : "not an assignment node";
        this.var = left;
        this.expr = right;
        this.kind = TreeImpl.getOperator(node.tokenType());
        assert this.kind != Tree.Kind.ASSIGNMENT : "compound assignment expected";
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
        return visitor.visitCompoundAssignment(this, data);
    }
}
