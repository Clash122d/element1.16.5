// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.List;

public abstract class AbstractColumnReferenceQualifier implements ColumnReferenceQualifier
{
    protected abstract TableReference getPrimaryTableReference();
    
    protected abstract List<TableReferenceJoin> getTableReferenceJoins();
    
    protected abstract SessionFactoryImplementor getSessionFactory();
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final String tableExpression, final boolean resolve) {
        final TableReference primaryTableReference = this.getPrimaryTableReference().getTableReference(navigablePath, tableExpression, resolve);
        if (primaryTableReference != null) {
            return primaryTableReference;
        }
        for (final TableReferenceJoin tableJoin : this.getTableReferenceJoins()) {
            final TableReference tableReference = tableJoin.getJoinedTableReference().getTableReference(navigablePath, tableExpression, resolve);
            if (tableReference != null) {
                return tableReference;
            }
        }
        return null;
    }
}
