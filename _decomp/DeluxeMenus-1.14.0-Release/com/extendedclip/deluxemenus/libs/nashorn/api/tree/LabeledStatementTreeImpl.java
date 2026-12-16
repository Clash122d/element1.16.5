// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.LabelNode;

final class LabeledStatementTreeImpl extends StatementTreeImpl implements LabeledStatementTree
{
    private final String name;
    private final StatementTree stat;
    
    LabeledStatementTreeImpl(final LabelNode node, final StatementTree stat) {
        super(node);
        this.name = node.getLabelName();
        this.stat = stat;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.LABELED_STATEMENT;
    }
    
    @Override
    public String getLabel() {
        return this.name;
    }
    
    @Override
    public StatementTree getStatement() {
        return this.stat;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitLabeledStatement(this, data);
    }
}
