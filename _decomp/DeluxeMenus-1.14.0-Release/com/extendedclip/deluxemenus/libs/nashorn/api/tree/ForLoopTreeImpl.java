// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ForNode;

final class ForLoopTreeImpl extends StatementTreeImpl implements ForLoopTree
{
    private final ExpressionTree init;
    private final ExpressionTree cond;
    private final ExpressionTree update;
    private final StatementTree stat;
    
    ForLoopTreeImpl(final ForNode node, final ExpressionTree init, final ExpressionTree cond, final ExpressionTree update, final StatementTree stat) {
        super(node);
        assert !node.isForIn() : "for statement expected";
        this.init = init;
        this.cond = cond;
        this.update = update;
        this.stat = stat;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.FOR_LOOP;
    }
    
    @Override
    public ExpressionTree getInitializer() {
        return this.init;
    }
    
    @Override
    public ExpressionTree getCondition() {
        return this.cond;
    }
    
    @Override
    public ExpressionTree getUpdate() {
        return this.update;
    }
    
    @Override
    public StatementTree getStatement() {
        return this.stat;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitForLoop(this, data);
    }
}
