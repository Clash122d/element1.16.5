// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import java.util.Collections;
import java.util.function.Consumer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.Values;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class ValuesTableGroup extends AbstractTableGroup
{
    private final ValuesTableReference valuesTableReference;
    
    public ValuesTableGroup(final NavigablePath navigablePath, final TableGroupProducer tableGroupProducer, final List<Values> valuesList, final String sourceAlias, final List<String> columnNames, final boolean canUseInnerJoins, final SessionFactoryImplementor sessionFactory) {
        super(canUseInnerJoins, navigablePath, tableGroupProducer, sourceAlias, null, sessionFactory);
        this.valuesTableReference = new ValuesTableReference(valuesList, sourceAlias, columnNames, sessionFactory);
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final String tableExpression, final boolean resolve) {
        if (((TableGroupProducer)this.getModelPart()).containsTableReference(tableExpression)) {
            return this.getPrimaryTableReference();
        }
        for (final TableGroupJoin tableGroupJoin : this.getNestedTableGroupJoins()) {
            final TableReference groupTableReference = tableGroupJoin.getJoinedGroup().getPrimaryTableReference().getTableReference(navigablePath, tableExpression, resolve);
            if (groupTableReference != null) {
                return groupTableReference;
            }
        }
        for (final TableGroupJoin tableGroupJoin : this.getTableGroupJoins()) {
            final TableReference groupTableReference = tableGroupJoin.getJoinedGroup().getPrimaryTableReference().getTableReference(navigablePath, tableExpression, resolve);
            if (groupTableReference != null) {
                return groupTableReference;
            }
        }
        return null;
    }
    
    @Override
    public void applyAffectedTableNames(final Consumer<String> nameCollector) {
    }
    
    @Override
    public ValuesTableReference getPrimaryTableReference() {
        return this.valuesTableReference;
    }
    
    @Override
    public List<TableReferenceJoin> getTableReferenceJoins() {
        return Collections.emptyList();
    }
}
