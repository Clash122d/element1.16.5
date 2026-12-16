// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Predicate;

public class StandardTableGroup extends AbstractTableGroup
{
    private final TableReference primaryTableReference;
    private final Predicate<String> tableReferenceJoinNameChecker;
    private final BiFunction<String, TableGroup, TableReferenceJoin> tableReferenceJoinCreator;
    private final boolean realTableGroup;
    private final boolean fetched;
    private List<TableReferenceJoin> tableJoins;
    
    public StandardTableGroup(final boolean canUseInnerJoins, final NavigablePath navigablePath, final TableGroupProducer tableGroupProducer, final String sourceAlias, final TableReference primaryTableReference, final SqlAliasBase sqlAliasBase, final SessionFactoryImplementor sessionFactory) {
        super(canUseInnerJoins, navigablePath, tableGroupProducer, sourceAlias, sqlAliasBase, sessionFactory);
        this.primaryTableReference = primaryTableReference;
        this.realTableGroup = false;
        this.fetched = false;
        this.tableJoins = Collections.emptyList();
        this.tableReferenceJoinCreator = null;
        this.tableReferenceJoinNameChecker = (s -> {
            int i = 0;
            while (i < this.tableJoins.size()) {
                if (this.tableJoins.get(i).getJoinedTableReference().containsAffectedTableName(s)) {
                    return true;
                }
                else {
                    ++i;
                }
            }
            return false;
        });
    }
    
    public StandardTableGroup(final boolean canUseInnerJoins, final NavigablePath navigablePath, final TableGroupProducer tableGroupProducer, final String sourceAlias, final TableReference primaryTableReference, final boolean realTableGroup, final SqlAliasBase sqlAliasBase, final Predicate<String> tableReferenceJoinNameChecker, final BiFunction<String, TableGroup, TableReferenceJoin> tableReferenceJoinCreator, final SessionFactoryImplementor sessionFactory) {
        super(canUseInnerJoins, navigablePath, tableGroupProducer, sourceAlias, sqlAliasBase, sessionFactory);
        this.primaryTableReference = primaryTableReference;
        this.realTableGroup = realTableGroup;
        this.fetched = false;
        this.tableJoins = null;
        this.tableReferenceJoinNameChecker = tableReferenceJoinNameChecker;
        this.tableReferenceJoinCreator = tableReferenceJoinCreator;
    }
    
    public StandardTableGroup(final boolean canUseInnerJoins, final NavigablePath navigablePath, final TableGroupProducer tableGroupProducer, final boolean fetched, final String sourceAlias, final TableReference primaryTableReference, final boolean realTableGroup, final SqlAliasBase sqlAliasBase, final Predicate<String> tableReferenceJoinNameChecker, final BiFunction<String, TableGroup, TableReferenceJoin> tableReferenceJoinCreator, final SessionFactoryImplementor sessionFactory) {
        super(canUseInnerJoins, navigablePath, tableGroupProducer, sourceAlias, sqlAliasBase, sessionFactory);
        this.primaryTableReference = primaryTableReference;
        this.realTableGroup = realTableGroup;
        this.fetched = fetched;
        this.tableJoins = null;
        this.tableReferenceJoinNameChecker = tableReferenceJoinNameChecker;
        this.tableReferenceJoinCreator = tableReferenceJoinCreator;
    }
    
    @Override
    public void applyAffectedTableNames(final Consumer<String> nameCollector) {
        this.getPrimaryTableReference().applyAffectedTableNames(nameCollector);
        for (final TableReferenceJoin tableReferenceJoin : this.tableJoins) {
            tableReferenceJoin.getJoinedTableReference().applyAffectedTableNames(nameCollector);
        }
    }
    
    @Override
    public TableReference getPrimaryTableReference() {
        return this.primaryTableReference;
    }
    
    @Override
    public List<TableReferenceJoin> getTableReferenceJoins() {
        return (this.tableJoins == null) ? Collections.emptyList() : this.tableJoins;
    }
    
    @Override
    public boolean isRealTableGroup() {
        return this.realTableGroup || super.isRealTableGroup();
    }
    
    @Override
    public boolean isFetched() {
        return this.fetched;
    }
    
    public void addTableReferenceJoin(final TableReferenceJoin join) {
        if (this.tableJoins == null) {
            this.tableJoins = new ArrayList<TableReferenceJoin>();
        }
        this.tableJoins.add(join);
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final String tableExpression, final boolean resolve) {
        final TableReference tableReference = this.primaryTableReference.getTableReference(navigablePath, tableExpression, resolve);
        if (tableReference != null) {
            return tableReference;
        }
        if (this.tableReferenceJoinNameChecker.test(tableExpression)) {
            if (this.tableJoins != null) {
                for (int i = 0; i < this.tableJoins.size(); ++i) {
                    final TableReferenceJoin join = this.tableJoins.get(i);
                    assert join != null;
                    final TableReference resolveTableReference = join.getJoinedTableReference().getTableReference(navigablePath, tableExpression, resolve);
                    if (resolveTableReference != null) {
                        return resolveTableReference;
                    }
                }
            }
            return resolve ? this.potentiallyCreateTableReference(tableExpression) : null;
        }
        for (final TableGroupJoin tableGroupJoin : this.getNestedTableGroupJoins()) {
            final TableReference primaryTableReference = tableGroupJoin.getJoinedGroup().getPrimaryTableReference();
            if (primaryTableReference.getTableReference(navigablePath, tableExpression, resolve) != null) {
                return primaryTableReference;
            }
        }
        for (final TableGroupJoin tableGroupJoin : this.getTableGroupJoins()) {
            final TableReference primaryTableReference = tableGroupJoin.getJoinedGroup().getPrimaryTableReference();
            if (primaryTableReference.getTableReference(navigablePath, tableExpression, resolve) != null) {
                return primaryTableReference;
            }
        }
        return null;
    }
    
    protected TableReference potentiallyCreateTableReference(final String tableExpression) {
        final TableReferenceJoin join = this.tableReferenceJoinCreator.apply(tableExpression, this);
        if (join != null) {
            this.addTableReferenceJoin(join);
            return join.getJoinedTableReference();
        }
        return null;
    }
}
