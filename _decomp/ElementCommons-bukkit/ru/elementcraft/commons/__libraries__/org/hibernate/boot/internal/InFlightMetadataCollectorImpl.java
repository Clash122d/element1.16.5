// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedTableName;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.LocalMetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import java.util.Locale;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ExportableProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.IdentifierCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.RootClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.CacheRegionDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitForeignKeyNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ForeignKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.cfg.RecoverableException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapsId;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Imported;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Embeddable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.DenormalizedTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterAutoApplyHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.RegisteredConversion;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal.ClassBasedConverterDescriptor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Parameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CollectionTypeRegistration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.DuplicateMappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.SessionFactoryBuilder;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedObjectRepository;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.AuxiliaryDatabaseObject;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeDefinitionRegistryStandardImpl;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.NaturalIdUniqueKeyBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.OptionalDeterminationSecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.ImplicitColumnNamingSecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.QuerySecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.SecondaryTableFromAnnotationSecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.SecondaryTableSecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.ImplicitToOneJoinTableSecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.CreateKeySecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.FkSecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.AggregateComponentSecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.SetBasicValueTypeSecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.IdGeneratorResolverSecondPass;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.AnnotatedClassType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.IdentifierGeneratorDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.FetchProfile;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.NamedEntityGraphDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedResultSetMappingDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedProcedureCallDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedNativeQueryDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedHqlQueryDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeDefinitionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.FilterDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal.AttributeConverterManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;

public class InFlightMetadataCollectorImpl implements InFlightMetadataCollector, ConverterRegistry
{
    private static final CoreMessageLogger log;
    private final BootstrapContext bootstrapContext;
    private final MetadataBuildingOptions options;
    private final AttributeConverterManager attributeConverterManager;
    private final UUID uuid;
    private final Map<String, PersistentClass> entityBindingMap;
    private final List<Component> composites;
    private final Map<Class<?>, Component> genericComponentsMap;
    private final Map<XClass, List<XClass>> embeddableSubtypes;
    private final Map<Class<?>, DiscriminatorType<?>> embeddableDiscriminatorTypesMap;
    private final Map<String, Collection> collectionBindingMap;
    private final Map<String, FilterDefinition> filterDefinitionMap;
    private final Map<String, String> imports;
    private final TypeDefinitionRegistry typeDefRegistry;
    private Database database;
    private final Map<String, NamedHqlQueryDefinition> namedQueryMap;
    private final Map<String, NamedNativeQueryDefinition> namedNativeQueryMap;
    private final Map<String, NamedProcedureCallDefinition> namedProcedureCallMap;
    private final Map<String, NamedResultSetMappingDescriptor> sqlResultSetMappingMap;
    private final Map<String, NamedEntityGraphDefinition> namedEntityGraphMap;
    private final Map<String, FetchProfile> fetchProfileMap;
    private final Map<String, IdentifierGeneratorDefinition> idGeneratorDefinitionMap;
    private Map<String, SqmFunctionDescriptor> sqlFunctionMap;
    private final Set<String> defaultIdentifierGeneratorNames;
    private final Set<String> defaultNamedQueryNames;
    private final Set<String> defaultNamedNativeQueryNames;
    private final Set<String> defaultSqlResultSetMappingNames;
    private final Set<String> defaultNamedProcedureNames;
    private Map<Class<?>, MappedSuperclass> mappedSuperClasses;
    private Map<XClass, Map<String, PropertyData>> propertiesAnnotatedWithMapsId;
    private Map<XClass, Map<String, PropertyData>> propertiesAnnotatedWithIdAndToOne;
    private Map<String, String> mappedByResolver;
    private Map<String, String> propertyRefResolver;
    private Set<DelayedPropertyReferenceHandler> delayedPropertyReferenceHandlers;
    private List<Function<MetadataBuildingContext, Boolean>> valueResolvers;
    private Map<Class<?>, Class<? extends EmbeddableInstantiator>> registeredInstantiators;
    private Map<Class<?>, Class<? extends CompositeUserType<?>>> registeredCompositeUserTypes;
    private Map<Class<?>, Class<? extends UserType<?>>> registeredUserTypes;
    private Map<CollectionClassification, CollectionTypeRegistrationDescriptor> collectionTypeRegistrations;
    private final Map<Identifier, Identifier> logicalToPhysicalTableNameMap;
    private final Map<Identifier, Identifier> physicalToLogicalTableNameMap;
    private Map<Table, TableColumnNameBinding> columnNameBindingByTableMap;
    private final Map<String, AnnotatedClassType> annotatedClassTypeMap;
    private final Map<String, EntityTableXrefImpl> entityTableXrefMap;
    private ArrayList<IdGeneratorResolverSecondPass> idGeneratorResolverSecondPassList;
    private ArrayList<SetBasicValueTypeSecondPass> setBasicValueTypeSecondPassList;
    private ArrayList<AggregateComponentSecondPass> aggregateComponentSecondPassList;
    private ArrayList<FkSecondPass> fkSecondPassList;
    private ArrayList<CreateKeySecondPass> createKeySecondPassList;
    private ArrayList<ImplicitToOneJoinTableSecondPass> toOneJoinTableSecondPassList;
    private ArrayList<SecondaryTableSecondPass> secondaryTableSecondPassList;
    private ArrayList<SecondaryTableFromAnnotationSecondPass> secondaryTableFromAnnotationSecondPassesList;
    private ArrayList<QuerySecondPass> querySecondPassList;
    private ArrayList<ImplicitColumnNamingSecondPass> implicitColumnNamingSecondPassList;
    private ArrayList<SecondPass> generalSecondPassList;
    private ArrayList<OptionalDeterminationSecondPass> optionalDeterminationSecondPassList;
    private boolean inSecondPass;
    private Map<String, NaturalIdUniqueKeyBinder> naturalIdUniqueKeyBinderMap;
    
    public InFlightMetadataCollectorImpl(final BootstrapContext bootstrapContext, final MetadataBuildingOptions options) {
        this.attributeConverterManager = new AttributeConverterManager();
        this.entityBindingMap = new HashMap<String, PersistentClass>();
        this.composites = new ArrayList<Component>();
        this.genericComponentsMap = new HashMap<Class<?>, Component>();
        this.embeddableSubtypes = new HashMap<XClass, List<XClass>>();
        this.embeddableDiscriminatorTypesMap = new HashMap<Class<?>, DiscriminatorType<?>>();
        this.collectionBindingMap = new HashMap<String, Collection>();
        this.filterDefinitionMap = new HashMap<String, FilterDefinition>();
        this.imports = new HashMap<String, String>();
        this.typeDefRegistry = new TypeDefinitionRegistryStandardImpl();
        this.namedQueryMap = new HashMap<String, NamedHqlQueryDefinition>();
        this.namedNativeQueryMap = new HashMap<String, NamedNativeQueryDefinition>();
        this.namedProcedureCallMap = new HashMap<String, NamedProcedureCallDefinition>();
        this.sqlResultSetMappingMap = new HashMap<String, NamedResultSetMappingDescriptor>();
        this.namedEntityGraphMap = new HashMap<String, NamedEntityGraphDefinition>();
        this.fetchProfileMap = new HashMap<String, FetchProfile>();
        this.idGeneratorDefinitionMap = new HashMap<String, IdentifierGeneratorDefinition>();
        this.defaultIdentifierGeneratorNames = new HashSet<String>();
        this.defaultNamedQueryNames = new HashSet<String>();
        this.defaultNamedNativeQueryNames = new HashSet<String>();
        this.defaultSqlResultSetMappingNames = new HashSet<String>();
        this.defaultNamedProcedureNames = new HashSet<String>();
        this.logicalToPhysicalTableNameMap = new HashMap<Identifier, Identifier>();
        this.physicalToLogicalTableNameMap = new HashMap<Identifier, Identifier>();
        this.annotatedClassTypeMap = new HashMap<String, AnnotatedClassType>();
        this.entityTableXrefMap = new HashMap<String, EntityTableXrefImpl>();
        this.inSecondPass = false;
        this.bootstrapContext = bootstrapContext;
        this.uuid = UUID.randomUUID();
        this.options = options;
        for (final Map.Entry<String, SqmFunctionDescriptor> sqlFunctionEntry : bootstrapContext.getSqlFunctions().entrySet()) {
            if (this.sqlFunctionMap == null) {
                this.sqlFunctionMap = new ConcurrentHashMap<String, SqmFunctionDescriptor>(16, 0.75f, 1);
            }
            this.sqlFunctionMap.put(sqlFunctionEntry.getKey(), sqlFunctionEntry.getValue());
        }
        final java.util.Collection<AuxiliaryDatabaseObject> auxiliaryDatabaseObjectList = bootstrapContext.getAuxiliaryDatabaseObjectList();
        final Database database = this.getDatabase();
        Objects.requireNonNull(database);
        auxiliaryDatabaseObjectList.forEach(database::addAuxiliaryDatabaseObject);
    }
    
    @Override
    public UUID getUUID() {
        return null;
    }
    
    @Override
    public MetadataBuildingOptions getMetadataBuildingOptions() {
        return this.options;
    }
    
    @Override
    public BootstrapContext getBootstrapContext() {
        return this.bootstrapContext;
    }
    
