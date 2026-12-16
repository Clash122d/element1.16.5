// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import java.util.function.Consumer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.Set;

public class QueryPartTableGroup extends AbstractTableGroup
{
    private final QueryPartTableReference queryPartTableReference;
    private final Set<String> compatibleTableExpressions;
    
    public QueryPartTableGroup(final NavigablePath navigablePath, final TableGroupProducer tableGroupProducer, final SelectStatement selectStatement, final String sourceAlias, final List<String> columnNames, final boolean lateral, final boolean canUseInnerJoins, final SessionFactoryImplementor sessionFactory) {
        this(navigablePath, tableGroupProducer, selectStatement, sourceAlias, columnNames, Collections.emptySet(), lateral, canUseInnerJoins, sessionFactory);
    }
    
    public QueryPartTableGroup(final NavigablePath navigablePath, final TableGroupProducer tableGroupProducer, final SelectStatement selectStatement, final String sourceAlias, final List<String> columnNames, final Set<String> compatibleTableExpressions, final boolean lateral, final boolean canUseInnerJoins, final SessionFactoryImplementor sessionFactory) {
        super(canUseInnerJoins, navigablePath, tableGroupProducer, sourceAlias, null, sessionFactory);
        this.compatibleTableExpressions = compatibleTableExpressions;
        this.queryPartTableReference = new QueryPartTableReference(selectStatement, sourceAlias, columnNames, lateral, sessionFactory);
    }
    
    @Override
    public boolean isLateral() {
        return this.getPrimaryTableReference().isLateral();
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final String tableExpression, final boolean resolve) {
        if (this.compatibleTableExpressions.contains(tableExpression)) {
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
        this.queryPartTableReference.applyAffectedTableNames(nameCollector);
    }
    
    @Override
    public QueryPartTableReference getPrimaryTableReference() {
        return this.queryPartTableReference;
    }
    
    @Override
    public List<TableReferenceJoin> getTableReferenceJoins() {
        return Collections.emptyList();
    }
}
