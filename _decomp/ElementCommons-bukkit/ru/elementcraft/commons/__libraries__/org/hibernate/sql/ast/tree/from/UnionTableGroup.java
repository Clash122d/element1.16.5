// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.UnionSubclassEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class UnionTableGroup extends AbstractTableGroup
{
    private final UnionTableReference tableReference;
    
    public UnionTableGroup(final boolean canUseInnerJoins, final NavigablePath navigablePath, final UnionTableReference tableReference, final UnionSubclassEntityPersister modelPart, final String sourceAlias) {
        super(canUseInnerJoins, navigablePath, modelPart, sourceAlias, null, null);
        this.tableReference = tableReference;
    }
    
    @Override
    public void applyAffectedTableNames(final Consumer<String> nameCollector) {
    }
    
    @Override
    public UnionTableReference getPrimaryTableReference() {
        return this.tableReference;
    }
    
    @Override
    public List<TableReferenceJoin> getTableReferenceJoins() {
        return Collections.emptyList();
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final String tableExpression, final boolean resolve) {
        if (this.tableReference.getTableReference(navigablePath, tableExpression, resolve) != null) {
            return this.tableReference;
        }
        return super.getTableReference(navigablePath, tableExpression, resolve);
    }
}