    @Override
    public TypeConfiguration getTypeConfiguration() {
        return this.bootstrapContext.getTypeConfiguration();
    }
    
    @Override
    public SqmFunctionRegistry getFunctionRegistry() {
        return this.bootstrapContext.getFunctionRegistry();
    }
    
    @Override
    public Database getDatabase() {
        if (this.database == null) {
            this.database = new Database(this.options);
        }
        return this.database;
    }
    
    @Override
    public NamedObjectRepository buildNamedQueryRepository(final SessionFactoryImplementor sessionFactory) {
        throw new UnsupportedOperationException("#buildNamedQueryRepository should not be called on InFlightMetadataCollector");
    }
    
    @Override
    public Map<String, SqmFunctionDescriptor> getSqlFunctionMap() {
        return this.sqlFunctionMap;
    }
    
    @Override
    public Set<String> getContributors() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void orderColumns(final boolean forceOrdering) {
    }
    
    @Override
    public void validate() throws MappingException {
    }
    
    @Override
    public Set<MappedSuperclass> getMappedSuperclassMappingsCopy() {
        return new HashSet<MappedSuperclass>(this.mappedSuperClasses.values());
    }
    
    @Override
    public void initSessionFactory(final SessionFactoryImplementor sessionFactory) {
        throw new UnsupportedOperationException("You should not be building a SessionFactory from an in-flight metadata collector; and of course we should better segment this in the API :)");
    }
    
    @Override
    public void registerComponent(final Component component) {
        this.composites.add(component);
    }
    
    @Override
    public void visitRegisteredComponents(final Consumer<Component> consumer) {
        this.composites.forEach(consumer);
    }
    
    @Override
    public void registerGenericComponent(final Component component) {
        this.genericComponentsMap.put(component.getComponentClass(), component);
    }
    
    @Override
    public Component getGenericComponent(final Class<?> componentClass) {
        return this.genericComponentsMap.get(componentClass);
    }
    
    @Override
    public void registerEmbeddableSubclass(final XClass superclass, final XClass subclass) {
        this.embeddableSubtypes.computeIfAbsent(superclass, c -> new ArrayList()).add(subclass);
    }
    
    @Override
    public List<XClass> getEmbeddableSubclasses(final XClass superclass) {
        final List<XClass> subclasses = this.embeddableSubtypes.get(superclass);
        return (subclasses != null) ? subclasses : List.of();
    }
    
    @Override
    public DiscriminatorType<?> resolveEmbeddableDiscriminatorType(final Class<?> embeddableClass, final Supplier<DiscriminatorType<?>> supplier) {
        return this.embeddableDiscriminatorTypesMap.computeIfAbsent(embeddableClass, k -> supplier.get());
    }
    
    @Override
    public SessionFactoryBuilder getSessionFactoryBuilder() {
        throw new UnsupportedOperationException("You should not be building a SessionFactory from an in-flight metadata collector; and of course we should better segment this in the API :)");
    }
    
    @Override
    public SessionFactory buildSessionFactory() {
        throw new UnsupportedOperationException("You should not be building a SessionFactory from an in-flight metadata collector; and of course we should better segment this in the API :)");
    }
    
    @Override
    public java.util.Collection<PersistentClass> getEntityBindings() {
        return this.entityBindingMap.values();
    }
    
    @Override
    public Map<String, PersistentClass> getEntityBindingMap() {
        return this.entityBindingMap;
    }
    
    @Override
    public PersistentClass getEntityBinding(final String entityName) {
        return this.entityBindingMap.get(entityName);
    }
    
    @Override
    public void addEntityBinding(final PersistentClass persistentClass) throws DuplicateMappingException {
        final String entityName = persistentClass.getEntityName();
        final String jpaEntityName = persistentClass.getJpaEntityName();
        if (this.entityBindingMap.containsKey(entityName)) {
            throw new DuplicateMappingException(DuplicateMappingException.Type.ENTITY, entityName);
        }
        final PersistentClass matchingPersistentClass = this.entityBindingMap.values().stream().filter(existingPersistentClass -> existingPersistentClass.getJpaEntityName().equals(jpaEntityName)).findFirst().orElse(null);
        if (matchingPersistentClass != null) {
            throw new DuplicateMappingException(String.format("Entity classes [%s] and [%s] share the entity name '%s' (entity names must be distinct)", matchingPersistentClass.getClassName(), persistentClass.getClassName(), jpaEntityName), DuplicateMappingException.Type.ENTITY, jpaEntityName);
        }
        this.entityBindingMap.put(entityName, persistentClass);
    }
    
    @Override
    public java.util.Collection<Collection> getCollectionBindings() {
        return this.collectionBindingMap.values();
    }
    
    @Override
    public Collection getCollectionBinding(final String role) {
        return this.collectionBindingMap.get(role);
    }
    
    @Override
    public void addCollectionBinding(final Collection collection) throws DuplicateMappingException {
        final String collectionRole = collection.getRole();
        if (this.collectionBindingMap.containsKey(collectionRole)) {
            throw new DuplicateMappingException(DuplicateMappingException.Type.COLLECTION, collectionRole);
        }
        this.collectionBindingMap.put(collectionRole, collection);
    }
    
    @Override
    public TypeDefinitionRegistry getTypeDefinitionRegistry() {
        return this.typeDefRegistry;
    }
    
    @Override
    public TypeDefinition getTypeDefinition(final String registrationKey) {
        return this.typeDefRegistry.resolve(registrationKey);
    }
    
    @Override
    public void addTypeDefinition(final TypeDefinition typeDefinition) {
        this.typeDefRegistry.register(typeDefinition);
    }
    
    @Override
    public void registerValueMappingResolver(final Function<MetadataBuildingContext, Boolean> resolver) {
        if (this.valueResolvers == null) {
            this.valueResolvers = new ArrayList<Function<MetadataBuildingContext, Boolean>>();
        }
        this.valueResolvers.add(resolver);
    }
    
    @Override
    public void addJavaTypeRegistration(final Class<?> javaType, final JavaType<?> jtd) {
        this.getTypeConfiguration().getJavaTypeRegistry().addBaselineDescriptor(javaType, jtd);
    }
    
    @Override
    public void addJdbcTypeRegistration(final int typeCode, final JdbcType jdbcType) {
        this.getTypeConfiguration().getJdbcTypeRegistry().addDescriptor(typeCode, jdbcType);
    }
    
    @Override
    public void registerEmbeddableInstantiator(final Class<?> embeddableType, final Class<? extends EmbeddableInstantiator> instantiator) {
        if (this.registeredInstantiators == null) {
            this.registeredInstantiators = new HashMap<Class<?>, Class<? extends EmbeddableInstantiator>>();
        }
        this.registeredInstantiators.put(embeddableType, instantiator);
    }
    
    @Override
    public Class<? extends EmbeddableInstantiator> findRegisteredEmbeddableInstantiator(final Class<?> embeddableType) {
        if (this.registeredInstantiators == null) {
            return null;
        }
        return this.registeredInstantiators.get(embeddableType);
    }
    
    @Override
    public void registerCompositeUserType(final Class<?> embeddableType, final Class<? extends CompositeUserType<?>> userType) {
        if (this.registeredCompositeUserTypes == null) {
            this.registeredCompositeUserTypes = new HashMap<Class<?>, Class<? extends CompositeUserType<?>>>();
        }
        this.registeredCompositeUserTypes.put(embeddableType, userType);
    }
    
    @Override
    public Class<? extends CompositeUserType<?>> findRegisteredCompositeUserType(final Class<?> embeddableType) {
        if (this.registeredCompositeUserTypes == null) {
            return null;
        }
        return this.registeredCompositeUserTypes.get(embeddableType);
    }
    
    @Override
    public void registerUserType(final Class<?> basicType, final Class<? extends UserType<?>> userType) {
        if (this.registeredUserTypes == null) {
            this.registeredUserTypes = new HashMap<Class<?>, Class<? extends UserType<?>>>();
        }
        this.registeredUserTypes.put(basicType, userType);
    }
    
    @Override
    public Class<? extends UserType<?>> findRegisteredUserType(final Class<?> basicType) {
        if (this.registeredUserTypes == null) {
            return null;
        }
        return this.registeredUserTypes.get(basicType);
    }
    
    @Override
    public void addCollectionTypeRegistration(final CollectionTypeRegistration registrationAnnotation) {
        this.addCollectionTypeRegistration(registrationAnnotation.classification(), this.toDescriptor(registrationAnnotation));
    }
    
    @Override
    public void addCollectionTypeRegistration(final CollectionClassification classification, final CollectionTypeRegistrationDescriptor descriptor) {
        if (this.collectionTypeRegistrations == null) {
            this.collectionTypeRegistrations = new HashMap<CollectionClassification, CollectionTypeRegistrationDescriptor>();
        }
        this.collectionTypeRegistrations.put(classification, descriptor);
    }
    
    @Override
    public CollectionTypeRegistrationDescriptor findCollectionTypeRegistration(final CollectionClassification classification) {
        if (this.collectionTypeRegistrations == null) {
            return null;
        }
        return this.collectionTypeRegistrations.get(classification);
    }
    
