// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.HEMLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.BasicTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.PrimitiveBasicTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.MappedSuperclassTypeImpl;
import java.lang.reflect.Field;
import java.lang.reflect.AccessibleObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.IdentifiableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.EmbeddableTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.AbstractIdentifiableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SingularPersistentAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.EntityJavaType;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import java.util.Objects;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.AttributeContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.EntityTypeImpl;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BasicDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.MappedSuperclassDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.IdentifiableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.EntityManagerMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class MetadataContext
{
    private static final EntityManagerMessageLogger LOG;
    private final JpaMetamodelImplementor jpaMetamodel;
    private final RuntimeModelCreationContext runtimeModelCreationContext;
    private final Set<MappedSuperclass> knownMappedSuperclasses;
    private final TypeConfiguration typeConfiguration;
    private final JpaStaticMetaModelPopulationSetting jpaStaticMetaModelPopulationSetting;
    private final JpaMetaModelPopulationSetting jpaMetaModelPopulationSetting;
    private final AttributeFactory attributeFactory;
    private final Map<Class<?>, EntityDomainType<?>> entityTypes;
    private final Map<String, IdentifiableDomainType<?>> identifiableTypesByName;
    private final Map<PersistentClass, EntityDomainType<?>> entityTypesByPersistentClass;
    private final Map<Class<?>, EmbeddableDomainType<?>> embeddables;
    private final Map<Class<?>, List<EmbeddableDomainType<?>>> embeddablesToProcess;
    private final Map<EmbeddableDomainType<?>, Component> componentByEmbeddable;
    private final Map<MappedSuperclass, MappedSuperclassDomainType<?>> mappedSuperclassByMappedSuperclassMapping;
    private final Map<MappedSuperclassDomainType<?>, PersistentClass> mappedSuperClassTypeToPersistentClass;
    private final List<Object> orderedMappings;
    private final List<PersistentClass> stackOfPersistentClassesBeingProcessed;
    private final MappingMetamodel metamodel;
    private final ClassLoaderService classLoaderService;
    private final Map<Class<?>, BasicDomainType<?>> basicDomainTypeMap;
    
    public MetadataContext(final JpaMetamodelImplementor jpaMetamodel, final MappingMetamodel mappingMetamodel, final MetadataImplementor bootMetamodel, final JpaStaticMetaModelPopulationSetting jpaStaticMetaModelPopulationSetting, final JpaMetaModelPopulationSetting jpaMetaModelPopulationSetting, final RuntimeModelCreationContext runtimeModelCreationContext) {
        this.attributeFactory = new AttributeFactory(this);
        this.entityTypes = new HashMap<Class<?>, EntityDomainType<?>>();
        this.identifiableTypesByName = new HashMap<String, IdentifiableDomainType<?>>();
        this.entityTypesByPersistentClass = new HashMap<PersistentClass, EntityDomainType<?>>();
        this.embeddables = new HashMap<Class<?>, EmbeddableDomainType<?>>();
        this.embeddablesToProcess = new HashMap<Class<?>, List<EmbeddableDomainType<?>>>();
        this.componentByEmbeddable = new HashMap<EmbeddableDomainType<?>, Component>();
        this.mappedSuperclassByMappedSuperclassMapping = new HashMap<MappedSuperclass, MappedSuperclassDomainType<?>>();
        this.mappedSuperClassTypeToPersistentClass = new HashMap<MappedSuperclassDomainType<?>, PersistentClass>();
        this.orderedMappings = new ArrayList<Object>();
        this.stackOfPersistentClassesBeingProcessed = new ArrayList<PersistentClass>();
        this.basicDomainTypeMap = new HashMap<Class<?>, BasicDomainType<?>>();
        this.jpaMetamodel = jpaMetamodel;
        this.classLoaderService = jpaMetamodel.getServiceRegistry().getService(ClassLoaderService.class);
        this.metamodel = mappingMetamodel;
        this.knownMappedSuperclasses = bootMetamodel.getMappedSuperclassMappingsCopy();
        this.typeConfiguration = runtimeModelCreationContext.getTypeConfiguration();
        this.jpaStaticMetaModelPopulationSetting = jpaStaticMetaModelPopulationSetting;
        this.jpaMetaModelPopulationSetting = jpaMetaModelPopulationSetting;
        this.runtimeModelCreationContext = runtimeModelCreationContext;
    }
    
    public RuntimeModelCreationContext getRuntimeModelCreationContext() {
        return this.runtimeModelCreationContext;
    }
    
    public JpaMetamodelImplementor getJpaMetamodel() {
        return this.jpaMetamodel;
    }
    
    public TypeConfiguration getTypeConfiguration() {
        return this.typeConfiguration;
    }
    
    public JavaTypeRegistry getJavaTypeRegistry() {
        return this.typeConfiguration.getJavaTypeRegistry();
    }
    
    MappingMetamodel getMetamodel() {
        return this.metamodel;
    }
    
    public Map<Class<?>, EntityDomainType<?>> getEntityTypeMap() {
        return Collections.unmodifiableMap((Map<? extends Class<?>, ? extends EntityDomainType<?>>)this.entityTypes);
    }
    
    public Set<EmbeddableDomainType<?>> getEmbeddableTypeSet() {
        return this.componentByEmbeddable.keySet();
    }
    
    public Map<Class<?>, MappedSuperclassDomainType<?>> getMappedSuperclassTypeMap() {
        final Map<Class<?>, MappedSuperclassDomainType<?>> mappedSuperClassTypeMap = (Map<Class<?>, MappedSuperclassDomainType<?>>)CollectionHelper.mapOfSize(this.mappedSuperclassByMappedSuperclassMapping.size());
        for (final MappedSuperclassDomainType<?> mappedSuperclassType : this.mappedSuperclassByMappedSuperclassMapping.values()) {
            mappedSuperClassTypeMap.put(mappedSuperclassType.getJavaType(), mappedSuperclassType);
        }
        return mappedSuperClassTypeMap;
    }
    
    public void registerEntityType(final PersistentClass persistentClass, final EntityTypeImpl<?> entityType) {
        if (entityType.getBindableJavaType() != null && entityType.getBindableJavaType() != Map.class) {
            this.entityTypes.put(entityType.getBindableJavaType(), entityType);
        }
        this.identifiableTypesByName.put(persistentClass.getEntityName(), entityType);
        this.entityTypesByPersistentClass.put(persistentClass, entityType);
        this.orderedMappings.add(persistentClass);
    }
    
    public void registerEmbeddableType(final EmbeddableDomainType<?> embeddableType, final Component bootDescriptor) {
        assert embeddableType.getJavaType() != null;
        assert !Map.class.isAssignableFrom(embeddableType.getJavaType());
        this.embeddablesToProcess.computeIfAbsent(embeddableType.getJavaType(), k -> new ArrayList(1)).add(embeddableType);
        this.registerComponentByEmbeddable(embeddableType, bootDescriptor);
    }
    
    public void registerComponentByEmbeddable(final EmbeddableDomainType<?> embeddableType, final Component bootDescriptor) {
        this.componentByEmbeddable.put(embeddableType, bootDescriptor);
    }
    
    public Component getEmbeddableBootDescriptor(final EmbeddableDomainType<?> embeddableType) {
        return this.componentByEmbeddable.get(embeddableType);
    }
    
    public void registerMappedSuperclassType(final MappedSuperclass mappedSuperclass, final MappedSuperclassDomainType<?> mappedSuperclassType) {
        this.identifiableTypesByName.put(mappedSuperclassType.getTypeName(), mappedSuperclassType);
        this.mappedSuperclassByMappedSuperclassMapping.put(mappedSuperclass, mappedSuperclassType);
        this.orderedMappings.add(mappedSuperclass);
        if (!this.stackOfPersistentClassesBeingProcessed.isEmpty()) {
            this.mappedSuperClassTypeToPersistentClass.put(mappedSuperclassType, this.getEntityWorkedOn());
        }
        this.knownMappedSuperclasses.remove(mappedSuperclass);
    }
    
    public EntityDomainType<?> locateEntityType(final PersistentClass persistentClass) {
        return this.entityTypesByPersistentClass.get(persistentClass);
    }
    
    public EntityDomainType<?> locateEntityType(final Class<?> javaType) {
        return this.entityTypes.get(javaType);
    }
    
    public <E> IdentifiableDomainType<E> locateIdentifiableType(final String entityName) {
        return (IdentifiableDomainType)this.identifiableTypesByName.get(entityName);
    }
    
    public Map<String, IdentifiableDomainType<?>> getIdentifiableTypesByName() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends IdentifiableDomainType<?>>)this.identifiableTypesByName);
    }
    
    private <X> PersistentAttribute<X, ?> buildAttribute(final Property property, final IdentifiableDomainType<X> entityType, final BiFunction<IdentifiableDomainType<X>, Property, PersistentAttribute<X, ?>> factoryFunction) {
        final Component component = (property.getValue() instanceof Component) ? ((Component)property.getValue()) : null;
        PersistentAttribute<X, ?> attribute;
        if (component != null && component.isGeneric()) {
            final Component genericComponent = this.runtimeModelCreationContext.getMetadata().getGenericComponent(component.getComponentClass());
            final Property genericProperty = property.copy();
            genericProperty.setValue(genericComponent);
            genericProperty.setGeneric(true);
            attribute = factoryFunction.apply(entityType, genericProperty);
            if (!property.isGeneric()) {
                final PersistentAttribute<X, ?> concreteAttribute = factoryFunction.apply(entityType, property);
                if (concreteAttribute != null) {
                    ((AttributeContainer)entityType).getInFlightAccess().addConcreteGenericAttribute(concreteAttribute);
                }
            }
        }
        else {
            attribute = factoryFunction.apply(entityType, property);
        }
        return attribute;
    }
    
    public void wrapUp() {
        if (MetadataContext.LOG.isTraceEnabled()) {
            MetadataContext.LOG.trace("Wrapping up metadata context...");
        }
        final boolean staticMetamodelScanEnabled = this.jpaStaticMetaModelPopulationSetting != JpaStaticMetaModelPopulationSetting.DISABLED;
        final Set<String> processedMetamodelClasses = new HashSet<String>();
        for (Object mapping : this.orderedMappings) {
            if (PersistentClass.class.isAssignableFrom(mapping.getClass())) {
                final PersistentClass safeMapping = (PersistentClass)mapping;
                if (MetadataContext.LOG.isTraceEnabled()) {
                    MetadataContext.LOG.trace("Starting entity [" + safeMapping.getEntityName());
                }
                try {
                    final EntityDomainType<Object> jpaMapping = this.entityTypesByPersistentClass.get(safeMapping);
                    this.applyIdMetadata(safeMapping, jpaMapping);
                    this.applyVersionAttribute(safeMapping, jpaMapping);
                    this.applyGenericProperties(safeMapping, jpaMapping);
                    for (final Property property : safeMapping.getDeclaredProperties()) {
                        if (property.getValue() == safeMapping.getIdentifierMapper()) {
                            continue;
                        }
                        if (safeMapping.isVersioned() && property == safeMapping.getVersion()) {
                            continue;
                        }
                        final Property property2 = property;
                        final EntityDomainType<Object> entityType = jpaMapping;
                        final AttributeFactory attributeFactory = this.attributeFactory;
                        Objects.requireNonNull(attributeFactory);
                        final PersistentAttribute<Object, ?> attribute = this.buildAttribute(property2, entityType, (BiFunction<IdentifiableDomainType<Object>, Property, PersistentAttribute<Object, ?>>)attributeFactory::buildAttribute);
                        if (attribute == null) {
                            continue;
                        }
                        this.addAttribute(jpaMapping, attribute);
                        if (!property.isNaturalIdentifier()) {
                            continue;
                        }
                        ((AttributeContainer)jpaMapping).getInFlightAccess().applyNaturalIdAttribute(attribute);
                    }
                    ((AttributeContainer)jpaMapping).getInFlightAccess().finishUp();
                    if (!staticMetamodelScanEnabled) {
                        continue;
                    }
                    this.populateStaticMetamodel(jpaMapping, processedMetamodelClasses);
                }
                finally {
                    if (MetadataContext.LOG.isTraceEnabled()) {
                        MetadataContext.LOG.trace("Completed entity [" + safeMapping.getEntityName());
                    }
                }
            }
            else {
                if (!MappedSuperclass.class.isAssignableFrom(mapping.getClass())) {
                    throw new AssertionFailure("Unexpected mapping type: " + mapping.getClass());
                }
                final MappedSuperclass safeMapping2 = (MappedSuperclass)mapping;
                if (MetadataContext.LOG.isTraceEnabled()) {
                    MetadataContext.LOG.trace("Starting mapped superclass [" + safeMapping2.getMappedClass().getName());
                }
                try {
                    final MappedSuperclassDomainType<Object> jpaType = this.mappedSuperclassByMappedSuperclassMapping.get(safeMapping2);
                    this.applyIdMetadata(safeMapping2, jpaType);
                    this.applyVersionAttribute(safeMapping2, jpaType);
                    for (final Property property : safeMapping2.getDeclaredProperties()) {
                        if (isIdentifierProperty(property, safeMapping2)) {
                            continue;
                        }
                        if (safeMapping2.isVersioned() && property == safeMapping2.getVersion()) {
                            continue;
                        }
                        final Property property3 = property;
                        final MappedSuperclassDomainType<Object> entityType2 = jpaType;
                        final AttributeFactory attributeFactory2 = this.attributeFactory;
                        Objects.requireNonNull(attributeFactory2);
                        final PersistentAttribute<Object, ?> attribute = this.buildAttribute(property3, entityType2, (BiFunction<IdentifiableDomainType<Object>, Property, PersistentAttribute<Object, ?>>)attributeFactory2::buildAttribute);
                        if (attribute == null) {
                            continue;
                        }
                        this.addAttribute(jpaType, attribute);
                        if (!property.isNaturalIdentifier()) {
                            continue;
                        }
                        ((AttributeContainer)jpaType).getInFlightAccess().applyNaturalIdAttribute(attribute);
                    }
                    ((AttributeContainer)jpaType).getInFlightAccess().finishUp();
                    if (!staticMetamodelScanEnabled) {
                        continue;
                    }
                    this.populateStaticMetamodel(jpaType, processedMetamodelClasses);
                }
                finally {
                    if (MetadataContext.LOG.isTraceEnabled()) {
                        MetadataContext.LOG.trace("Completed mapped superclass [" + safeMapping2.getMappedClass().getName());
                    }
                }
            }
        }
        while (!this.embeddablesToProcess.isEmpty()) {
            final ArrayList<EmbeddableDomainType<?>> processingEmbeddables = new ArrayList<EmbeddableDomainType<?>>(this.embeddablesToProcess.size());
            for (final List<EmbeddableDomainType<?>> embeddableDomainTypes : this.embeddablesToProcess.values()) {
                processingEmbeddables.addAll(embeddableDomainTypes);
            }
            this.embeddablesToProcess.clear();
            for (final EmbeddableDomainType<?> embeddable : processingEmbeddables) {
                final Component component = this.componentByEmbeddable.get(embeddable);
                for (final Property property : component.getProperties()) {
                    if (component.isPolymorphic() && !embeddable.getTypeName().equals(component.getPropertyDeclaringClass(property))) {
                        continue;
                    }
                    final PersistentAttribute<Object, ?> attribute = this.attributeFactory.buildAttribute(embeddable, property);
                    if (attribute == null) {
                        continue;
                    }
                    final Property superclassProperty = this.getMappedSuperclassProperty(property.getName(), component.getMappedSuperclass());
                    if (superclassProperty != null && superclassProperty.isGeneric()) {
                        ((AttributeContainer)embeddable).getInFlightAccess().addConcreteGenericAttribute(attribute);
                    }
                    else {
                        this.addAttribute(embeddable, attribute);
                    }
                }
                ((AttributeContainer)embeddable).getInFlightAccess().finishUp();
                if (!component.isGeneric() && !(embeddable.getExpressibleJavaType() instanceof EntityJavaType)) {
                    this.embeddables.put(embeddable.getJavaType(), embeddable);
                    if (!staticMetamodelScanEnabled) {
                        continue;
                    }
                    this.populateStaticMetamodel(embeddable, processedMetamodelClasses);
                }
            }
        }
    }
    
    private static boolean isIdentifierProperty(final Property property, final MappedSuperclass mappedSuperclass) {
        final Component identifierMapper = mappedSuperclass.getIdentifierMapper();
        return identifierMapper != null && ArrayHelper.contains(identifierMapper.getPropertyNames(), property.getName());
    }
    
    private void addAttribute(final ManagedDomainType<?> type, final PersistentAttribute<Object, ?> attribute) {
        final AttributeContainer<Object> container = (AttributeContainer)type;
        final AttributeContainer.InFlightAccess<Object> inFlightAccess = container.getInFlightAccess();
        final boolean virtual = attribute.getPersistentAttributeType() == Attribute.PersistentAttributeType.EMBEDDED && attribute.getAttributeJavaType() instanceof EntityJavaType;
        if (virtual) {
            final EmbeddableDomainType<?> embeddableDomainType = (EmbeddableDomainType)attribute.getValueGraphType();
            final Component component = this.componentByEmbeddable.get(embeddableDomainType);
            for (final Property property : component.getProperties()) {
                final ManagedDomainType<Object> managedDomainType = (ManagedDomainType<Object>)embeddableDomainType;
                final PersistentAttribute<Object, ?> subAttribute = this.attributeFactory.buildAttribute(managedDomainType, property);
                if (subAttribute != null) {
                    inFlightAccess.addAttribute(subAttribute);
                }
            }
            if (this.jpaMetaModelPopulationSetting != JpaMetaModelPopulationSetting.ENABLED) {
                return;
            }
        }
        inFlightAccess.addAttribute(attribute);
    }
    
    private void applyIdMetadata(final PersistentClass persistentClass, final IdentifiableDomainType<?> identifiableType) {
        if (persistentClass.hasIdentifierProperty()) {
            final Property declaredIdentifierProperty = persistentClass.getDeclaredIdentifierProperty();
            final AttributeContainer attributeContainer = (AttributeContainer)identifiableType;
            if (declaredIdentifierProperty != null) {
                final Property property = declaredIdentifierProperty;
                final AttributeFactory attributeFactory = this.attributeFactory;
                Objects.requireNonNull(attributeFactory);
                final SingularPersistentAttribute<?, Object> idAttribute = (SingularPersistentAttribute)this.buildAttribute(property, identifiableType, (BiFunction<IdentifiableDomainType<?>, Property, PersistentAttribute<?, ?>>)attributeFactory::buildIdAttribute);
                attributeContainer.getInFlightAccess().applyIdAttribute(idAttribute);
            }
            else {
                final Property superclassIdentifier = this.getMappedSuperclassIdentifier(persistentClass);
                if (superclassIdentifier != null && superclassIdentifier.isGeneric()) {
                    final SingularPersistentAttribute<?, Object> concreteIdentifier = this.attributeFactory.buildIdAttribute(identifiableType, persistentClass.getIdentifierProperty());
                    attributeContainer.getInFlightAccess().addConcreteGenericAttribute(concreteIdentifier);
                }
            }
        }
        else {
            if (!(persistentClass.getIdentifier() instanceof Component)) {
                throw new MappingException("Expecting Component for id mapping with no id-attribute");
            }
            final Component cidValue = (Component)persistentClass.getIdentifier();
            final Component identifierMapper = persistentClass.getIdentifierMapper();
            List<Property> cidProperties;
            int propertySpan;
            EmbeddableTypeImpl<?> idClassType;
            if (identifierMapper != null) {
                cidProperties = identifierMapper.getProperties();
                propertySpan = identifierMapper.getPropertySpan();
                idClassType = this.applyIdClassMetadata((Component)persistentClass.getIdentifier());
            }
            else {
                cidProperties = cidValue.getProperties();
                propertySpan = cidValue.getPropertySpan();
                idClassType = null;
            }
            assert cidValue.isEmbedded();
            final AbstractIdentifiableType<?> idType = this.identifiableTypesByName.get(cidValue.getOwner().getEntityName());
            Set idAttributes = idType.getIdClassAttributesSafely();
            if (idAttributes == null) {
                idAttributes = new HashSet(propertySpan);
                for (final Property cidSubproperty : cidProperties) {
                    final SingularPersistentAttribute<?, Object> cidSubAttr = this.attributeFactory.buildIdAttribute(idType, cidSubproperty);
                    idAttributes.add(cidSubAttr);
                }
            }
            final AttributeContainer<?> container = (AttributeContainer)identifiableType;
            container.getInFlightAccess().applyNonAggregatedIdAttributes(idAttributes, idClassType);
        }
    }
    
    private Property getMappedSuperclassIdentifier(final PersistentClass persistentClass) {
        for (MappedSuperclass mappedSuperclass = this.getMappedSuperclass(persistentClass); mappedSuperclass != null; mappedSuperclass = this.getMappedSuperclass(mappedSuperclass)) {
            final Property declaredIdentifierProperty = mappedSuperclass.getDeclaredIdentifierProperty();
            if (declaredIdentifierProperty != null) {
                return declaredIdentifierProperty;
            }
        }
        return null;
    }
    
    private <Y> EmbeddableTypeImpl<Y> applyIdClassMetadata(final Component idClassComponent) {
        final JavaType<Y> javaType = this.getTypeConfiguration().getJavaTypeRegistry().resolveManagedTypeDescriptor(idClassComponent.getComponentClass());
        final MappedSuperclass mappedSuperclass = idClassComponent.getMappedSuperclass();
        MappedSuperclassDomainType<? super Y> superType;
        if (mappedSuperclass != null) {
            superType = (MappedSuperclassDomainType<? super Y>)this.locateMappedSuperclassType(mappedSuperclass);
        }
        else {
            superType = null;
        }
        final EmbeddableTypeImpl<Y> embeddableType = new EmbeddableTypeImpl<Y>(javaType, superType, null, false, this.getJpaMetamodel());
        this.registerEmbeddableType(embeddableType, idClassComponent);
        return embeddableType;
    }
    
    private <X> void applyIdMetadata(final MappedSuperclass mappingType, final MappedSuperclassDomainType<X> jpaMappingType) {
        final AttributeContainer<X> attributeContainer = (AttributeContainer)jpaMappingType;
        if (mappingType.hasIdentifierProperty()) {
            final Property declaredIdentifierProperty = mappingType.getDeclaredIdentifierProperty();
            if (declaredIdentifierProperty != null) {
                final Property property = declaredIdentifierProperty;
                final AttributeFactory attributeFactory = this.attributeFactory;
                Objects.requireNonNull(attributeFactory);
                final SingularPersistentAttribute<X, ?> attribute = (SingularPersistentAttribute)this.buildAttribute(property, jpaMappingType, (BiFunction<IdentifiableDomainType<X>, Property, PersistentAttribute<X, ?>>)attributeFactory::buildIdAttribute);
                attributeContainer.getInFlightAccess().applyIdAttribute(attribute);
            }
        }
        else if (mappingType.getIdentifierMapper() != null) {
            final Set<SingularPersistentAttribute<? super X, ?>> attributes = this.buildIdClassAttributes(jpaMappingType, mappingType.getIdentifierMapper().getProperties());
            attributeContainer.getInFlightAccess().applyIdClassAttributes(attributes);
        }
    }
    
    private <X> void applyVersionAttribute(final PersistentClass persistentClass, final EntityDomainType<X> jpaEntityType) {
        final Property declaredVersion = persistentClass.getDeclaredVersion();
        if (declaredVersion != null) {
            ((AttributeContainer)jpaEntityType).getInFlightAccess().applyVersionAttribute(this.attributeFactory.buildVersionAttribute(jpaEntityType, declaredVersion));
        }
    }
    
    private <X> void applyVersionAttribute(final MappedSuperclass mappingType, final MappedSuperclassDomainType<X> jpaMappingType) {
        final Property declaredVersion = mappingType.getDeclaredVersion();
        if (declaredVersion != null) {
            ((AttributeContainer)jpaMappingType).getInFlightAccess().applyVersionAttribute(this.attributeFactory.buildVersionAttribute(jpaMappingType, declaredVersion));
        }
    }
    
    private <X> void applyGenericProperties(final PersistentClass persistentClass, final EntityDomainType<X> entityType) {
        for (MappedSuperclass mappedSuperclass = this.getMappedSuperclass(persistentClass); mappedSuperclass != null; mappedSuperclass = this.getMappedSuperclass(mappedSuperclass)) {
            for (final Property superclassProperty : mappedSuperclass.getDeclaredProperties()) {
                if (superclassProperty.isGeneric()) {
                    final Property property = persistentClass.getProperty(superclassProperty.getName());
                    final PersistentAttribute<X, ?> attribute = this.attributeFactory.buildAttribute(entityType, property);
                    ((AttributeContainer)entityType).getInFlightAccess().addConcreteGenericAttribute(attribute);
                }
            }
        }
    }
    
    private MappedSuperclass getMappedSuperclass(PersistentClass persistentClass) {
        while (persistentClass != null) {
            final MappedSuperclass mappedSuperclass = persistentClass.getSuperMappedSuperclass();
            if (mappedSuperclass != null) {
                return mappedSuperclass;
            }
            persistentClass = persistentClass.getSuperclass();
        }
        return null;
    }
    
    private MappedSuperclass getMappedSuperclass(final MappedSuperclass mappedSuperclass) {
        return (mappedSuperclass.getSuperMappedSuperclass() != null) ? mappedSuperclass.getSuperMappedSuperclass() : this.getMappedSuperclass(mappedSuperclass.getSuperPersistentClass());
    }
    
    private Property getMappedSuperclassProperty(final String propertyName, final MappedSuperclass mappedSuperclass) {
        if (mappedSuperclass == null) {
            return null;
        }
        for (final Property property : mappedSuperclass.getDeclaredProperties()) {
            if (property.getName().equals(propertyName)) {
                return property;
            }
        }
        final Property property2 = this.getMappedSuperclassProperty(propertyName, mappedSuperclass.getSuperMappedSuperclass());
        if (property2 != null) {
            return property2;
        }
        if (mappedSuperclass.getSuperPersistentClass() != null) {
            return mappedSuperclass.getSuperPersistentClass().getProperty(propertyName);
        }
        return null;
    }
    
    private <X> Set<SingularPersistentAttribute<? super X, ?>> buildIdClassAttributes(final IdentifiableDomainType<X> ownerType, final List<Property> properties) {
        if (MetadataContext.LOG.isTraceEnabled()) {
            MetadataContext.LOG.trace("Building old-school composite identifier [" + ownerType.getJavaType().getName());
        }
        final Set<SingularPersistentAttribute<? super X, ?>> attributes = new HashSet<SingularPersistentAttribute<? super X, ?>>();
        for (final Property property : properties) {
            attributes.add(this.attributeFactory.buildIdAttribute(ownerType, property));
        }
        return attributes;
    }
    
    private <X> void populateStaticMetamodel(final ManagedDomainType<X> managedType, final Set<String> processedMetamodelClassName) {
        final Class<X> managedTypeClass = managedType.getJavaType();
        if (managedTypeClass == null) {
            return;
        }
        final String metamodelClassName = managedTypeClass.getName();
        if (processedMetamodelClassName.add(metamodelClassName)) {
            try {
                final Class<?> metamodelClass = this.classLoaderService.classForName(metamodelClassName);
                this.registerAttributes(metamodelClass, managedType);
                try {
                    injectField(metamodelClass, "class_", managedType, false);
                }
                catch (final NoSuchFieldException ex) {}
            }
            catch (final ClassLoadingException ex2) {}
            final ManagedDomainType<? super X> superType = managedType.getSuperType();
            if (superType != null) {
                this.populateStaticMetamodel(superType, processedMetamodelClassName);
            }
        }
    }
    
    private <X> void registerAttributes(final Class<?> metamodelClass, final ManagedDomainType<X> managedType) {
        for (final Attribute<X, ?> attribute : managedType.getDeclaredAttributes()) {
            this.registerAttribute(metamodelClass, attribute);
        }
        if (managedType instanceof IdentifiableType) {
            final AbstractIdentifiableType<X> entityType = (AbstractIdentifiableType)managedType;
            if (entityType.hasDeclaredVersionAttribute()) {
                this.registerAttribute(metamodelClass, entityType.getDeclaredVersion());
            }
            if (entityType.hasIdClass()) {
                final Set<SingularPersistentAttribute<? super X, ?>> attributes = entityType.getIdClassAttributesSafely();
                if (attributes != null) {
                    for (final SingularAttribute<? super X, ?> attribute2 : attributes) {
                        this.registerAttribute(metamodelClass, attribute2);
                    }
                }
            }
        }
    }
    
    private <X> void registerAttribute(final Class<?> metamodelClass, final Attribute<X, ?> attribute) {
        final String name = attribute.getName();
        try {
            final boolean allowNonDeclaredFieldReference = attribute.getPersistentAttributeType() == Attribute.PersistentAttributeType.EMBEDDED || attribute.getDeclaringType().getPersistenceType() == ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type.PersistenceType.EMBEDDABLE;
            injectField(metamodelClass, name, attribute, allowNonDeclaredFieldReference);
        }
        catch (final NoSuchFieldException e) {
            MetadataContext.LOG.unableToLocateStaticMetamodelField(metamodelClass.getName(), name);
        }
    }
    
    private static <X> void injectField(final Class<?> metamodelClass, final String name, final Object model, final boolean allowNonDeclaredFieldReference) throws NoSuchFieldException {
        final Field field = allowNonDeclaredFieldReference ? metamodelClass.getField(name) : metamodelClass.getDeclaredField(name);
        try {
            ReflectHelper.ensureAccessibility(field);
            field.set(null, model);
        }
        catch (final IllegalAccessException e) {
            throw new AssertionFailure("Unable to inject static metamodel attribute : " + metamodelClass.getName() + "#" + name, (Throwable)e);
        }
        catch (final IllegalArgumentException e2) {
            if (!isDefaultEnversRevisionType(metamodelClass)) {
                MetadataContext.LOG.illegalArgumentOnStaticMetamodelFieldInjection(metamodelClass.getName(), name, model.getClass().getName(), field.getType().getName());
            }
        }
    }
    
    private static boolean isDefaultEnversRevisionType(final Class<?> metamodelClass) {
        return Set.of("ru.elementcraft.commons.__libraries__.org.hibernate.envers.DefaultRevisionEntity_", "ru.elementcraft.commons.__libraries__.org.hibernate.envers.DefaultTrackingModifiedEntitiesRevisionEntity_", "ru.elementcraft.commons.__libraries__.org.hibernate.envers.enhanced.SequenceIdRevisionEntity_", "ru.elementcraft.commons.__libraries__.org.hibernate.envers.enhanced.SequenceIdTrackingModifiedEntitiesRevisionEntity_").contains(metamodelClass.getName());
    }
    
    public MappedSuperclassDomainType<?> locateMappedSuperclassType(final MappedSuperclass mappedSuperclass) {
        return this.mappedSuperclassByMappedSuperclassMapping.get(mappedSuperclass);
    }
    
    public void pushEntityWorkedOn(final PersistentClass persistentClass) {
        this.stackOfPersistentClassesBeingProcessed.add(persistentClass);
    }
    
    public void popEntityWorkedOn(final PersistentClass persistentClass) {
        final PersistentClass stackTop = this.stackOfPersistentClassesBeingProcessed.remove(this.stackOfPersistentClassesBeingProcessed.size() - 1);
        if (stackTop != persistentClass) {
            throw new AssertionFailure("Inconsistent popping: " + persistentClass.getEntityName() + " instead of " + stackTop.getEntityName());
        }
    }
    
    private PersistentClass getEntityWorkedOn() {
        return this.stackOfPersistentClassesBeingProcessed.get(this.stackOfPersistentClassesBeingProcessed.size() - 1);
    }
    
    public PersistentClass getPersistentClassHostingProperties(final MappedSuperclassTypeImpl<?> mappedSuperclassType) {
        return this.mappedSuperClassTypeToPersistentClass.get(mappedSuperclassType);
    }
    
    public Set<MappedSuperclass> getUnusedMappedSuperclasses() {
        return new HashSet<MappedSuperclass>(this.knownMappedSuperclasses);
    }
    
    public <J> BasicDomainType<J> resolveBasicType(final Class<J> javaType) {
        return (BasicDomainType)this.basicDomainTypeMap.computeIfAbsent((Class<?>)javaType, jt -> {
            final JavaTypeRegistry registry = this.getTypeConfiguration().getJavaTypeRegistry();
            final JavaType<Object> javaTypeDescriptor = registry.resolveDescriptor(javaType);
            final JdbcType jdbcType = javaTypeDescriptor.getRecommendedJdbcType(this.typeConfiguration.getCurrentBaseSqlTypeIndicators());
            if (javaType.isPrimitive()) {
                new(ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.PrimitiveBasicTypeImpl.class)();
                new PrimitiveBasicTypeImpl(javaTypeDescriptor, jdbcType, javaType);
            }
            else {
                new(ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.BasicTypeImpl.class)();
                new BasicTypeImpl(javaTypeDescriptor, jdbcType);
            }
            return;
        });
    }
    
    public <J> EmbeddableDomainType<J> locateEmbeddable(final Class<J> embeddableClass, final Component component) {
        EmbeddableDomainType<J> domainType = (EmbeddableDomainType<J>)this.embeddables.get(embeddableClass);
        if (domainType == null) {
            final List<EmbeddableDomainType<?>> embeddableDomainTypes = this.embeddablesToProcess.get(embeddableClass);
            if (embeddableDomainTypes != null) {
                final Iterator<EmbeddableDomainType<?>> iterator = embeddableDomainTypes.iterator();
                if (iterator.hasNext()) {
                    final EmbeddableDomainType<?> embeddableDomainType = iterator.next();
                    final Component cachedComponent = this.componentByEmbeddable.get(embeddableDomainType);
                    if (cachedComponent.isSame(component)) {
                        domainType = (EmbeddableDomainType<J>)embeddableDomainType;
                    }
                    else {
                        if (!cachedComponent.getComponentClass().equals(component.getComponentClass())) {
                            throw new MappingException("Encountered multiple component mappings for the same java class " + embeddableClass.getName() + " with different property mappings. Every property mapping combination should have its own java class");
                        }
                        final int cachedComponentPropertySpan = cachedComponent.getPropertySpan();
                        if (cachedComponentPropertySpan != component.getPropertySpan()) {
                            throw new MappingException("Encountered multiple component mappings for the same java class " + embeddableClass.getName() + " with different property mappings. Every property mapping combination should have its own java class");
                        }
                        for (int i = 0; i < cachedComponentPropertySpan; ++i) {
                            if (!cachedComponent.getProperty(i).getName().equals(component.getProperty(i).getName())) {
                                throw new MappingException("Encountered multiple component mappings for the same java class " + embeddableClass.getName() + " with different property mappings. Every property mapping combination should have its own java class");
                            }
                        }
                        domainType = (EmbeddableDomainType<J>)embeddableDomainType;
                    }
                }
            }
        }
        return domainType;
    }
    
    static {
        LOG = HEMLogging.messageLogger(MetadataContext.class);
    }
}
