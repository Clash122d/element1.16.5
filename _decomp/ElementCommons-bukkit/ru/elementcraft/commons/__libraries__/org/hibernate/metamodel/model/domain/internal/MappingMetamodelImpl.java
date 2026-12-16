// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.HEMLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.derived.AnonymousTupleSqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFieldLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BasicDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Queryable;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.JpaCompliance;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.EnumJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EmbeddableType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.ManagedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.UnknownEntityTypeException;
import java.util.Arrays;
import java.util.stream.Stream;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EntityRepresentationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CollectionDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.NaturalIdDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.EntityDataAccess;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.CacheImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.JpaMetaModelPopulationSetting;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.JpaStaticMetaModelPopulationSetting;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.MappingModelCreationProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.spi.PersisterFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.TupleType;
import ru.elementcraft.commons.__libraries__.org.hibernate.EntityNameResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.EntityManagerMessageLogger;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.QueryParameterBindingTypeResolverImpl;

public class MappingMetamodelImpl extends QueryParameterBindingTypeResolverImpl implements MappingMetamodelImplementor, MetamodelImplementor, Serializable
{
    private static final EntityManagerMessageLogger log;
    private static final String[] EMPTY_IMPLEMENTORS;
    private final JpaMetamodelImplementor jpaMetamodel;
    private final Map<Class<?>, String> entityProxyInterfaceMap;
    private final EntityPersisterConcurrentMap entityPersisterMap;
    private final Map<String, CollectionPersister> collectionPersisterMap;
    private final Map<String, Set<String>> collectionRolesByEntityParticipant;
    private final Map<NavigableRole, EmbeddableValuedModelPart> embeddableValuedModelPart;
    private final Set<EntityNameResolver> entityNameResolvers;
    private final Map<String, String[]> implementorsCache;
    private final Map<TupleType<?>, MappingModelExpressible<?>> tupleTypeCache;
    
    public MappingMetamodelImpl(final TypeConfiguration typeConfiguration, final ServiceRegistry serviceRegistry) {
        this.entityProxyInterfaceMap = new ConcurrentHashMap<Class<?>, String>();
        this.entityPersisterMap = new EntityPersisterConcurrentMap();
        this.collectionPersisterMap = new ConcurrentHashMap<String, CollectionPersister>();
        this.collectionRolesByEntityParticipant = new ConcurrentHashMap<String, Set<String>>();
        this.embeddableValuedModelPart = new ConcurrentHashMap<NavigableRole, EmbeddableValuedModelPart>();
        this.entityNameResolvers = new HashSet<EntityNameResolver>();
        this.implementorsCache = new ConcurrentHashMap<String, String[]>();
        this.tupleTypeCache = new ConcurrentHashMap<TupleType<?>, MappingModelExpressible<?>>();
        this.jpaMetamodel = new JpaMetamodelImpl(typeConfiguration, this, serviceRegistry);
    }
    
    public JpaMetamodelImplementor getJpaMetamodel() {
        return this.jpaMetamodel;
    }
    
    public void finishInitialization(final RuntimeModelCreationContext context) {
        final MetadataImplementor bootModel = context.getBootModel();
        bootModel.visitRegisteredComponents(Component::prepareForMappingModel);
        bootModel.getMappedSuperclassMappingsCopy().forEach(MappedSuperclass::prepareForMappingModel);
        bootModel.getEntityBindings().forEach(persistentClass -> persistentClass.prepareForMappingModel(context));
        final PersisterFactory persisterFactory = this.jpaMetamodel.getServiceRegistry().requireService(PersisterFactory.class);
        final CacheImplementor cache = context.getCache();
        this.processBootEntities(bootModel.getEntityBindings(), cache, persisterFactory, context);
        this.processBootCollections(bootModel.getCollectionBindings(), cache, persisterFactory, context);
        MappingModelCreationProcess.process(this.entityPersisterMap, context);
        for (final EntityPersister persister : this.entityPersisterMap.values()) {
            persister.postInstantiate();
            registerEntityNameResolvers(persister, this.entityNameResolvers);
        }
        for (final EntityPersister persister : this.entityPersisterMap.values()) {
            persister.prepareLoaders();
        }
        this.collectionPersisterMap.values().forEach(CollectionPersister::postInstantiate);
        this.registerEmbeddableMappingType(bootModel);
        final Map<String, Object> settings = context.getSettings();
        ((JpaMetamodelImpl)this.jpaMetamodel).processJpa(bootModel, this, this.entityProxyInterfaceMap, JpaStaticMetaModelPopulationSetting.determineJpaStaticMetaModelPopulationSetting(settings), JpaMetaModelPopulationSetting.determineJpaMetaModelPopulationSetting(settings), bootModel.getNamedEntityGraphs().values(), context);
    }
    