    private CollectionTypeRegistrationDescriptor toDescriptor(final CollectionTypeRegistration registrationAnnotation) {
        Map<String, String> parameters;
        if (registrationAnnotation.parameters().length > 0) {
            parameters = new HashMap<String, String>();
            for (final Parameter parameter : registrationAnnotation.parameters()) {
                parameters.put(parameter.name(), parameter.value());
            }
        }
        else {
            parameters = null;
        }
        return new CollectionTypeRegistrationDescriptor(registrationAnnotation.type(), parameters);
    }
    
    @Override
    public ConverterRegistry getConverterRegistry() {
        return this;
    }
    
    public AttributeConverterManager getAttributeConverterManager() {
        return this.attributeConverterManager;
    }
    
    @Override
    public void addAttributeConverter(final Class<? extends AttributeConverter<?, ?>> converterClass) {
        this.attributeConverterManager.addConverter(new ClassBasedConverterDescriptor(converterClass, this.getBootstrapContext().getClassmateContext()));
    }
    
    @Override
    public void addOverridableConverter(final Class<? extends AttributeConverter<?, ?>> converterClass) {
        this.attributeConverterManager.addConverter(new ClassBasedConverterDescriptor(converterClass, this.getBootstrapContext().getClassmateContext()) {
            @Override
            public boolean overrideable() {
                return true;
            }
        });
    }
    
    @Override
    public void addAttributeConverter(final ConverterDescriptor descriptor) {
        this.attributeConverterManager.addConverter(descriptor);
    }
    
    @Override
    public void addRegisteredConversion(final RegisteredConversion conversion) {
        this.attributeConverterManager.addRegistration(conversion, this.bootstrapContext);
    }
    
    @Override
    public ConverterAutoApplyHandler getAttributeConverterAutoApplyHandler() {
        return this.attributeConverterManager;
    }
    
    @Override
    public Map<String, FilterDefinition> getFilterDefinitions() {
        return this.filterDefinitionMap;
    }
    
    @Override
    public FilterDefinition getFilterDefinition(final String name) {
        return this.filterDefinitionMap.get(name);
    }
    
    @Override
    public void addFilterDefinition(final FilterDefinition filterDefinition) {
        if (filterDefinition == null || filterDefinition.getFilterName() == null) {
            throw new IllegalArgumentException("Filter definition object or name is null: " + filterDefinition);
        }
        this.filterDefinitionMap.put(filterDefinition.getFilterName(), filterDefinition);
    }
    
    @Override
    public java.util.Collection<FetchProfile> getFetchProfiles() {
        return this.fetchProfileMap.values();
    }
    
    @Override
    public FetchProfile getFetchProfile(final String name) {
        return this.fetchProfileMap.get(name);
    }
    
    @Override
    public void addFetchProfile(final FetchProfile profile) {
        if (profile == null || profile.getName() == null) {
            throw new IllegalArgumentException("Fetch profile object or name is null: " + profile);
        }
        final FetchProfile old = this.fetchProfileMap.put(profile.getName(), profile);
        if (old != null) {
            InFlightMetadataCollectorImpl.log.warn("Duplicated fetch profile with same name [" + profile.getName() + "] found.");
        }
    }
    
    @Override
    public IdentifierGeneratorDefinition getIdentifierGenerator(final String name) {
        if (name == null) {
            throw new IllegalArgumentException("null is not a valid generator name");
        }
        return this.idGeneratorDefinitionMap.get(name);
    }
    
    @Override
    public java.util.Collection<Table> collectTableMappings() {
        final ArrayList<Table> tables = new ArrayList<Table>();
        for (final Namespace namespace : this.getDatabase().getNamespaces()) {
            tables.addAll(namespace.getTables());
        }
        return tables;
    }
    
    @Override
    public void addIdentifierGenerator(final IdentifierGeneratorDefinition generator) {
        if (generator == null || generator.getName() == null) {
            throw new IllegalArgumentException("ID generator object or name is null.");
        }
        if (this.defaultIdentifierGeneratorNames.contains(generator.getName())) {
            return;
        }
        final IdentifierGeneratorDefinition old = this.idGeneratorDefinitionMap.put(generator.getName(), generator);
        if (old != null && !old.equals(generator)) {
            if (this.bootstrapContext.getJpaCompliance().isGlobalGeneratorScopeEnabled()) {
                throw new IllegalArgumentException("Duplicate generator name " + old.getName() + "; you will likely want to set the property hibernate.jpa.compliance.global_id_generators to false ");
            }
            InFlightMetadataCollectorImpl.log.duplicateGeneratorName(old.getName());
        }
    }
    
    @Override
    public void addDefaultIdentifierGenerator(final IdentifierGeneratorDefinition generator) {
        this.addIdentifierGenerator(generator);
        this.defaultIdentifierGeneratorNames.add(generator.getName());
    }
    
    @Override
    public NamedEntityGraphDefinition getNamedEntityGraph(final String name) {
        return this.namedEntityGraphMap.get(name);
    }
    
    @Override
    public Map<String, NamedEntityGraphDefinition> getNamedEntityGraphs() {
        return this.namedEntityGraphMap;
    }
    
    @Override
    public void addNamedEntityGraph(final NamedEntityGraphDefinition definition) {
        final String name = definition.getRegisteredName();
        final NamedEntityGraphDefinition previous = this.namedEntityGraphMap.put(name, definition);
        if (previous != null) {
            throw new DuplicateMappingException(DuplicateMappingException.Type.NAMED_ENTITY_GRAPH, name);
        }
    }
    
    @Override
    public NamedHqlQueryDefinition getNamedHqlQueryMapping(final String name) {
        if (name == null) {
            throw new IllegalArgumentException("null is not a valid query name");
        }
        return this.namedQueryMap.get(name);
    }
    
    @Override
    public void visitNamedHqlQueryDefinitions(final Consumer<NamedHqlQueryDefinition> definitionConsumer) {
        this.namedQueryMap.values().forEach(definitionConsumer);
    }
    
    @Override
    public void addNamedQuery(final NamedHqlQueryDefinition def) {
        if (def == null) {
            throw new IllegalArgumentException("Named query definition is null");
        }
        if (def.getRegistrationName() == null) {
            throw new IllegalArgumentException("Named query definition name is null: " + def.getHqlString());
        }
        if (this.defaultNamedQueryNames.contains(def.getRegistrationName())) {
            return;
        }
        this.applyNamedQuery(def.getRegistrationName(), def);
    }
    
    private void applyNamedQuery(final String name, final NamedHqlQueryDefinition query) {
        this.checkQueryName(name);
        this.namedQueryMap.put(name.intern(), query);
    }
    
    private void checkQueryName(final String name) throws DuplicateMappingException {
        if (this.namedQueryMap.containsKey(name) || this.namedNativeQueryMap.containsKey(name)) {
            throw new DuplicateMappingException(DuplicateMappingException.Type.QUERY, name);
        }
    }
    
    @Override
    public void addDefaultQuery(final NamedHqlQueryDefinition queryDefinition) {
        this.applyNamedQuery(queryDefinition.getRegistrationName(), queryDefinition);
        this.defaultNamedQueryNames.add(queryDefinition.getRegistrationName());
    }
    
    @Override
    public NamedNativeQueryDefinition getNamedNativeQueryMapping(final String name) {
        return this.namedNativeQueryMap.get(name);
    }
    
    @Override
    public void visitNamedNativeQueryDefinitions(final Consumer<NamedNativeQueryDefinition> definitionConsumer) {
        this.namedNativeQueryMap.values().forEach(definitionConsumer);
    }
    
    @Override
    public void addNamedNativeQuery(final NamedNativeQueryDefinition def) {
        if (def == null) {
            throw new IllegalArgumentException("Named native query definition object is null");
        }
        if (def.getRegistrationName() == null) {
            throw new IllegalArgumentException("Named native query definition name is null: " + def.getSqlQueryString());
        }
        if (this.defaultNamedNativeQueryNames.contains(def.getRegistrationName())) {
            return;
        }
        this.applyNamedNativeQuery(def.getRegistrationName(), def);
    }
    
    private void applyNamedNativeQuery(final String name, final NamedNativeQueryDefinition query) {
        this.checkQueryName(name);
        this.namedNativeQueryMap.put(name.intern(), query);
    }
    
    @Override
    public void addDefaultNamedNativeQuery(final NamedNativeQueryDefinition query) {
        this.applyNamedNativeQuery(query.getRegistrationName(), query);
        this.defaultNamedNativeQueryNames.add(query.getRegistrationName());
    }
    
    @Override
    public NamedProcedureCallDefinition getNamedProcedureCallMapping(final String name) {
        return this.namedProcedureCallMap.get(name);
    }
    
    @Override
    public void visitNamedProcedureCallDefinition(final Consumer<NamedProcedureCallDefinition> definitionConsumer) {
        this.namedProcedureCallMap.values().forEach(definitionConsumer);
    }
    
    @Override
    public void addNamedProcedureCallDefinition(final NamedProcedureCallDefinition definition) {
        if (definition == null) {
            throw new IllegalArgumentException("Named query definition is null");
        }
        final String name = definition.getRegistrationName();
        if (this.defaultNamedProcedureNames.contains(name)) {
            return;
        }
        final NamedProcedureCallDefinition previous = this.namedProcedureCallMap.put(name, definition);
        if (previous != null) {
            throw new DuplicateMappingException(DuplicateMappingException.Type.PROCEDURE, name);
        }
    }
    
