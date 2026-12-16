// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ForNode;

final class ForOfLoopTreeImpl extends StatementTreeImpl implements ForOfLoopTree
{
    private final ExpressionTree lhsExpr;
    private final ExpressionTree expr;
    private final StatementTree stat;
    
    ForOfLoopTreeImpl(final ForNode node, final ExpressionTree lhsExpr, final ExpressionTree expr, final StatementTree stat) {
        super(node);
        assert node.isForIn() : "for ..in expected";
        this.lhsExpr = lhsExpr;
        this.expr = expr;
        this.stat = stat;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.FOR_IN_LOOP;
    }
    
    @Override
    public ExpressionTree getVariable() {
        return this.lhsExpr;
    }
    
    @Override
    public ExpressionTree getExpression() {
        return this.expr;
    }
    
    @Override
    public StatementTree getStatement() {
        return this.stat;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitForOfLoop(this, data);
    }
}