    private void registerEmbeddableMappingType(final MetadataImplementor bootModel) {
        bootModel.visitRegisteredComponents(composite -> {
            final EmbeddableValuedModelPart mappingModelPart = ((ComponentType)composite.getType()).getMappingModelPart();
            this.embeddableValuedModelPart.put(mappingModelPart.getNavigableRole(), mappingModelPart);
        });
    }
    
    private void processBootEntities(final Collection<PersistentClass> entityBindings, final CacheImplementor cacheImplementor, final PersisterFactory persisterFactory, final RuntimeModelCreationContext modelCreationContext) {
        for (final PersistentClass model : entityBindings) {
            final NavigableRole rootEntityRole = new NavigableRole(model.getRootClass().getEntityName());
            final EntityDataAccess accessStrategy = cacheImplementor.getEntityRegionAccess(rootEntityRole);
            final NaturalIdDataAccess naturalIdAccessStrategy = cacheImplementor.getNaturalIdCacheRegionAccessStrategy(rootEntityRole);
            final EntityPersister cp = persisterFactory.createEntityPersister(model, accessStrategy, naturalIdAccessStrategy, modelCreationContext);
            this.entityPersisterMap.put(model.getEntityName(), cp);
            if (model.getClassName() != null && !model.getClassName().equals(model.getEntityName())) {
                this.entityPersisterMap.putIfAbsent(model.getClassName(), cp);
            }
            if (cp.getConcreteProxyClass() != null && cp.getConcreteProxyClass().isInterface() && !Map.class.isAssignableFrom(cp.getConcreteProxyClass()) && cp.getMappedClass() != cp.getConcreteProxyClass()) {
                if (cp.getMappedClass().equals(cp.getConcreteProxyClass())) {
                    if (!MappingMetamodelImpl.log.isDebugEnabled()) {
                        continue;
                    }
                    MappingMetamodelImpl.log.debugf("Entity [%s] mapped same interface [%s] as class and proxy", cp.getEntityName(), cp.getMappedClass());
                }
                else {
                    final String old = this.entityProxyInterfaceMap.put(cp.getConcreteProxyClass(), cp.getEntityName());
                    if (old != null) {
                        throw new HibernateException(String.format(Locale.ENGLISH, "Multiple entities [%s, %s] named the same interface [%s] as their proxy which is not supported", old, cp.getEntityName(), cp.getConcreteProxyClass().getName()));
                    }
                    continue;
                }
            }
        }
    }
    