    @Override
    public void addDefaultNamedProcedureCall(final NamedProcedureCallDefinitionImpl definition) {
        this.addNamedProcedureCallDefinition(definition);
        this.defaultNamedProcedureNames.add(definition.getRegistrationName());
    }
    
    @Override
    public NamedResultSetMappingDescriptor getResultSetMapping(final String name) {
        return this.sqlResultSetMappingMap.get(name);
    }
    
    @Override
    public void visitNamedResultSetMappingDefinition(final Consumer<NamedResultSetMappingDescriptor> definitionConsumer) {
        this.sqlResultSetMappingMap.values().forEach(definitionConsumer);
    }
    
    @Override
    public void addResultSetMapping(final NamedResultSetMappingDescriptor resultSetMappingDescriptor) {
        if (resultSetMappingDescriptor == null) {
            throw new IllegalArgumentException("Result-set mapping was null");
        }
        final String name = resultSetMappingDescriptor.getRegistrationName();
        if (name == null) {
            throw new IllegalArgumentException("Result-set mapping name is null: " + resultSetMappingDescriptor);
        }
        if (this.defaultSqlResultSetMappingNames.contains(name)) {
            return;
        }
        this.applyResultSetMapping(resultSetMappingDescriptor);
    }
    
    public void applyResultSetMapping(final NamedResultSetMappingDescriptor resultSetMappingDescriptor) {
        final NamedResultSetMappingDescriptor old = this.sqlResultSetMappingMap.put(resultSetMappingDescriptor.getRegistrationName(), resultSetMappingDescriptor);
        if (old != null) {
            throw new DuplicateMappingException(DuplicateMappingException.Type.RESULT_SET_MAPPING, resultSetMappingDescriptor.getRegistrationName());
        }
    }
    
    @Override
    public void addDefaultResultSetMapping(final NamedResultSetMappingDescriptor definition) {
        final String name = definition.getRegistrationName();
        if (!this.defaultSqlResultSetMappingNames.contains(name)) {
            this.sqlResultSetMappingMap.remove(name);
        }
        this.applyResultSetMapping(definition);
        this.defaultSqlResultSetMappingNames.add(name);
    }
    
    @Override
    public Map<String, String> getImports() {
        return this.imports;
    }
    
    @Override
    public void addImport(final String importName, final String className) {
        if (importName == null || className == null) {
            throw new IllegalArgumentException("Import name or entity name is null");
        }
        InFlightMetadataCollectorImpl.log.tracev("Import: {0} -> {1}", importName, className);
        final String old = this.imports.put(importName, className);
        if (old != null) {
            InFlightMetadataCollectorImpl.log.debugf("import name [%s] overrode previous [{%s}]", importName, old);
        }
    }
    
    @Override
    public Table addTable(final String schemaName, final String catalogName, final String name, final String subselectFragment, final boolean isAbstract, final MetadataBuildingContext buildingContext) {
        final Namespace namespace = this.getDatabase().locateNamespace(this.getDatabase().toIdentifier(catalogName), this.getDatabase().toIdentifier(schemaName));
        Identifier logicalName;
        if (name != null) {
            logicalName = this.getDatabase().toIdentifier(name);
        }
        else {
            logicalName = null;
        }
        if (subselectFragment != null) {
            return new Table(buildingContext.getCurrentContributorName(), namespace, logicalName, subselectFragment, isAbstract);
        }
        final Table existing = namespace.locateTable(logicalName);
        if (existing != null) {
            if (!isAbstract) {
                existing.setAbstract(false);
            }
            return existing;
        }
        return namespace.createTable(logicalName, physicalName -> new Table(buildingContext.getCurrentContributorName(), namespace, physicalName, isAbstract));
    }
    
    @Override
    public Table addDenormalizedTable(final String schemaName, final String catalogName, final String name, final boolean isAbstract, final String subselectFragment, final Table includedTable, final MetadataBuildingContext buildingContext) throws DuplicateMappingException {
        final Namespace namespace = this.getDatabase().locateNamespace(this.getDatabase().toIdentifier(catalogName), this.getDatabase().toIdentifier(schemaName));
        Identifier logicalName;
        if (name != null) {
            logicalName = this.getDatabase().toIdentifier(name);
        }
        else {
            logicalName = null;
        }
        if (subselectFragment != null) {
            return namespace.createDenormalizedTable(logicalName, physicalName -> new DenormalizedTable(buildingContext.getCurrentContributorName(), namespace, logicalName, subselectFragment, isAbstract, includedTable));
        }
        Table table = namespace.locateTable(logicalName);
        if (table != null) {
            throw new DuplicateMappingException(DuplicateMappingException.Type.TABLE, logicalName.toString());
        }
        table = namespace.createDenormalizedTable(logicalName, physicalTableName -> new DenormalizedTable(buildingContext.getCurrentContributorName(), namespace, physicalTableName, isAbstract, includedTable));
        return table;
    }
    
    @Override
    public ru.elementcraft.commons.__libraries__.org.hibernate.type.Type getIdentifierType(final String entityName) throws MappingException {
        final PersistentClass pc = this.entityBindingMap.get(entityName);
        if (pc == null) {
            throw new MappingException("persistent class not known: " + entityName);
        }
        return pc.getIdentifier().getType();
    }
    
    @Override
    public String getIdentifierPropertyName(final String entityName) throws MappingException {
        final PersistentClass pc = this.entityBindingMap.get(entityName);
        if (pc == null) {
            throw new MappingException("persistent class not known: " + entityName);
        }
        if (!pc.hasIdentifierProperty()) {
            return null;
        }
        return pc.getIdentifierProperty().getName();
    }
    
    @Override
    public ru.elementcraft.commons.__libraries__.org.hibernate.type.Type getReferencedPropertyType(final String entityName, final String propertyName) throws MappingException {
        final PersistentClass pc = this.entityBindingMap.get(entityName);
        if (pc == null) {
            throw new MappingException("persistent class not known: " + entityName);
        }
        final Property prop = pc.getReferencedProperty(propertyName);
        if (prop == null) {
            throw new MappingException("property not known: " + entityName + "." + propertyName);
        }
        return prop.getType();
    }
    
    @Override
    public void addTableNameBinding(final Identifier logicalName, final Table table) {
        this.logicalToPhysicalTableNameMap.put(logicalName, table.getNameIdentifier());
        this.physicalToLogicalTableNameMap.put(table.getNameIdentifier(), logicalName);
    }
    
    @Override
    public void addTableNameBinding(final String schema, final String catalog, final String logicalName, final String realTableName, final Table denormalizedSuperTable) {
        final Identifier logicalNameIdentifier = this.getDatabase().toIdentifier(logicalName);
        final Identifier physicalNameIdentifier = this.getDatabase().toIdentifier(realTableName);
        this.logicalToPhysicalTableNameMap.put(logicalNameIdentifier, physicalNameIdentifier);
        this.physicalToLogicalTableNameMap.put(physicalNameIdentifier, logicalNameIdentifier);
    }
    
    @Override
    public String getLogicalTableName(final Table ownerTable) {
        final Identifier logicalName = this.physicalToLogicalTableNameMap.get(ownerTable.getNameIdentifier());
        if (logicalName == null) {
            throw new MappingException("Unable to find physical table: " + ownerTable.getName());
        }
        return logicalName.render();
    }
    
    @Override
    public String getPhysicalTableName(final Identifier logicalName) {
        final Identifier physicalName = this.logicalToPhysicalTableNameMap.get(logicalName);
        return (physicalName == null) ? null : physicalName.render();
    }
    
    @Override
    public String getPhysicalTableName(final String logicalName) {
        return this.getPhysicalTableName(this.getDatabase().toIdentifier(logicalName));
    }
    
    @Override
    public void addColumnNameBinding(final Table table, final String logicalName, final Column column) throws DuplicateMappingException {
        this.addColumnNameBinding(table, this.getDatabase().toIdentifier(logicalName), column);
    }
    
    @Override
    public void addColumnNameBinding(final Table table, final Identifier logicalName, final Column column) throws DuplicateMappingException {
        TableColumnNameBinding binding = null;
        if (this.columnNameBindingByTableMap == null) {
            this.columnNameBindingByTableMap = new HashMap<Table, TableColumnNameBinding>();
        }
        else {
            binding = this.columnNameBindingByTableMap.get(table);
        }
        if (binding == null) {
            binding = new TableColumnNameBinding(table.getName());
            this.columnNameBindingByTableMap.put(table, binding);
        }
        binding.addBinding(logicalName, column);
    }
    
    @Override
    public String getPhysicalColumnName(final Table table, final String logicalName) throws MappingException {
        return this.getPhysicalColumnName(table, this.getDatabase().toIdentifier(logicalName));
    }
    
    @Override
    public String getPhysicalColumnName(final Table table, final Identifier logicalName) throws MappingException {
        if (logicalName == null) {
            throw new MappingException("Logical column name cannot be null");
        }
        Table currentTable = table;
        while (currentTable != null) {
            final TableColumnNameBinding binding = this.columnNameBindingByTableMap.get(currentTable);
            if (binding != null) {
                final String physicalName = binding.logicalToPhysical.get(logicalName);
                if (physicalName != null) {
                    return physicalName;
                }
            }
            if (currentTable instanceof DenormalizedTable) {
                currentTable = ((DenormalizedTable)currentTable).getIncludedTable();
            }
            else {
                currentTable = null;
            }
        }
        throw new MappingException("Unable to find column with logical name " + logicalName.render() + " in table " + table.getName());
    }
    
