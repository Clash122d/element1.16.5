// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SingularAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableRepresentationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ValueAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.CompositeTypeImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyMapImpl;
import java.util.Objects;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.RootClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NonAggregatedIdentifierMapping;

public class IdClassEmbeddable extends AbstractEmbeddableMapping implements NonAggregatedIdentifierMapping.IdentifierValueMapper
{
    private final NavigableRole navigableRole;
    private final NonAggregatedIdentifierMapping idMapping;
    private final VirtualIdEmbeddable virtualIdEmbeddable;
    private final JavaType<?> javaType;
    private final IdClassRepresentationStrategy representationStrategy;
    private final EmbeddableValuedModelPart embedded;
    
    public IdClassEmbeddable(final Component idClassSource, final RootClass bootEntityDescriptor, final NonAggregatedIdentifierMapping idMapping, final EntityMappingType identifiedEntityMapping, final String idTable, final String[] idColumns, final VirtualIdEmbeddable virtualIdEmbeddable, final MappingModelCreationProcess creationProcess) {
        super(new MutableAttributeMappingList(idClassSource.getPropertySpan()));
        this.navigableRole = idMapping.getNavigableRole().append("_identifierMapper");
        this.idMapping = idMapping;
        this.virtualIdEmbeddable = virtualIdEmbeddable;
        this.javaType = creationProcess.getCreationContext().getTypeConfiguration().getJavaTypeRegistry().resolveManagedTypeDescriptor(idClassSource.getComponentClass());
        final boolean simplePropertyOrder = idClassSource.sortProperties() == null;
        Objects.requireNonNull(idClassSource);
        this.representationStrategy = new IdClassRepresentationStrategy(this, simplePropertyOrder, idClassSource::getPropertyNames);
        final PropertyAccess propertyAccess = PropertyAccessStrategyMapImpl.INSTANCE.buildPropertyAccess(null, "{id}", true);
        final AttributeMetadata attributeMetadata = MappingModelCreationHelper.getAttributeMetadata(propertyAccess);
        this.embedded = new EmbeddedAttributeMapping("_identifierMapper", identifiedEntityMapping.getNavigableRole().append("{id}").append("_identifierMapper"), -1, -1, idTable, attributeMetadata, (PropertyAccess)null, FetchTiming.IMMEDIATE, FetchStyle.JOIN, this, identifiedEntityMapping, propertyAccess);
        final CompositeType idClassType = idClassSource.getType();
        ((CompositeTypeImplementor)idClassType).injectMappingModelPart(this.embedded, creationProcess);
        creationProcess.registerInitializationCallback("IdClassEmbeddable(" + this.navigableRole.getFullPath() + ")#finishInitialization", () -> this.finishInitialization(idClassSource, idClassType, idTable, idColumns, creationProcess));
    }
    
    public IdClassEmbeddable(final EmbeddedAttributeMapping valueMapping, final TableGroupProducer declaringTableGroupProducer, final SelectableMappings selectableMappings, final IdClassEmbeddable inverseMappingType, final MappingModelCreationProcess creationProcess) {
        super(new MutableAttributeMappingList(inverseMappingType.attributeMappings.size()));
        this.navigableRole = inverseMappingType.getNavigableRole();
        this.idMapping = (NonAggregatedIdentifierMapping)valueMapping;
        this.virtualIdEmbeddable = (VirtualIdEmbeddable)valueMapping.getEmbeddableTypeDescriptor();
        this.javaType = inverseMappingType.javaType;
        this.representationStrategy = new IdClassRepresentationStrategy(this, false, () -> {
            final String[] attributeNames = new String[inverseMappingType.getNumberOfAttributeMappings()];
            for (int i = 0; i < attributeNames.length; ++i) {
                attributeNames[i] = inverseMappingType.getAttributeMapping(i).getAttributeName();
            }
            return attributeNames;
        });
        this.embedded = valueMapping;
        this.selectableMappings = selectableMappings;
        creationProcess.registerInitializationCallback("IdClassEmbeddable(" + inverseMappingType.getNavigableRole().getFullPath() + ".{inverse})#finishInitialization", () -> this.inverseInitializeCallback(declaringTableGroupProducer, selectableMappings, inverseMappingType, creationProcess, this, this.attributeMappings));
    }
    
    @Override
    public EmbeddableValuedModelPart getEmbeddedPart() {
        return this.embedded;
    }
    
