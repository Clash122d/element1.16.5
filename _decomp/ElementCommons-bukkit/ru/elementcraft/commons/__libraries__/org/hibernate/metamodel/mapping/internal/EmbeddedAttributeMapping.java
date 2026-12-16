// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyBasicImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.StandardVirtualTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import java.util.List;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal.EmbeddableFetchImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal.AggregateEmbeddableFetchImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal.EmbeddableResultImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal.AggregateEmbeddableResultImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PropertyBasedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableValuedFetchable;

public class EmbeddedAttributeMapping extends AbstractSingularAttributeMapping implements EmbeddableValuedFetchable, Fetchable
{
    private final NavigableRole navigableRole;
    private final String tableExpression;
    private final EmbeddableMappingType embeddableMappingType;
    private final PropertyAccess parentInjectionAttributePropertyAccess;
    private final boolean selectable;
    
    public EmbeddedAttributeMapping(final String name, final NavigableRole navigableRole, final int stateArrayPosition, final int fetchableIndex, final String tableExpression, final AttributeMetadata attributeMetadata, final String parentInjectionAttributeName, final FetchTiming mappedFetchTiming, final FetchStyle mappedFetchStyle, final EmbeddableMappingType embeddableMappingType, final ManagedMappingType declaringType, final PropertyAccess propertyAccess) {
        this(name, navigableRole, stateArrayPosition, fetchableIndex, tableExpression, attributeMetadata, getPropertyAccess(parentInjectionAttributeName, embeddableMappingType), mappedFetchTiming, mappedFetchStyle, embeddableMappingType, declaringType, propertyAccess);
    }
    
    public EmbeddedAttributeMapping(final String name, final NavigableRole navigableRole, final int stateArrayPosition, final int fetchableIndex, final String tableExpression, final AttributeMetadata attributeMetadata, final PropertyAccess parentInjectionAttributePropertyAccess, final FetchTiming mappedFetchTiming, final FetchStyle mappedFetchStyle, final EmbeddableMappingType embeddableMappingType, final ManagedMappingType declaringType, final PropertyAccess propertyAccess) {
        super(name, stateArrayPosition, fetchableIndex, attributeMetadata, mappedFetchTiming, mappedFetchStyle, declaringType, propertyAccess);
        this.navigableRole = navigableRole;
        this.parentInjectionAttributePropertyAccess = parentInjectionAttributePropertyAccess;
        this.tableExpression = tableExpression;
        this.embeddableMappingType = embeddableMappingType;
        if (this.getAttributeName().equals("_identifierMapper")) {
            this.selectable = false;
        }
        else {
            this.selectable = attributeMetadata.isSelectable();
        }
    }
    
    EmbeddedAttributeMapping(final ManagedMappingType keyDeclaringType, final TableGroupProducer declaringTableGroupProducer, final SelectableMappings selectableMappings, final EmbeddableValuedModelPart inverseModelPart, final EmbeddableMappingType embeddableTypeDescriptor, final MappingModelCreationProcess creationProcess) {
        super(inverseModelPart.getFetchableName(), (inverseModelPart.asAttributeMapping() != null) ? inverseModelPart.asAttributeMapping().getStateArrayPosition() : -1, inverseModelPart.getFetchableKey(), (inverseModelPart.asAttributeMapping() != null) ? inverseModelPart.asAttributeMapping().getAttributeMetadata() : null, inverseModelPart.getMappedFetchOptions(), keyDeclaringType, (inverseModelPart instanceof PropertyBasedMapping) ? ((PropertyBasedMapping)inverseModelPart).getPropertyAccess() : null);
        this.navigableRole = inverseModelPart.getNavigableRole().getParent().append(inverseModelPart.getFetchableName());
        this.tableExpression = selectableMappings.getSelectable(0).getContainingTableExpression();
        this.embeddableMappingType = embeddableTypeDescriptor.createInverseMappingType(this, declaringTableGroupProducer, selectableMappings, creationProcess);
        this.parentInjectionAttributePropertyAccess = null;
        if (this.getAttributeName().equals("_identifierMapper")) {
            this.selectable = false;
        }
        else {
            final AttributeMapping attributeMapping = inverseModelPart.asAttributeMapping();
            if (attributeMapping != null) {
                this.selectable = attributeMapping.isSelectable();
            }
            else {
                this.selectable = true;
            }
        }
    }
    
    @Override
    public EmbeddableMappingType getMappedType() {
        return this.getEmbeddableTypeDescriptor();
    }
    
    @Override
    public EmbeddableMappingType getEmbeddableTypeDescriptor() {
        return this.embeddableMappingType;
    }
    
    @Override
    public String getContainingTableExpression() {
        return this.tableExpression;
    }
    
