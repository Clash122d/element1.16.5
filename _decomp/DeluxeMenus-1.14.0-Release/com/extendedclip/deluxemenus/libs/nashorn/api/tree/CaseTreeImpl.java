// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Node;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.CaseNode;
import java.util.List;

final class CaseTreeImpl extends TreeImpl implements CaseTree
{
    private final ExpressionTree expression;
    private final List<? extends StatementTree> statements;
    
    public CaseTreeImpl(final CaseNode node, final ExpressionTree expression, final List<? extends StatementTree> statements) {
        super(node);
        this.expression = expression;
        this.statements = statements;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.CASE;
    }
    
    @Override
    public ExpressionTree getExpression() {
        return this.expression;
    }
    
    @Override
    public List<? extends StatementTree> getStatements() {
        return this.statements;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitCase(this, data);
    }
}
