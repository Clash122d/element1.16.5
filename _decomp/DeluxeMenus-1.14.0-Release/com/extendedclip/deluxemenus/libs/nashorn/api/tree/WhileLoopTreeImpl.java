// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.WhileNode;

final class WhileLoopTreeImpl extends StatementTreeImpl implements WhileLoopTree
{
    private final ExpressionTree cond;
    private final StatementTree stat;
    
    WhileLoopTreeImpl(final WhileNode node, final ExpressionTree cond, final StatementTree stat) {
        super(node);
        assert !node.isDoWhile() : "while expected";
        this.cond = cond;
        this.stat = stat;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.WHILE_LOOP;
    }
    
    @Override
    public ExpressionTree getCondition() {
        return this.cond;
    }
    
    @Override
    public StatementTree getStatement() {
        return this.stat;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitWhileLoop(this, data);
    }
}
