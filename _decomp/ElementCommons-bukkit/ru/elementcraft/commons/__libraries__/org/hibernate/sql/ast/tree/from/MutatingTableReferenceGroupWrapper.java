// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class MutatingTableReferenceGroupWrapper implements TableGroup
{
    private final NavigablePath navigablePath;
    private final ModelPartContainer modelPart;
    private final NamedTableReference mutatingTableReference;
    
    public MutatingTableReferenceGroupWrapper(final NavigablePath navigablePath, final ModelPartContainer modelPart, final NamedTableReference mutatingTableReference) {
        this.navigablePath = navigablePath;
        this.modelPart = modelPart;
        this.mutatingTableReference = mutatingTableReference;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public ModelPart getExpressionType() {
        return this.getModelPart();
    }
    
    @Override
    public String getGroupAlias() {
        return null;
    }
    
    @Override
    public ModelPartContainer getModelPart() {
        return this.modelPart;
    }
    
    @Override
    public TableReference getPrimaryTableReference() {
        return this.mutatingTableReference;
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final String tableExpression, final boolean resolve) {
        return this.mutatingTableReference.getTableExpression().equals(tableExpression) ? this.mutatingTableReference : null;
    }
    
    @Override
    public void applyAffectedTableNames(final Consumer<String> nameCollector) {
        nameCollector.accept(this.mutatingTableReference.getTableExpression());
    }
    
    @Override
    public String getSourceAlias() {
        return null;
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
    public boolean canUseInnerJoins() {
        return false;
    }
    
    @Override
    public void addTableGroupJoin(final TableGroupJoin join) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void prependTableGroupJoin(final NavigablePath navigablePath, final TableGroupJoin join) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void addNestedTableGroupJoin(final TableGroupJoin join) {
        throw new UnsupportedOperationException();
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
}
