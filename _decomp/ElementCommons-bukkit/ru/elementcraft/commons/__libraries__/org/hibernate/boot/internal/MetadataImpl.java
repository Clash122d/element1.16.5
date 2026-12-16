// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.EventListenerGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.EventListenerRegistry;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.Action;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementToolCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PrimaryKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ColumnOrderingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UserDefinedObjectType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UserDefinedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ForeignKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Constraint;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ColumnOrderingStrategyLegacy;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedResultSetMappingMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.NamedCallableQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.NamedNativeQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.NamedSqmQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.NamedObjectRepositoryImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedObjectRepository;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Sequence;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryBuilderImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryBuilderFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryBuilderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.SessionFactoryBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.NamedEntityGraphDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedResultSetMappingDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedProcedureCallDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedNativeQueryDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedHqlQueryDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.IdentifierGeneratorDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.FetchProfile;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.FilterDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingOptions;
import java.util.UUID;
import java.util.regex.Pattern;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;

public class MetadataImpl implements MetadataImplementor, Serializable
{
    private static final Pattern LISTENER_SEPARATION_PATTERN;
    private final UUID uuid;
    private final MetadataBuildingOptions metadataBuildingOptions;
    private final BootstrapContext bootstrapContext;
    private final Map<String, PersistentClass> entityBindingMap;
    private final List<Component> composites;
    private final Map<Class<?>, Component> genericComponentsMap;
    private final Map<Class<?>, DiscriminatorType<?>> embeddableDiscriminatorTypesMap;
    private final Map<Class<?>, MappedSuperclass> mappedSuperclassMap;
    private final Map<String, Collection> collectionBindingMap;
    private final Map<String, TypeDefinition> typeDefinitionMap;
    private final Map<String, FilterDefinition> filterDefinitionMap;
    private final Map<String, FetchProfile> fetchProfileMap;
    private final Map<String, String> imports;
    private final Map<String, IdentifierGeneratorDefinition> idGeneratorDefinitionMap;
    private final Map<String, NamedHqlQueryDefinition> namedQueryMap;
    private final Map<String, NamedNativeQueryDefinition> namedNativeQueryMap;
    private final Map<String, NamedProcedureCallDefinition> namedProcedureCallMap;
    private final Map<String, NamedResultSetMappingDescriptor> sqlResultSetMappingMap;
    private final Map<String, NamedEntityGraphDefinition> namedEntityGraphMap;
    private final Map<String, SqmFunctionDescriptor> sqlFunctionMap;
    private final Database database;
    
    public MetadataImpl(final UUID uuid, final MetadataBuildingOptions metadataBuildingOptions, final Map<String, PersistentClass> entityBindingMap, final List<Component> composites, final Map<Class<?>, Component> genericComponentsMap, final Map<Class<?>, DiscriminatorType<?>> embeddableDiscriminatorTypesMap, final Map<Class<?>, MappedSuperclass> mappedSuperclassMap, final Map<String, Collection> collectionBindingMap, final Map<String, TypeDefinition> typeDefinitionMap, final Map<String, FilterDefinition> filterDefinitionMap, final Map<String, FetchProfile> fetchProfileMap, final Map<String, String> imports, final Map<String, IdentifierGeneratorDefinition> idGeneratorDefinitionMap, final Map<String, NamedHqlQueryDefinition> namedQueryMap, final Map<String, NamedNativeQueryDefinition> namedNativeQueryMap, final Map<String, NamedProcedureCallDefinition> namedProcedureCallMap, final Map<String, NamedResultSetMappingDescriptor> sqlResultSetMappingMap, final Map<String, NamedEntityGraphDefinition> namedEntityGraphMap, final Map<String, SqmFunctionDescriptor> sqlFunctionMap, final Database database, final BootstrapContext bootstrapContext) {
        this.uuid = uuid;
        this.metadataBuildingOptions = metadataBuildingOptions;
        this.entityBindingMap = entityBindingMap;
        this.composites = composites;
        this.genericComponentsMap = genericComponentsMap;
        this.embeddableDiscriminatorTypesMap = embeddableDiscriminatorTypesMap;
        this.mappedSuperclassMap = mappedSuperclassMap;
        this.collectionBindingMap = collectionBindingMap;
        this.typeDefinitionMap = typeDefinitionMap;
        this.filterDefinitionMap = filterDefinitionMap;
        this.fetchProfileMap = fetchProfileMap;
        this.imports = imports;
        this.idGeneratorDefinitionMap = idGeneratorDefinitionMap;
        this.namedQueryMap = namedQueryMap;
        this.namedNativeQueryMap = namedNativeQueryMap;
        this.namedProcedureCallMap = namedProcedureCallMap;
        this.sqlResultSetMappingMap = sqlResultSetMappingMap;
        this.namedEntityGraphMap = namedEntityGraphMap;
        this.sqlFunctionMap = sqlFunctionMap;
        this.database = database;
        this.bootstrapContext = bootstrapContext;
    }
    
