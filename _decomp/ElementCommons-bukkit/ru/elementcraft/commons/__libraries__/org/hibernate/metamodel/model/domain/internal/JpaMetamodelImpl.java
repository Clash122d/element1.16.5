// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.HEMLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.JpaMetamodel;
import java.io.ObjectStreamException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.MappedSuperclassDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.IdentifiableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.DynamicModelJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.EntityJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.MetadataContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.JpaStaticMetaModelPopulationSetting;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedSubgraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.SubGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AttributeNodeImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedAttributeNode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedEntityGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.GraphImplementor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.internal.RootGraphImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.NamedEntityGraphDefinition;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EmbeddableType;
import java.util.stream.Stream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType;
import java.util.HashSet;
import java.util.Collections;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.ManagedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.EntityTypeException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.JpaCompliance;
import java.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import java.util.TreeMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPolymorphicRootDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.EnumJavaType;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.JpaMetaModelPopulationSetting;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.EntityManagerMessageLogger;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;

public class JpaMetamodelImpl implements JpaMetamodelImplementor, Serializable
{
    private static final EntityManagerMessageLogger log;
    private final TypeConfiguration typeConfiguration;
    private final MappingMetamodel mappingMetamodel;
    private final ServiceRegistry serviceRegistry;
    private final Map<String, ManagedDomainType<?>> managedTypeByName;
    private final Map<Class<?>, ManagedDomainType<?>> managedTypeByClass;
    private JpaMetaModelPopulationSetting jpaMetaModelPopulationSetting;
    private final Map<String, Set<String>> allowedEnumLiteralsToEnumTypeNames;
    private final Map<String, EnumJavaType<?>> enumJavaTypes;
    private final transient Map<String, RootGraphImplementor<?>> entityGraphMap;
    private final Map<Class<?>, SqmPolymorphicRootDescriptor<?>> polymorphicEntityReferenceMap;
    private final Map<Class<?>, String> entityProxyInterfaceMap;
    private final Map<String, ImportInfo<?>> nameToImportMap;
    private final Map<String, Object> knownInvalidnameToImportMap;
    
    public JpaMetamodelImpl(final TypeConfiguration typeConfiguration, final MappingMetamodel mappingMetamodel, final ServiceRegistry serviceRegistry) {
        this.managedTypeByName = new TreeMap<String, ManagedDomainType<?>>();
        this.managedTypeByClass = new HashMap<Class<?>, ManagedDomainType<?>>();
        this.allowedEnumLiteralsToEnumTypeNames = new HashMap<String, Set<String>>();
        this.enumJavaTypes = new HashMap<String, EnumJavaType<?>>();
        this.entityGraphMap = new ConcurrentHashMap<String, RootGraphImplementor<?>>();
        this.polymorphicEntityReferenceMap = new ConcurrentHashMap<Class<?>, SqmPolymorphicRootDescriptor<?>>();
        this.entityProxyInterfaceMap = new HashMap<Class<?>, String>();
        this.nameToImportMap = new ConcurrentHashMap<String, ImportInfo<?>>();
        this.knownInvalidnameToImportMap = new ConcurrentHashMap<String, Object>();
        this.typeConfiguration = typeConfiguration;
        this.mappingMetamodel = mappingMetamodel;
        this.serviceRegistry = serviceRegistry;
    }
    
    @Override
    public TypeConfiguration getTypeConfiguration() {
        return this.typeConfiguration;
    }
    
    @Override
    public ServiceRegistry getServiceRegistry() {
        return this.serviceRegistry;
    }
    
    @Override
    public JpaCompliance getJpaCompliance() {
        return this.typeConfiguration.getJpaCompliance();
    }
    
    @Override
    public <X> ManagedDomainType<X> managedType(final String typeName) {
        return (typeName == null) ? null : ((ManagedDomainType)this.managedTypeByName.get(typeName));
    }
    
