// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.MappingModelCreationProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EmbeddedAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.MutableInteger;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.DiscriminatedAssociationAttributeMapping;
import java.util.Collections;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableRepresentationStrategy;

public interface EmbeddableMappingType extends ManagedMappingType, SelectableMappings
{
    EmbeddableValuedModelPart getEmbeddedValueMapping();
    
    EmbeddableRepresentationStrategy getRepresentationStrategy();
    
    boolean isCreateEmptyCompositesEnabled();
    
    default EmbeddableDiscriminatorMapping getDiscriminatorMapping() {
        return null;
    }
    
    default boolean isPolymorphic() {
        return this.getDiscriminatorMapping() != null;
    }
    
    default ConcreteEmbeddableType findSubtypeByDiscriminator(final Object discriminatorValue) {
        return null;
    }
    
    default ConcreteEmbeddableType findSubtypeBySubclass(final String subclassName) {
        return null;
    }
    
    default Collection<ConcreteEmbeddableType> getConcreteEmbeddableTypes() {
        return (Collection<ConcreteEmbeddableType>)Collections.emptySet();
    }
    
    default SelectableMapping getAggregateMapping() {
        return null;
    }
    
    default boolean shouldSelectAggregateMapping() {
        return this.getAggregateMapping() != null;
    }
    
    default EmbeddableMappingType getPartMappingType() {
        return this;
    }
    
    default boolean shouldMutateAggregateMapping() {
        return this.getAggregateMapping() != null;
    }
    
    default boolean shouldBindAggregateMapping() {
        return this.getAggregateMapping() != null;
    }
    
    default boolean anyRequiresAggregateColumnWriter() {
        return this.requiresAggregateColumnWriter() || super.anyRequiresAggregateColumnWriter();
    }
    
    default boolean requiresAggregateColumnWriter() {
        final SelectableMapping aggregateMapping = this.getAggregateMapping();
        if (aggregateMapping == null) {
            return false;
        }
        final int aggregateSqlTypeCode = aggregateMapping.getJdbcMapping().getJdbcType().getDefaultSqlTypeCode();
        return this.findContainingEntityMapping().getEntityPersister().getFactory().getJdbcServices().getDialect().getAggregateSupport().requiresAggregateCustomWriteExpressionRenderer(aggregateSqlTypeCode);
    }
    
    default int getJdbcValueCount() {
        final int numberOfAttributeMappings = this.getNumberOfAttributeMappings();
        int count = 0;
        for (int i = 0; i < numberOfAttributeMappings; ++i) {
            final AttributeMapping attributeMapping = this.getAttributeMapping(i);
            final MappingType mappedType = attributeMapping.getMappedType();
            if (mappedType instanceof EmbeddableMappingType && ((EmbeddableMappingType)mappedType).getAggregateMapping() != null) {
                ++count;
            }
            else {
                count += attributeMapping.getJdbcTypeCount();
            }
        }
        return count;
    }
    
    default SelectableMapping getJdbcValueSelectable(final int columnIndex) {
        final int numberOfAttributeMappings = this.getNumberOfAttributeMappings();
        int count = 0;
        for (int i = 0; i < numberOfAttributeMappings; ++i) {
            final AttributeMapping attributeMapping = this.getAttributeMapping(i);
            if (attributeMapping instanceof DiscriminatedAssociationAttributeMapping) {
                final DiscriminatedAssociationAttributeMapping discriminatedAssociationAttributeMapping = (DiscriminatedAssociationAttributeMapping)attributeMapping;
                if (count == columnIndex) {
                    return discriminatedAssociationAttributeMapping.getDiscriminatorMapping();
                }
                if (++count == columnIndex) {
                    return discriminatedAssociationAttributeMapping.getKeyPart();
                }
                ++count;
            }
            else if (attributeMapping instanceof ToOneAttributeMapping) {
                final ToOneAttributeMapping toOneAttributeMapping = (ToOneAttributeMapping)attributeMapping;
                if (toOneAttributeMapping.getSideNature() == ForeignKeyDescriptor.Nature.KEY) {
                    final ValuedModelPart keyPart = toOneAttributeMapping.getForeignKeyDescriptor().getKeyPart();
                    if (keyPart instanceof BasicValuedMapping) {
                        if (count == columnIndex) {
                            return (SelectableMapping)keyPart;
                        }
                        ++count;
                    }
                    else {
                        if (!(keyPart instanceof EmbeddableValuedModelPart)) {
                            throw new UnsupportedOperationException("Unsupported foreign key part: " + keyPart);
                        }
                        final EmbeddableMappingType mappingType = ((EmbeddableValuedModelPart)keyPart).getEmbeddableTypeDescriptor();
                        final SelectableMapping selectable = mappingType.getJdbcValueSelectable(columnIndex - count);
                        if (selectable != null) {
                            return selectable;
                        }
                        count += mappingType.getJdbcValueCount();
                    }
                }
            }
            else if (attributeMapping instanceof EmbeddableValuedModelPart) {
                final EmbeddableValuedModelPart embeddableValuedModelPart = (EmbeddableValuedModelPart)attributeMapping;
                final EmbeddableMappingType embeddableMappingType = embeddableValuedModelPart.getMappedType();
                final SelectableMapping aggregateMapping = embeddableMappingType.getAggregateMapping();
                if (aggregateMapping == null) {
                    final SelectableMapping subSelectable = embeddableMappingType.getJdbcValueSelectable(columnIndex - count);
                    if (subSelectable != null) {
                        return subSelectable;
                    }
                    count += embeddableMappingType.getJdbcValueCount();
                }
                else {
                    if (count == columnIndex) {
                        return aggregateMapping;
                    }
                    ++count;
                }
            }
            else {
                if (count == columnIndex) {
                    if (attributeMapping instanceof SelectableMapping) {
                        return (SelectableMapping)attributeMapping;
                    }
                    assert attributeMapping.getJdbcTypeCount() == 0;
                }
                count += attributeMapping.getJdbcTypeCount();
            }
        }
        if (this.isPolymorphic() && columnIndex == count) {
            return this.getDiscriminatorMapping();
        }
        return null;
    }
    
