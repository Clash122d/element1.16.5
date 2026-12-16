// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;

public abstract class AbstractMutationStatement extends AbstractStatement implements MutationStatement
{
    private final NamedTableReference targetTable;
    private final List<ColumnReference> returningColumns;
    
    public AbstractMutationStatement(final CteContainer cteContainer, final NamedTableReference targetTable, final List<ColumnReference> returningColumns) {
        super(cteContainer);
        this.targetTable = targetTable;
        this.returningColumns = returningColumns;
    }
    
    @Override
    public NamedTableReference getTargetTable() {
        return this.targetTable;
    }
    
    @Override
    public List<ColumnReference> getReturningColumns() {
        return this.returningColumns;
    }
}
