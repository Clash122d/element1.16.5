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
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.FunctionExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class FunctionTableGroup extends AbstractTableGroup
{
    private final FunctionTableReference functionTableReference;
    
    public FunctionTableGroup(final NavigablePath navigablePath, final TableGroupProducer tableGroupProducer, final FunctionExpression functionExpression, final String sourceAlias, final List<String> columnNames, final boolean lateral, final boolean canUseInnerJoins, final SessionFactoryImplementor sessionFactory) {
        super(canUseInnerJoins, navigablePath, tableGroupProducer, sourceAlias, null, sessionFactory);
        this.functionTableReference = new FunctionTableReference(functionExpression, sourceAlias, columnNames, lateral, sessionFactory);
    }
    
    @Override
    public boolean isLateral() {
        return this.getPrimaryTableReference().isLateral();
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final String tableExpression, final boolean resolve) {
        if (tableExpression == null) {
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
        this.functionTableReference.applyAffectedTableNames(nameCollector);
    }
    
    @Override
    public FunctionTableReference getPrimaryTableReference() {
        return this.functionTableReference;
    }
    
    @Override
    public List<TableReferenceJoin> getTableReferenceJoins() {
        return Collections.emptyList();
    }
}