    @Override
    public PropertyAccess getParentInjectionAttributePropertyAccess() {
        return this.parentInjectionAttributePropertyAccess;
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        if (this.embeddableMappingType.shouldSelectAggregateMapping()) {
            return new AggregateEmbeddableResultImpl<T>(navigablePath, this, resultVariable, creationState);
        }
        return new EmbeddableResultImpl<T>(navigablePath, this, resultVariable, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        this.embeddableMappingType.applySqlSelections(navigablePath, tableGroup, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        this.embeddableMappingType.applySqlSelections(navigablePath, tableGroup, creationState, selectionConsumer);
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.navigableRole;
    }
    
    @Override
    public Fetch generateFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        if (this.embeddableMappingType.shouldSelectAggregateMapping()) {
            return new AggregateEmbeddableFetchImpl(fetchablePath, this, fetchParent, fetchTiming, selected, creationState);
        }
        return new EmbeddableFetchImpl(fetchablePath, this, fetchParent, fetchTiming, selected, creationState);
    }
    
    @Override
    public SqlTuple toSqlExpression(final TableGroup tableGroup, final Clause clause, final SqmToSqlAstConverter walker, final SqlAstCreationState sqlAstCreationState) {
        SelectableMapping selection = null;
        if (this.embeddableMappingType.getAggregateMapping() != null) {
            selection = this.embeddableMappingType.getAggregateMapping();
            final NavigablePath navigablePath = tableGroup.getNavigablePath().append(this.getNavigableRole().getNavigableName());
            final TableReference tableReference = tableGroup.resolveTableReference(navigablePath, this.getContainingTableExpression());
            return new SqlTuple(Collections.singletonList(sqlAstCreationState.getSqlExpressionResolver().resolveSqlExpression(tableReference, selection)), this);
        }
        final List<ColumnReference> columnReferences = (List<ColumnReference>)CollectionHelper.arrayList(this.embeddableMappingType.getJdbcTypeCount());
        final NavigablePath navigablePath = tableGroup.getNavigablePath().append(this.getNavigableRole().getNavigableName());
        final TableReference defaultTableReference = tableGroup.resolveTableReference(navigablePath, this, this.getContainingTableExpression());
        this.getEmbeddableTypeDescriptor().forEachSelectable((columnIndex, selection) -> {
            final TableReference tableReference2 = this.getContainingTableExpression().equals(selection.getContainingTableExpression()) ? defaultTableReference : tableGroup.resolveTableReference(navigablePath, this, selection.getContainingTableExpression());
            final Expression columnReference = sqlAstCreationState.getSqlExpressionResolver().resolveSqlExpression(tableReference2, selection);
            columnReferences.add(columnReference.getColumnReference());
            return;
        });
        return new SqlTuple(columnReferences, this);
    }
    
    @Override
    public TableGroupJoin createTableGroupJoin(final NavigablePath navigablePath, final TableGroup lhs, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstJoinType requestedJoinType, final boolean fetched, final boolean addsPredicate, final SqlAstCreationState creationState) {
        final SqlAstJoinType joinType = Objects.requireNonNullElse(requestedJoinType, SqlAstJoinType.INNER);
        final TableGroup tableGroup = this.createRootTableGroupJoin(navigablePath, lhs, explicitSourceAlias, explicitSqlAliasBase, requestedJoinType, fetched, null, creationState);
        return new TableGroupJoin(navigablePath, joinType, tableGroup);
    }
    
    @Override
    public TableGroup createRootTableGroupJoin(final NavigablePath navigablePath, final TableGroup lhs, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstJoinType sqlAstJoinType, final boolean fetched, final Consumer<Predicate> predicateConsumer, final SqlAstCreationState creationState) {
        return new StandardVirtualTableGroup(navigablePath, this, lhs, fetched);
    }
    
    @Override
    public String getSqlAliasStem() {
        return this.getAttributeName();
    }
    
    @Override
    public String toString() {
        return "EmbeddedAttributeMapping(" + this.navigableRole + ")@" + System.identityHashCode(this);
    }
    
    private static PropertyAccess getPropertyAccess(final String parentInjectionAttributeName, final EmbeddableMappingType embeddableMappingType) {
        PropertyAccess parentInjectionAttributePropertyAccess;
        if (parentInjectionAttributeName != null) {
            parentInjectionAttributePropertyAccess = PropertyAccessStrategyBasicImpl.INSTANCE.buildPropertyAccess(embeddableMappingType.getMappedJavaType().getJavaTypeClass(), parentInjectionAttributeName, true);
        }
        else {
            parentInjectionAttributePropertyAccess = null;
        }
        return parentInjectionAttributePropertyAccess;
    }
    
    @Override
    public EmbeddedAttributeMapping asEmbeddedAttributeMapping() {
        return this;
    }
    
    @Override
    public boolean isEmbeddedAttributeMapping() {
        return true;
    }
    
    @Override
    public boolean isSelectable() {
        return this.selectable;
    }
    
    @Override
    public boolean containsTableReference(final String tableExpression) {
        final ManagedMappingType declaringType = this.getDeclaringType();
        TableGroupProducer producer;
        if (declaringType instanceof TableGroupProducer) {
            producer = (TableGroupProducer)declaringType;
        }
        else {
            producer = ((EmbeddableMappingType)declaringType).getEmbeddedValueMapping();
        }
        return producer.containsTableReference(tableExpression);
    }
    
    @Override
    public int compare(final Object value1, final Object value2) {
        return this.embeddableMappingType.compare(value1, value2);
    }
}