    default int getSelectableIndex(final String selectableName) {
        final int numberOfAttributeMappings = this.getNumberOfAttributeMappings();
        int offset = 0;
        for (int i = 0; i < numberOfAttributeMappings; ++i) {
            final AttributeMapping attributeMapping = this.getAttributeMapping(i);
            final MappingType mappedType = attributeMapping.getMappedType();
            if (mappedType instanceof EmbeddableMappingType) {
                final EmbeddableMappingType embeddableMappingType = (EmbeddableMappingType)mappedType;
                final SelectableMapping aggregateMapping = embeddableMappingType.getAggregateMapping();
                if (aggregateMapping != null) {
                    if (aggregateMapping.getSelectableName().equals(selectableName)) {
                        return offset;
                    }
                    ++offset;
                }
                else {
                    final int selectableIndex = embeddableMappingType.getSelectableIndex(selectableName);
                    if (selectableIndex != -1) {
                        return offset + selectableIndex;
                    }
                    offset += embeddableMappingType.getJdbcTypeCount();
                }
            }
            else if (attributeMapping instanceof SelectableMapping) {
                if (((SelectableMapping)attributeMapping).getSelectableName().equals(selectableName)) {
                    return offset;
                }
                ++offset;
            }
            else {
                final MutableInteger position = new MutableInteger(-1);
                final int jdbcTypeCount = attributeMapping.forEachSelectable((selectionIndex, selectableMapping) -> {
                    if (selectableMapping.getSelectableName().equals(selectableName)) {
                        position.set(selectionIndex);
                    }
                    return;
                });
                if (position.get() != -1) {
                    return offset + position.get();
                }
                offset += jdbcTypeCount;
            }
        }
        if (this.isPolymorphic() && this.getDiscriminatorMapping().getSelectableName().equals(selectableName)) {
            return offset;
        }
        return -1;
    }
    
    EmbeddableMappingType createInverseMappingType(final EmbeddedAttributeMapping p0, final TableGroupProducer p1, final SelectableMappings p2, final MappingModelCreationProcess p3);
    
    default int forEachSelectable(final SelectableConsumer consumer) {
        return super.forEachSelectable(consumer);
    }
    
    int forEachSelectable(final int p0, final SelectableConsumer p1);
    
    default void forEachInsertable(final int offset, final SelectableConsumer consumer) {
        this.forEachSelectable(offset, (selectionIndex, selectableMapping) -> {
            if (selectableMapping.isInsertable() && !selectableMapping.isFormula()) {
                consumer.accept(selectionIndex, selectableMapping);
            }
        });
    }
    
    default void forEachUpdatable(final int offset, final SelectableConsumer consumer) {
        this.forEachSelectable(offset, (selectionIndex, selectableMapping) -> {
            if (selectableMapping.isUpdateable() && !selectableMapping.isFormula()) {
                consumer.accept(selectionIndex, selectableMapping);
            }
        });
    }
    
    int getJdbcTypeCount();
    
    int forEachJdbcType(final int p0, final IndexedConsumer<JdbcMapping> p1);
    
     <T> DomainResult<T> createDomainResult(final NavigablePath p0, final TableGroup p1, final String p2, final DomainResultCreationState p3);
    
    default void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        this.forEachAttributeMapping(attributeMapping -> attributeMapping.applySqlSelections(navigablePath, tableGroup, creationState));
    }
    
    default void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        this.forEachAttributeMapping(attributeMapping -> attributeMapping.applySqlSelections(navigablePath, tableGroup, creationState, selectionConsumer));
    }
    
    default int compare(final Object value1, final Object value2) {
        final AttributeMappingsList attributeMappings = this.getAttributeMappings();
        for (int i = 0; i < attributeMappings.size(); ++i) {
            final AttributeMapping attribute = attributeMappings.get(i);
            final int comparison = attribute.compare(attribute.getValue(value1), attribute.getValue(value2));
            if (comparison != 0) {
                return comparison;
            }
        }
        return 0;
    }
    
    default static {
        if (EmbeddableMappingType$1.$assertionsDisabled) {}
    }
    
    public interface ConcreteEmbeddableType
    {
        EmbeddableInstantiator getInstantiator();
        
        int getSubclassId();
        
        boolean declaresAttribute(final AttributeMapping p0);
        
        boolean declaresAttribute(final int p0);
        
        Object getDiscriminatorValue();
    }
}