    @Override
    public String getLogicalColumnName(final Table table, final String physicalName) throws MappingException {
        return this.getLogicalColumnName(table, this.getDatabase().toIdentifier(physicalName));
    }
    
    @Override
    public String getLogicalColumnName(final Table table, final Identifier physicalName) throws MappingException {
        final String physicalNameString = physicalName.render(this.getDatabase().getJdbcEnvironment().getDialect());
        Identifier logicalName = null;
        Table currentTable = table;
        while (currentTable != null) {
            final TableColumnNameBinding binding = this.columnNameBindingByTableMap.get(currentTable);
            if (binding != null) {
                logicalName = binding.physicalToLogical.get(physicalNameString);
                if (logicalName != null) {
                    break;
                }
            }
            if (currentTable instanceof DenormalizedTable) {
                currentTable = ((DenormalizedTable)currentTable).getIncludedTable();
            }
            else {
                currentTable = null;
            }
        }
        if (logicalName == null) {
            throw new MappingException("Unable to find column with physical name " + physicalNameString + " in table " + table.getName());
        }
        return logicalName.render();
    }
    
    @Override
    public void addAuxiliaryDatabaseObject(final AuxiliaryDatabaseObject auxiliaryDatabaseObject) {
        this.getDatabase().addAuxiliaryDatabaseObject(auxiliaryDatabaseObject);
    }
    
    @Override
    public AnnotatedClassType getClassType(final XClass clazz) {
        final AnnotatedClassType type = this.annotatedClassTypeMap.get(clazz.getName());
        if (type == null) {
            return this.addClassType(clazz);
        }
        return type;
    }
    
    @Override
    public AnnotatedClassType addClassType(final XClass clazz) {
        final AnnotatedClassType type = getAnnotatedClassType(clazz);
        this.annotatedClassTypeMap.put(clazz.getName(), type);
        return type;
    }
    
    private static AnnotatedClassType getAnnotatedClassType(final XClass clazz) {
        if (clazz.isAnnotationPresent(Entity.class)) {
            if (clazz.isAnnotationPresent(Embeddable.class)) {
                throw new AnnotationException("Invalid class annotated both '@Entity' and '@Embeddable': '" + clazz.getName());
            }
            if (clazz.isAnnotationPresent(ru.elementcraft.commons.__libraries__.jakarta.persistence.MappedSuperclass.class)) {
                throw new AnnotationException("Invalid class annotated both '@Entity' and '@MappedSuperclass': '" + clazz.getName());
            }
            return AnnotatedClassType.ENTITY;
        }
        else if (clazz.isAnnotationPresent(Embeddable.class)) {
            if (clazz.isAnnotationPresent(ru.elementcraft.commons.__libraries__.jakarta.persistence.MappedSuperclass.class)) {
                throw new AnnotationException("Invalid class annotated both '@Embeddable' and '@MappedSuperclass': '" + clazz.getName());
            }
            return AnnotatedClassType.EMBEDDABLE;
        }
        else {
            if (clazz.isAnnotationPresent(ru.elementcraft.commons.__libraries__.jakarta.persistence.MappedSuperclass.class)) {
                return AnnotatedClassType.MAPPED_SUPERCLASS;
            }
            if (clazz.isAnnotationPresent(Imported.class)) {
                return AnnotatedClassType.IMPORTED;
            }
            return AnnotatedClassType.NONE;
        }
    }
    
    @Override
    public void addMappedSuperclass(final Class<?> type, final MappedSuperclass mappedSuperclass) {
        if (this.mappedSuperClasses == null) {
            this.mappedSuperClasses = new HashMap<Class<?>, MappedSuperclass>();
        }
        this.mappedSuperClasses.put(type, mappedSuperclass);
    }
    
    @Override
    public MappedSuperclass getMappedSuperclass(final Class<?> type) {
        if (this.mappedSuperClasses == null) {
            return null;
        }
        return this.mappedSuperClasses.get(type);
    }
    
    @Override
    public PropertyData getPropertyAnnotatedWithMapsId(final XClass entityType, final String propertyName) {
        if (this.propertiesAnnotatedWithMapsId == null) {
            return null;
        }
        final Map<String, PropertyData> map = this.propertiesAnnotatedWithMapsId.get(entityType);
        return (map == null) ? null : map.get(propertyName);
    }
    
    @Override
    public void addPropertyAnnotatedWithMapsId(final XClass entityType, final PropertyData property) {
        if (this.propertiesAnnotatedWithMapsId == null) {
            this.propertiesAnnotatedWithMapsId = new HashMap<XClass, Map<String, PropertyData>>();
        }
        Map<String, PropertyData> map = this.propertiesAnnotatedWithMapsId.get(entityType);
        if (map == null) {
            map = new HashMap<String, PropertyData>();
            this.propertiesAnnotatedWithMapsId.put(entityType, map);
        }
        map.put(property.getProperty().getAnnotation(MapsId.class).value(), property);
    }
    
    @Override
    public void addPropertyAnnotatedWithMapsIdSpecj(final XClass entityType, final PropertyData property, final String mapsIdValue) {
        if (this.propertiesAnnotatedWithMapsId == null) {
            this.propertiesAnnotatedWithMapsId = new HashMap<XClass, Map<String, PropertyData>>();
        }
        Map<String, PropertyData> map = this.propertiesAnnotatedWithMapsId.get(entityType);
        if (map == null) {
            map = new HashMap<String, PropertyData>();
            this.propertiesAnnotatedWithMapsId.put(entityType, map);
        }
        map.put(mapsIdValue, property);
    }
    
    @Override
    public PropertyData getPropertyAnnotatedWithIdAndToOne(final XClass entityType, final String propertyName) {
        if (this.propertiesAnnotatedWithIdAndToOne == null) {
            return null;
        }
        final Map<String, PropertyData> map = this.propertiesAnnotatedWithIdAndToOne.get(entityType);
        return (map == null) ? null : map.get(propertyName);
    }
    
    @Override
    public void addToOneAndIdProperty(final XClass entityType, final PropertyData property) {
        if (this.propertiesAnnotatedWithIdAndToOne == null) {
            this.propertiesAnnotatedWithIdAndToOne = new HashMap<XClass, Map<String, PropertyData>>();
        }
        Map<String, PropertyData> map = this.propertiesAnnotatedWithIdAndToOne.get(entityType);
        if (map == null) {
            map = new HashMap<String, PropertyData>();
            this.propertiesAnnotatedWithIdAndToOne.put(entityType, map);
        }
        map.put(property.getPropertyName(), property);
    }
    
    @Override
    public void addMappedBy(final String entityName, final String propertyName, final String inversePropertyName) {
        if (this.mappedByResolver == null) {
            this.mappedByResolver = new HashMap<String, String>();
        }
        this.mappedByResolver.put(entityName + "." + propertyName, inversePropertyName);
    }
    
    @Override
    public String getFromMappedBy(final String entityName, final String propertyName) {
        if (this.mappedByResolver == null) {
            return null;
        }
        return this.mappedByResolver.get(entityName + "." + propertyName);
    }
    
    @Override
    public void addPropertyReferencedAssociation(final String entityName, final String propertyName, final String propertyRef) {
        if (this.propertyRefResolver == null) {
            this.propertyRefResolver = new HashMap<String, String>();
        }
        this.propertyRefResolver.put(entityName + "." + propertyName, propertyRef);
    }
    
    @Override
    public String getPropertyReferencedAssociation(final String entityName, final String propertyName) {
        if (this.propertyRefResolver == null) {
            return null;
        }
        return this.propertyRefResolver.get(entityName + "." + propertyName);
    }
    
    @Override
    public void addPropertyReference(final String referencedClass, final String propertyName) {
        this.addDelayedPropertyReferenceHandler(new DelayedPropertyReferenceHandlerAnnotationImpl(referencedClass, propertyName, false));
    }
    
    @Override
    public void addDelayedPropertyReferenceHandler(final DelayedPropertyReferenceHandler handler) {
        if (this.delayedPropertyReferenceHandlers == null) {
            this.delayedPropertyReferenceHandlers = new HashSet<DelayedPropertyReferenceHandler>();
        }
        this.delayedPropertyReferenceHandlers.add(handler);
    }
    
    @Override
    public void addUniquePropertyReference(final String referencedClass, final String propertyName) {
        this.addDelayedPropertyReferenceHandler(new DelayedPropertyReferenceHandlerAnnotationImpl(referencedClass, propertyName, true));
    }
    
    @Override
    public EntityTableXref getEntityTableXref(final String entityName) {
        return this.entityTableXrefMap.get(entityName);
    }
    
    @Override
    public EntityTableXref addEntityTableXref(final String entityName, final Identifier primaryTableLogicalName, final Table primaryTable, final EntityTableXref superEntityTableXref) {
        final EntityTableXrefImpl entry = new EntityTableXrefImpl(primaryTableLogicalName, primaryTable, (EntityTableXrefImpl)superEntityTableXref);
        this.entityTableXrefMap.put(entityName, entry);
        return entry;
    }
    
