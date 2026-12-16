// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.WithNode;

final class WithTreeImpl extends StatementTreeImpl implements WithTree
{
    private final ExpressionTree scope;
    private final StatementTree stat;
    
    WithTreeImpl(final WithNode node, final ExpressionTree scope, final StatementTree stat) {
        super(node);
        this.scope = scope;
        this.stat = stat;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.WITH;
    }
    
    @Override
    public ExpressionTree getScope() {
        return this.scope;
    }
    
    @Override
    public StatementTree getStatement() {
        return this.stat;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitWith(this, data);
    }
}
