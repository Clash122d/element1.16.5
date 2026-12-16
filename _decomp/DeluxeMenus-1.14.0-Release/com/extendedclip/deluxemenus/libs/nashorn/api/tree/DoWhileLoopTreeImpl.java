// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.WhileNode;

final class DoWhileLoopTreeImpl extends StatementTreeImpl implements DoWhileLoopTree
{
    private final ExpressionTree cond;
    private final StatementTree stat;
    
    DoWhileLoopTreeImpl(final WhileNode node, final ExpressionTree cond, final StatementTree stat) {
        super(node);
        assert node.isDoWhile() : "do while expected";
        this.cond = cond;
        this.stat = stat;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.DO_WHILE_LOOP;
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
        return visitor.visitDoWhileLoop(this, data);
    }
}