    @Override
    public Map<String, Join> getJoins(final String entityName) {
        final EntityTableXrefImpl xrefEntry = this.entityTableXrefMap.get(entityName);
        return (xrefEntry == null) ? null : xrefEntry.secondaryTableJoinMap;
    }
    
    @Override
    public void addSecondPass(final SecondPass secondPass) {
        this.addSecondPass(secondPass, false);
    }
    
    @Override
    public void addSecondPass(final SecondPass secondPass, final boolean onTopOfTheQueue) {
        if (secondPass instanceof IdGeneratorResolverSecondPass) {
            this.addIdGeneratorResolverSecondPass((IdGeneratorResolverSecondPass)secondPass, onTopOfTheQueue);
        }
        else if (secondPass instanceof SetBasicValueTypeSecondPass) {
            this.addSetBasicValueTypeSecondPass((SetBasicValueTypeSecondPass)secondPass, onTopOfTheQueue);
        }
        else if (secondPass instanceof AggregateComponentSecondPass) {
            this.addAggregateComponentSecondPass((AggregateComponentSecondPass)secondPass, onTopOfTheQueue);
        }
        else if (secondPass instanceof FkSecondPass) {
            this.addFkSecondPass((FkSecondPass)secondPass, onTopOfTheQueue);
        }
        else if (secondPass instanceof CreateKeySecondPass) {
            this.addCreateKeySecondPass((CreateKeySecondPass)secondPass, onTopOfTheQueue);
        }
        else if (secondPass instanceof ImplicitToOneJoinTableSecondPass) {
            this.addImplicitToOneJoinTableSecondPass((ImplicitToOneJoinTableSecondPass)secondPass);
        }
        else if (secondPass instanceof SecondaryTableSecondPass) {
            this.addSecondaryTableSecondPass((SecondaryTableSecondPass)secondPass, onTopOfTheQueue);
        }
        else if (secondPass instanceof SecondaryTableFromAnnotationSecondPass) {
            this.addSecondaryTableFromAnnotationSecondPass((SecondaryTableFromAnnotationSecondPass)secondPass, onTopOfTheQueue);
        }
        else if (secondPass instanceof QuerySecondPass) {
            this.addQuerySecondPass((QuerySecondPass)secondPass, onTopOfTheQueue);
        }
        else if (secondPass instanceof ImplicitColumnNamingSecondPass) {
            this.addImplicitColumnNamingSecondPass((ImplicitColumnNamingSecondPass)secondPass);
        }
        else if (secondPass instanceof OptionalDeterminationSecondPass) {
            this.addOptionalDeterminationSecondPass((OptionalDeterminationSecondPass)secondPass);
        }
        else {
            if (this.generalSecondPassList == null) {
                this.generalSecondPassList = new ArrayList<SecondPass>();
            }
            this.addSecondPass(secondPass, this.generalSecondPassList, onTopOfTheQueue);
        }
    }
    
    private <T extends SecondPass> void addSecondPass(final T secondPass, final ArrayList<T> secondPassList, final boolean onTopOfTheQueue) {
        if (onTopOfTheQueue) {
            secondPassList.add(0, secondPass);
        }
        else {
            secondPassList.add(secondPass);
        }
    }
    
    private void addSetBasicValueTypeSecondPass(final SetBasicValueTypeSecondPass secondPass, final boolean onTopOfTheQueue) {
        if (this.setBasicValueTypeSecondPassList == null) {
            this.setBasicValueTypeSecondPassList = new ArrayList<SetBasicValueTypeSecondPass>();
        }
        this.addSecondPass(secondPass, this.setBasicValueTypeSecondPassList, onTopOfTheQueue);
    }
    
    private void addAggregateComponentSecondPass(final AggregateComponentSecondPass secondPass, final boolean onTopOfTheQueue) {
        if (this.aggregateComponentSecondPassList == null) {
            this.aggregateComponentSecondPassList = new ArrayList<AggregateComponentSecondPass>();
        }
        this.addSecondPass(secondPass, this.aggregateComponentSecondPassList, onTopOfTheQueue);
    }
    
    private void addIdGeneratorResolverSecondPass(final IdGeneratorResolverSecondPass secondPass, final boolean onTopOfTheQueue) {
        if (this.idGeneratorResolverSecondPassList == null) {
            this.idGeneratorResolverSecondPassList = new ArrayList<IdGeneratorResolverSecondPass>();
        }
        this.addSecondPass(secondPass, this.idGeneratorResolverSecondPassList, onTopOfTheQueue);
    }
    
    private void addFkSecondPass(final FkSecondPass secondPass, final boolean onTopOfTheQueue) {
        if (this.fkSecondPassList == null) {
            this.fkSecondPassList = new ArrayList<FkSecondPass>();
        }
        this.addSecondPass(secondPass, this.fkSecondPassList, onTopOfTheQueue);
    }
    
    private void addCreateKeySecondPass(final CreateKeySecondPass secondPass, final boolean onTopOfTheQueue) {
        if (this.createKeySecondPassList == null) {
            this.createKeySecondPassList = new ArrayList<CreateKeySecondPass>();
        }
        this.addSecondPass(secondPass, this.createKeySecondPassList, onTopOfTheQueue);
    }
    
    private void addImplicitToOneJoinTableSecondPass(final ImplicitToOneJoinTableSecondPass secondPass) {
        if (this.toOneJoinTableSecondPassList == null) {
            this.toOneJoinTableSecondPassList = new ArrayList<ImplicitToOneJoinTableSecondPass>();
        }
        this.toOneJoinTableSecondPassList.add(secondPass);
    }
    
    private void addSecondaryTableSecondPass(final SecondaryTableSecondPass secondPass, final boolean onTopOfTheQueue) {
        if (this.secondaryTableSecondPassList == null) {
            this.secondaryTableSecondPassList = new ArrayList<SecondaryTableSecondPass>();
        }
        this.addSecondPass(secondPass, this.secondaryTableSecondPassList, onTopOfTheQueue);
    }
    
    private void addSecondaryTableFromAnnotationSecondPass(final SecondaryTableFromAnnotationSecondPass secondPass, final boolean onTopOfTheQueue) {
        if (this.secondaryTableFromAnnotationSecondPassesList == null) {
            this.secondaryTableFromAnnotationSecondPassesList = new ArrayList<SecondaryTableFromAnnotationSecondPass>();
        }
        this.addSecondPass(secondPass, this.secondaryTableFromAnnotationSecondPassesList, onTopOfTheQueue);
    }
    
    private void addQuerySecondPass(final QuerySecondPass secondPass, final boolean onTopOfTheQueue) {
        if (this.querySecondPassList == null) {
            this.querySecondPassList = new ArrayList<QuerySecondPass>();
        }
        this.addSecondPass(secondPass, this.querySecondPassList, onTopOfTheQueue);
    }
    
    private void addImplicitColumnNamingSecondPass(final ImplicitColumnNamingSecondPass secondPass) {
        if (this.implicitColumnNamingSecondPassList == null) {
            this.implicitColumnNamingSecondPassList = new ArrayList<ImplicitColumnNamingSecondPass>();
        }
        this.implicitColumnNamingSecondPassList.add(secondPass);
    }
    
    private void addOptionalDeterminationSecondPass(final OptionalDeterminationSecondPass secondPass) {
        if (this.optionalDeterminationSecondPassList == null) {
            this.optionalDeterminationSecondPassList = new ArrayList<OptionalDeterminationSecondPass>();
        }
        this.optionalDeterminationSecondPassList.add(secondPass);
    }
    
    public void processSecondPasses(final MetadataBuildingContext buildingContext) {
        assert !this.inSecondPass;
        this.inSecondPass = true;
        try {
            this.processSecondPasses(this.idGeneratorResolverSecondPassList);
            this.processSecondPasses(this.implicitColumnNamingSecondPassList);
            this.processSecondPasses(this.setBasicValueTypeSecondPassList);
            this.processSecondPasses(this.toOneJoinTableSecondPassList);
            this.composites.forEach(Component::sortProperties);
            this.processFkSecondPassesInOrder();
            this.processSecondPasses(this.createKeySecondPassList);
            this.processSecondPasses(this.secondaryTableSecondPassList);
            this.processSecondPasses(this.querySecondPassList);
            this.processSecondPasses(this.generalSecondPassList);
            this.processSecondPasses(this.optionalDeterminationSecondPassList);
            this.processPropertyReferences();
            this.processSecondPasses(this.aggregateComponentSecondPassList);
            this.secondPassCompileForeignKeys(buildingContext);
            this.processNaturalIdUniqueKeyBinders();
            this.processCachingOverrides();
            this.processValueResolvers(buildingContext);
        }
        finally {
            this.inSecondPass = false;
        }
    }
    
    private void processValueResolvers(final MetadataBuildingContext buildingContext) {
        if (this.valueResolvers == null) {
            return;
        }
        while (!this.valueResolvers.isEmpty()) {
            final boolean anyRemoved = this.valueResolvers.removeIf(resolver -> resolver.apply(buildingContext));
            if (!anyRemoved) {
                throw new MappingException("Unable to complete initialization of boot meta-model");
            }
        }
    }
    
