// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.EmbeddableFunctionTableReference;

public class NestedColumnReference extends ColumnReference
{
    private final Expression baseExpression;
    
    public NestedColumnReference(final EmbeddableFunctionTableReference tableReference, final SelectableMapping selectableMapping) {
        super(tableReference, selectableMapping);
        this.baseExpression = tableReference.getExpression();
    }
    
    public Expression getBaseExpression() {
        return this.baseExpression;
    }
    
    public String getReadExpression() {
        return super.getReadExpression();
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitNestedColumnReference(this);
    }
}
