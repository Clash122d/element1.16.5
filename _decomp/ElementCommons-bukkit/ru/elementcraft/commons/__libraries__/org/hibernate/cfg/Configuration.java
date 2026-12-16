// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.cfg;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal.InstanceBasedConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal.ClassBasedConverterDescriptor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.SessionFactoryBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import java.util.Collection;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MetadataBuilder;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.SerializationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binding;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserType;
import java.io.File;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.XmlMappingBinderAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.EmptyInterceptor;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.BootstrapServiceRegistryBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SharedCacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ColumnOrderingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.CustomEntityDirtinessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.context.spi.CurrentTenantIdentifierResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.StatementInspector;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactoryObserver;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.EntityNotFoundDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.Interceptor;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.EntityNameResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.AuxiliaryDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.NamedEntityGraphDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedResultSetMappingDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedProcedureCallDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedNativeQueryDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedHqlQueryDefinition;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeContributor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.ClassmateContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MetadataSources;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.BootstrapServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class Configuration
{
    private static final CoreMessageLogger log;
    private final BootstrapServiceRegistry bootstrapServiceRegistry;
    private final MetadataSources metadataSources;
    private final StandardServiceRegistryBuilder standardServiceRegistryBuilder;
    private final ClassmateContext classmateContext;
    private ImplicitNamingStrategy implicitNamingStrategy;
    private PhysicalNamingStrategy physicalNamingStrategy;
    private final List<BasicType<?>> basicTypes;
    private List<UserTypeRegistration> userTypeRegistrations;
    private final List<TypeContributor> typeContributorRegistrations;
    private final List<FunctionContributor> functionContributorRegistrations;
    private final Map<String, NamedHqlQueryDefinition> namedQueries;
    private final Map<String, NamedNativeQueryDefinition> namedSqlQueries;
    private final Map<String, NamedProcedureCallDefinition> namedProcedureCallMap;
    private final Map<String, NamedResultSetMappingDescriptor> sqlResultSetMappings;
    private final Map<String, NamedEntityGraphDefinition> namedEntityGraphMap;
    private Map<String, SqmFunctionDescriptor> customFunctionDescriptors;
    private List<AuxiliaryDatabaseObject> auxiliaryDatabaseObjectList;
    private HashMap<Class<?>, ConverterDescriptor> attributeConverterDescriptorsByClass;
    private List<EntityNameResolver> entityNameResolvers;
    private Properties properties;
    private Interceptor interceptor;
    private EntityNotFoundDelegate entityNotFoundDelegate;
    private SessionFactoryObserver sessionFactoryObserver;
    private StatementInspector statementInspector;
    private CurrentTenantIdentifierResolver<Object> currentTenantIdentifierResolver;
    private CustomEntityDirtinessStrategy customEntityDirtinessStrategy;
    private ColumnOrderingStrategy columnOrderingStrategy;
    private SharedCacheMode sharedCacheMode;
    @Deprecated(since = "6", forRemoval = true)
    public static final String ARTEFACT_PROCESSING_ORDER = "hibernate.mapping.precedence";
    
    public Configuration() {
        this(new BootstrapServiceRegistryBuilder().build());
    }
    
    public Configuration(final BootstrapServiceRegistry serviceRegistry) {
        this.classmateContext = new ClassmateContext();
        this.basicTypes = new ArrayList<BasicType<?>>();
        this.typeContributorRegistrations = new ArrayList<TypeContributor>();
        this.functionContributorRegistrations = new ArrayList<FunctionContributor>();
        this.namedQueries = new HashMap<String, NamedHqlQueryDefinition>();
        this.namedSqlQueries = new HashMap<String, NamedNativeQueryDefinition>();
        this.namedProcedureCallMap = new HashMap<String, NamedProcedureCallDefinition>();
        this.sqlResultSetMappings = new HashMap<String, NamedResultSetMappingDescriptor>();
        this.namedEntityGraphMap = new HashMap<String, NamedEntityGraphDefinition>();
        this.entityNameResolvers = new ArrayList<EntityNameResolver>();
        this.properties = new Properties();
        this.interceptor = EmptyInterceptor.INSTANCE;
        this.bootstrapServiceRegistry = serviceRegistry;
        this.metadataSources = new MetadataSources(serviceRegistry, this.createMappingBinderAccess(serviceRegistry));
        this.standardServiceRegistryBuilder = new StandardServiceRegistryBuilder(this.bootstrapServiceRegistry);
        this.properties.putAll(this.standardServiceRegistryBuilder.getSettings());
    }
    
    private XmlMappingBinderAccess createMappingBinderAccess(final BootstrapServiceRegistry serviceRegistry) {
        return new XmlMappingBinderAccess((ServiceRegistry)serviceRegistry, settingName -> (this.properties == null) ? null : this.properties.get(settingName));
    }
    
    public Configuration(final MetadataSources metadataSources) {
        this.classmateContext = new ClassmateContext();
        this.basicTypes = new ArrayList<BasicType<?>>();
        this.typeContributorRegistrations = new ArrayList<TypeContributor>();
        this.functionContributorRegistrations = new ArrayList<FunctionContributor>();
        this.namedQueries = new HashMap<String, NamedHqlQueryDefinition>();
        this.namedSqlQueries = new HashMap<String, NamedNativeQueryDefinition>();
        this.namedProcedureCallMap = new HashMap<String, NamedProcedureCallDefinition>();
        this.sqlResultSetMappings = new HashMap<String, NamedResultSetMappingDescriptor>();
        this.namedEntityGraphMap = new HashMap<String, NamedEntityGraphDefinition>();
        this.entityNameResolvers = new ArrayList<EntityNameResolver>();
        this.properties = new Properties();
        this.interceptor = EmptyInterceptor.INSTANCE;
        this.metadataSources = metadataSources;
        this.bootstrapServiceRegistry = getBootstrapRegistry(metadataSources.getServiceRegistry());
        this.standardServiceRegistryBuilder = new StandardServiceRegistryBuilder(this.bootstrapServiceRegistry);
        this.properties.putAll(this.standardServiceRegistryBuilder.getSettings());
    }
    
    private static BootstrapServiceRegistry getBootstrapRegistry(final ServiceRegistry serviceRegistry) {
        if (serviceRegistry instanceof BootstrapServiceRegistry) {
            return (BootstrapServiceRegistry)serviceRegistry;
        }
        if (serviceRegistry instanceof StandardServiceRegistry) {
            final StandardServiceRegistry ssr = (StandardServiceRegistry)serviceRegistry;
            return (BootstrapServiceRegistry)ssr.getParentServiceRegistry();
        }
        throw new HibernateException("No ServiceRegistry was passed to Configuration#buildSessionFactory and could not determine how to locate BootstrapServiceRegistry from Configuration instantiation");
    }
    
    public Properties getProperties() {
        return this.properties;
    }
    
    public Configuration setProperties(final Properties properties) {
        this.properties = properties;
        return this;
    }
    
    public String getProperty(final String propertyName) {
        final Object o = this.properties.get(propertyName);
        return (o instanceof String) ? ((String)o) : null;
    }
    
    public Configuration setProperty(final String propertyName, final String value) {
        this.properties.setProperty(propertyName, value);
        return this;
    }
    
    public Configuration setProperty(final String propertyName, final boolean value) {
        return this.setProperty(propertyName, Boolean.toString(value));
    }
    
    public Configuration setProperty(final String propertyName, final Class<?> value) {
        return this.setProperty(propertyName, value.getName());
    }
    
    public Configuration setProperty(final String propertyName, final Enum<?> value) {
        return this.setProperty(propertyName, value.name());
    }
    
    public Configuration setProperty(final String propertyName, final int value) {
        return this.setProperty(propertyName, Integer.toString(value));
    }
    
    public Configuration addProperties(final Properties properties) {
        this.properties.putAll(properties);
        return this;
    }
    
    public ImplicitNamingStrategy getImplicitNamingStrategy() {
        return this.implicitNamingStrategy;
    }
    
    public Configuration setImplicitNamingStrategy(final ImplicitNamingStrategy implicitNamingStrategy) {
        this.implicitNamingStrategy = implicitNamingStrategy;
        return this;
    }
    
    public PhysicalNamingStrategy getPhysicalNamingStrategy() {
        return this.physicalNamingStrategy;
    }
    
    public Configuration setPhysicalNamingStrategy(final PhysicalNamingStrategy physicalNamingStrategy) {
        this.physicalNamingStrategy = physicalNamingStrategy;
        return this;
    }
    
    public Configuration configure() throws HibernateException {
        return this.configure("hibernate.cfg.xml");
    }
    
    public Configuration configure(final String resource) throws HibernateException {
        this.standardServiceRegistryBuilder.configure(resource);
        this.properties.putAll(this.standardServiceRegistryBuilder.getSettings());
        return this;
    }
    
    @Internal
    public StandardServiceRegistryBuilder getStandardServiceRegistryBuilder() {
        return this.standardServiceRegistryBuilder;
    }
    
    public Configuration configure(final URL url) throws HibernateException {
        this.standardServiceRegistryBuilder.configure(url);
        this.properties.putAll(this.standardServiceRegistryBuilder.getSettings());
        return this;
    }
    
    public Configuration configure(final File configFile) throws HibernateException {
        this.standardServiceRegistryBuilder.configure(configFile);
        this.properties.putAll(this.standardServiceRegistryBuilder.getSettings());
        return this;
    }
    
    public Configuration registerTypeContributor(final TypeContributor typeContributor) {
        this.typeContributorRegistrations.add(typeContributor);
        return this;
    }
    
    public Configuration registerFunctionContributor(final FunctionContributor functionContributor) {
        this.functionContributorRegistrations.add(functionContributor);
        return this;
    }
    
    public Configuration registerTypeOverride(final BasicType<?> type) {
        this.basicTypes.add(type);
        return this;
    }
    
    public Configuration registerTypeOverride(final UserType<?> type, final String[] keys) {
        if (this.userTypeRegistrations == null) {
            this.userTypeRegistrations = new ArrayList<UserTypeRegistration>();
        }
        this.userTypeRegistrations.add(metadataBuilder -> metadataBuilder.applyBasicType(type, keys));
        return this;
    }
    
    public Configuration addFile(final String xmlFile) throws MappingException {
        this.metadataSources.addFile(xmlFile);
        return this;
    }
    
    public Configuration addFile(final File xmlFile) throws MappingException {
        this.metadataSources.addFile(xmlFile);
        return this;
    }
    
    public XmlMappingBinderAccess getXmlMappingBinderAccess() {
        return this.metadataSources.getXmlMappingBinderAccess();
    }
    
    public Configuration addXmlMapping(final Binding<?> binding) {
        this.metadataSources.addXmlBinding(binding);
        return this;
    }
    
    public Configuration addCacheableFile(final File xmlFile) throws MappingException {
        this.metadataSources.addCacheableFile(xmlFile);
        return this;
    }
    
    public Configuration addCacheableFileStrictly(final File xmlFile) throws SerializationException {
        this.metadataSources.addCacheableFileStrictly(xmlFile);
        return this;
    }
    
    public Configuration addCacheableFile(final String xmlFile) throws MappingException {
        this.metadataSources.addCacheableFile(xmlFile);
        return this;
    }
    
    public Configuration addURL(final URL url) throws MappingException {
        this.metadataSources.addURL(url);
        return this;
    }
    
    public Configuration addInputStream(final InputStream xmlInputStream) throws MappingException {
        this.metadataSources.addInputStream(xmlInputStream);
        return this;
    }
    
    public Configuration addResource(final String resourceName) throws MappingException {
        this.metadataSources.addResource(resourceName);
        return this;
    }
    
    public Configuration addClass(final Class entityClass) throws MappingException {
        if (entityClass == null) {
            throw new IllegalArgumentException("The specified class cannot be null");
        }
        if (Configuration.log.isDebugEnabled()) {
            Configuration.log.debugf("adding resource mappings from class convention : %s", entityClass.getName());
        }
        return this.addResource(entityClass.getName().replace('.', '/') + ".hbm.xml");
    }
    
    public Configuration addAnnotatedClass(final Class annotatedClass) {
        this.metadataSources.addAnnotatedClass(annotatedClass);
        return this;
    }
    
    public Configuration addPackage(final String packageName) throws MappingException {
        this.metadataSources.addPackage(packageName);
        return this;
    }
    
    public Configuration addJar(final File jar) throws MappingException {
        this.metadataSources.addJar(jar);
        return this;
    }
    
    public Configuration addDirectory(final File dir) throws MappingException {
        this.metadataSources.addDirectory(dir);
        return this;
    }
    
    public Interceptor getInterceptor() {
        return this.interceptor;
    }
    
    public Configuration setInterceptor(final Interceptor interceptor) {
        this.interceptor = interceptor;
        return this;
    }
    
    public EntityNotFoundDelegate getEntityNotFoundDelegate() {
        return this.entityNotFoundDelegate;
    }
    
    public Configuration setEntityNotFoundDelegate(final EntityNotFoundDelegate entityNotFoundDelegate) {
        this.entityNotFoundDelegate = entityNotFoundDelegate;
        return this;
    }
    
    public SessionFactoryObserver getSessionFactoryObserver() {
        return this.sessionFactoryObserver;
    }
    
    public Configuration setSessionFactoryObserver(final SessionFactoryObserver sessionFactoryObserver) {
        this.sessionFactoryObserver = sessionFactoryObserver;
        return this;
    }
    
    public StatementInspector getStatementInspector() {
        return this.statementInspector;
    }
    
    public Configuration setStatementInspector(final StatementInspector statementInspector) {
        this.statementInspector = statementInspector;
        return this;
    }
    
    public CurrentTenantIdentifierResolver<Object> getCurrentTenantIdentifierResolver() {
        return this.currentTenantIdentifierResolver;
    }
    
    public Configuration setCurrentTenantIdentifierResolver(final CurrentTenantIdentifierResolver<Object> currentTenantIdentifierResolver) {
        this.currentTenantIdentifierResolver = currentTenantIdentifierResolver;
        return this;
    }
    
    public CustomEntityDirtinessStrategy getCustomEntityDirtinessStrategy() {
        return this.customEntityDirtinessStrategy;
    }
    
    public Configuration setCustomEntityDirtinessStrategy(final CustomEntityDirtinessStrategy customEntityDirtinessStrategy) {
        this.customEntityDirtinessStrategy = customEntityDirtinessStrategy;
        return this;
    }
    
    @Incubating
    public ColumnOrderingStrategy getColumnOrderingStrategy() {
        return this.columnOrderingStrategy;
    }
    
    @Incubating
    public Configuration setColumnOrderingStrategy(final ColumnOrderingStrategy columnOrderingStrategy) {
        this.columnOrderingStrategy = columnOrderingStrategy;
        return this;
    }
    
    public SessionFactory buildSessionFactory(final ServiceRegistry serviceRegistry) throws HibernateException {
        Configuration.log.debug("Building session factory using provided StandardServiceRegistry");
        final MetadataBuilder metadataBuilder = this.metadataSources.getMetadataBuilder((StandardServiceRegistry)serviceRegistry);
        if (this.implicitNamingStrategy != null) {
            metadataBuilder.applyImplicitNamingStrategy(this.implicitNamingStrategy);
        }
        if (this.physicalNamingStrategy != null) {
            metadataBuilder.applyPhysicalNamingStrategy(this.physicalNamingStrategy);
        }
        if (this.columnOrderingStrategy != null) {
            metadataBuilder.applyColumnOrderingStrategy(this.columnOrderingStrategy);
        }
        if (this.sharedCacheMode != null) {
            metadataBuilder.applySharedCacheMode(this.sharedCacheMode);
        }
        for (final TypeContributor typeContributor : this.typeContributorRegistrations) {
            metadataBuilder.applyTypes(typeContributor);
        }
        for (final FunctionContributor functionContributor : this.functionContributorRegistrations) {
            metadataBuilder.applyFunctions(functionContributor);
        }
        if (this.userTypeRegistrations != null) {
            this.userTypeRegistrations.forEach(registration -> registration.registerType(metadataBuilder));
        }
        for (final BasicType<?> basicType : this.basicTypes) {
            metadataBuilder.applyBasicType(basicType);
        }
        if (this.customFunctionDescriptors != null) {
            for (final Map.Entry<String, SqmFunctionDescriptor> entry : this.customFunctionDescriptors.entrySet()) {
                metadataBuilder.applySqlFunction(entry.getKey(), entry.getValue());
            }
        }
        if (this.auxiliaryDatabaseObjectList != null) {
            for (final AuxiliaryDatabaseObject auxiliaryDatabaseObject : this.auxiliaryDatabaseObjectList) {
                metadataBuilder.applyAuxiliaryDatabaseObject(auxiliaryDatabaseObject);
            }
        }
        if (this.attributeConverterDescriptorsByClass != null) {
            final Collection<ConverterDescriptor> values = this.attributeConverterDescriptorsByClass.values();
            final MetadataBuilder obj = metadataBuilder;
            Objects.requireNonNull(obj);
            values.forEach(obj::applyAttributeConverter);
        }
        final Metadata metadata = metadataBuilder.build();
        final SessionFactoryBuilder sessionFactoryBuilder = metadata.getSessionFactoryBuilder();
        if (this.interceptor != null && this.interceptor != EmptyInterceptor.INSTANCE) {
            sessionFactoryBuilder.applyInterceptor(this.interceptor);
        }
        if (this.entityNameResolvers != null) {
            sessionFactoryBuilder.addEntityNameResolver((EntityNameResolver[])this.entityNameResolvers.toArray(new EntityNameResolver[0]));
        }
        if (this.sessionFactoryObserver != null) {
            sessionFactoryBuilder.addSessionFactoryObservers(this.sessionFactoryObserver);
        }
        if (this.statementInspector != null) {
            sessionFactoryBuilder.applyStatementInspector(this.statementInspector);
        }
        if (this.entityNotFoundDelegate != null) {
            sessionFactoryBuilder.applyEntityNotFoundDelegate(this.entityNotFoundDelegate);
        }
        if (this.currentTenantIdentifierResolver != null) {
            sessionFactoryBuilder.applyCurrentTenantIdentifierResolver(this.currentTenantIdentifierResolver);
        }
        if (this.customEntityDirtinessStrategy != null) {
            sessionFactoryBuilder.applyCustomEntityDirtinessStrategy(this.customEntityDirtinessStrategy);
        }
        return sessionFactoryBuilder.build();
    }
    
    public SessionFactory buildSessionFactory() throws HibernateException {
        Configuration.log.debug("Building session factory using internal StandardServiceRegistryBuilder");
        this.standardServiceRegistryBuilder.applySettings(this.properties);
        final StandardServiceRegistry serviceRegistry = this.standardServiceRegistryBuilder.build();
        try {
            return this.buildSessionFactory(serviceRegistry);
        }
        catch (final Throwable t) {
            serviceRegistry.close();
            throw t;
        }
    }
    
    @Deprecated(since = "6.5", forRemoval = true)
    public Map<String, SqmFunctionDescriptor> getSqlFunctions() {
        if (this.customFunctionDescriptors == null) {
            this.customFunctionDescriptors = new HashMap<String, SqmFunctionDescriptor>();
        }
        return this.customFunctionDescriptors;
    }
    
    public Configuration addSqlFunction(final String functionName, final SqmFunctionDescriptor function) {
        if (this.customFunctionDescriptors == null) {
            this.customFunctionDescriptors = new HashMap<String, SqmFunctionDescriptor>();
        }
        this.customFunctionDescriptors.put(functionName, function);
        return this;
    }
    
    public Configuration addAuxiliaryDatabaseObject(final AuxiliaryDatabaseObject object) {
        if (this.auxiliaryDatabaseObjectList == null) {
            this.auxiliaryDatabaseObjectList = new ArrayList<AuxiliaryDatabaseObject>();
        }
        this.auxiliaryDatabaseObjectList.add(object);
        return this;
    }
    
    public Configuration addAttributeConverter(final Class<? extends AttributeConverter<?, ?>> attributeConverterClass, final boolean autoApply) {
        this.addAttributeConverter(new ClassBasedConverterDescriptor(attributeConverterClass, autoApply, this.classmateContext));
        return this;
    }
    
    public Configuration addAttributeConverter(final Class<? extends AttributeConverter<?, ?>> attributeConverterClass) {
        this.addAttributeConverter(new ClassBasedConverterDescriptor(attributeConverterClass, this.classmateContext));
        return this;
    }
    
    public Configuration addAttributeConverter(final AttributeConverter<?, ?> attributeConverter) {
        this.addAttributeConverter(new InstanceBasedConverterDescriptor(attributeConverter, this.classmateContext));
        return this;
    }
    
    public Configuration addAttributeConverter(final AttributeConverter<?, ?> attributeConverter, final boolean autoApply) {
        this.addAttributeConverter(new InstanceBasedConverterDescriptor(attributeConverter, autoApply, this.classmateContext));
        return this;
    }
    
    public Configuration addAttributeConverter(final ConverterDescriptor converterDescriptor) {
        if (this.attributeConverterDescriptorsByClass == null) {
            this.attributeConverterDescriptorsByClass = new HashMap<Class<?>, ConverterDescriptor>();
        }
        this.attributeConverterDescriptorsByClass.put(converterDescriptor.getAttributeConverterClass(), converterDescriptor);
        return this;
    }
    
    public Configuration addEntityNameResolver(final EntityNameResolver entityNameResolver) {
        if (this.entityNameResolvers == null) {
            this.entityNameResolvers = new ArrayList<EntityNameResolver>();
        }
        this.entityNameResolvers.add(entityNameResolver);
        return this;
    }
    
    public Configuration setSharedCacheMode(final SharedCacheMode sharedCacheMode) {
        this.sharedCacheMode = sharedCacheMode;
        return this;
    }
    
    public Map<String, NamedNativeQueryDefinition> getNamedSQLQueries() {
        return this.namedSqlQueries;
    }
    
    public Map<String, NamedResultSetMappingDescriptor> getSqlResultSetMappings() {
        return this.sqlResultSetMappings;
    }
    
    public Collection<NamedEntityGraphDefinition> getNamedEntityGraphs() {
        return (Collection<NamedEntityGraphDefinition>)((this.namedEntityGraphMap == null) ? Collections.emptyList() : this.namedEntityGraphMap.values());
    }
    
    public Map<String, NamedHqlQueryDefinition> getNamedQueries() {
        return this.namedQueries;
    }
    
    public Map<String, NamedProcedureCallDefinition> getNamedProcedureCallMap() {
        return this.namedProcedureCallMap;
    }
    
    public Configuration mergeProperties(final Properties properties) {
        for (final Map.Entry<Object, Object> entry : properties.entrySet()) {
            if (!properties.containsKey(entry.getKey())) {
                properties.setProperty(entry.getKey(), entry.getValue());
            }
        }
        return this;
    }
    
    static {
        log = CoreLogging.messageLogger(Configuration.class);
    }
    
    private interface UserTypeRegistration
    {
        void registerType(final MetadataBuilder p0);
    }
}
