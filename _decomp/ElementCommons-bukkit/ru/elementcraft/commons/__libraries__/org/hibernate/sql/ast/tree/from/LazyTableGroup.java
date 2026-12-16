// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.function.Consumer;
import java.util.List;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class LazyTableGroup extends DelegatingTableGroup
{
    private final boolean canUseInnerJoins;
    private final NavigablePath navigablePath;
    private final boolean fetched;
    private final TableGroupProducer producer;
    private final String sourceAlias;
    private final SqlAliasBase sqlAliasBase;
    private final Supplier<TableGroup> tableGroupSupplier;
    private final TableGroup parentTableGroup;
    private final ParentTableGroupUseChecker parentTableGroupUseChecker;
    private List<TableGroupJoin> tableGroupJoins;
    private List<TableGroupJoin> nestedTableGroupJoins;
    private Consumer<TableGroup> tableGroupConsumer;
    private TableGroup tableGroup;
    
    public LazyTableGroup(final boolean canUseInnerJoins, final NavigablePath navigablePath, final boolean fetched, final Supplier<TableGroup> tableGroupSupplier, final ParentTableGroupUseChecker parentTableGroupUseChecker, final TableGroupProducer tableGroupProducer, final String sourceAlias, final SqlAliasBase sqlAliasBase, final SessionFactoryImplementor sessionFactory, final TableGroup parentTableGroup) {
        this.canUseInnerJoins = canUseInnerJoins;
        this.navigablePath = navigablePath;
        this.fetched = fetched;
        this.producer = tableGroupProducer;
        this.sourceAlias = sourceAlias;
        this.sqlAliasBase = sqlAliasBase;
        this.tableGroupSupplier = tableGroupSupplier;
        this.parentTableGroupUseChecker = parentTableGroupUseChecker;
        this.parentTableGroup = parentTableGroup;
    }
    
    @Override
    public boolean isInitialized() {
        return this.tableGroup != null;
    }
    
    public TableGroup getUnderlyingTableGroup() {
        return this.tableGroup;
    }
    
    public TableGroup getTableGroup() {
        if (this.tableGroup != null) {
            return this.tableGroup;
        }
        this.tableGroup = this.tableGroupSupplier.get();
        if (this.tableGroupJoins != null) {
            for (final TableGroupJoin tableGroupJoin : this.tableGroupJoins) {
                this.tableGroup.addTableGroupJoin(tableGroupJoin);
            }
            this.tableGroupJoins = null;
        }
        if (this.nestedTableGroupJoins != null) {
            for (final TableGroupJoin tableGroupJoin : this.nestedTableGroupJoins) {
                this.tableGroup.addNestedTableGroupJoin(tableGroupJoin);
            }
            this.nestedTableGroupJoins = null;
        }
        if (this.tableGroupConsumer != null) {
            this.tableGroupConsumer.accept(this.tableGroup);
            this.tableGroupConsumer = null;
        }
        return this.tableGroup;
    }
    
    public void setTableGroupInitializerCallback(final Consumer<TableGroup> tableGroupConsumer) {
        if (this.tableGroup != null) {
            tableGroupConsumer.accept(this.tableGroup);
        }
        else {
            final Consumer<TableGroup> previousConsumer = this.tableGroupConsumer;
            if (previousConsumer != null) {
                this.tableGroupConsumer = (tg -> {
                    previousConsumer.accept(tg);
                    tableGroupConsumer.accept(tg);
                });
            }
            else {
                this.tableGroupConsumer = tableGroupConsumer;
            }
        }
    }
    
    @Override
    public void applyAffectedTableNames(final Consumer<String> nameCollector) {
        if (this.tableGroup != null) {
            this.tableGroup.applyAffectedTableNames(nameCollector);
        }
    }
    
    @Override
    public List<TableReferenceJoin> getTableReferenceJoins() {
        return (this.tableGroup == null) ? Collections.emptyList() : this.tableGroup.getTableReferenceJoins();
    }
    
    @Override
    public List<TableGroupJoin> getTableGroupJoins() {
        if (this.tableGroup == null) {
            return (this.nestedTableGroupJoins == null) ? Collections.emptyList() : this.nestedTableGroupJoins;
        }
        return this.tableGroup.getTableGroupJoins();
    }
    
    @Override
    public List<TableGroupJoin> getNestedTableGroupJoins() {
        if (this.tableGroup == null) {
            return (this.tableGroupJoins == null) ? Collections.emptyList() : this.tableGroupJoins;
        }
        return this.tableGroup.getNestedTableGroupJoins();
    }
    
    @Override
    public void addTableGroupJoin(final TableGroupJoin join) {
        if (this.tableGroup == null) {
            if (this.tableGroupJoins == null) {
                this.tableGroupJoins = new ArrayList<TableGroupJoin>();
            }
            this.tableGroupJoins.add(join);
        }
        else {
            this.getTableGroup().addTableGroupJoin(join);
        }
    }
    
    @Override
    public void addNestedTableGroupJoin(final TableGroupJoin join) {
        if (this.tableGroup == null) {
            if (this.nestedTableGroupJoins == null) {
                this.nestedTableGroupJoins = new ArrayList<TableGroupJoin>();
            }
            this.nestedTableGroupJoins.add(join);
        }
        else {
            this.getTableGroup().addNestedTableGroupJoin(join);
        }
    }
    
    @Override
    public void visitTableGroupJoins(final Consumer<TableGroupJoin> consumer) {
        if (this.tableGroup == null) {
            if (this.tableGroupJoins != null) {
                this.tableGroupJoins.forEach(consumer);
            }
        }
        else {
            this.tableGroup.visitTableGroupJoins(consumer);
        }
    }
    
    @Override
    public void visitNestedTableGroupJoins(final Consumer<TableGroupJoin> consumer) {
        if (this.tableGroup == null) {
            if (this.nestedTableGroupJoins != null) {
                this.nestedTableGroupJoins.forEach(consumer);
            }
        }
        else {
            this.tableGroup.visitNestedTableGroupJoins(consumer);
        }
    }
    
    @Override
    public boolean canUseInnerJoins() {
        return this.canUseInnerJoins;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public String getGroupAlias() {
        return this.sqlAliasBase.getAliasStem();
    }
    
    @Override
    public TableGroupProducer getModelPart() {
        return this.producer;
    }
    
    @Override
    public ModelPart getExpressionType() {
        return this.getModelPart();
    }
    
    @Override
    public String getSourceAlias() {
        return this.sourceAlias;
    }
    
    @Override
    public boolean isRealTableGroup() {
        return this.tableGroup != null && this.tableGroup.isRealTableGroup();
    }
    
    @Override
    public boolean isFetched() {
        return this.fetched;
    }
    
    @Override
    public boolean isLateral() {
        return false;
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final String tableExpression, final boolean resolve) {
        return this.getTableGroup().getTableReference(navigablePath, tableExpression, resolve);
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final ValuedModelPart modelPart, final String tableExpression, final boolean resolve) {
        if (this.parentTableGroupUseChecker.canUseParentTableGroup(this.producer, navigablePath, modelPart)) {
            final TableReference reference = this.parentTableGroup.getTableReference(navigablePath, (ValuedModelPart)this.producer, tableExpression, resolve);
            if (reference != null) {
                return reference;
            }
        }
        return this.getTableGroup().getTableReference(navigablePath, modelPart, tableExpression, resolve);
    }
    
    public interface ParentTableGroupUseChecker
    {
        boolean canUseParentTableGroup(final TableGroupProducer p0, final NavigablePath p1, final ValuedModelPart p2);
    }
}