    @Override
    public MetadataBuildingOptions getMetadataBuildingOptions() {
        return this.metadataBuildingOptions;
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
    public SessionFactoryBuilder getSessionFactoryBuilder() {
        final SessionFactoryBuilderService factoryBuilderService = this.metadataBuildingOptions.getServiceRegistry().requireService(SessionFactoryBuilderService.class);
        final SessionFactoryBuilderImplementor defaultBuilder = factoryBuilderService.createSessionFactoryBuilder(this, this.bootstrapContext);
        final ClassLoaderService cls = this.metadataBuildingOptions.getServiceRegistry().requireService(ClassLoaderService.class);
        final java.util.Collection<SessionFactoryBuilderFactory> discoveredBuilderFactories = cls.loadJavaServices(SessionFactoryBuilderFactory.class);
        SessionFactoryBuilder builder = null;
        List<String> activeFactoryNames = null;
        for (final SessionFactoryBuilderFactory discoveredBuilderFactory : discoveredBuilderFactories) {
            final SessionFactoryBuilder returnedBuilder = discoveredBuilderFactory.getSessionFactoryBuilder(this, defaultBuilder);
            if (returnedBuilder != null) {
                if (activeFactoryNames == null) {
                    activeFactoryNames = new ArrayList<String>();
                }
                activeFactoryNames.add(discoveredBuilderFactory.getClass().getName());
                builder = returnedBuilder;
            }
        }
        if (activeFactoryNames != null && activeFactoryNames.size() > 1) {
            throw new HibernateException("Multiple active SessionFactoryBuilderFactory definitions were discovered : " + String.join(", ", activeFactoryNames));
        }
        if (builder != null) {
            return builder;
        }
        return defaultBuilder;
    }
    
    @Override
    public SessionFactory buildSessionFactory() {
        return this.getSessionFactoryBuilder().build();
    }
    
    @Override
    public UUID getUUID() {
        return this.uuid;
    }
    
    @Override
    public Database getDatabase() {
        return this.database;
    }
    
    @Override
    public java.util.Collection<PersistentClass> getEntityBindings() {
        return this.entityBindingMap.values();
    }
    
    @Override
    public PersistentClass getEntityBinding(final String entityName) {
        return this.entityBindingMap.get(entityName);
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
    public Map<String, String> getImports() {
        return this.imports;
    }
    
    @Override
    public NamedHqlQueryDefinition getNamedHqlQueryMapping(final String name) {
        return this.namedQueryMap.get(name);
    }
    
    @Override
    public void visitNamedHqlQueryDefinitions(final Consumer<NamedHqlQueryDefinition> definitionConsumer) {
        this.namedQueryMap.values().forEach(definitionConsumer);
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
    public NamedProcedureCallDefinition getNamedProcedureCallMapping(final String name) {
        return this.namedProcedureCallMap.get(name);
    }
    
    @Override
    public void visitNamedProcedureCallDefinition(final Consumer<NamedProcedureCallDefinition> definitionConsumer) {
        this.namedProcedureCallMap.values().forEach(definitionConsumer);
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
    public TypeDefinition getTypeDefinition(final String typeName) {
        return this.typeDefinitionMap.get(typeName);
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
    public FetchProfile getFetchProfile(final String name) {
        return this.fetchProfileMap.get(name);
    }
    
    @Override
    public java.util.Collection<FetchProfile> getFetchProfiles() {
        return this.fetchProfileMap.values();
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
    public IdentifierGeneratorDefinition getIdentifierGenerator(final String name) {
        return this.idGeneratorDefinitionMap.get(name);
    }
    
    @Override
    public Map<String, SqmFunctionDescriptor> getSqlFunctionMap() {
        return this.sqlFunctionMap;
    }
    
    @Override
    public Set<String> getContributors() {
        final HashSet<String> contributors = new HashSet<String>();
        this.entityBindingMap.forEach((s, persistentClass) -> contributors.add(persistentClass.getContributor()));
        for (final Namespace namespace : this.database.getNamespaces()) {
            for (final Table table : namespace.getTables()) {
                contributors.add(table.getContributor());
            }
            for (final Sequence sequence : namespace.getSequences()) {
                contributors.add(sequence.getContributor());
            }
        }
        return contributors;
    }
    
    @Override
    public java.util.Collection<Table> collectTableMappings() {
        final ArrayList<Table> tables = new ArrayList<Table>();
        for (final Namespace namespace : this.database.getNamespaces()) {
            tables.addAll(namespace.getTables());
        }
        return tables;
    }
    
    @Override
    public NamedObjectRepository buildNamedQueryRepository(final SessionFactoryImplementor sessionFactory) {
        return new NamedObjectRepositoryImpl((Map<String, NamedSqmQueryMemento>)CollectionHelper.mapOfSize(this.namedQueryMap.size()), (Map<String, NamedNativeQueryMemento>)CollectionHelper.mapOfSize(this.namedNativeQueryMap.size()), (Map<String, NamedCallableQueryMemento>)CollectionHelper.mapOfSize(this.namedProcedureCallMap.size()), (Map<String, NamedResultSetMappingMemento>)CollectionHelper.mapOfSize(this.sqlResultSetMappingMap.size()));
    }
    
    private Map<String, NamedSqmQueryMemento> buildNamedSqmMementos(final SessionFactoryImplementor sessionFactory) {
        final HashMap<String, NamedSqmQueryMemento> map = new HashMap<String, NamedSqmQueryMemento>();
        if (this.namedQueryMap != null) {
            this.namedQueryMap.forEach((key, value) -> map.put(key, value.resolve(sessionFactory)));
        }
        return map;
    }
    
    private Map<String, NamedNativeQueryMemento> buildNamedNativeMementos(final SessionFactoryImplementor sessionFactory) {
        final HashMap<String, NamedNativeQueryMemento> map = new HashMap<String, NamedNativeQueryMemento>();
        if (this.namedNativeQueryMap != null) {
            this.namedNativeQueryMap.forEach((key, value) -> map.put(key, value.resolve(sessionFactory)));
        }
        return map;
    }
    
    private Map<String, NamedCallableQueryMemento> buildProcedureCallMementos(final SessionFactoryImplementor sessionFactory) {
        final Map<String, NamedCallableQueryMemento> map = new HashMap<String, NamedCallableQueryMemento>();
        if (this.namedProcedureCallMap != null) {
            this.namedProcedureCallMap.forEach((key, value) -> map.put(key, value.resolve(sessionFactory)));
        }
        return map;
    }
    
    @Override
    public void orderColumns(final boolean forceOrdering) {
        final ColumnOrderingStrategy columnOrderingStrategy = this.metadataBuildingOptions.getColumnOrderingStrategy();
        if (columnOrderingStrategy == ColumnOrderingStrategyLegacy.INSTANCE) {
            return;
        }
        final boolean shouldOrderTableColumns = forceOrdering || this.shouldOrderTableColumns();
        for (final Namespace namespace : this.database.getNamespaces()) {
            if (shouldOrderTableColumns) {
                for (final Table table : namespace.getTables()) {
                    final List<Column> tableColumns = columnOrderingStrategy.orderTableColumns(table, this);
                    if (tableColumns != null) {
                        table.reorderColumns(tableColumns);
                    }
                    final PrimaryKey primaryKey = table.getPrimaryKey();
                    if (primaryKey != null && primaryKey.getColumns().size() > 1 && primaryKey.getOriginalOrder() == null) {
                        final List<Column> primaryKeyColumns = columnOrderingStrategy.orderConstraintColumns(primaryKey, this);
                        if (primaryKeyColumns != null) {
                            primaryKey.reorderColumns(primaryKeyColumns);
                        }
                    }
                    for (final ForeignKey foreignKey : table.getForeignKeys().values()) {
                        final List<Column> columns = foreignKey.getColumns();
                        if (columns.size() > 1 && foreignKey.getReferencedColumns().isEmpty()) {
                            final PrimaryKey foreignKeyTargetPrimaryKey = foreignKey.getReferencedTable().getPrimaryKey();
                            if (foreignKeyTargetPrimaryKey.getOriginalOrder() == null) {
                                final List<Column> primaryKeyColumns2 = columnOrderingStrategy.orderConstraintColumns(foreignKeyTargetPrimaryKey, this);
                                if (primaryKeyColumns2 != null) {
                                    foreignKeyTargetPrimaryKey.reorderColumns(primaryKeyColumns2);
                                }
                            }
                            final int[] originalPrimaryKeyOrder = foreignKeyTargetPrimaryKey.getOriginalOrder();
                            if (originalPrimaryKeyOrder == null) {
                                continue;
                            }
                            final ArrayList<Column> foreignKeyColumnsCopy = new ArrayList<Column>(columns);
                            for (int i = 0; i < foreignKeyColumnsCopy.size(); ++i) {
                                columns.set(i, foreignKeyColumnsCopy.get(originalPrimaryKeyOrder[i]));
                            }
                        }
                    }
                }
            }
            for (final UserDefinedType userDefinedType : namespace.getUserDefinedTypes()) {
                if (userDefinedType instanceof UserDefinedObjectType) {
                    final UserDefinedObjectType objectType = (UserDefinedObjectType)userDefinedType;
                    if (objectType.getColumns().size() <= 1) {
                        continue;
                    }
                    final List<Column> objectTypeColumns = columnOrderingStrategy.orderUserDefinedTypeColumns(objectType, this);
                    if (objectTypeColumns == null) {
                        continue;
                    }
                    objectType.reorderColumns(objectTypeColumns);
                }
            }
        }
    }
    
    private boolean shouldOrderTableColumns() {
        final ConfigurationService configurationService = this.metadataBuildingOptions.getServiceRegistry().requireService(ConfigurationService.class);
        final Set<SchemaManagementToolCoordinator.ActionGrouping> groupings = SchemaManagementToolCoordinator.ActionGrouping.interpret(this, configurationService.getSettings());
        if (groupings.isEmpty()) {
            return false;
        }
        for (final SchemaManagementToolCoordinator.ActionGrouping grouping : groupings) {
            if (isColumnOrderingRelevant(grouping.getScriptAction()) || isColumnOrderingRelevant(grouping.getDatabaseAction())) {
                return true;
            }
        }
        return false;
    }
    
    private static boolean isColumnOrderingRelevant(final Action grouping) {
        switch (grouping) {
            case CREATE:
            case CREATE_DROP:
            case CREATE_ONLY: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    @Override
    public void validate() throws MappingException {
        for (final PersistentClass entityBinding : this.getEntityBindings()) {
            entityBinding.validate(this);
        }
        for (final Collection collectionBinding : this.getCollectionBindings()) {
            collectionBinding.validate(this);
        }
    }
    
    @Override
    public Set<MappedSuperclass> getMappedSuperclassMappingsCopy() {
        return (this.mappedSuperclassMap == null) ? Collections.emptySet() : new HashSet<MappedSuperclass>(this.mappedSuperclassMap.values());
    }
    
    @Override
    public void initSessionFactory(final SessionFactoryImplementor sessionFactory) {
        final ServiceRegistryImplementor sessionFactoryServiceRegistry = sessionFactory.getServiceRegistry();
        assert sessionFactoryServiceRegistry != null;
        final EventListenerRegistry eventListenerRegistry = sessionFactoryServiceRegistry.requireService(EventListenerRegistry.class);
        final ConfigurationService cfgService = sessionFactoryServiceRegistry.requireService(ConfigurationService.class);
        final ClassLoaderService classLoaderService = sessionFactoryServiceRegistry.requireService(ClassLoaderService.class);
        for (final Map.Entry<String, Object> entry : cfgService.getSettings().entrySet()) {
            final String propertyName = entry.getKey();
            if (propertyName.startsWith("hibernate.event.listener")) {
                final String eventTypeName = propertyName.substring("hibernate.event.listener".length() + 1);
                final EventType<?> eventType = EventType.resolveEventTypeByName(eventTypeName);
                final String listeners = entry.getValue();
                this.appendListeners(eventListenerRegistry, classLoaderService, listeners, eventType);
            }
        }
    }
    
    private <T> void appendListeners(final EventListenerRegistry eventListenerRegistry, final ClassLoaderService classLoaderService, final String listeners, final EventType<T> eventType) {
        final EventListenerGroup<T> eventListenerGroup = eventListenerRegistry.getEventListenerGroup(eventType);
        for (final String listenerImpl : MetadataImpl.LISTENER_SEPARATION_PATTERN.split(listeners)) {
            final T listener = (T)instantiate(listenerImpl, classLoaderService);
            if (!eventType.baseListenerInterface().isInstance(listener)) {
                throw new HibernateException("Event listener '" + listenerImpl + "' must implement '" + eventType.baseListenerInterface().getName());
            }
            eventListenerGroup.appendListener(listener);
        }
    }
    
    private static Object instantiate(final String listenerImpl, final ClassLoaderService classLoaderService) {
        try {
            return classLoaderService.classForName(listenerImpl).newInstance();
        }
        catch (final Exception e) {
            throw new HibernateException("Could not instantiate event listener '" + listenerImpl, (Throwable)e);
        }
    }
    
    @Override
    public void visitRegisteredComponents(final Consumer<Component> consumer) {
        this.composites.forEach(consumer);
    }
    
    @Override
    public Component getGenericComponent(final Class<?> componentClass) {
        return this.genericComponentsMap.get(componentClass);
    }
    
    @Override
    public DiscriminatorType<?> resolveEmbeddableDiscriminatorType(final Class<?> embeddableClass, final Supplier<DiscriminatorType<?>> supplier) {
        return this.embeddableDiscriminatorTypesMap.computeIfAbsent(embeddableClass, k -> supplier.get());
    }
    
    @Override
    public Type getIdentifierType(final String entityName) throws MappingException {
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
    public Type getReferencedPropertyType(final String entityName, final String propertyName) throws MappingException {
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
    
    public Map<String, PersistentClass> getEntityBindingMap() {
        return this.entityBindingMap;
    }
    
    public Map<String, Collection> getCollectionBindingMap() {
        return this.collectionBindingMap;
    }
    
    public Map<String, TypeDefinition> getTypeDefinitionMap() {
        return this.typeDefinitionMap;
    }
    
    public Map<String, FetchProfile> getFetchProfileMap() {
        return this.fetchProfileMap;
    }
    
    public Map<Class<?>, MappedSuperclass> getMappedSuperclassMap() {
        return this.mappedSuperclassMap;
    }
    
    public Map<String, IdentifierGeneratorDefinition> getIdGeneratorDefinitionMap() {
        return this.idGeneratorDefinitionMap;
    }
    
    public Map<String, NamedEntityGraphDefinition> getNamedEntityGraphMap() {
        return this.namedEntityGraphMap;
    }
    
    public BootstrapContext getBootstrapContext() {
        return this.bootstrapContext;
    }
    
    public Map<String, NamedHqlQueryDefinition> getNamedQueryMap() {
        return this.namedQueryMap;
    }
    
    public Map<String, NamedNativeQueryDefinition> getNamedNativeQueryMap() {
        return this.namedNativeQueryMap;
    }
    
    public Map<String, NamedProcedureCallDefinition> getNamedProcedureCallMap() {
        return this.namedProcedureCallMap;
    }
    
    public Map<String, NamedResultSetMappingDescriptor> getSqlResultSetMappingMap() {
        return this.sqlResultSetMappingMap;
    }
    
    public List<Component> getComposites() {
        return this.composites;
    }
    
    public Map<Class<?>, Component> getGenericComponentsMap() {
        return this.genericComponentsMap;
    }
    
    public Map<Class<?>, DiscriminatorType<?>> getEmbeddableDiscriminatorTypesMap() {
        return this.embeddableDiscriminatorTypesMap;
    }
    
    static {
        LISTENER_SEPARATION_PATTERN = Pattern.compile("\\s*,\\s*");
    }
}
