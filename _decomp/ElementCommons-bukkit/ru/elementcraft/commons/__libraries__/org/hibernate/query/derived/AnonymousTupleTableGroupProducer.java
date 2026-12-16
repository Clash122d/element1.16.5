// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.derived;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import java.util.function.Consumer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NonAggregatedIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicEntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CompositeIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.SingleAttributeIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.LazyTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.PluralTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.List;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;

@Incubating
public class AnonymousTupleTableGroupProducer implements TableGroupProducer, MappingType
{
    private final String aliasStem;
    private final JavaType<?> javaTypeDescriptor;
    private final Map<String, ModelPart> modelParts;
    private final Set<String> compatibleTableExpressions;
    
    public AnonymousTupleTableGroupProducer(final AnonymousTupleType<?> tupleType, final String aliasStem, final List<SqlSelection> sqlSelections, final FromClauseAccess fromClauseAccess) {
        this.aliasStem = aliasStem;
        this.javaTypeDescriptor = tupleType.getExpressibleJavaType();
        final Set<String> compatibleTableExpressions = new HashSet<String>();
        compatibleTableExpressions.add("");
        final int componentCount = tupleType.componentCount();
        final Map<String, ModelPart> modelParts = (Map<String, ModelPart>)CollectionHelper.linkedMapOfSize(componentCount);
        int selectionIndex = 0;
        for (int i = 0; i < componentCount; ++i) {
            final SqmSelectableNode<?> selectableNode = tupleType.getSelectableNode(i);
            final String partName = tupleType.getComponentName(i);
            final SqlSelection sqlSelection = sqlSelections.get(i);
            ModelPart modelPart;
            if (selectableNode instanceof SqmPath) {
                final SqmPath<?> sqmPath = (SqmPath)selectableNode;
                final TableGroup tableGroup = fromClauseAccess.findTableGroup(sqmPath.getNavigablePath());
                modelPart = createModelPart(this, selectableNode.getExpressible(), sqmPath.getNodeType().getSqmPathType(), sqlSelections, selectionIndex, partName, partName, (tableGroup == null) ? null : this.getModelPart(tableGroup), compatibleTableExpressions, modelParts.size());
            }
            else {
                modelPart = new AnonymousTupleBasicValuedModelPart(this, partName, partName, selectableNode.getExpressible(), sqlSelection.getExpressionType().getSingleJdbcMapping(), modelParts.size());
            }
            modelParts.put(partName, modelPart);
            selectionIndex += modelPart.getJdbcTypeCount();
        }
        this.modelParts = modelParts;
        this.compatibleTableExpressions = compatibleTableExpressions;
    }
    
    private ModelPart getModelPart(TableGroup tableGroup) {
        if (tableGroup instanceof PluralTableGroup) {
            tableGroup = ((PluralTableGroup)tableGroup).getElementTableGroup();
        }
        if (tableGroup instanceof LazyTableGroup && ((LazyTableGroup)tableGroup).getUnderlyingTableGroup() != null) {
            return ((LazyTableGroup)tableGroup).getUnderlyingTableGroup().getModelPart();
        }
        return tableGroup.getModelPart();
    }
    