    private void processBootCollections(final Collection<ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection> collectionBindings, final CacheImplementor cacheImplementor, final PersisterFactory persisterFactory, final RuntimeModelCreationContext modelCreationContext) {
        for (final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection model : collectionBindings) {
            final NavigableRole navigableRole = new NavigableRole(model.getRole());
            final CollectionDataAccess accessStrategy = cacheImplementor.getCollectionRegionAccess(navigableRole);
            final CollectionPersister persister = persisterFactory.createCollectionPersister(model, accessStrategy, modelCreationContext);
            this.collectionPersisterMap.put(model.getRole(), persister);
            final Type indexType = persister.getIndexType();
            if (indexType instanceof EntityType) {
                final String entityName = ((EntityType)indexType).getAssociatedEntityName();
                Set<String> roles = this.collectionRolesByEntityParticipant.get(entityName);
                if (roles == null) {
                    roles = new HashSet<String>();
                    this.collectionRolesByEntityParticipant.put(entityName, roles);
                }
                roles.add(persister.getRole());
            }
            final Type elementType = persister.getElementType();
            if (elementType instanceof EntityType) {
                final String entityName2 = ((EntityType)elementType).getAssociatedEntityName();
                Set<String> roles2 = this.collectionRolesByEntityParticipant.get(entityName2);
                if (roles2 == null) {
                    roles2 = new HashSet<String>();
                    this.collectionRolesByEntityParticipant.put(entityName2, roles2);
                }
                roles2.add(persister.getRole());
            }
        }
    }
    
    private static void registerEntityNameResolvers(final EntityPersister persister, final Set<EntityNameResolver> entityNameResolvers) {
        if (persister.getRepresentationStrategy() == null) {
            return;
        }
        registerEntityNameResolvers(persister.getRepresentationStrategy(), entityNameResolvers);
    }
    
    private static void registerEntityNameResolvers(final EntityRepresentationStrategy representationStrategy, final Set<EntityNameResolver> entityNameResolvers) {
        Objects.requireNonNull(entityNameResolvers);
        representationStrategy.visitEntityNameResolvers(entityNameResolvers::add);
    }
    
    @Override
    public Collection<EntityNameResolver> getEntityNameResolvers() {
        return this.entityNameResolvers;
    }
    
    @Override
    public TypeConfiguration getTypeConfiguration() {
        return this.jpaMetamodel.getTypeConfiguration();
    }
    
    @Override
    public MappingMetamodel getMappingMetamodel() {
        return this;
    }
    
    @Override
    public ServiceRegistry getServiceRegistry() {
        return this.jpaMetamodel.getServiceRegistry();
    }
    
    @Override
    public void forEachEntityDescriptor(final Consumer<EntityPersister> action) {
        for (final EntityPersister value : this.entityPersisterMap.values()) {
            action.accept(value);
        }
    }
    
    @Override
    public Stream<EntityPersister> streamEntityDescriptors() {
        return Arrays.stream(this.entityPersisterMap.values());
    }
    
    @Override
    public EntityPersister getEntityDescriptor(final String entityName) {
        final EntityPersister entityPersister = this.entityPersisterMap.get(entityName);
        if (entityPersister == null) {
            throw new UnknownEntityTypeException("Unable to locate persister: " + entityName);
        }
        return entityPersister;
    }
    
    @Override
    public EntityPersister getEntityDescriptor(final NavigableRole name) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public EmbeddableValuedModelPart getEmbeddableValuedModelPart(final NavigableRole role) {
        final EmbeddableValuedModelPart embeddableMappingType = this.embeddableValuedModelPart.get(role);
        if (embeddableMappingType == null) {
            throw new IllegalArgumentException("Unable to locate EmbeddableValuedModelPart: " + role);
        }
        return embeddableMappingType;
    }
    
    @Override
    public EntityPersister findEntityDescriptor(final String entityName) {
        return this.entityPersisterMap.get(entityName);
    }
    
    @Override
    public EntityPersister findEntityDescriptor(final Class<?> entityJavaType) {
        return this.findEntityDescriptor(entityJavaType.getName());
    }
    
    @Override
    public boolean isEntityClass(final Class<?> entityJavaType) {
        return this.entityPersisterMap.containsKey(entityJavaType.getName());
    }
    
    @Override
    public EntityPersister getEntityDescriptor(final Class<?> entityJavaType) {
        EntityPersister entityPersister = this.entityPersisterMap.get(entityJavaType.getName());
        if (entityPersister == null) {
            final String mappedEntityName = this.entityProxyInterfaceMap.get(entityJavaType);
            if (mappedEntityName != null) {
                entityPersister = this.entityPersisterMap.get(mappedEntityName);
            }
        }
        if (entityPersister == null) {
            throw new UnknownEntityTypeException("Unable to locate entity descriptor: " + entityJavaType.getName());
        }
        return entityPersister;
    }
    