    @Override
    public <X> EntityDomainType<X> entity(final String entityName) {
        if (entityName == null) {
            return null;
        }
        final ManagedDomainType<?> managedType = this.managedTypeByName.get(entityName);
        if (!(managedType instanceof EntityDomainType)) {
            return null;
        }
        return (EntityDomainType)managedType;
    }
    
    @Override
    public <X> EmbeddableDomainType<X> embeddable(final String embeddableName) {
        if (embeddableName == null) {
            return null;
        }
        final ManagedDomainType<?> managedType = this.managedTypeByName.get(embeddableName);
        if (!(managedType instanceof EmbeddableDomainType)) {
            return null;
        }
        return (EmbeddableDomainType)managedType;
    }
    
    @Override
    public <X> EntityDomainType<X> getHqlEntityReference(String entityName) {
        Class<X> loadedClass = null;
        final ImportInfo<X> importInfo = this.resolveImport(entityName);
        if (importInfo != null) {
            loadedClass = importInfo.loadedClass;
            entityName = importInfo.importedName;
        }
        final EntityDomainType<X> entityDescriptor = (EntityDomainType<X>)this.entity(entityName);
        if (entityDescriptor != null) {
            return entityDescriptor;
        }
        if (loadedClass == null) {
            loadedClass = this.resolveRequestedClass(entityName);
            if (importInfo != null && loadedClass != null) {
                importInfo.loadedClass = loadedClass;
            }
        }
        if (loadedClass != null) {
            return this.resolveEntityReference(loadedClass);
        }
        return null;
    }
    
    @Override
    public <X> EntityDomainType<X> resolveHqlEntityReference(final String entityName) {
        final EntityDomainType<X> hqlEntityReference = (EntityDomainType<X>)this.getHqlEntityReference(entityName);
        if (hqlEntityReference == null) {
            throw new EntityTypeException("Could not resolve entity name '" + entityName, entityName);
        }
        return hqlEntityReference;
    }
    
    @Override
    public <X> ManagedDomainType<X> findManagedType(final Class<X> cls) {
        return (ManagedDomainType)this.managedTypeByClass.get(cls);
    }
    
    @Override
    public <X> EntityDomainType<X> findEntityType(final Class<X> cls) {
        final ManagedType<?> type = this.managedTypeByClass.get(cls);
        if (!(type instanceof EntityDomainType)) {
            return null;
        }
        return (EntityDomainType)type;
    }
    
    @Override
    public <X> ManagedDomainType<X> managedType(final Class<X> cls) {
        final ManagedType<?> type = this.managedTypeByClass.get(cls);
        if (type == null) {
            throw new IllegalArgumentException("Not a managed type: " + cls);
        }
        return (ManagedDomainType)type;
    }
    
    @Override
    public <X> EntityDomainType<X> entity(final Class<X> cls) {
        final ManagedType<?> type = this.managedTypeByClass.get(cls);
        if (!(type instanceof EntityDomainType)) {
            throw new IllegalArgumentException("Not an entity: " + cls.getName());
        }
        return (EntityDomainType)type;
    }
    
    @Override
    public <X> EmbeddableDomainType<X> embeddable(final Class<X> cls) {
        final ManagedType<?> type = this.managedTypeByClass.get(cls);
        if (!(type instanceof EmbeddableDomainType)) {
            throw new IllegalArgumentException("Not an embeddable: " + cls.getName());
        }
        return (EmbeddableDomainType)type;
    }
    