    @Override
    public Object getIdentifier(final Object entity, final SharedSessionContractImplementor session) {
        final Object id = this.representationStrategy.getInstantiator().instantiate(null, session.getSessionFactory());
        final Object[] propertyValues = new Object[this.virtualIdEmbeddable.getNumberOfAttributeMappings()];
        for (int i = 0; i < propertyValues.length; ++i) {
            final AttributeMapping attributeMapping = this.virtualIdEmbeddable.getAttributeMapping(i);
            final Object o = attributeMapping.getValue(entity);
            if (o == null) {
                final AttributeMapping idClassAttributeMapping = this.getAttributeMapping(i);
                if (idClassAttributeMapping.getPropertyAccess().getGetter().getReturnTypeClass().isPrimitive()) {
                    propertyValues[i] = idClassAttributeMapping.getExpressibleJavaType().getDefaultValue();
                }
                else {
                    propertyValues[i] = null;
                }
            }
            else if (attributeMapping instanceof ToOneAttributeMapping && !(this.getAttributeMapping(i) instanceof ToOneAttributeMapping)) {
                final ToOneAttributeMapping toOneAttributeMapping = (ToOneAttributeMapping)attributeMapping;
                final ModelPart targetPart = toOneAttributeMapping.getForeignKeyDescriptor().getPart(toOneAttributeMapping.getSideNature().inverse());
                if (targetPart.isEntityIdentifierMapping()) {
                    propertyValues[i] = ((EntityIdentifierMapping)targetPart).getIdentifier(o);
                }
                else {
                    propertyValues[i] = o;
                    assert false;
                }
            }
            else {
                propertyValues[i] = o;
            }
        }
        this.setValues(id, propertyValues);
        return id;
    }
    
    @Override
    public void setIdentifier(final Object entity, final Object id, final SharedSessionContractImplementor session) {
        final SessionFactoryImplementor factory = session.getFactory();
        final EntityPersister entityDescriptor = factory.getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entity.getClass());
        final Object[] propertyValues = new Object[this.attributeMappings.size()];
        this.virtualIdEmbeddable.forEachAttribute((position, virtualIdAttribute) -> {
            final AttributeMapping idClassAttribute = this.attributeMappings.get(position);
            Object o = idClassAttribute.getValue(id);
            if (virtualIdAttribute instanceof ToOneAttributeMapping && !(idClassAttribute instanceof ToOneAttributeMapping)) {
                final ToOneAttributeMapping toOneAttributeMapping = (ToOneAttributeMapping)virtualIdAttribute;
                final EntityPersister entityPersister = toOneAttributeMapping.getEntityMappingType().getEntityPersister();
                final EntityKey entityKey = session.generateEntityKey(o, entityPersister);
                final PersistenceContext persistenceContext = session.getPersistenceContext();
                final EntityHolder holder = persistenceContext.getEntityHolder(entityKey);
                o = ((holder == null) ? null : holder.getManagedObject());
                if (o == null) {
                    o = entityDescriptor.getPropertyValue(entity, toOneAttributeMapping.getAttributeName());
                }
            }
            propertyValues[position] = o;
            return;
        });
        this.virtualIdEmbeddable.setValues(entity, propertyValues);
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.navigableRole;
    }
    
    @Override
    public String getPartName() {
        return "_identifierMapper";
    }
    
    @Override
    public EmbeddableRepresentationStrategy getRepresentationStrategy() {
        return this.representationStrategy;
    }
    
    @Override
    public JavaType<?> getMappedJavaType() {
        return this.javaType;
    }
    
    @Override
    public EmbeddableValuedModelPart getEmbeddedValueMapping() {
        return this.embedded;
    }
    
    @Override
    public boolean isCreateEmptyCompositesEnabled() {
        return false;
    }
    
    @Override
    public void forEachAttributeMapping(final Consumer<? super AttributeMapping> action) {
        this.forEachAttribute((index, attribute) -> action.accept(attribute));
    }
    
    @Override
    public EntityMappingType findContainingEntityMapping() {
        return this.idMapping.findContainingEntityMapping();
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public EmbeddableMappingType createInverseMappingType(final EmbeddedAttributeMapping valueMapping, final TableGroupProducer declaringTableGroupProducer, final SelectableMappings selectableMappings, final MappingModelCreationProcess creationProcess) {
        return new IdClassEmbeddable(valueMapping, declaringTableGroupProducer, selectableMappings, this, creationProcess);
    }
    
    private boolean finishInitialization(final Component bootDescriptor, final CompositeType compositeType, final String rootTableExpression, final String[] rootTableKeyColumnNames, final MappingModelCreationProcess creationProcess) {
        this.attributeMappings.clear();
        return this.finishInitialization(this.navigableRole, bootDescriptor, compositeType, rootTableExpression, rootTableKeyColumnNames, this, this.representationStrategy, (attributeName, attributeType) -> {
            if (attributeType instanceof CollectionType) {
                throw new IllegalAttributeType("An IdClass cannot define collection attributes : " + attributeName);
            }
            else if (attributeType instanceof AnyType) {
                throw new IllegalAttributeType("An IdClass cannot define <any/> attributes : " + attributeName);
            }
        }, (column, jdbcEnvironment) -> MappingModelCreationHelper.getTableIdentifierExpression(column.getValue().getTable(), creationProcess), this::addAttribute, () -> creationProcess.registerInitializationCallback("IdClassEmbeddable(" + this.getNavigableRole() + ")#initColumnMappings", this::initColumnMappings), creationProcess);
    }
}