    private void processSecondPasses(final ArrayList<? extends SecondPass> secondPasses) {
        if (secondPasses == null) {
            return;
        }
        for (final SecondPass secondPass : secondPasses) {
            secondPass.doSecondPass(this.getEntityBindingMap());
        }
        secondPasses.clear();
    }
    
    private void processFkSecondPassesInOrder() {
        if (this.fkSecondPassList == null || this.fkSecondPassList.isEmpty()) {
            this.processSecondPasses(this.secondaryTableFromAnnotationSecondPassesList);
            return;
        }
        final Map<String, Set<FkSecondPass>> isADependencyOf = new HashMap<String, Set<FkSecondPass>>();
        final List<FkSecondPass> endOfQueueFkSecondPasses = new ArrayList<FkSecondPass>(this.fkSecondPassList.size());
        for (final FkSecondPass sp : this.fkSecondPassList) {
            if (sp.isInPrimaryKey()) {
                final String referenceEntityName = sp.getReferencedEntityName();
                final PersistentClass classMapping = this.getEntityBinding(referenceEntityName);
                final String dependentTable = classMapping.getTable().getQualifiedTableName().render();
                if (!isADependencyOf.containsKey(dependentTable)) {
                    isADependencyOf.put(dependentTable, new HashSet<FkSecondPass>());
                }
                isADependencyOf.get(dependentTable).add(sp);
            }
            else {
                endOfQueueFkSecondPasses.add(sp);
            }
        }
        final List<FkSecondPass> orderedFkSecondPasses = new ArrayList<FkSecondPass>(this.fkSecondPassList.size());
        for (final String tableName : isADependencyOf.keySet()) {
            this.buildRecursiveOrderedFkSecondPasses(orderedFkSecondPasses, isADependencyOf, tableName, tableName);
        }
        for (final FkSecondPass sp2 : orderedFkSecondPasses) {
            sp2.doSecondPass(this.getEntityBindingMap());
        }
        this.processSecondPasses(this.secondaryTableFromAnnotationSecondPassesList);
        this.processEndOfQueue(endOfQueueFkSecondPasses);
        this.fkSecondPassList.clear();
    }
    
    private void buildRecursiveOrderedFkSecondPasses(final List<FkSecondPass> orderedFkSecondPasses, final Map<String, Set<FkSecondPass>> isADependencyOf, final String startTable, final String currentTable) {
        final Set<FkSecondPass> dependencies = isADependencyOf.get(currentTable);
        if (dependencies != null) {
            for (final FkSecondPass pass : dependencies) {
                final String dependentTable = pass.getValue().getTable().getQualifiedTableName().render();
                if (dependentTable.compareTo(startTable) != 0) {
                    this.buildRecursiveOrderedFkSecondPasses(orderedFkSecondPasses, isADependencyOf, startTable, dependentTable);
                }
                if (!orderedFkSecondPasses.contains(pass)) {
                    orderedFkSecondPasses.add(0, pass);
                }
            }
        }
    }
    
    private void processEndOfQueue(List<FkSecondPass> endOfQueueFkSecondPasses) {
        boolean stopProcess = false;
        RuntimeException originalException = null;
        while (!stopProcess) {
            final List<FkSecondPass> failingSecondPasses = new ArrayList<FkSecondPass>();
            for (final FkSecondPass pass : endOfQueueFkSecondPasses) {
                try {
                    pass.doSecondPass(this.getEntityBindingMap());
                }
                catch (final RecoverableException e) {
                    failingSecondPasses.add(pass);
                    if (originalException != null) {
                        continue;
                    }
                    originalException = (RuntimeException)e.getCause();
                }
            }
            stopProcess = (failingSecondPasses.size() == 0 || failingSecondPasses.size() == endOfQueueFkSecondPasses.size());
            endOfQueueFkSecondPasses = failingSecondPasses;
        }
        if (endOfQueueFkSecondPasses.size() > 0) {
            throw originalException;
        }
    }
    
    private void secondPassCompileForeignKeys(final MetadataBuildingContext buildingContext) {
        int uniqueInteger = 0;
        final Set<ForeignKey> done = new HashSet<ForeignKey>();
        for (final Table table : this.collectTableMappings()) {
            table.setUniqueInteger(uniqueInteger++);
            this.secondPassCompileForeignKeys(table, done, buildingContext);
        }
    }
    
    protected void secondPassCompileForeignKeys(final Table table, final Set<ForeignKey> done, final MetadataBuildingContext buildingContext) throws MappingException {
        table.createForeignKeys(buildingContext);
        final Dialect dialect = this.getDatabase().getJdbcEnvironment().getDialect();
        for (final ForeignKey foreignKey : table.getForeignKeys().values()) {
            if (!done.contains(foreignKey)) {
                done.add(foreignKey);
                final PersistentClass referencedClass = foreignKey.resolveReferencedClass(this);
                if (referencedClass.isJoinedSubclass()) {
                    this.secondPassCompileForeignKeys(referencedClass.getSuperclass().getTable(), done, buildingContext);
                }
                if (foreignKey.getReferencedTable() == null) {
                    foreignKey.setReferencedTable(referencedClass.getTable());
                }
                final Identifier nameIdentifier = this.getMetadataBuildingOptions().getImplicitNamingStrategy().determineForeignKeyName(new ForeignKeyNameSource(foreignKey, table, buildingContext));
                foreignKey.setName(nameIdentifier.render(dialect));
                foreignKey.alignColumns();
            }
        }
    }
    
    private void processPropertyReferences() {
        if (this.delayedPropertyReferenceHandlers == null) {
            return;
        }
        InFlightMetadataCollectorImpl.log.debug("Processing association property references");
        for (final DelayedPropertyReferenceHandler delayedPropertyReferenceHandler : this.delayedPropertyReferenceHandlers) {
            delayedPropertyReferenceHandler.process(this);
        }
        this.delayedPropertyReferenceHandlers.clear();
    }
    
    @Override
    public NaturalIdUniqueKeyBinder locateNaturalIdUniqueKeyBinder(final String entityName) {
        if (this.naturalIdUniqueKeyBinderMap == null) {
            return null;
        }
        return this.naturalIdUniqueKeyBinderMap.get(entityName);
    }
    
    @Override
    public void registerNaturalIdUniqueKeyBinder(final String entityName, final NaturalIdUniqueKeyBinder ukBinder) {
        if (this.naturalIdUniqueKeyBinderMap == null) {
            this.naturalIdUniqueKeyBinderMap = new HashMap<String, NaturalIdUniqueKeyBinder>();
        }
        final NaturalIdUniqueKeyBinder previous = this.naturalIdUniqueKeyBinderMap.put(entityName, ukBinder);
        if (previous != null) {
            throw new AssertionFailure("Previous NaturalIdUniqueKeyBinder already registered for entity name : " + entityName);
        }
    }
    
    private void processNaturalIdUniqueKeyBinders() {
        if (this.naturalIdUniqueKeyBinderMap == null) {
            return;
        }
        for (final NaturalIdUniqueKeyBinder naturalIdUniqueKeyBinder : this.naturalIdUniqueKeyBinderMap.values()) {
            naturalIdUniqueKeyBinder.process();
        }
        this.naturalIdUniqueKeyBinderMap.clear();
    }
    
    private void processCachingOverrides() {
        if (this.bootstrapContext.getCacheRegionDefinitions() == null) {
            return;
        }
        for (final CacheRegionDefinition cacheRegionDefinition : this.bootstrapContext.getCacheRegionDefinitions()) {
            if (cacheRegionDefinition.getRegionType() == CacheRegionDefinition.CacheRegionType.ENTITY) {
                final PersistentClass entityBinding = this.getEntityBinding(cacheRegionDefinition.getRole());
                if (entityBinding == null) {
                    throw new HibernateException("Cache override referenced an unknown entity : " + cacheRegionDefinition.getRole());
                }
                if (!(entityBinding instanceof RootClass)) {
                    throw new HibernateException("Cache override referenced a non-root entity : " + cacheRegionDefinition.getRole());
                }
                entityBinding.setCached(true);
                ((RootClass)entityBinding).setCacheRegionName(cacheRegionDefinition.getRegion());
                ((RootClass)entityBinding).setCacheConcurrencyStrategy(cacheRegionDefinition.getUsage());
                ((RootClass)entityBinding).setLazyPropertiesCacheable(cacheRegionDefinition.isCacheLazy());
            }
            else {
                if (cacheRegionDefinition.getRegionType() != CacheRegionDefinition.CacheRegionType.COLLECTION) {
                    continue;
                }
                final Collection collectionBinding = this.getCollectionBinding(cacheRegionDefinition.getRole());
                if (collectionBinding == null) {
                    throw new HibernateException("Cache override referenced an unknown collection role : " + cacheRegionDefinition.getRole());
                }
                collectionBinding.setCacheRegionName(cacheRegionDefinition.getRegion());
                collectionBinding.setCacheConcurrencyStrategy(cacheRegionDefinition.getUsage());
            }
        }
    }
    
    @Override
    public boolean isInSecondPass() {
        return this.inSecondPass;
    }
    