    private Collection<ManagedDomainType<?>> getAllManagedTypes() {
        switch (this.jpaMetaModelPopulationSetting) {
            case IGNORE_UNSUPPORTED: {
                return this.managedTypeByClass.values();
            }
            case ENABLED: {
                return this.managedTypeByName.values();
            }
            case DISABLED: {
                return (Collection<ManagedDomainType<?>>)Collections.emptySet();
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Override
    public Set<ManagedType<?>> getManagedTypes() {
        return new HashSet<ManagedType<?>>(this.getAllManagedTypes());
    }
    
    @Override
    public Set<EntityType<?>> getEntities() {
        final Stream<ManagedDomainType<?>> stream = this.getAllManagedTypes().stream();
        final Class<EntityType> obj = EntityType.class;
        Objects.requireNonNull(obj);
        return stream.filter(obj::isInstance).map(t -> (EntityType<?>)t).collect((Collector<? super Object, ?, Set<EntityType<?>>>)Collectors.toSet());
    }
    
    @Override
    public Set<EmbeddableType<?>> getEmbeddables() {
        final Stream<ManagedDomainType<?>> stream = this.getAllManagedTypes().stream();
        final Class<EmbeddableType> obj = EmbeddableType.class;
        Objects.requireNonNull(obj);
        return stream.filter(obj::isInstance).map(t -> (EmbeddableType<?>)t).collect((Collector<? super Object, ?, Set<EmbeddableType<?>>>)Collectors.toSet());
    }
    
    @Override
    public Set<String> getEnumTypesForValue(final String enumValue) {
        return this.allowedEnumLiteralsToEnumTypeNames.get(enumValue);
    }
    
    @Override
    public EnumJavaType<?> getEnumType(final String className) {
        final EnumJavaType<?> enumJavaType = this.enumJavaTypes.get(className);
        if (enumJavaType != null) {
            return enumJavaType;
        }
        final ClassLoaderService classLoaderService = this.serviceRegistry.getService(ClassLoaderService.class);
        try {
            final Class<Object> clazz = classLoaderService.classForName(className);
            if (clazz == null || !clazz.isEnum()) {
                return null;
            }
            return new EnumJavaType<Object>(clazz);
        }
        catch (final ClassLoadingException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public <E extends Enum<E>> E enumValue(final EnumJavaType<E> enumType, final String enumValueName) {
        return Enum.valueOf(enumType.getJavaTypeClass(), enumValueName);
    }
    
    @Override
    public JavaType<?> getJavaConstantType(final String className, final String fieldName) {
        try {
            final Field referencedField = this.getJavaField(className, fieldName);
            if (referencedField != null) {
                return this.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(referencedField.getType());
            }
        }
        catch (final NoSuchFieldException ex) {}
        return null;
    }
    
    @Override
    public <T> T getJavaConstant(final String className, final String fieldName) {
        try {
            final Field referencedField = this.getJavaField(className, fieldName);
            return (T)referencedField.get(null);
        }
        catch (final NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
    
    private Field getJavaField(final String className, final String fieldName) throws NoSuchFieldException {
        final Class<?> namedClass = this.getServiceRegistry().requireService(ClassLoaderService.class).classForName(className);
        if (namedClass != null) {
            return namedClass.getDeclaredField(fieldName);
        }
        return null;
    }
    
    @Override
    public <T> void addNamedEntityGraph(final String graphName, final RootGraphImplementor<T> entityGraph) {
        final EntityGraph<?> old = this.entityGraphMap.put(graphName, entityGraph.makeImmutableCopy(graphName));
        if (old != null) {
            JpaMetamodelImpl.log.debugf("EntityGraph being replaced on EntityManagerFactory for name %s", graphName);
        }
    }
    
    @Override
    public <T> RootGraphImplementor<T> findEntityGraphByName(final String name) {
        return (RootGraphImplementor)this.entityGraphMap.get(name);
    }
    
    @Override
    public <T> List<RootGraphImplementor<? super T>> findEntityGraphsByJavaType(final Class<T> entityClass) {
        final EntityDomainType<T> entityType = this.entity(entityClass);
        if (entityType == null) {
            throw new IllegalArgumentException("Given class is not an entity: " + entityClass.getName());
        }
        final List<RootGraphImplementor<? super T>> results = new ArrayList<RootGraphImplementor<? super T>>();
        for (final RootGraphImplementor<?> entityGraph : this.entityGraphMap.values()) {
            if (entityGraph.appliesTo(entityType)) {
                final RootGraphImplementor<? super T> result = (RootGraphImplementor<? super T>)entityGraph;
                results.add(result);
            }
        }
        return results;
    }
    
    @Override
    public String qualifyImportableName(final String queryName) {
        final ImportInfo<?> importInfo = this.resolveImport(queryName);
        return (importInfo == null) ? null : importInfo.importedName;
    }
    
    private <T> ImportInfo<T> resolveImport(final String name) {
        final ImportInfo<?> importInfo = this.nameToImportMap.get(name);
        if (importInfo != null) {
            return (ImportInfo<T>)importInfo;
        }
        if (this.knownInvalidnameToImportMap.containsKey(name)) {
            return null;
        }
        final Class<T> loadedClass = this.resolveRequestedClass(name);
        if (loadedClass == null) {
            if (this.knownInvalidnameToImportMap.size() < 1000) {
                this.knownInvalidnameToImportMap.put(name, name);
            }
            return null;
        }
        final ImportInfo<T> info = new ImportInfo<T>(name, loadedClass);
        this.nameToImportMap.put(name, info);
        return info;
    }
    
    private void applyNamedEntityGraphs(final Collection<NamedEntityGraphDefinition> namedEntityGraphs) {
        for (final NamedEntityGraphDefinition definition : namedEntityGraphs) {
            JpaMetamodelImpl.log.debugf("Applying named entity graph [name=%s, entity-name=%s, jpa-entity-name=%s]", definition.getRegisteredName(), definition.getEntityName(), definition.getJpaEntityName());
            final EntityDomainType<Object> entityType = this.entity(definition.getEntityName());
            if (entityType == null) {
                throw new IllegalArgumentException("Attempted to register named entity graph [" + definition.getRegisteredName() + "] for unknown entity [" + definition.getEntityName());
            }
            final RootGraphImpl<Object> entityGraph = new RootGraphImpl<Object>(definition.getRegisteredName(), entityType);
            final NamedEntityGraph namedEntityGraph = definition.getAnnotation();
            if (namedEntityGraph.includeAllAttributes()) {
                for (final Attribute<? super Object, ?> attribute : entityType.getAttributes()) {
                    entityGraph.addAttributeNodes((Attribute<Object, ?>[])new Attribute[] { attribute });
                }
            }
            if (namedEntityGraph.attributeNodes() != null) {
                this.applyNamedAttributeNodes(namedEntityGraph.attributeNodes(), namedEntityGraph, entityGraph);
            }
            this.entityGraphMap.put(definition.getRegisteredName(), entityGraph);
        }
    }
    
    private void applyNamedAttributeNodes(final NamedAttributeNode[] namedAttributeNodes, final NamedEntityGraph namedEntityGraph, final GraphImplementor<?> graphNode) {
        for (final NamedAttributeNode namedAttributeNode : namedAttributeNodes) {
            final String value = namedAttributeNode.value();
            final AttributeNodeImplementor<?> attributeNode = graphNode.addAttributeNode(value);
            if (StringHelper.isNotEmpty(namedAttributeNode.subgraph())) {
                final SubGraphImplementor<?> subgraph = attributeNode.makeSubGraph();
                this.applyNamedSubgraphs(namedEntityGraph, namedAttributeNode.subgraph(), subgraph);
            }
            if (StringHelper.isNotEmpty(namedAttributeNode.keySubgraph())) {
                final SubGraphImplementor<?> subgraph = attributeNode.makeKeySubGraph();
                this.applyNamedSubgraphs(namedEntityGraph, namedAttributeNode.keySubgraph(), subgraph);
            }
        }
    }
    
    private void applyNamedSubgraphs(final NamedEntityGraph namedEntityGraph, final String subgraphName, final SubGraphImplementor<?> subgraph) {
        for (final NamedSubgraph namedSubgraph : namedEntityGraph.subgraphs()) {
            if (subgraphName.equals(namedSubgraph.name())) {
                this.applyNamedAttributeNodes(namedSubgraph.attributeNodes(), namedEntityGraph, subgraph);
            }
        }
    }
    
    private <X> Class<X> resolveRequestedClass(final String entityName) {
        try {
            return this.getServiceRegistry().requireService(ClassLoaderService.class).classForName(entityName);
        }
        catch (final ClassLoadingException e) {
            return null;
        }
    }
    
    public <T> EntityDomainType<T> resolveEntityReference(final Class<T> javaType) {
        final ManagedDomainType<?> managedType = this.managedTypeByClass.get(javaType);
        if (managedType instanceof EntityDomainType) {
            return (EntityDomainType)managedType;
        }
        final String proxyEntityName = this.entityProxyInterfaceMap.get(javaType);
        if (proxyEntityName != null) {
            return this.entity(proxyEntityName);
        }
        final EntityDomainType<T> polymorphicDomainType = (EntityDomainType<T>)this.polymorphicEntityReferenceMap.get(javaType);
        if (polymorphicDomainType != null) {
            return polymorphicDomainType;
        }
        final Set<EntityDomainType<? extends T>> matchingDescriptors = new HashSet<EntityDomainType<? extends T>>();
        for (final ManagedDomainType<?> managedType2 : this.managedTypeByName.values()) {
            if (managedType2.getPersistenceType() != ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type.PersistenceType.ENTITY) {
                continue;
            }
            if (!javaType.isAssignableFrom(managedType2.getJavaType())) {
                continue;
            }
            final ManagedDomainType<?> superType = managedType2.getSuperType();
            if (superType != null && superType.getPersistenceType() == ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type.PersistenceType.ENTITY && javaType.isAssignableFrom(superType.getJavaType())) {
                final EntityMappingType superMapping = this.getMappingMetamodel().getEntityDescriptor(((EntityDomainType)superType).getHibernateEntityName());
                if (!superMapping.isExplicitPolymorphism()) {
                    continue;
                }
            }
            final EntityMappingType entityPersister = this.getMappingMetamodel().getEntityDescriptor(managedType2.getTypeName());
            if (entityPersister.isExplicitPolymorphism()) {
                continue;
            }
            matchingDescriptors.add((EntityDomainType)managedType2);
        }
        if (!matchingDescriptors.isEmpty()) {
            final SqmPolymorphicRootDescriptor<T> descriptor = new SqmPolymorphicRootDescriptor<T>(this.typeConfiguration.getJavaTypeRegistry().resolveDescriptor(javaType), matchingDescriptors);
            this.polymorphicEntityReferenceMap.putIfAbsent(javaType, descriptor);
            return descriptor;
        }
        throw new EntityTypeException("Could not resolve entity class '" + javaType.getName(), javaType.getName());
    }
    
    @Override
    public MappingMetamodel getMappingMetamodel() {
        return this.mappingMetamodel;
    }
    
    public void processJpa(final MetadataImplementor bootMetamodel, final MappingMetamodel mappingMetamodel, final Map<Class<?>, String> entityProxyInterfaceMap, final JpaStaticMetaModelPopulationSetting jpaStaticMetaModelPopulationSetting, final JpaMetaModelPopulationSetting jpaMetaModelPopulationSetting, final Collection<NamedEntityGraphDefinition> namedEntityGraphDefinitions, final RuntimeModelCreationContext runtimeModelCreationContext) {
        bootMetamodel.getImports().forEach((k, v) -> this.nameToImportMap.put(k, new ImportInfo<Object>(v, null)));
        this.entityProxyInterfaceMap.putAll(entityProxyInterfaceMap);
        final MetadataContext context = new MetadataContext(this, mappingMetamodel, bootMetamodel, jpaStaticMetaModelPopulationSetting, jpaMetaModelPopulationSetting, runtimeModelCreationContext);
        for (final PersistentClass entityBinding : bootMetamodel.getEntityBindings()) {
            this.locateOrBuildEntityType(entityBinding, context, this.typeConfiguration);
        }
        this.handleUnusedMappedSuperclasses(context, this.typeConfiguration);
        context.wrapUp();
        this.jpaMetaModelPopulationSetting = jpaMetaModelPopulationSetting;
        this.managedTypeByName.putAll(context.getIdentifiableTypesByName());
        this.managedTypeByClass.putAll(context.getEntityTypeMap());
        this.managedTypeByClass.putAll(context.getMappedSuperclassTypeMap());
        int mapEmbeddables = 0;
        for (EmbeddableDomainType<?> embeddable : context.getEmbeddableTypeSet()) {
            if (embeddable.getExpressibleJavaType() instanceof EntityJavaType) {
                continue;
            }
            final Class<?> embeddableClass = embeddable.getJavaType();
            if (embeddableClass != Map.class) {
                this.managedTypeByClass.put(embeddable.getJavaType(), embeddable);
                this.managedTypeByName.put(embeddable.getTypeName(), embeddable);
            }
            else {
                this.managedTypeByName.put("dynamic-embeddable-" + mapEmbeddables++, embeddable);
            }
        }
        this.typeConfiguration.getJavaTypeRegistry().forEachDescriptor(descriptor -> {
            if (descriptor instanceof EnumJavaType) {
                final EnumJavaType<? extends Enum<?>> enumJavaType = (EnumJavaType<? extends Enum<?>>)descriptor;
                final Class<? extends Enum<?>> enumJavaClass = enumJavaType.getJavaTypeClass();
                final Enum[] array;
                final Enum<?>[] enumConstants = array = (Enum[])enumJavaClass.getEnumConstants();
                int i = 0;
                for (int length = array.length; i < length; ++i) {
                    final Enum<?> enumConstant = array[i];
                    addAllowedEnumLiteralsToEnumTypesMap(this.allowedEnumLiteralsToEnumTypeNames, enumConstant.name(), enumJavaClass.getSimpleName(), enumJavaClass.getCanonicalName(), enumJavaClass.getName());
                    this.enumJavaTypes.put(enumJavaClass.getName(), enumJavaType);
                    this.enumJavaTypes.put(enumJavaClass.getCanonicalName(), enumJavaType);
                }
            }
            return;
        });
        this.applyNamedEntityGraphs(namedEntityGraphDefinitions);
    }
    
    public static void addAllowedEnumLiteralsToEnumTypesMap(final Map<String, Set<String>> allowedEnumLiteralsToEnumTypeNames, final String enumConstantName, final String enumSimpleName, final String enumAlternativeName, final String enumClassName) {
        allowedEnumLiteralsToEnumTypeNames.computeIfAbsent(enumConstantName, s -> new HashSet()).add(enumClassName);
        final String simpleQualifiedName = enumSimpleName + "." + enumConstantName;
        allowedEnumLiteralsToEnumTypeNames.computeIfAbsent(simpleQualifiedName, s -> new HashSet()).add(enumClassName);
        final String qualifiedAlternativeName = enumAlternativeName + "." + enumConstantName;
        allowedEnumLiteralsToEnumTypeNames.computeIfAbsent(qualifiedAlternativeName, s -> new HashSet()).add(enumClassName);
        final String qualifiedName = enumClassName + "." + enumConstantName;
        allowedEnumLiteralsToEnumTypeNames.computeIfAbsent(qualifiedName, s -> new HashSet()).add(enumClassName);
    }
    
    private EntityDomainType<?> locateOrBuildEntityType(final PersistentClass persistentClass, final MetadataContext context, final TypeConfiguration typeConfiguration) {
        EntityDomainType<?> entityType = context.locateEntityType(persistentClass);
        if (entityType == null) {
            entityType = this.buildEntityType(persistentClass, context, typeConfiguration);
        }
        return entityType;
    }
    
    private EntityTypeImpl<?> buildEntityType(final PersistentClass persistentClass, final MetadataContext context, final TypeConfiguration typeConfiguration) {
        context.pushEntityWorkedOn(persistentClass);
        final MappedSuperclass superMappedSuperclass = persistentClass.getSuperMappedSuperclass();
        IdentifiableDomainType<?> superType = (superMappedSuperclass == null) ? null : this.locateOrBuildMappedSuperclassType(superMappedSuperclass, context, typeConfiguration);
        if (superType == null) {
            final PersistentClass superPersistentClass = persistentClass.getSuperclass();
            superType = ((superPersistentClass == null) ? null : this.locateOrBuildEntityType(superPersistentClass, context, typeConfiguration));
        }
        final Class<?> javaTypeClass = persistentClass.getMappedClass();
        JavaType<?> javaType;
        if (javaTypeClass == null || javaTypeClass == Map.class) {
            javaType = new DynamicModelJavaType();
        }
        else {
            javaType = context.getTypeConfiguration().getJavaTypeRegistry().resolveEntityTypeDescriptor(javaTypeClass);
        }
        final EntityTypeImpl<?> entityType = new EntityTypeImpl<Object>(javaType, superType, persistentClass, this);
        context.registerEntityType(persistentClass, entityType);
        context.popEntityWorkedOn(persistentClass);
        return entityType;
    }
    
    private void handleUnusedMappedSuperclasses(final MetadataContext context, final TypeConfiguration typeConfiguration) {
        final Set<MappedSuperclass> unusedMappedSuperclasses = context.getUnusedMappedSuperclasses();
        if (!unusedMappedSuperclasses.isEmpty()) {
            for (final MappedSuperclass mappedSuperclass : unusedMappedSuperclasses) {
                JpaMetamodelImpl.log.unusedMappedSuperclass(mappedSuperclass.getMappedClass().getName());
                this.locateOrBuildMappedSuperclassType(mappedSuperclass, context, typeConfiguration);
            }
        }
    }
    
    private MappedSuperclassDomainType<?> locateOrBuildMappedSuperclassType(final MappedSuperclass mappedSuperclass, final MetadataContext context, final TypeConfiguration typeConfiguration) {
        MappedSuperclassDomainType<?> mappedSuperclassType = context.locateMappedSuperclassType(mappedSuperclass);
        if (mappedSuperclassType == null) {
            mappedSuperclassType = this.buildMappedSuperclassType(mappedSuperclass, context, typeConfiguration);
        }
        return mappedSuperclassType;
    }
    
    private MappedSuperclassTypeImpl<?> buildMappedSuperclassType(final MappedSuperclass mappedSuperclass, final MetadataContext context, final TypeConfiguration typeConfiguration) {
        final MappedSuperclass superMappedSuperclass = mappedSuperclass.getSuperMappedSuperclass();
        IdentifiableDomainType<?> superType = (superMappedSuperclass == null) ? null : this.locateOrBuildMappedSuperclassType(superMappedSuperclass, context, typeConfiguration);
        if (superType == null) {
            final PersistentClass superPersistentClass = mappedSuperclass.getSuperPersistentClass();
            superType = ((superPersistentClass == null) ? null : this.locateOrBuildEntityType(superPersistentClass, context, typeConfiguration));
        }
        final JavaType<?> javaType = context.getTypeConfiguration().getJavaTypeRegistry().resolveManagedTypeDescriptor(mappedSuperclass.getMappedClass());
        final MappedSuperclassTypeImpl<?> mappedSuperclassType = new MappedSuperclassTypeImpl<Object>(javaType, mappedSuperclass, superType, this);
        context.registerMappedSuperclassType(mappedSuperclass, mappedSuperclassType);
        return mappedSuperclassType;
    }
    
    private Object writeReplace() throws ObjectStreamException {
        return new SerialForm(this.typeConfiguration.getSessionFactory());
    }
    
    static {
        log = HEMLogging.messageLogger(JpaMetamodel.class);
    }
    
    private static class ImportInfo<T>
    {
        final String importedName;
        Class<T> loadedClass;
        
        ImportInfo(final String importedName, final Class<T> loadedClass) {
            this.importedName = importedName;
            this.loadedClass = loadedClass;
        }
    }
    
    private static class SerialForm implements Serializable
    {
        private final SessionFactoryImplementor sessionFactory;
        
        public SerialForm(final SessionFactoryImplementor sessionFactory) {
            this.sessionFactory = sessionFactory;
        }
        
        private Object readResolve() {
            return this.sessionFactory.getJpaMetamodel();
        }
    }
}
