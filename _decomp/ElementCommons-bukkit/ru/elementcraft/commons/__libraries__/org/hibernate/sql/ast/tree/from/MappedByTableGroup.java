// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class MappedByTableGroup extends DelegatingTableGroup implements VirtualTableGroup
{
    private final NavigablePath navigablePath;
    private final TableGroupProducer producer;
    private final TableGroup underlyingTableGroup;
    private final boolean fetched;
    private final TableGroup parentTableGroup;
    private final LazyTableGroup.ParentTableGroupUseChecker parentTableGroupUseChecker;
    
    public MappedByTableGroup(final NavigablePath navigablePath, final TableGroupProducer producer, final TableGroup underlyingTableGroup, final boolean fetched, final TableGroup parentTableGroup, final LazyTableGroup.ParentTableGroupUseChecker parentTableGroupUseChecker) {
        this.navigablePath = navigablePath;
        this.producer = producer;
        this.underlyingTableGroup = underlyingTableGroup;
        this.fetched = fetched;
        this.parentTableGroup = parentTableGroup;
        this.parentTableGroupUseChecker = parentTableGroupUseChecker;
    }
    
    @Override
    protected TableGroup getTableGroup() {
        return this.underlyingTableGroup;
    }
    
    @Override
    public TableGroup getUnderlyingTableGroup() {
        return this.underlyingTableGroup;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public ModelPartContainer getExpressionType() {
        return this.getModelPart();
    }
    
    @Override
    public String getGroupAlias() {
        return null;
    }
    
    @Override
    public boolean isFetched() {
        return this.fetched;
    }
    
    @Override
    public ModelPartContainer getModelPart() {
        return this.producer;
    }
    
    @Override
    public boolean isRealTableGroup() {
        return false;
    }
    
    @Override
    public boolean isLateral() {
        return false;
    }
    
    @Override
    public List<TableGroupJoin> getTableGroupJoins() {
        return Collections.emptyList();
    }
    
    @Override
    public List<TableGroupJoin> getNestedTableGroupJoins() {
        return Collections.emptyList();
    }
    
    @Override
    public void visitTableGroupJoins(final Consumer<TableGroupJoin> consumer) {
    }
    
    @Override
    public void visitNestedTableGroupJoins(final Consumer<TableGroupJoin> consumer) {
    }
    
    @Override
    public List<TableReferenceJoin> getTableReferenceJoins() {
        return Collections.emptyList();
    }
    
    @Override
    public TableReference resolveTableReference(final NavigablePath navigablePath, final String tableExpression) {
        final TableReference tableReference = this.getTableReference(navigablePath, tableExpression, true);
        if (tableReference == null) {
            throw new UnknownTableReferenceException(tableExpression, String.format(Locale.ROOT, "Unable to determine TableReference (`%s`) for `%s`", tableExpression, navigablePath));
        }
        return tableReference;
    }
    
    @Override
    public TableReference resolveTableReference(final NavigablePath navigablePath, final ValuedModelPart modelPart, final String tableExpression) {
        assert modelPart != null;
        final TableReference tableReference = this.getTableReference(navigablePath, modelPart, tableExpression, true);
        if (tableReference == null) {
            throw new UnknownTableReferenceException(tableExpression, String.format(Locale.ROOT, "Unable to determine TableReference (`%s`) for `%s`", tableExpression, navigablePath));
        }
        return tableReference;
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
}