    @Override
    public EntityPersister locateEntityDescriptor(final Class<?> byClass) {
        EntityPersister entityPersister = this.entityPersisterMap.get(byClass.getName());
        if (entityPersister == null) {
            final String mappedEntityName = this.entityProxyInterfaceMap.get(byClass);
            if (mappedEntityName != null) {
                entityPersister = this.entityPersisterMap.get(mappedEntityName);
            }
        }
        if (entityPersister == null) {
            throw new UnknownEntityTypeException("Unable to locate persister: " + byClass.getName());
        }
        return entityPersister;
    }
    
    @Override
    public <X> EntityDomainType<X> entity(final Class<X> cls) {
        return this.jpaMetamodel.entity(cls);
    }
    
    @Override
    public <X> ManagedDomainType<X> managedType(final Class<X> cls) {
        return this.jpaMetamodel.managedType(cls);
    }
    
    @Override
    public <X> EmbeddableDomainType<X> embeddable(final Class<X> cls) {
        return this.jpaMetamodel.embeddable(cls);
    }
    
    @Override
    public Set<ManagedType<?>> getManagedTypes() {
        return this.jpaMetamodel.getManagedTypes();
    }
    
    @Override
    public Set<ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType<?>> getEntities() {
        return this.jpaMetamodel.getEntities();
    }
    
    @Override
    public Set<EmbeddableType<?>> getEmbeddables() {
        return this.jpaMetamodel.getEmbeddables();
    }
    
    @Override
    public <X> ManagedDomainType<X> managedType(final String typeName) {
        return this.jpaMetamodel.managedType(typeName);
    }
    
    @Override
    public <X> EntityDomainType<X> entity(final String entityName) {
        return this.jpaMetamodel.entity(entityName);
    }
    
    @Override
    public <X> EmbeddableDomainType<X> embeddable(final String embeddableName) {
        return this.jpaMetamodel.embeddable(embeddableName);
    }
    
    @Override
    public <X> EntityDomainType<X> getHqlEntityReference(final String entityName) {
        return this.jpaMetamodel.getHqlEntityReference(entityName);
    }
    
    @Override
    public <X> EntityDomainType<X> resolveHqlEntityReference(final String entityName) {
        return this.jpaMetamodel.resolveHqlEntityReference(entityName);
    }
    
    @Override
    public <X> ManagedDomainType<X> findManagedType(final Class<X> cls) {
        return this.jpaMetamodel.findManagedType(cls);
    }
    
    @Override
    public <X> EntityDomainType<X> findEntityType(final Class<X> cls) {
        return this.jpaMetamodel.findEntityType(cls);
    }
    
    @Override
    public String qualifyImportableName(final String queryName) {
        return this.jpaMetamodel.qualifyImportableName(queryName);
    }
    
    @Override
    public Set<String> getEnumTypesForValue(final String enumValue) {
        return this.jpaMetamodel.getEnumTypesForValue(enumValue);
    }
    
    @Override
    public JavaType<?> getJavaConstantType(final String className, final String fieldName) {
        return this.jpaMetamodel.getJavaConstantType(className, fieldName);
    }
    
    @Override
    public <T> T getJavaConstant(final String className, final String fieldName) {
        return this.jpaMetamodel.getJavaConstant(className, fieldName);
    }
    
    @Override
    public EnumJavaType<?> getEnumType(final String className) {
        return this.jpaMetamodel.getEnumType(className);
    }
    
    @Override
    public <E extends Enum<E>> E enumValue(final EnumJavaType<E> enumType, final String enumValueName) {
        return this.jpaMetamodel.enumValue(enumType, enumValueName);
    }
    