    public static ModelPart createModelPart(final MappingType mappingType, final SqmExpressible<?> sqmExpressible, final DomainType<?> domainType, final List<SqlSelection> sqlSelections, final int selectionIndex, final String selectionExpression, final String partName, final ModelPart existingModelPart, final Set<String> compatibleTableExpressions, final int fetchableIndex) {
        if (domainType instanceof EntityDomainType) {
            final EntityValuedModelPart existingModelPartContainer = (EntityValuedModelPart)existingModelPart;
            final EntityIdentifierMapping identifierMapping = existingModelPartContainer.getEntityMappingType().getIdentifierMapping();
            EntityIdentifierMapping newIdentifierMapping;
            if (identifierMapping instanceof SingleAttributeIdentifierMapping) {
                if (identifierMapping.getPartMappingType() instanceof ManagedMappingType) {
                    final Set<Attribute<?, ?>> attributes = ((ManagedDomainType)((EntityDomainType)domainType).getIdentifierDescriptor().getSqmPathType()).getAttributes();
                    newIdentifierMapping = new AnonymousTupleEmbeddedEntityIdentifierMapping(sqmExpressible, sqlSelections, selectionIndex, selectionExpression + "_" + identifierMapping.getAttributeName(), compatibleTableExpressions, attributes, domainType, (CompositeIdentifierMapping)identifierMapping);
                }
                else {
                    newIdentifierMapping = new AnonymousTupleBasicEntityIdentifierMapping(mappingType, selectionExpression + "_" + identifierMapping.getAttributeName(), sqmExpressible, sqlSelections.get(selectionIndex).getExpressionType().getSingleJdbcMapping(), (BasicEntityIdentifierMapping)identifierMapping);
                }
            }
            else {
                final Set<Attribute<?, ?>> attributes = ((ManagedDomainType)((EntityDomainType)domainType).getIdentifierDescriptor().getSqmPathType()).getAttributes();
                newIdentifierMapping = new AnonymousTupleNonAggregatedEntityIdentifierMapping(sqmExpressible, sqlSelections, selectionIndex, selectionExpression, compatibleTableExpressions, attributes, domainType, selectionExpression, (NonAggregatedIdentifierMapping)identifierMapping);
            }
            if (existingModelPartContainer instanceof ToOneAttributeMapping) {
                compatibleTableExpressions.add(((ToOneAttributeMapping)existingModelPart).getIdentifyingColumnsTableExpression());
            }
            return new AnonymousTupleEntityValuedModelPart(newIdentifierMapping, domainType, selectionExpression, existingModelPartContainer, fetchableIndex);
        }
        if (domainType instanceof ManagedDomainType) {
            final Set<Attribute<?, ?>> attributes2 = ((ManagedDomainType)domainType).getAttributes();
            return new AnonymousTupleEmbeddableValuedModelPart(sqmExpressible, sqlSelections, selectionIndex, selectionExpression, compatibleTableExpressions, attributes2, domainType, selectionExpression, (EmbeddableValuedModelPart)existingModelPart, fetchableIndex);
        }
        return new AnonymousTupleBasicValuedModelPart(mappingType, partName, selectionExpression, sqmExpressible, sqlSelections.get(selectionIndex).getExpressionType().getSingleJdbcMapping(), fetchableIndex);
    }
    
    public Set<String> getCompatibleTableExpressions() {
        return this.compatibleTableExpressions;
    }
    
    @Override
    public MappingType getPartMappingType() {
        return this;
    }
    
    @Override
    public JavaType<?> getMappedJavaType() {
        return this.javaTypeDescriptor;
    }
    
    @Override
    public String getPartName() {
        return null;
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return null;
    }
    
    @Override
    public EntityMappingType findContainingEntityMapping() {
        return null;
    }
    
    @Override
    public ModelPart findSubPart(final String name, final EntityMappingType treatTargetType) {
        return this.modelParts.get(name);
    }
    
    @Override
    public void forEachSubPart(final IndexedConsumer<ModelPart> consumer, final EntityMappingType treatTarget) {
        int i = 0;
        for (final Map.Entry<String, ModelPart> entry : this.modelParts.entrySet()) {
            consumer.accept(i++, entry.getValue());
        }
    }
    
    @Override
    public void visitSubParts(final Consumer<ModelPart> consumer, final EntityMappingType treatTargetType) {
        for (final ModelPart modelPart : this.modelParts.values()) {
            consumer.accept(modelPart);
        }
    }
    
    public Map<String, ModelPart> getModelParts() {
        return this.modelParts;
    }
    
    @Override
    public String getSqlAliasStem() {
        return this.aliasStem;
    }
    
    @Override
    public JavaType<?> getJavaType() {
        return this.javaTypeDescriptor;
    }
    
    @Override
    public int forEachSelectable(int offset, final SelectableConsumer consumer) {
        final int originalOffset = offset;
        for (final ModelPart modelPart : this.modelParts.values()) {
            offset += modelPart.forEachSelectable(offset, consumer);
        }
        return offset - originalOffset;
    }
    
    @Override
    public boolean hasPartitionedSelectionMapping() {
        return false;
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        throw new UnsupportedOperationException("Not yet implemented");
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        throw new UnsupportedOperationException("Not yet implemented");
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        throw new UnsupportedOperationException("Not yet implemented");
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        throw new UnsupportedOperationException("Not yet implemented");
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        throw new UnsupportedOperationException("Not yet implemented");
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        throw new UnsupportedOperationException("Not yet implemented");
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        throw new UnsupportedOperationException("Not yet implemented");
    }
    
    @Override
    public JdbcMapping getJdbcMapping(final int index) {
        throw new UnsupportedOperationException("Not yet implemented");
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        throw new UnsupportedOperationException("Not yet implemented");
    }
}