    public MetadataImpl buildMetadataInstance(final MetadataBuildingContext buildingContext) {
        this.processSecondPasses(buildingContext);
        this.processExportableProducers();
        try {
            return new MetadataImpl(this.uuid, this.options, this.entityBindingMap, this.composites, this.genericComponentsMap, this.embeddableDiscriminatorTypesMap, this.mappedSuperClasses, this.collectionBindingMap, this.typeDefRegistry.copyRegistrationMap(), this.filterDefinitionMap, this.fetchProfileMap, this.imports, this.idGeneratorDefinitionMap, this.namedQueryMap, this.namedNativeQueryMap, this.namedProcedureCallMap, this.sqlResultSetMappingMap, this.namedEntityGraphMap, this.sqlFunctionMap, this.getDatabase(), this.bootstrapContext);
        }
        finally {
            this.getBootstrapContext().release();
        }
    }
    
    private void processExportableProducers() {
        final Dialect dialect = this.getDatabase().getJdbcEnvironment().getDialect();
        for (final PersistentClass entityBinding : this.entityBindingMap.values()) {
            entityBinding.assignCheckConstraintsToTable(dialect, this.bootstrapContext.getTypeConfiguration(), this.bootstrapContext.getFunctionRegistry());
            if (entityBinding.isInherited()) {
                continue;
            }
            this.handleIdentifierValueBinding(entityBinding.getIdentifier(), dialect, (RootClass)entityBinding);
        }
        for (final Collection collection : this.collectionBindingMap.values()) {
            if (!(collection instanceof IdentifierCollection)) {
                continue;
            }
            this.handleIdentifierValueBinding(((IdentifierCollection)collection).getIdentifier(), dialect, null);
        }
    }
    
    private void handleIdentifierValueBinding(final KeyValue identifierValueBinding, final Dialect dialect, final RootClass entityBinding) {
        try {
            final Generator generator = identifierValueBinding.createGenerator(this.bootstrapContext.getIdentifierGeneratorFactory(), dialect, entityBinding);
            if (generator instanceof ExportableProducer) {
                ((ExportableProducer)generator).registerExportables(this.getDatabase());
            }
        }
        catch (final MappingException e) {
            InFlightMetadataCollectorImpl.log.debugf("Ignoring exception thrown when trying to build IdentifierGenerator as part of Metadata building", e);
        }
    }
    
    static {
        log = CoreLogging.messageLogger(InFlightMetadataCollectorImpl.class);
    }
    
    private class TableColumnNameBinding implements Serializable
    {
        private final String tableName;
        private final Map<Identifier, String> logicalToPhysical;
        private final Map<String, Identifier> physicalToLogical;
        
        private TableColumnNameBinding(final String tableName) {
            this.logicalToPhysical = new HashMap<Identifier, String>();
            this.physicalToLogical = new HashMap<String, Identifier>();
            this.tableName = tableName;
        }
        
        public void addBinding(final Identifier logicalName, final Column physicalColumn) {
            final String physicalNameString = physicalColumn.getQuotedName(InFlightMetadataCollectorImpl.this.getDatabase().getJdbcEnvironment().getDialect());
            this.bindLogicalToPhysical(logicalName, physicalNameString);
            this.bindPhysicalToLogical(logicalName, physicalNameString);
        }
        
        private void bindLogicalToPhysical(final Identifier logicalName, final String physicalName) throws DuplicateMappingException {
            final String existingPhysicalNameMapping = this.logicalToPhysical.put(logicalName, physicalName);
            if (existingPhysicalNameMapping != null) {
                final boolean areSame = logicalName.isQuoted() ? physicalName.equals(existingPhysicalNameMapping) : physicalName.equalsIgnoreCase(existingPhysicalNameMapping);
                if (!areSame) {
                    throw new DuplicateMappingException(String.format(Locale.ENGLISH, "Table [%s] contains logical column name [%s] referring to multiple physical column names: [%s], [%s]", this.tableName, logicalName, existingPhysicalNameMapping, physicalName), DuplicateMappingException.Type.COLUMN_BINDING, this.tableName + "." + logicalName);
                }
            }
        }
        
        private void bindPhysicalToLogical(final Identifier logicalName, final String physicalName) throws DuplicateMappingException {
            final Identifier existingLogicalName = this.physicalToLogical.put(physicalName, logicalName);
            if (existingLogicalName != null && !existingLogicalName.equals(logicalName)) {
                throw new DuplicateMappingException(String.format(Locale.ENGLISH, "Table [%s] contains physical column name [%s] referred to by multiple logical column names: [%s], [%s]", this.tableName, physicalName, logicalName, existingLogicalName), DuplicateMappingException.Type.COLUMN_BINDING, this.tableName + "." + physicalName);
            }
        }
    }
    
    private static class DelayedPropertyReferenceHandlerAnnotationImpl implements DelayedPropertyReferenceHandler
    {
        public final String referencedClass;
        public final String propertyName;
        public final boolean unique;
        
        public DelayedPropertyReferenceHandlerAnnotationImpl(final String referencedClass, final String propertyName, final boolean unique) {
            this.referencedClass = referencedClass;
            this.propertyName = propertyName;
            this.unique = unique;
        }
        
        @Override
        public void process(final InFlightMetadataCollector metadataCollector) {
            final PersistentClass clazz = metadataCollector.getEntityBinding(this.referencedClass);
            if (clazz == null) {
                throw new MappingException("property-ref to unmapped class: " + this.referencedClass);
            }
            final Property prop = clazz.getReferencedProperty(this.propertyName);
            if (this.unique) {
                ((SimpleValue)prop.getValue()).setAlternateUniqueKey(true);
            }
        }
    }
    
    private static final class EntityTableXrefImpl implements EntityTableXref
    {
        private final Identifier primaryTableLogicalName;
        private final Table primaryTable;
        private final EntityTableXrefImpl superEntityTableXref;
        private Map<String, Join> secondaryTableJoinMap;
        
        public EntityTableXrefImpl(final Identifier primaryTableLogicalName, final Table primaryTable, final EntityTableXrefImpl superEntityTableXref) {
            this.primaryTableLogicalName = primaryTableLogicalName;
            this.primaryTable = primaryTable;
            this.superEntityTableXref = superEntityTableXref;
        }
        
        @Override
        public void addSecondaryTable(final LocalMetadataBuildingContext buildingContext, final Identifier logicalName, final Join secondaryTableJoin) {
            if (Identifier.areEqual(this.primaryTableLogicalName, logicalName)) {
                throw new ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException(String.format(Locale.ENGLISH, "Attempt to add secondary table with same name as primary table [%s]", this.primaryTableLogicalName), buildingContext.getOrigin());
            }
            if (this.secondaryTableJoinMap == null) {
                (this.secondaryTableJoinMap = new HashMap<String, Join>()).put(logicalName.getCanonicalName(), secondaryTableJoin);
            }
            else {
                final Join existing = this.secondaryTableJoinMap.put(logicalName.getCanonicalName(), secondaryTableJoin);
                if (existing != null) {
                    throw new ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException(String.format(Locale.ENGLISH, "Added secondary table with same name [%s]", logicalName), buildingContext.getOrigin());
                }
            }
        }
        
        @Override
        public void addSecondaryTable(final QualifiedTableName logicalQualifiedTableName, final Join secondaryTableJoin) {
            if (Identifier.areEqual(Identifier.toIdentifier(new QualifiedTableName(Identifier.toIdentifier(this.primaryTable.getCatalog()), Identifier.toIdentifier(this.primaryTable.getSchema()), this.primaryTableLogicalName).render()), Identifier.toIdentifier(logicalQualifiedTableName.render()))) {
                throw new DuplicateSecondaryTableException(logicalQualifiedTableName.getTableName());
            }
            if (this.secondaryTableJoinMap == null) {
                (this.secondaryTableJoinMap = new HashMap<String, Join>()).put(logicalQualifiedTableName.getTableName().getCanonicalName(), secondaryTableJoin);
            }
            else {
                final Join existing = this.secondaryTableJoinMap.put(logicalQualifiedTableName.getTableName().getCanonicalName(), secondaryTableJoin);
                if (existing != null) {
                    throw new DuplicateSecondaryTableException(logicalQualifiedTableName.getTableName());
                }
            }
        }
        
        @Override
        public Table getPrimaryTable() {
            return this.primaryTable;
        }
        
        @Override
        public Table resolveTable(final Identifier tableName) {
            if (tableName == null) {
                return this.primaryTable;
            }
            if (Identifier.areEqual(this.primaryTableLogicalName, tableName)) {
                return this.primaryTable;
            }
            Join secondaryTableJoin = null;
            if (this.secondaryTableJoinMap != null) {
                secondaryTableJoin = this.secondaryTableJoinMap.get(tableName.getCanonicalName());
            }
            if (secondaryTableJoin != null) {
                return secondaryTableJoin.getTable();
            }
            if (this.superEntityTableXref != null) {
                return this.superEntityTableXref.resolveTable(tableName);
            }
            return null;
        }
        
        @Override
        public Join locateJoin(final Identifier tableName) {
            if (tableName == null) {
                return null;
            }
            Join join = null;
            if (this.secondaryTableJoinMap != null) {
                join = this.secondaryTableJoinMap.get(tableName.getCanonicalName());
            }
            if (join != null) {
                return join;
            }
            if (this.superEntityTableXref != null) {
                return this.superEntityTableXref.locateJoin(tableName);
            }
            return null;
        }
    }
}
