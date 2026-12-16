// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.OwnedValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class StandardVirtualTableGroup extends AbstractTableGroup implements VirtualTableGroup
{
    private final TableGroup underlyingTableGroup;
    private final boolean fetched;
    
    public StandardVirtualTableGroup(final NavigablePath navigablePath, final ModelPartContainer modelPart, final TableGroup underlyingTableGroup, final boolean fetched) {
        super(underlyingTableGroup.canUseInnerJoins(), navigablePath, modelPart, NullnessUtil.castNonNull(navigablePath.getRealParent()).getAlias(), null, null);
        this.underlyingTableGroup = underlyingTableGroup;
        this.fetched = fetched;
    }
    
    @Override
    public ModelPartContainer getExpressionType() {
        return this.getModelPart();
    }
    
    @Override
    public TableGroup getUnderlyingTableGroup() {
        return this.underlyingTableGroup;
    }
    
    @Override
    public boolean isFetched() {
        return this.fetched;
    }
    
    @Override
    public String getSourceAlias() {
        return this.underlyingTableGroup.getSourceAlias();
    }
    
    @Override
    public boolean canUseInnerJoins() {
        return this.underlyingTableGroup.canUseInnerJoins();
    }
    
    @Override
    public void applyAffectedTableNames(final Consumer<String> nameCollector) {
        this.underlyingTableGroup.applyAffectedTableNames(nameCollector);
    }
    
    @Override
    public TableReference getPrimaryTableReference() {
        return this.underlyingTableGroup.getPrimaryTableReference();
    }
    
    @Override
    public List<TableReferenceJoin> getTableReferenceJoins() {
        return this.underlyingTableGroup.getTableReferenceJoins();
    }
    
    @Override
    public void addTableGroupJoin(final TableGroupJoin join) {
        super.addTableGroupJoin(join);
        this.registerPredicateOnCorrelatedTableGroup(join);
    }
    
    @Override
    public void prependTableGroupJoin(final NavigablePath navigablePath, final TableGroupJoin join) {
        super.prependTableGroupJoin(navigablePath, join);
        this.registerPredicateOnCorrelatedTableGroup(join);
    }
    
    @Override
    public void addNestedTableGroupJoin(final TableGroupJoin join) {
        super.addNestedTableGroupJoin(join);
        this.registerPredicateOnCorrelatedTableGroup(join);
    }
    
    private void registerPredicateOnCorrelatedTableGroup(final TableGroupJoin join) {
        TableGroup tableGroup;
        for (tableGroup = this.underlyingTableGroup; tableGroup instanceof StandardVirtualTableGroup; tableGroup = ((StandardVirtualTableGroup)tableGroup).underlyingTableGroup) {}
        if (tableGroup instanceof CorrelatedTableGroup) {
            ((CorrelatedTableGroup)tableGroup).getJoinPredicateConsumer().accept(join.getPredicate());
        }
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final String tableExpression, final boolean resolve) {
        final TableReference tableReference = this.underlyingTableGroup.getTableReference(navigablePath, tableExpression, resolve);
        if (tableReference != null) {
            return tableReference;
        }
        for (final TableReferenceJoin tableJoin : this.getTableReferenceJoins()) {
            final TableReference joinedTableReference = tableJoin.getJoinedTableReference().getTableReference(navigablePath, tableExpression, resolve);
            if (joinedTableReference != null) {
                return joinedTableReference;
            }
        }
        return null;
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final ValuedModelPart modelPart, final String tableExpression, final boolean resolve) {
        final MappingType declaringType;
        ValuedModelPart parentModelPart;
        if (modelPart instanceof OwnedValuedModelPart && (declaringType = ((OwnedValuedModelPart)modelPart).getDeclaringType()) instanceof EmbeddableMappingType) {
            parentModelPart = ((EmbeddableMappingType)declaringType).getEmbeddedValueMapping();
        }
        else {
            parentModelPart = modelPart;
        }
        final TableReference tableReference = this.underlyingTableGroup.getTableReference(navigablePath, parentModelPart, tableExpression, resolve);
        if (tableReference != null) {
            return tableReference;
        }
        for (final TableReferenceJoin tableJoin : this.getTableReferenceJoins()) {
            final TableReference joinedTableReference = tableJoin.getJoinedTableReference().getTableReference(navigablePath, modelPart, tableExpression, resolve);
            if (joinedTableReference != null) {
                return joinedTableReference;
            }
        }
        return null;
    }
}