    @Override
    public String[] getImplementors(final String className) throws MappingException {
        String[] implementors = this.implementorsCache.get(className);
        if (implementors != null) {
            return Arrays.copyOf(implementors, implementors.length);
        }
        try {
            final Class<?> clazz = this.jpaMetamodel.getServiceRegistry().requireService(ClassLoaderService.class).classForName(className);
            implementors = this.doGetImplementors(clazz);
            if (implementors.length > 0) {
                this.implementorsCache.putIfAbsent(className, implementors);
                return Arrays.copyOf(implementors, implementors.length);
            }
            return MappingMetamodelImpl.EMPTY_IMPLEMENTORS;
        }
        catch (final ClassLoadingException e) {
            return new String[] { className };
        }
    }
    
    @Override
    public Map<String, EntityPersister> entityPersisters() {
        return this.entityPersisterMap.convertToMap();
    }
    
    @Override
    public CollectionPersister collectionPersister(final String role) {
        final CollectionPersister persister = this.collectionPersisterMap.get(role);
        if (persister == null) {
            throw new MappingException("Could not locate CollectionPersister for role : " + role);
        }
        return persister;
    }
    
    @Override
    public Map<String, CollectionPersister> collectionPersisters() {
        return this.collectionPersisterMap;
    }
    
    @Override
    public EntityPersister entityPersister(final Class<?> entityClass) {
        return this.getEntityDescriptor(entityClass.getName());
    }
    
    @Override
    public EntityPersister entityPersister(final String entityName) throws MappingException {
        final EntityPersister result = this.entityPersisterMap.get(entityName);
        if (result == null) {
            throw new MappingException("Unknown entity: " + entityName);
        }
        return result;
    }
    
    @Override
    public EntityPersister locateEntityPersister(final String byName) {
        final EntityPersister entityPersister = this.entityPersisterMap.get(byName);
        if (entityPersister == null) {
            throw new UnknownEntityTypeException("Unable to locate persister: " + byName);
        }
        return entityPersister;
    }
    
    @Override
    public String getImportedName(final String name) {
        final String qualifiedName = this.jpaMetamodel.qualifyImportableName(name);
        return (qualifiedName == null) ? name : qualifiedName;
    }
    
    @Override
    public void forEachCollectionDescriptor(final Consumer<CollectionPersister> action) {
        this.collectionPersisterMap.values().forEach(action);
    }
    
    @Override
    public Stream<CollectionPersister> streamCollectionDescriptors() {
        return this.collectionPersisterMap.values().stream();
    }
    
    @Override
    public CollectionPersister getCollectionDescriptor(final String role) {
        final CollectionPersister collectionPersister = this.collectionPersisterMap.get(role);
        if (collectionPersister == null) {
            throw new IllegalArgumentException("Unable to locate persister: " + role);
        }
        return collectionPersister;
    }
    
    @Override
    public CollectionPersister getCollectionDescriptor(final NavigableRole role) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public CollectionPersister findCollectionDescriptor(final NavigableRole role) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public CollectionPersister findCollectionDescriptor(final String role) {
        return this.collectionPersisterMap.get(role);
    }
    
    @Override
    public Set<String> getCollectionRolesByEntityParticipant(final String entityName) {
        return this.collectionRolesByEntityParticipant.get(entityName);
    }
    
    @Override
    public String[] getAllEntityNames() {
        return this.entityPersisterMap.keys();
    }
    
    @Override
    public String[] getAllCollectionRoles() {
        return ArrayHelper.toStringArray(this.collectionPersisterMap.keySet());
    }
    
    @Override
    public <T> void addNamedEntityGraph(final String graphName, final RootGraphImplementor<T> entityGraph) {
        this.jpaMetamodel.addNamedEntityGraph(graphName, entityGraph);
    }
    
    @Override
    public <T> RootGraphImplementor<T> findEntityGraphByName(final String name) {
        return this.jpaMetamodel.findEntityGraphByName(name);
    }
    
