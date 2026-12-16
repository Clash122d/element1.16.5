// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMappingsList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableRepresentationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.CompositeTypeImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NonAggregatedIdentifierMapping;

public class VirtualIdEmbeddable extends AbstractEmbeddableMapping implements NonAggregatedIdentifierMapping.IdentifierValueMapper
{
    private final NavigableRole navigableRole;
    private final NonAggregatedIdentifierMapping idMapping;
    private final VirtualIdRepresentationStrategy representationStrategy;
    
    public VirtualIdEmbeddable(final Component virtualIdSource, final NonAggregatedIdentifierMapping idMapping, final EntityPersister identifiedEntityMapping, final String rootTableExpression, final String[] rootTableKeyColumnNames, final MappingModelCreationProcess creationProcess) {
        super(new MutableAttributeMappingList(virtualIdSource.getType().getPropertyNames().length));
        this.navigableRole = idMapping.getNavigableRole();
        this.idMapping = idMapping;
        this.representationStrategy = new VirtualIdRepresentationStrategy(this, identifiedEntityMapping, virtualIdSource, creationProcess.getCreationContext());
        final CompositeType compositeType = virtualIdSource.getType();
        ((CompositeTypeImplementor)compositeType).injectMappingModelPart(idMapping, creationProcess);
        creationProcess.registerInitializationCallback("VirtualIdEmbeddable(" + this.navigableRole.getFullPath() + ")#finishInitialization", () -> this.finishInitialization(virtualIdSource, compositeType, rootTableExpression, rootTableKeyColumnNames, creationProcess));
    }
    
    public VirtualIdEmbeddable(final EmbeddedAttributeMapping valueMapping, final TableGroupProducer declaringTableGroupProducer, final SelectableMappings selectableMappings, final VirtualIdEmbeddable inverseMappingType, final MappingModelCreationProcess creationProcess) {
        super(new MutableAttributeMappingList(inverseMappingType.attributeMappings.size()));
        this.navigableRole = inverseMappingType.getNavigableRole();
        this.idMapping = (NonAggregatedIdentifierMapping)valueMapping;
        this.representationStrategy = inverseMappingType.representationStrategy;
        this.selectableMappings = selectableMappings;
        creationProcess.registerInitializationCallback("VirtualIdEmbeddable(" + inverseMappingType.getNavigableRole().getFullPath() + ".{inverse})#finishInitialization", () -> this.inverseInitializeCallback(declaringTableGroupProducer, selectableMappings, inverseMappingType, creationProcess, this, this.attributeMappings));
    }
    
    @Override
    public EmbeddableValuedModelPart getEmbeddedPart() {
        return this.idMapping;
    }
    
    @Override
    public Object getIdentifier(final Object entity, final SharedSessionContractImplementor session) {
        return this.representationStrategy.getInstantiator().instantiate(() -> this.getValues(entity), session.getSessionFactory());
    }
    
    @Override
    public void setIdentifier(final Object entity, final Object id, final SharedSessionContractImplementor session) {
        if (entity != id) {
            this.setValues(entity, this.getValues(id));
        }
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.navigableRole;
    }
    
    @Override
    public String getPartName() {
        return this.idMapping.getPartName();
    }
    
    @Override
    public EmbeddableValuedModelPart getEmbeddedValueMapping() {
        return this.getEmbeddedPart();
    }
    
    @Override
    public VirtualIdRepresentationStrategy getRepresentationStrategy() {
        return this.representationStrategy;
    }
    
    @Override
    public boolean isCreateEmptyCompositesEnabled() {
        return false;
    }
    
    @Override
    public EntityMappingType findContainingEntityMapping() {
        return this.idMapping.findContainingEntityMapping();
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <X, Y> int decompose(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        if (this.idMapping.getIdClassEmbeddable() != null) {
            return this.idMapping.getIdClassEmbeddable().decompose(domainValue, offset, x, y, valueConsumer, session);
        }
        int span = 0;
        for (int i = 0; i < this.attributeMappings.size(); ++i) {
            final AttributeMapping attributeMapping = this.attributeMappings.get(i);
            span += attributeMapping.decompose(attributeMapping.getValue(domainValue), offset + span, x, y, valueConsumer, session);
        }
        return span;
    }
    
    @Override
    public EmbeddableMappingType createInverseMappingType(final EmbeddedAttributeMapping valueMapping, final TableGroupProducer declaringTableGroupProducer, final SelectableMappings selectableMappings, final MappingModelCreationProcess creationProcess) {
        return new VirtualIdEmbeddable(valueMapping, declaringTableGroupProducer, selectableMappings, this, creationProcess);
    }
    
    private boolean finishInitialization(final Component bootDescriptor, final CompositeType compositeType, final String rootTableExpression, final String[] rootTableKeyColumnNames, final MappingModelCreationProcess creationProcess) {
        this.attributeMappings.clear();
        return this.finishInitialization(this.navigableRole, bootDescriptor, compositeType, rootTableExpression, rootTableKeyColumnNames, this, this.representationStrategy, (attributeName, attributeType) -> {
            if (attributeType instanceof CollectionType) {
                throw new IllegalAttributeType("A \"virtual id\" cannot define collection attributes : " + attributeName);
            }
            else if (attributeType instanceof AnyType) {
                throw new IllegalAttributeType("A \"virtual id\" cannot define <any/> attributes : " + attributeName);
            }
        }, (column, jdbcEnvironment) -> MappingModelCreationHelper.getTableIdentifierExpression(column.getValue().getTable(), creationProcess), this::addAttribute, () -> creationProcess.registerInitializationCallback("VirtualIdEmbeddable(" + this.navigableRole + ")#initColumnMappings", this::initColumnMappings), creationProcess);
    }
    
    @Override
    public boolean areEqual(final Object one, final Object other, final SharedSessionContractImplementor session) {
        final IdClassEmbeddable idClassEmbeddable = this.idMapping.getIdClassEmbeddable();
        if (idClassEmbeddable != null) {
            return idClassEmbeddable.areEqual(one, other, session);
        }
        final AttributeMappingsList attributeMappings = this.getAttributeMappings();
        for (int i = 0; i < attributeMappings.size(); ++i) {
            final AttributeMapping attribute = attributeMappings.get(i);
            if (!attribute.areEqual(attribute.getValue(one), attribute.getValue(other), session)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int compare(final Object value1, final Object value2) {
        final IdClassEmbeddable idClassEmbeddable = this.idMapping.getIdClassEmbeddable();
        if (idClassEmbeddable != null) {
            final AttributeMappingsList attributeMappings = idClassEmbeddable.getAttributeMappings();
            for (int i = 0; i < attributeMappings.size(); ++i) {
                final AttributeMapping attribute = attributeMappings.get(i);
                final int comparison = attribute.compare(attribute.getValue(value1), attribute.getValue(value2));
                if (comparison != 0) {
                    return comparison;
                }
            }
            return 0;
        }
        return super.compare(value1, value2);
    }
}
