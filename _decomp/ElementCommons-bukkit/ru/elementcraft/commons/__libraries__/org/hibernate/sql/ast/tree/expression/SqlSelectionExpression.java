// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;

public class SqlSelectionExpression implements Expression
{
    private final SqlSelection theSelection;
    
    public SqlSelectionExpression(final SqlSelection theSelection) {
        this.theSelection = theSelection;
    }
    
    public SqlSelection getSelection() {
        return this.theSelection;
    }
    
    @Override
    public ColumnReference getColumnReference() {
        return this.theSelection.getExpression().getColumnReference();
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitSqlSelectionExpression(this);
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.theSelection.getExpressionType();
    }
}