    @Override
    public <T> List<RootGraphImplementor<? super T>> findEntityGraphsByJavaType(final Class<T> entityClass) {
        return this.jpaMetamodel.findEntityGraphsByJavaType(entityClass);
    }
    
    @Override
    public JpaCompliance getJpaCompliance() {
        return this.jpaMetamodel.getJpaCompliance();
    }
    
    @Override
    public RootGraph<?> findNamedGraph(final String name) {
        return this.findEntityGraphByName(name);
    }
    
    @Override
    public void forEachNamedGraph(final Consumer<RootGraph<?>> action) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RootGraph<?> defaultGraph(final String entityName) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RootGraph<?> defaultGraph(final Class entityJavaType) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RootGraph<?> defaultGraph(final EntityPersister entityDescriptor) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RootGraph<?> defaultGraph(final EntityDomainType<?> entityDomainType) {
        return null;
    }
    
    @Override
    public List<RootGraph<?>> findRootGraphsForType(final Class baseEntityJavaType) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public List<RootGraph<?>> findRootGraphsForType(final String baseEntityName) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public List<RootGraph<?>> findRootGraphsForType(final EntityPersister baseEntityDescriptor) {
        return null;
    }
    
    @Override
    public void close() {
    }
    
    private String[] doGetImplementors(final Class<?> clazz) throws MappingException {
        final ArrayList<String> results = new ArrayList<String>();
        for (final EntityPersister checkPersister : this.entityPersisters().values()) {
            if (checkPersister instanceof Queryable) {
                final String checkQueryableEntityName = checkPersister.getEntityName();
                final boolean isMappedClass = clazz.getName().equals(checkQueryableEntityName);
                if (checkPersister.isExplicitPolymorphism()) {
                    if (isMappedClass) {
                        return new String[] { clazz.getName() };
                    }
                    continue;
                }
                else if (isMappedClass) {
                    results.add(checkQueryableEntityName);
                }
                else {
                    final Class<?> mappedClass = checkPersister.getMappedClass();
                    if (mappedClass == null || !clazz.isAssignableFrom(mappedClass)) {
                        continue;
                    }
                    boolean assignableSuperclass;
                    if (checkPersister.isInherited()) {
                        final String superTypeName = checkPersister.getSuperMappingType().getEntityName();
                        final Class<?> mappedSuperclass = this.getEntityDescriptor(superTypeName).getMappedClass();
                        assignableSuperclass = clazz.isAssignableFrom(mappedSuperclass);
                    }
                    else {
                        assignableSuperclass = false;
                    }
                    if (assignableSuperclass) {
                        continue;
                    }
                    results.add(checkQueryableEntityName);
                }
            }
        }
        return results.toArray(ArrayHelper.EMPTY_STRING_ARRAY);
    }
    
