// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.IfNode;

final class IfTreeImpl extends StatementTreeImpl implements IfTree
{
    private final ExpressionTree cond;
    private final StatementTree thenStat;
    private final StatementTree elseStat;
    
    IfTreeImpl(final IfNode node, final ExpressionTree cond, final StatementTree thenStat, final StatementTree elseStat) {
        super(node);
        this.cond = cond;
        this.thenStat = thenStat;
        this.elseStat = elseStat;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.IF;
    }
    
    @Override
    public ExpressionTree getCondition() {
        return this.cond;
    }
    
    @Override
    public StatementTree getThenStatement() {
        return this.thenStat;
    }
    
    @Override
    public StatementTree getElseStatement() {
        return this.elseStat;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitIf(this, data);
    }
}