    @Override
    public MappingModelExpressible<?> resolveMappingExpressible(final SqmExpressible<?> sqmExpressible, final Function<NavigablePath, TableGroup> tableGroupLocator) {
        if (sqmExpressible instanceof SqmPath) {
            final SqmPath<?> sqmPath = (SqmPath)sqmExpressible;
            final DomainType<?> sqmPathType = sqmPath.getResolvedModel().getSqmPathType();
            if (sqmPathType instanceof MappingModelExpressible) {
                return (MappingModelExpressible)sqmPathType;
            }
            final NavigablePath navigablePath = sqmPath.getNavigablePath();
            if (navigablePath.getParent() != null) {
                final TableGroup parentTableGroup = tableGroupLocator.apply(navigablePath.getParent());
                return parentTableGroup.getModelPart().findSubPart(navigablePath.getLocalName(), null);
            }
            return tableGroupLocator.apply(navigablePath.getParent()).getModelPart();
        }
        else {
            if (sqmExpressible instanceof BasicType) {
                return (BasicType)sqmExpressible;
            }
            if (sqmExpressible instanceof BasicDomainType) {
                return this.getTypeConfiguration().getBasicTypeForJavaType(sqmExpressible.getRelationalJavaType().getJavaType());
            }
            if (sqmExpressible instanceof BasicSqmPathSource) {
                return this.resolveMappingExpressible(sqmExpressible.getSqmType(), tableGroupLocator);
            }
            if (sqmExpressible instanceof SqmFieldLiteral) {
                return this.getTypeConfiguration().getBasicTypeForJavaType(((SqmFieldLiteral)sqmExpressible).getJavaType());
            }
            if (sqmExpressible instanceof CompositeSqmPathSource) {
                throw new UnsupportedOperationException("Resolution of embedded-valued SqmExpressible nodes not yet implemented");
            }
            if (sqmExpressible instanceof AnonymousTupleSqmPathSource) {
                return this.resolveMappingExpressible(((AnonymousTupleSqmPathSource)sqmExpressible).getSqmPathType(), tableGroupLocator);
            }
            if (sqmExpressible instanceof EmbeddableTypeImpl) {
                return (MappingModelExpressible)sqmExpressible;
            }
            if (sqmExpressible instanceof EntityDomainType) {
                return this.getEntityDescriptor(((EntityDomainType)sqmExpressible).getHibernateEntityName());
            }
            if (!(sqmExpressible instanceof TupleType)) {
                return null;
            }
            final MappingModelExpressible<?> mappingModelExpressible = this.tupleTypeCache.get(sqmExpressible);
            if (mappingModelExpressible != null) {
                return mappingModelExpressible;
            }
            final TupleType<?> tupleType = (TupleType)sqmExpressible;
            final MappingModelExpressible<?>[] components = new MappingModelExpressible[tupleType.componentCount()];
            for (int i = 0; i < components.length; ++i) {
                components[i] = this.resolveMappingExpressible(tupleType.get(i), tableGroupLocator);
            }
            final MappingModelExpressible<?> createdMappingModelExpressible = new TupleMappingModelExpressible(components);
            final MappingModelExpressible<?> existingMappingModelExpressible = this.tupleTypeCache.putIfAbsent(tupleType, createdMappingModelExpressible);
            return (existingMappingModelExpressible == null) ? createdMappingModelExpressible : existingMappingModelExpressible;
        }
    }
    
    @Override
    public <T> BindableType<T> resolveQueryParameterType(final Class<T> javaClass) {
        final BasicType<T> basicType = this.getTypeConfiguration().getBasicTypeForJavaType(javaClass);
        if (basicType != null || javaClass.isEnum()) {
            return basicType;
        }
        final ManagedDomainType<T> managedType = this.jpaMetamodel.findManagedType(javaClass);
        if (managedType != null) {
            return managedType;
        }
        final JavaTypeRegistry javaTypeRegistry = this.getTypeConfiguration().getJavaTypeRegistry();
        final JavaType<T> javaType = javaTypeRegistry.findDescriptor(javaClass);
        if (javaType != null) {
            final JdbcType recommendedJdbcType = javaType.getRecommendedJdbcType(this.getTypeConfiguration().getCurrentBaseSqlTypeIndicators());
            if (recommendedJdbcType != null) {
                return this.getTypeConfiguration().getBasicTypeRegistry().resolve(javaType, recommendedJdbcType);
            }
        }
        if (javaClass.isArray() && javaTypeRegistry.findDescriptor(javaClass.getComponentType()) != null) {
            final JavaType<T> resolvedJavaType = javaTypeRegistry.resolveDescriptor(javaClass);
            final JdbcType recommendedJdbcType2 = resolvedJavaType.getRecommendedJdbcType(this.getTypeConfiguration().getCurrentBaseSqlTypeIndicators());
            if (recommendedJdbcType2 != null) {
                return this.getTypeConfiguration().getBasicTypeRegistry().resolve(resolvedJavaType, recommendedJdbcType2);
            }
        }
        return null;
    }
    
    static {
        log = HEMLogging.messageLogger(MappingMetamodelImpl.class);
        EMPTY_IMPLEMENTORS = ArrayHelper.EMPTY_STRING_ARRAY;
    }
}
