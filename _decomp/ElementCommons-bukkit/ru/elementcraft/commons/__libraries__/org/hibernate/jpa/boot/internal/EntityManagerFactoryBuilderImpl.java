// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.PropertiesHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.cfg.Environment;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityNotFoundException;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.HEMLogging;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.EntityNotFoundDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactoryObserver;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryBuilderImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityManagerFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.SessionFactoryBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.DelayedDropRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementToolCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.DelayedDropRegistryNotAvailableImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Stoppable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.ConnectionProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.beanvalidation.BeanValidationIntegrator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeContributor;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.spi.TypeContributorList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.internal.StandardScanOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanEnvironment;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal.ClassBasedConverterDescriptor;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import java.util.StringTokenizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.cfgxml.spi.LoadedConfig;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jdbc.internal.JdbcResourceLocalTransactionCoordinatorBuilderImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal.JtaTransactionCoordinatorBuilderImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.PersistenceUnitTransactionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.PersistenceUnitTransactionTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessHelper;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.CacheRegionDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.integrator.spi.Integrator;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.spi.IntegratorProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.internal.TcclLookupPrecedence;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.StrategyRegistrationProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.spi.StrategyRegistrationProviderList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.BootstrapServiceRegistryBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.UnloadedField;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.UnloadedClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.DefaultEnhancementContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BytecodeProvider;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MetadataBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuilderContributor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ClassTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.EnhancementContext;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.BootstrapServiceRegistry;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.EnhancementException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmRootEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmHibernateMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.BindableMappingDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binding;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.spi.MetadataBuildingProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.cfgxml.spi.MappingReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.cfgxml.spi.CfgXmlAccessService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MetadataSources;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.LogHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import javax.sql.DataSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuilderImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.spi.ManagedResources;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceRegistry;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.spi.PersistenceUnitDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.EntityManagerMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.spi.EntityManagerFactoryBuilder;

public class EntityManagerFactoryBuilderImpl implements EntityManagerFactoryBuilder
{
    private static final EntityManagerMessageLogger LOG;
    public static final String INTEGRATOR_PROVIDER = "hibernate.integrator_provider";
    public static final String STRATEGY_REGISTRATION_PROVIDERS = "hibernate.strategy_registration_provider";
    public static final String TYPE_CONTRIBUTORS = "hibernate.type_contributors";
    public static final String METADATA_BUILDER_CONTRIBUTOR = "hibernate.metadata_builder_contributor";
    public static final String JANDEX_INDEX = "hibernate.jandex_index";
    private final PersistenceUnitDescriptor persistenceUnit;
    private final Map<String, Object> configurationValues;
    private final StandardServiceRegistry standardServiceRegistry;
    private final ManagedResources managedResources;
    private final MetadataBuilderImplementor metamodelBuilder;
    private static final String IS_JTA_TXN_COORD = "local.setting.IS_JTA_TXN_COORD";
    private Object validatorFactory;
    private DataSource dataSource;
    private MetadataImplementor metadata;
    
    public EntityManagerFactoryBuilderImpl(final PersistenceUnitDescriptor persistenceUnit, final Map<String, Object> integrationSettings) {
        this(persistenceUnit, integrationSettings, null, null, null);
    }
    
    public EntityManagerFactoryBuilderImpl(final PersistenceUnitDescriptor persistenceUnit, final Map<String, Object> integrationSettings, final ClassLoader providedClassLoader) {
        this(persistenceUnit, integrationSettings, providedClassLoader, null, null);
    }
    
    public EntityManagerFactoryBuilderImpl(final PersistenceUnitDescriptor persistenceUnit, final Map<String, Object> integrationSettings, final ClassLoaderService providedClassLoaderService) {
        this(persistenceUnit, integrationSettings, null, providedClassLoaderService, null);
    }
    
    @Internal
    public EntityManagerFactoryBuilderImpl(final PersistenceUnitDescriptor persistenceUnitDescriptor, final Map<String, Object> integration, final Consumer<MergedSettings> mergedSettingsBaseline) {
        this(persistenceUnitDescriptor, integration, null, null, mergedSettingsBaseline);
    }
    
    private EntityManagerFactoryBuilderImpl(final PersistenceUnitDescriptor persistenceUnit, Map<String, Object> integrationSettings, final ClassLoader providedClassLoader, final ClassLoaderService providedClassLoaderService, final Consumer<MergedSettings> mergedSettingsBaseline) {
        LogHelper.logPersistenceUnitInformation(persistenceUnit);
        this.persistenceUnit = persistenceUnit;
        if (integrationSettings == null) {
            integrationSettings = new HashMap<String, Object>();
        }
        Map<Object, Object> mergedIntegrationSettings = null;
        final Properties properties = persistenceUnit.getProperties();
        if (properties != null) {
            mergedIntegrationSettings = new HashMap<Object, Object>(properties);
            mergedIntegrationSettings.putAll(integrationSettings);
        }
        final BootstrapServiceRegistry bsr = this.buildBootstrapServiceRegistry((Map<?, ?>)((mergedIntegrationSettings != null) ? mergedIntegrationSettings : integrationSettings), providedClassLoader, providedClassLoaderService);
        try {
            final StandardServiceRegistryBuilder ssrBuilder = this.getStandardServiceRegistryBuilder(bsr);
            final MergedSettings mergedSettings = this.mergeSettings(persistenceUnit, integrationSettings, ssrBuilder, mergedSettingsBaseline);
            if ("true".equals(mergedSettings.configurationValues.get("hibernate.transaction.flush_before_completion"))) {
                EntityManagerFactoryBuilderImpl.LOG.definingFlushBeforeCompletionIgnoredInHem("hibernate.transaction.flush_before_completion");
                mergedSettings.configurationValues.put("hibernate.transaction.flush_before_completion", "false");
            }
            ssrBuilder.applySettings(this.configurationValues = mergedSettings.getConfigurationValues());
            this.standardServiceRegistry = ssrBuilder.build();
            final MetadataSources metadataSources = new MetadataSources(this.standardServiceRegistry);
            this.metamodelBuilder = (MetadataBuilderImplementor)metadataSources.getMetadataBuilder(this.standardServiceRegistry);
            final List<ConverterDescriptor> attributeConverterDefinitions = this.applyMappingResources(metadataSources);
            this.applyMetamodelBuilderSettings(mergedSettings, attributeConverterDefinitions);
            this.applyMetadataBuilderContributor();
            final CfgXmlAccessService cfgXmlAccessService = this.standardServiceRegistry.requireService(CfgXmlAccessService.class);
            if (cfgXmlAccessService.getAggregatedConfig() != null && cfgXmlAccessService.getAggregatedConfig().getMappingReferences() != null) {
                for (final MappingReference mappingReference : cfgXmlAccessService.getAggregatedConfig().getMappingReferences()) {
                    mappingReference.apply(metadataSources);
                }
            }
            this.managedResources = MetadataBuildingProcess.prepare(metadataSources, this.metamodelBuilder.getBootstrapContext());
            final Object validatorFactory = this.configurationValues.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.validation.factory");
            if (validatorFactory == null) {
                final Object legacyValidatorFactory = this.configurationValues.get("javax.persistence.validation.factory");
                if (legacyValidatorFactory != null) {
                    DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.validation.factory", "ru.elementcraft.commons.__libraries__.jakarta.persistence.validation.factory");
                }
                this.withValidatorFactory(legacyValidatorFactory);
            }
            else {
                this.withValidatorFactory(validatorFactory);
            }
            Object propertyValue = this.configurationValues.remove("hibernate.enhancer.enableDirtyTracking");
            final boolean dirtyTrackingEnabled = propertyValue == null || Boolean.parseBoolean(propertyValue.toString());
            propertyValue = this.configurationValues.remove("hibernate.enhancer.enableLazyInitialization");
            final boolean lazyInitializationEnabled = propertyValue == null || Boolean.parseBoolean(propertyValue.toString());
            final boolean associationManagementEnabled = this.readBooleanConfigurationValue("hibernate.enhancer.enableAssociationManagement");
            if (!lazyInitializationEnabled) {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedSettingForRemoval("hibernate.enhancer.enableLazyInitialization", "true");
            }
            if (!dirtyTrackingEnabled) {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedSettingForRemoval("hibernate.enhancer.enableDirtyTracking", "true");
            }
            if (dirtyTrackingEnabled || lazyInitializationEnabled || associationManagementEnabled) {
                final EnhancementContext enhancementContext = this.getEnhancementContext(dirtyTrackingEnabled, lazyInitializationEnabled, associationManagementEnabled);
                persistenceUnit.pushClassTransformer(enhancementContext);
                final ClassTransformer classTransformer = persistenceUnit.getClassTransformer();
                if (classTransformer != null) {
                    final ClassLoader classLoader = persistenceUnit.getTempClassLoader();
                    if (classLoader == null) {
                        throw this.persistenceException("Enhancement requires a temp class loader, but none was given.");
                    }
                    for (Binding<BindableMappingDescriptor> binding : metadataSources.getXmlBindings()) {
                        final BindableMappingDescriptor root = binding.getRoot();
                        if (root instanceof JaxbHbmHibernateMapping) {
                            final JaxbHbmHibernateMapping hibernateMapping = (JaxbHbmHibernateMapping)root;
                            final String packageName = hibernateMapping.getPackage();
                            for (JaxbHbmRootEntityType clazz : hibernateMapping.getClazz()) {
                                String className;
                                if (packageName == null || packageName.isEmpty()) {
                                    className = clazz.getName();
                                }
                                else {
                                    className = packageName + "." + clazz.getName();
                                }
                                try {
                                    classTransformer.discoverTypes(classLoader, className);
                                }
                                catch (final EnhancementException ex) {
                                    EntityManagerFactoryBuilderImpl.LOG.enhancementDiscoveryFailed(className, ex);
                                }
                            }
                        }
                    }
                    for (final String annotatedClassName : metadataSources.getAnnotatedClassNames()) {
                        classTransformer.discoverTypes(classLoader, annotatedClassName);
                    }
                    for (final Class<?> annotatedClass : metadataSources.getAnnotatedClasses()) {
                        classTransformer.discoverTypes(classLoader, annotatedClass.getName());
                    }
                }
            }
            this.metamodelBuilder.applyTempClassLoader(null);
        }
        catch (final Throwable t) {
            bsr.close();
            this.cleanup();
            throw t;
        }
    }
    
    protected StandardServiceRegistryBuilder getStandardServiceRegistryBuilder(final BootstrapServiceRegistry bsr) {
        return StandardServiceRegistryBuilder.forJpa(bsr);
    }
    
    private void applyMetadataBuilderContributor() {
        final Object metadataBuilderContributorSetting = this.configurationValues.get("hibernate.metadata_builder_contributor");
        if (metadataBuilderContributorSetting != null) {
            final MetadataBuilderContributor metadataBuilderContributor = this.loadSettingInstance("hibernate.metadata_builder_contributor", metadataBuilderContributorSetting, MetadataBuilderContributor.class);
            if (metadataBuilderContributor != null) {
                metadataBuilderContributor.contribute(this.metamodelBuilder);
            }
        }
        this.metamodelBuilder.getBootstrapContext().getServiceRegistry().requireService(ClassLoaderService.class).loadJavaServices(MetadataBuilderContributor.class).forEach(contributor -> contributor.contribute(this.metamodelBuilder));
    }
    
    public Map<Object, Object> getConfigurationValues() {
        return Collections.unmodifiableMap((Map<?, ?>)this.configurationValues);
    }
    
    private boolean readBooleanConfigurationValue(final String propertyName) {
        final Object propertyValue = this.configurationValues.remove(propertyName);
        return propertyValue != null && Boolean.parseBoolean(propertyValue.toString());
    }
    
    protected EnhancementContext getEnhancementContext(final boolean dirtyTrackingEnabled, final boolean lazyInitializationEnabled, final boolean associationManagementEnabled) {
        final Object propValue = this.configurationValues.get("hibernate.enhancer.bytecodeprovider.instance");
        if (propValue != null && !(propValue instanceof BytecodeProvider)) {
            throw this.persistenceException("Property hibernate.enhancer.bytecodeprovider.instance was set to '" + propValue + "', which is not compatible with the expected type " + BytecodeProvider.class);
        }
        final BytecodeProvider overriddenBytecodeProvider = (BytecodeProvider)propValue;
        return new DefaultEnhancementContext() {
            @Override
            public boolean isEntityClass(final UnloadedClass classDescriptor) {
                return EntityManagerFactoryBuilderImpl.this.managedResources.getAnnotatedClassNames().contains(classDescriptor.getName()) && super.isEntityClass(classDescriptor);
            }
            
            @Override
            public boolean isCompositeClass(final UnloadedClass classDescriptor) {
                return EntityManagerFactoryBuilderImpl.this.managedResources.getAnnotatedClassNames().contains(classDescriptor.getName()) && super.isCompositeClass(classDescriptor);
            }
            
            @Override
            public boolean doBiDirectionalAssociationManagement(final UnloadedField field) {
                return associationManagementEnabled;
            }
            
            @Override
            public boolean doDirtyCheckingInline(final UnloadedClass classDescriptor) {
                return dirtyTrackingEnabled;
            }
            
            @Override
            public boolean hasLazyLoadableAttributes(final UnloadedClass classDescriptor) {
                return lazyInitializationEnabled;
            }
            
            @Override
            public boolean isLazyLoadable(final UnloadedField field) {
                return lazyInitializationEnabled;
            }
            
            @Override
            public boolean doExtendedEnhancement(final UnloadedClass classDescriptor) {
                return false;
            }
            
            @Override
            public BytecodeProvider getBytecodeProvider() {
                return overriddenBytecodeProvider;
            }
        };
    }
    
    private BootstrapServiceRegistry buildBootstrapServiceRegistry(final Map<?, ?> integrationSettings, final ClassLoader providedClassLoader, final ClassLoaderService providedClassLoaderService) {
        final BootstrapServiceRegistryBuilder bsrBuilder = new BootstrapServiceRegistryBuilder();
        this.applyIntegrationProvider(integrationSettings, bsrBuilder);
        final StrategyRegistrationProviderList strategyRegistrationProviderList = (StrategyRegistrationProviderList)integrationSettings.get("hibernate.strategy_registration_provider");
        if (strategyRegistrationProviderList != null) {
            for (final StrategyRegistrationProvider strategyRegistrationProvider : strategyRegistrationProviderList.getStrategyRegistrationProviders()) {
                bsrBuilder.applyStrategySelectors(strategyRegistrationProvider);
            }
        }
        this.configureClassLoading(integrationSettings, providedClassLoader, providedClassLoaderService, bsrBuilder);
        return bsrBuilder.build();
    }
    
    private void configureClassLoading(final Map<?, ?> integrationSettings, final ClassLoader providedClassLoader, final ClassLoaderService providedClassLoaderService, final BootstrapServiceRegistryBuilder bsrBuilder) {
        if (providedClassLoaderService != null) {
            bsrBuilder.applyClassLoaderService(providedClassLoaderService);
            return;
        }
        if (this.persistenceUnit.getClassLoader() != null) {
            bsrBuilder.applyClassLoader(this.persistenceUnit.getClassLoader());
        }
        if (providedClassLoader != null) {
            bsrBuilder.applyClassLoader(providedClassLoader);
        }
        final Object classLoadersSetting = integrationSettings.get("hibernate.classLoaders");
        if (classLoadersSetting != null) {
            if (classLoadersSetting instanceof Collection) {
                final Collection<ClassLoader> classLoaders = (Collection<ClassLoader>)classLoadersSetting;
                for (final ClassLoader classLoader : classLoaders) {
                    bsrBuilder.applyClassLoader(classLoader);
                }
            }
            else if (classLoadersSetting.getClass().isArray()) {
                for (final ClassLoader classLoader2 : (ClassLoader[])classLoadersSetting) {
                    bsrBuilder.applyClassLoader(classLoader2);
                }
            }
            else if (classLoadersSetting instanceof ClassLoader) {
                bsrBuilder.applyClassLoader((ClassLoader)classLoadersSetting);
            }
        }
        final Properties puProperties = this.persistenceUnit.getProperties();
        if (puProperties != null) {
            final TcclLookupPrecedence tcclLookupPrecedence = TcclLookupPrecedence.from(puProperties);
            if (tcclLookupPrecedence != null) {
                bsrBuilder.applyTcclLookupPrecedence(tcclLookupPrecedence);
            }
        }
    }
    
    private void applyIntegrationProvider(final Map<?, ?> integrationSettings, final BootstrapServiceRegistryBuilder bsrBuilder) {
        final Object integrationSetting = integrationSettings.get("hibernate.integrator_provider");
        if (integrationSetting == null) {
            return;
        }
        final IntegratorProvider integratorProvider = this.loadSettingInstance("hibernate.integrator_provider", integrationSetting, IntegratorProvider.class);
        if (integratorProvider != null) {
            for (final Integrator integrator : integratorProvider.getIntegrators()) {
                bsrBuilder.applyIntegrator(integrator);
            }
        }
    }
    
    private MergedSettings mergeSettings(final PersistenceUnitDescriptor persistenceUnit, final Map<String, Object> integrationSettings, final StandardServiceRegistryBuilder ssrBuilder, final Consumer<MergedSettings> mergedSettingsBaseline) {
        final MergedSettings mergedSettings = new MergedSettings();
        if (mergedSettingsBaseline != null) {
            mergedSettingsBaseline.accept(mergedSettings);
        }
        mergedSettings.processPersistenceUnitDescriptorProperties(persistenceUnit);
        String cfgXmlResourceName = mergedSettings.configurationValues.remove("hibernate.cfg_xml_file");
        if (StringHelper.isEmpty(cfgXmlResourceName)) {
            cfgXmlResourceName = integrationSettings.get("hibernate.cfg_xml_file");
        }
        if (StringHelper.isNotEmpty(cfgXmlResourceName)) {
            this.processHibernateConfigXmlResources(ssrBuilder, mergedSettings, cfgXmlResourceName);
        }
        this.normalizeSettings(persistenceUnit, integrationSettings, mergedSettings);
        final Iterator<Map.Entry<String, Object>> itr = mergedSettings.configurationValues.entrySet().iterator();
        while (itr.hasNext()) {
            final Map.Entry<String, Object> entry = itr.next();
            if (entry.getValue() == null) {
                itr.remove();
                break;
            }
            if (!(entry.getValue() instanceof String)) {
                continue;
            }
            final String keyString = entry.getKey();
            final String valueString = entry.getValue();
            if (keyString.startsWith("hibernate.classcache")) {
                mergedSettings.addCacheRegionDefinition(this.parseCacheRegionDefinitionEntry(keyString.substring("hibernate.classcache".length() + 1), valueString, CacheRegionDefinition.CacheRegionType.ENTITY));
            }
            else {
                if (!keyString.startsWith("hibernate.collectioncache")) {
                    continue;
                }
                mergedSettings.addCacheRegionDefinition(this.parseCacheRegionDefinitionEntry(keyString.substring("hibernate.collectioncache".length() + 1), entry.getValue(), CacheRegionDefinition.CacheRegionType.COLLECTION));
            }
        }
        return mergedSettings;
    }
    
    private void normalizeSettings(final PersistenceUnitDescriptor persistenceUnit, final Map<String, Object> integrationSettings, final MergedSettings mergedSettings) {
        final HashMap<String, Object> integrationSettingsCopy = new HashMap<String, Object>(integrationSettings);
        this.normalizeConnectionAccessUserAndPass(integrationSettingsCopy, mergedSettings);
        this.normalizeTransactionCoordinator(persistenceUnit, integrationSettingsCopy, mergedSettings);
        this.normalizeDataAccess(integrationSettingsCopy, mergedSettings, persistenceUnit);
        final Object intgValidationMode = integrationSettingsCopy.remove("javax.persistence.validation.mode");
        final Object jakartaIntgValidationMode = integrationSettingsCopy.remove("ru.elementcraft.commons.__libraries__.jakarta.persistence.validation.mode");
        if (jakartaIntgValidationMode != null) {
            mergedSettings.configurationValues.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.validation.mode", jakartaIntgValidationMode);
        }
        else if (intgValidationMode != null) {
            DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.validation.mode", "ru.elementcraft.commons.__libraries__.jakarta.persistence.validation.mode");
            mergedSettings.configurationValues.put("javax.persistence.validation.mode", intgValidationMode);
        }
        else if (persistenceUnit.getValidationMode() != null) {
            mergedSettings.configurationValues.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.validation.mode", persistenceUnit.getValidationMode());
        }
        final Object intgCacheMode = integrationSettingsCopy.remove("javax.persistence.sharedCache.mode");
        final Object jakartaIntgCacheMode = integrationSettingsCopy.remove("ru.elementcraft.commons.__libraries__.jakarta.persistence.sharedCache.mode");
        if (jakartaIntgCacheMode != null) {
            mergedSettings.configurationValues.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.sharedCache.mode", jakartaIntgCacheMode);
        }
        else if (intgCacheMode != null) {
            DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.sharedCache.mode", "ru.elementcraft.commons.__libraries__.jakarta.persistence.sharedCache.mode");
            mergedSettings.configurationValues.put("javax.persistence.sharedCache.mode", intgCacheMode);
        }
        else if (persistenceUnit.getSharedCacheMode() != null) {
            mergedSettings.configurationValues.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.sharedCache.mode", persistenceUnit.getSharedCacheMode());
        }
        for (final Map.Entry<String, Object> entry : integrationSettingsCopy.entrySet()) {
            if (entry.getKey() == null) {
                continue;
            }
            if (entry.getValue() == null) {
                mergedSettings.configurationValues.remove(entry.getKey());
            }
            else {
                mergedSettings.configurationValues.put(entry.getKey(), entry.getValue());
            }
        }
    }
    
    private void normalizeConnectionAccessUserAndPass(final HashMap<?, ?> integrationSettingsCopy, final MergedSettings mergedSettings) {
        final Object effectiveUser = NullnessHelper.coalesceSuppliedValues(() -> integrationSettingsCopy.remove("hibernate.connection.username"), () -> integrationSettingsCopy.remove("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.user"), () -> {
            final Object setting = integrationSettingsCopy.remove("javax.persistence.jdbc.user");
            if (setting != null) {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.jdbc.user", "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.user");
            }
            return setting;
        }, () -> this.extractPuProperty(this.persistenceUnit, "hibernate.connection.username"), () -> this.extractPuProperty(this.persistenceUnit, "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.user"), () -> {
            final Object setting2 = this.extractPuProperty(this.persistenceUnit, "javax.persistence.jdbc.user");
            if (setting2 != null) {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.jdbc.user", "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.user");
            }
            return setting2;
        });
        final Object effectivePass = NullnessHelper.coalesceSuppliedValues(() -> integrationSettingsCopy.remove("hibernate.connection.password"), () -> integrationSettingsCopy.remove("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.password"), () -> {
            final Object setting3 = integrationSettingsCopy.remove("javax.persistence.jdbc.password");
            if (setting3 != null) {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.jdbc.password", "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.password");
            }
            return setting3;
        }, () -> this.extractPuProperty(this.persistenceUnit, "hibernate.connection.password"), () -> this.extractPuProperty(this.persistenceUnit, "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.password"), () -> {
            final Object setting4 = this.extractPuProperty(this.persistenceUnit, "javax.persistence.jdbc.password");
            if (setting4 != null) {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.jdbc.password", "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.password");
            }
            return setting4;
        });
        if (effectiveUser != null || effectivePass != null) {
            this.applyUserAndPass(effectiveUser, effectivePass, mergedSettings);
        }
    }
    
    private <T> T extractPuProperty(final PersistenceUnitDescriptor persistenceUnit, final String propertyName) {
        return (T)((persistenceUnit.getProperties() == null) ? null : persistenceUnit.getProperties().get(propertyName));
    }
    
    private void applyUserAndPass(final Object effectiveUser, final Object effectivePass, final MergedSettings mergedSettings) {
        if (effectiveUser != null) {
            mergedSettings.configurationValues.put("hibernate.connection.username", effectiveUser);
            mergedSettings.configurationValues.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.user", effectiveUser);
            mergedSettings.configurationValues.put("javax.persistence.jdbc.user", effectiveUser);
        }
        if (effectivePass != null) {
            mergedSettings.configurationValues.put("hibernate.connection.password", effectivePass);
            mergedSettings.configurationValues.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.password", effectivePass);
            mergedSettings.configurationValues.put("javax.persistence.jdbc.password", effectivePass);
        }
    }
    
    private void normalizeTransactionCoordinator(final PersistenceUnitDescriptor persistenceUnit, final HashMap<?, ?> integrationSettingsCopy, final MergedSettings mergedSettings) {
        PersistenceUnitTransactionType txnType = null;
        Object intgTxnType = integrationSettingsCopy.remove("ru.elementcraft.commons.__libraries__.jakarta.persistence.transactionType");
        if (intgTxnType == null) {
            intgTxnType = integrationSettingsCopy.remove("javax.persistence.transactionType");
            if (intgTxnType != null) {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.transactionType", "ru.elementcraft.commons.__libraries__.jakarta.persistence.transactionType");
            }
        }
        if (intgTxnType != null) {
            txnType = PersistenceUnitTransactionTypeHelper.interpretTransactionType(intgTxnType);
        }
        else if (persistenceUnit.getTransactionType() != null) {
            txnType = persistenceUnit.getTransactionType();
        }
        else {
            Object puPropTxnType = mergedSettings.configurationValues.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.transactionType");
            if (puPropTxnType == null) {
                puPropTxnType = mergedSettings.configurationValues.get("javax.persistence.transactionType");
                if (puPropTxnType != null) {
                    DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.transactionType", "ru.elementcraft.commons.__libraries__.jakarta.persistence.transactionType");
                }
            }
            if (puPropTxnType != null) {
                txnType = PersistenceUnitTransactionTypeHelper.interpretTransactionType(puPropTxnType);
            }
        }
        if (txnType == null) {
            EntityManagerFactoryBuilderImpl.LOG.debug("PersistenceUnitTransactionType not specified - falling back to RESOURCE_LOCAL");
            txnType = PersistenceUnitTransactionType.RESOURCE_LOCAL;
        }
        final boolean hasTxStrategy = mergedSettings.configurationValues.containsKey("hibernate.transaction.coordinator_class");
        boolean definiteJtaCoordinator;
        if (hasTxStrategy) {
            EntityManagerFactoryBuilderImpl.LOG.overridingTransactionStrategyDangerous("hibernate.transaction.coordinator_class");
            final Object strategy = mergedSettings.configurationValues.get("hibernate.transaction.coordinator_class");
            definiteJtaCoordinator = (strategy instanceof TransactionCoordinatorBuilder && ((TransactionCoordinatorBuilder)strategy).isJta());
        }
        else if (txnType == PersistenceUnitTransactionType.JTA) {
            mergedSettings.configurationValues.put("hibernate.transaction.coordinator_class", JtaTransactionCoordinatorBuilderImpl.class);
            definiteJtaCoordinator = true;
        }
        else {
            if (txnType != PersistenceUnitTransactionType.RESOURCE_LOCAL) {
                throw new IllegalStateException("Could not determine TransactionCoordinator strategy to use");
            }
            mergedSettings.configurationValues.put("hibernate.transaction.coordinator_class", JdbcResourceLocalTransactionCoordinatorBuilderImpl.class);
            definiteJtaCoordinator = false;
        }
        mergedSettings.configurationValues.put("local.setting.IS_JTA_TXN_COORD", definiteJtaCoordinator);
    }
    
    private void normalizeDataAccess(final HashMap<?, ?> integrationSettingsCopy, final MergedSettings mergedSettings, final PersistenceUnitDescriptor persistenceUnit) {
        if (this.dataSource != null) {
            this.applyDataSource(this.dataSource, null, integrationSettingsCopy, mergedSettings);
            return;
        }
        if (integrationSettingsCopy.containsKey("hibernate.connection.datasource")) {
            final Object dataSourceRef = integrationSettingsCopy.remove("hibernate.connection.datasource");
            if (dataSourceRef != null) {
                this.applyDataSource(dataSourceRef, null, integrationSettingsCopy, mergedSettings);
                return;
            }
        }
        if (integrationSettingsCopy.containsKey("ru.elementcraft.commons.__libraries__.jakarta.persistence.jtaDataSource")) {
            final Object dataSourceRef = integrationSettingsCopy.remove("ru.elementcraft.commons.__libraries__.jakarta.persistence.jtaDataSource");
            if (dataSourceRef != null) {
                this.applyDataSource(dataSourceRef, true, integrationSettingsCopy, mergedSettings);
                return;
            }
        }
        if (integrationSettingsCopy.containsKey("javax.persistence.jtaDataSource")) {
            DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.jtaDataSource", "ru.elementcraft.commons.__libraries__.jakarta.persistence.jtaDataSource");
            final Object dataSourceRef = integrationSettingsCopy.remove("javax.persistence.jtaDataSource");
            if (dataSourceRef != null) {
                this.applyDataSource(dataSourceRef, true, integrationSettingsCopy, mergedSettings);
                return;
            }
        }
        if (integrationSettingsCopy.containsKey("ru.elementcraft.commons.__libraries__.jakarta.persistence.nonJtaDataSource")) {
            final Object dataSourceRef = integrationSettingsCopy.remove("ru.elementcraft.commons.__libraries__.jakarta.persistence.nonJtaDataSource");
            this.applyDataSource(dataSourceRef, false, integrationSettingsCopy, mergedSettings);
            return;
        }
        if (integrationSettingsCopy.containsKey("javax.persistence.nonJtaDataSource")) {
            DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.nonJtaDataSource", "ru.elementcraft.commons.__libraries__.jakarta.persistence.nonJtaDataSource");
            final Object dataSourceRef = integrationSettingsCopy.remove("javax.persistence.nonJtaDataSource");
            this.applyDataSource(dataSourceRef, false, integrationSettingsCopy, mergedSettings);
            return;
        }
        if (integrationSettingsCopy.containsKey("hibernate.connection.url")) {
            final Object integrationJdbcUrl = integrationSettingsCopy.get("hibernate.connection.url");
            if (integrationJdbcUrl != null) {
                this.applyJdbcSettings(integrationJdbcUrl, NullnessHelper.coalesceSuppliedValues(() -> ConfigurationHelper.getString("hibernate.connection.driver_class", integrationSettingsCopy), () -> ConfigurationHelper.getString("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.driver", integrationSettingsCopy), () -> {
                    final String driver2 = ConfigurationHelper.getString("javax.persistence.jdbc.driver", integrationSettingsCopy);
                    if (driver2 != null) {
                        DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.jdbc.driver", "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.driver");
                    }
                    return driver2;
                }, () -> ConfigurationHelper.getString("hibernate.connection.driver_class", mergedSettings.configurationValues), () -> ConfigurationHelper.getString("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.driver", mergedSettings.configurationValues), () -> {
                    final String driver3 = ConfigurationHelper.getString("javax.persistence.jdbc.driver", mergedSettings.configurationValues);
                    if (driver3 != null) {
                        DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.jdbc.driver", "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.driver");
                    }
                    return driver3;
                }), integrationSettingsCopy, mergedSettings);
                return;
            }
        }
        if (integrationSettingsCopy.containsKey("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.url")) {
            final Object integrationJdbcUrl = integrationSettingsCopy.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.url");
            if (integrationJdbcUrl != null) {
                this.applyJdbcSettings(integrationJdbcUrl, NullnessHelper.coalesceSuppliedValues(() -> ConfigurationHelper.getString("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.driver", integrationSettingsCopy), () -> ConfigurationHelper.getString("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.driver", mergedSettings.configurationValues)), integrationSettingsCopy, mergedSettings);
                return;
            }
        }
        if (integrationSettingsCopy.containsKey("javax.persistence.jdbc.url")) {
            DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.jdbc.url", "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.url");
            final Object integrationJdbcUrl = integrationSettingsCopy.get("javax.persistence.jdbc.url");
            if (integrationJdbcUrl != null) {
                this.applyJdbcSettings(integrationJdbcUrl, NullnessHelper.coalesceSuppliedValues(() -> {
                    final String driver4 = ConfigurationHelper.getString("javax.persistence.jdbc.driver", integrationSettingsCopy);
                    if (driver4 != null) {
                        DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.jdbc.driver", "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.driver");
                    }
                    return driver4;
                }, () -> {
                    final String driver5 = ConfigurationHelper.getString("javax.persistence.jdbc.driver", mergedSettings.configurationValues);
                    if (driver5 != null) {
                        DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.jdbc.driver", "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.driver");
                    }
                    return driver5;
                }), integrationSettingsCopy, mergedSettings);
                return;
            }
        }
        if (persistenceUnit.getJtaDataSource() != null) {
            this.applyDataSource(persistenceUnit.getJtaDataSource(), true, integrationSettingsCopy, mergedSettings);
            return;
        }
        if (persistenceUnit.getNonJtaDataSource() != null) {
            this.applyDataSource(persistenceUnit.getNonJtaDataSource(), false, integrationSettingsCopy, mergedSettings);
            return;
        }
        if (mergedSettings.configurationValues.containsKey("hibernate.connection.url")) {
            final Object url = mergedSettings.configurationValues.get("hibernate.connection.url");
            if (url != null && (!(url instanceof String) || StringHelper.isNotEmpty((String)url))) {
                this.applyJdbcSettings(url, ConfigurationHelper.getString("hibernate.connection.driver_class", mergedSettings.configurationValues), integrationSettingsCopy, mergedSettings);
                return;
            }
        }
        if (mergedSettings.configurationValues.containsKey("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.url")) {
            final Object url = mergedSettings.configurationValues.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.url");
            if (url != null && (!(url instanceof String) || StringHelper.isNotEmpty((String)url))) {
                this.applyJdbcSettings(url, ConfigurationHelper.getString("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.driver", mergedSettings.configurationValues), integrationSettingsCopy, mergedSettings);
                return;
            }
        }
        if (mergedSettings.configurationValues.containsKey("javax.persistence.jdbc.url")) {
            DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.jdbc.url", "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.url");
            final Object url = mergedSettings.configurationValues.get("javax.persistence.jdbc.url");
            if (url != null && (!(url instanceof String) || StringHelper.isNotEmpty((String)url))) {
                final String driver = ConfigurationHelper.getString("javax.persistence.jdbc.driver", mergedSettings.configurationValues);
                if (driver != null) {
                    DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.jdbc.driver", "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.driver");
                }
                this.applyJdbcSettings(url, driver, integrationSettingsCopy, mergedSettings);
            }
        }
    }
    
    private void applyDataSource(final Object dataSourceRef, final Boolean useJtaDataSource, final HashMap<?, ?> integrationSettingsCopy, final MergedSettings mergedSettings) {
        final boolean isJtaTransactionCoordinator = mergedSettings.configurationValues.remove("local.setting.IS_JTA_TXN_COORD");
        final boolean isJta = (useJtaDataSource == null) ? isJtaTransactionCoordinator : useJtaDataSource;
        String emfKey;
        String jakartaEmfKey;
        String inverseEmfKey;
        String jakartaInverseEmfKey;
        if (isJta) {
            emfKey = "javax.persistence.jtaDataSource";
            jakartaEmfKey = "ru.elementcraft.commons.__libraries__.jakarta.persistence.jtaDataSource";
            inverseEmfKey = "javax.persistence.nonJtaDataSource";
            jakartaInverseEmfKey = "ru.elementcraft.commons.__libraries__.jakarta.persistence.nonJtaDataSource";
        }
        else {
            emfKey = "javax.persistence.nonJtaDataSource";
            jakartaEmfKey = "ru.elementcraft.commons.__libraries__.jakarta.persistence.nonJtaDataSource";
            inverseEmfKey = "javax.persistence.jtaDataSource";
            jakartaInverseEmfKey = "ru.elementcraft.commons.__libraries__.jakarta.persistence.jtaDataSource";
        }
        mergedSettings.configurationValues.put(emfKey, dataSourceRef);
        mergedSettings.configurationValues.put(jakartaEmfKey, dataSourceRef);
        this.cleanUpConfigKeys(integrationSettingsCopy, mergedSettings, inverseEmfKey, jakartaInverseEmfKey, "javax.persistence.jdbc.driver", "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.driver", "hibernate.connection.driver_class", "javax.persistence.jdbc.url", "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.url", "hibernate.connection.url");
        this.cleanUpConfigKeys(integrationSettingsCopy, "hibernate.connection.datasource", "javax.persistence.jtaDataSource", "ru.elementcraft.commons.__libraries__.jakarta.persistence.jtaDataSource", "javax.persistence.nonJtaDataSource", "ru.elementcraft.commons.__libraries__.jakarta.persistence.nonJtaDataSource");
        mergedSettings.configurationValues.put("hibernate.connection.datasource", dataSourceRef);
    }
    
    private void cleanUpConfigKeys(final HashMap<?, ?> integrationSettingsCopy, final MergedSettings mergedSettings, final String... keys) {
        for (final String key : keys) {
            final Object removedIntgSetting = integrationSettingsCopy.remove(key);
            if (removedIntgSetting != null) {
                EntityManagerFactoryBuilderImpl.LOG.debugf("Removed integration override setting [%s] due to normalization", key);
            }
            final Object removedMergedSetting = mergedSettings.configurationValues.remove(key);
            if (removedMergedSetting != null) {
                EntityManagerFactoryBuilderImpl.LOG.debugf("Removed merged setting [%s] due to normalization", key);
            }
        }
    }
    
    private void cleanUpConfigKeys(final Map<?, ?> settings, final String... keys) {
        for (final String key : keys) {
            settings.remove(key);
        }
    }
    
    private void applyJdbcSettings(final Object url, final String driver, final HashMap<?, ?> integrationSettingsCopy, final MergedSettings mergedSettings) {
        mergedSettings.configurationValues.put("hibernate.connection.url", url);
        mergedSettings.configurationValues.put("javax.persistence.jdbc.url", url);
        mergedSettings.configurationValues.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.url", url);
        if (driver != null) {
            mergedSettings.configurationValues.put("hibernate.connection.driver_class", driver);
            mergedSettings.configurationValues.put("javax.persistence.jdbc.driver", driver);
            mergedSettings.configurationValues.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.driver", driver);
        }
        else {
            mergedSettings.configurationValues.remove("hibernate.connection.driver_class");
            mergedSettings.configurationValues.remove("javax.persistence.jdbc.driver");
            mergedSettings.configurationValues.remove("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.driver");
        }
        this.cleanUpConfigKeys(integrationSettingsCopy, "hibernate.connection.driver_class", "javax.persistence.jdbc.driver", "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.driver", "hibernate.connection.url", "javax.persistence.jdbc.url", "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.url", "hibernate.connection.username", "javax.persistence.jdbc.user", "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.user", "hibernate.connection.password", "javax.persistence.jdbc.password", "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.password");
        this.cleanUpConfigKeys(integrationSettingsCopy, mergedSettings, "hibernate.connection.datasource", "javax.persistence.jtaDataSource", "ru.elementcraft.commons.__libraries__.jakarta.persistence.jtaDataSource", "javax.persistence.nonJtaDataSource", "ru.elementcraft.commons.__libraries__.jakarta.persistence.nonJtaDataSource");
    }
    
    private void processHibernateConfigXmlResources(final StandardServiceRegistryBuilder ssrBuilder, final MergedSettings mergedSettings, final String cfgXmlResourceName) {
        final LoadedConfig loadedConfig = ssrBuilder.getConfigLoader().loadConfigXmlResource(cfgXmlResourceName);
        mergedSettings.processHibernateConfigXmlResources(loadedConfig);
        ssrBuilder.getAggregatedCfgXml().merge(loadedConfig);
    }
    
    private CacheRegionDefinition parseCacheRegionDefinitionEntry(final String role, final String value, final CacheRegionDefinition.CacheRegionType cacheType) {
        final StringTokenizer params = new StringTokenizer(value, ";, ");
        if (!params.hasMoreTokens()) {
            final StringBuilder error = new StringBuilder("Illegal usage of ");
            if (cacheType == CacheRegionDefinition.CacheRegionType.ENTITY) {
                error.append("hibernate.classcache").append(": ").append("hibernate.classcache");
            }
            else {
                error.append("hibernate.collectioncache").append(": ").append("hibernate.collectioncache");
            }
            error.append('.').append(role).append(' ').append(value).append(".  Was expecting configuration (usage[,region[,lazy]]), but found none");
            throw this.persistenceException(error.toString());
        }
        final String usage = params.nextToken();
        String region = null;
        if (params.hasMoreTokens()) {
            region = params.nextToken();
        }
        boolean lazyProperty = true;
        if (cacheType == CacheRegionDefinition.CacheRegionType.ENTITY) {
            if (params.hasMoreTokens()) {
                lazyProperty = "all".equalsIgnoreCase(params.nextToken());
            }
        }
        else {
            lazyProperty = false;
        }
        return new CacheRegionDefinition(cacheType, role, usage, region, lazyProperty);
    }
    
    private List<ConverterDescriptor> applyMappingResources(final MetadataSources metadataSources) {
        List<ConverterDescriptor> converterDescriptors = null;
        final List<Class<? extends AttributeConverter<?, ?>>> loadedAnnotatedClasses = this.configurationValues.remove("hibernate.loaded_classes");
        if (loadedAnnotatedClasses != null) {
            for (final Class<? extends AttributeConverter<?, ?>> cls : loadedAnnotatedClasses) {
                if (AttributeConverter.class.isAssignableFrom(cls)) {
                    if (converterDescriptors == null) {
                        converterDescriptors = new ArrayList<ConverterDescriptor>();
                    }
                    converterDescriptors.add(new ClassBasedConverterDescriptor(cls, this.metamodelBuilder.getBootstrapContext().getClassmateContext()));
                }
                else {
                    metadataSources.addAnnotatedClass(cls);
                }
            }
        }
        final String explicitHbmXmls = this.configurationValues.remove("hibernate.hbm_xml_files");
        if (explicitHbmXmls != null) {
            for (final String hbmXml : StringHelper.split(", ", explicitHbmXmls)) {
                metadataSources.addResource(hbmXml);
            }
        }
        final List<String> explicitOrmXmlList = this.configurationValues.remove("hibernate.orm_xml_files");
        if (explicitOrmXmlList != null) {
            final List<String> list = explicitOrmXmlList;
            Objects.requireNonNull(metadataSources);
            list.forEach(metadataSources::addResource);
        }
        return converterDescriptors;
    }
    
    private void applyMetamodelBuilderSettings(final MergedSettings mergedSettings, final List<ConverterDescriptor> converterDescriptors) {
        this.metamodelBuilder.getBootstrapContext().markAsJpaBootstrap();
        if (this.persistenceUnit.getTempClassLoader() != null) {
            this.metamodelBuilder.applyTempClassLoader(this.persistenceUnit.getTempClassLoader());
        }
        this.metamodelBuilder.applyScanEnvironment(new StandardJpaScanEnvironmentImpl(this.persistenceUnit));
        this.metamodelBuilder.applyScanOptions(new StandardScanOptions(this.configurationValues.get("hibernate.archive.autodetection"), this.persistenceUnit.isExcludeUnlistedClasses()));
        if (mergedSettings.cacheRegionDefinitions != null) {
            final List<CacheRegionDefinition> cacheRegionDefinitions = mergedSettings.cacheRegionDefinitions;
            final MetadataBuilderImplementor metamodelBuilder = this.metamodelBuilder;
            Objects.requireNonNull(metamodelBuilder);
            cacheRegionDefinitions.forEach(metamodelBuilder::applyCacheRegionDefinition);
        }
        this.applyTypeContributors();
        if (converterDescriptors != null) {
            final MetadataBuilderImplementor metamodelBuilder2 = this.metamodelBuilder;
            Objects.requireNonNull(metamodelBuilder2);
            converterDescriptors.forEach(metamodelBuilder2::applyAttributeConverter);
        }
    }
    
    private void applyTypeContributors() {
        final TypeContributorList typeContributorList = this.configurationValues.remove("hibernate.type_contributors");
        if (typeContributorList != null) {
            final List<TypeContributor> typeContributors = typeContributorList.getTypeContributors();
            final MetadataBuilderImplementor metamodelBuilder = this.metamodelBuilder;
            Objects.requireNonNull(metamodelBuilder);
            typeContributors.forEach(metamodelBuilder::applyTypes);
        }
        final Collection<TypeContributor> loadJavaServices = this.metamodelBuilder.getBootstrapContext().getServiceRegistry().requireService(ClassLoaderService.class).loadJavaServices(TypeContributor.class);
        final MetadataBuilderImplementor metamodelBuilder2 = this.metamodelBuilder;
        Objects.requireNonNull(metamodelBuilder2);
        loadJavaServices.forEach(metamodelBuilder2::applyTypes);
    }
    
    public MetadataImplementor getMetadata() {
        return this.metadata;
    }
    
    @Override
    public ManagedResources getManagedResources() {
        return this.managedResources;
    }
    
    @Override
    public MetadataImplementor metadata() {
        if (this.metadata == null) {
            this.metadata = MetadataBuildingProcess.complete(this.managedResources, this.metamodelBuilder.getBootstrapContext(), this.metamodelBuilder.getMetadataBuildingOptions());
        }
        return this.metadata;
    }
    
    @Override
    public EntityManagerFactoryBuilder withValidatorFactory(final Object validatorFactory) {
        this.validatorFactory = validatorFactory;
        if (validatorFactory != null) {
            BeanValidationIntegrator.validateFactory(validatorFactory);
        }
        return this;
    }
    
    @Override
    public EntityManagerFactoryBuilder withDataSource(final DataSource dataSource) {
        this.dataSource = dataSource;
        return this;
    }
    
    @Override
    public void cancel() {
        this.cleanup();
    }
    
    private void cleanup() {
        if (this.standardServiceRegistry instanceof ServiceRegistryImplementor && this.standardServiceRegistry instanceof ServiceBinding.ServiceLifecycleOwner) {
            final ServiceRegistryImplementor serviceRegistry = (ServiceRegistryImplementor)this.standardServiceRegistry;
            final ServiceBinding.ServiceLifecycleOwner lifecycleOwner = (ServiceBinding.ServiceLifecycleOwner)serviceRegistry;
            final ServiceBinding<ConnectionProvider> binding = serviceRegistry.locateServiceBinding(ConnectionProvider.class);
            if (binding != null && binding.getService() instanceof Stoppable) {
                lifecycleOwner.stopService(binding);
                binding.setService(null);
            }
        }
    }
    
    @Override
    public void generateSchema() {
        try {
            final SessionFactoryBuilder sfBuilder = this.metadata().getSessionFactoryBuilder();
            this.populateSfBuilder(sfBuilder, this.standardServiceRegistry);
            SchemaManagementToolCoordinator.process(this.metadata, this.standardServiceRegistry, this.configurationValues, DelayedDropRegistryNotAvailableImpl.INSTANCE);
        }
        catch (final Exception e) {
            throw this.persistenceException("Error performing schema management", e);
        }
        finally {
            this.cancel();
        }
    }
    
    @Override
    public EntityManagerFactory build() {
        boolean success = false;
        try {
            final SessionFactoryBuilder sfBuilder = this.metadata().getSessionFactoryBuilder();
            this.populateSfBuilder(sfBuilder, this.standardServiceRegistry);
            try {
                final EntityManagerFactory emf = sfBuilder.build();
                success = true;
                return emf;
            }
            catch (final Exception e) {
                throw this.persistenceException("Unable to build Hibernate SessionFactory", e);
            }
        }
        finally {
            if (!success) {
                this.cleanup();
            }
        }
    }
    
    protected void populateSfBuilder(final SessionFactoryBuilder sfBuilder, final StandardServiceRegistry ssr) {
        final StrategySelector strategySelector = ssr.requireService(StrategySelector.class);
        final boolean jtaTransactionAccessEnabled = this.readBooleanConfigurationValue("hibernate.jta.allowTransactionAccess");
        if (!jtaTransactionAccessEnabled) {
            ((SessionFactoryBuilderImplementor)sfBuilder).disableJtaTransactionAccess();
        }
        final boolean allowRefreshDetachedEntity = this.readBooleanConfigurationValue("hibernate.allow_refresh_detached_entity");
        if (!allowRefreshDetachedEntity) {
            ((SessionFactoryBuilderImplementor)sfBuilder).disableRefreshDetachedEntity();
        }
        final Object sessionFactoryObserverSetting = this.configurationValues.remove("hibernate.session_factory_observer");
        if (sessionFactoryObserverSetting != null) {
            final SessionFactoryObserver suppliedSessionFactoryObserver = strategySelector.resolveStrategy(SessionFactoryObserver.class, sessionFactoryObserverSetting);
            sfBuilder.addSessionFactoryObservers(suppliedSessionFactoryObserver);
        }
        sfBuilder.addSessionFactoryObservers(ServiceRegistryCloser.INSTANCE);
        sfBuilder.applyEntityNotFoundDelegate(JpaEntityNotFoundDelegate.INSTANCE);
        if (this.validatorFactory != null) {
            sfBuilder.applyValidatorFactory(this.validatorFactory);
        }
    }
    
    private PersistenceException persistenceException(final String message) {
        return this.persistenceException(message, null);
    }
    
    protected PersistenceException persistenceException(final String message, final Exception cause) {
        return new PersistenceException(this.getExceptionHeader() + message, (Throwable)cause);
    }
    
    private String getExceptionHeader() {
        return "[PersistenceUnit: " + this.persistenceUnit.getName() + "] ";
    }
    
    private <T> T loadSettingInstance(final String settingName, final Object settingValue, final Class<T> clazz) {
        T instance = null;
        Class<? extends T> instanceClass = null;
        if (clazz.isAssignableFrom(settingValue.getClass())) {
            instance = (T)settingValue;
        }
        else if (settingValue instanceof Class) {
            instanceClass = (Class)settingValue;
        }
        else {
            if (!(settingValue instanceof String)) {
                throw new IllegalArgumentException("The provided " + settingName + " setting value [" + settingValue + "] is not supported");
            }
            final String settingStringValue = (String)settingValue;
            if (this.standardServiceRegistry != null) {
                instanceClass = this.standardServiceRegistry.requireService(ClassLoaderService.class).classForName(settingStringValue);
            }
            else {
                try {
                    instanceClass = (Class<? extends T>)Class.forName(settingStringValue);
                }
                catch (final ClassNotFoundException e) {
                    throw new IllegalArgumentException("Can't load class: " + settingStringValue, (Throwable)e);
                }
            }
        }
        if (instanceClass != null) {
            try {
                instance = (T)instanceClass.newInstance();
            }
            catch (final InstantiationException | IllegalAccessException e2) {
                throw new IllegalArgumentException("The " + clazz.getSimpleName() + " class [" + instanceClass + "] could not be instantiated", (Throwable)e2);
            }
        }
        return instance;
    }
    
    protected StandardServiceRegistry getStandardServiceRegistry() {
        return this.standardServiceRegistry;
    }
    
    static {
        LOG = HEMLogging.messageLogger(EntityManagerFactoryBuilderImpl.class);
    }
    
    private static class JpaEntityNotFoundDelegate implements EntityNotFoundDelegate, Serializable
    {
        public static final JpaEntityNotFoundDelegate INSTANCE;
        
        @Override
        public void handleEntityNotFound(final String entityName, final Object id) {
            throw new EntityNotFoundException("Unable to find " + entityName + " with id " + id);
        }
        
        static {
            INSTANCE = new JpaEntityNotFoundDelegate();
        }
    }
    
    private static class ServiceRegistryCloser implements SessionFactoryObserver
    {
        public static final ServiceRegistryCloser INSTANCE;
        
        @Override
        public void sessionFactoryCreated(final SessionFactory sessionFactory) {
        }
        
        @Override
        public void sessionFactoryClosed(final SessionFactory sessionFactory) {
            final SessionFactoryImplementor sfi = (SessionFactoryImplementor)sessionFactory;
            sfi.getServiceRegistry().destroy();
            final ServiceRegistry basicRegistry = sfi.getServiceRegistry().getParentServiceRegistry();
            ((ServiceRegistryImplementor)basicRegistry).destroy();
        }
        
        static {
            INSTANCE = new ServiceRegistryCloser();
        }
    }
    
    public static class MergedSettings
    {
        private final Map<String, Object> configurationValues;
        private List<CacheRegionDefinition> cacheRegionDefinitions;
        
        private MergedSettings() {
            (this.configurationValues = new ConcurrentHashMap<String, Object>(16, 0.75f, 1)).putAll(PropertiesHelper.map(Environment.getProperties()));
        }
        
        public void processPersistenceUnitDescriptorProperties(final PersistenceUnitDescriptor persistenceUnit) {
            if (persistenceUnit.getProperties() != null) {
                this.configurationValues.putAll(PropertiesHelper.map(persistenceUnit.getProperties()));
            }
            this.configurationValues.put("hibernate.persistenceUnitName", persistenceUnit.getName());
        }
        
        public void processHibernateConfigXmlResources(final LoadedConfig loadedConfig) {
            if (!this.configurationValues.containsKey("hibernate.session_factory_name")) {
                final String sfName = loadedConfig.getSessionFactoryName();
                if (sfName != null) {
                    this.configurationValues.put("hibernate.session_factory_name", sfName);
                }
            }
            this.configurationValues.putAll(loadedConfig.getConfigurationValues());
        }
        
        public Map<String, Object> getConfigurationValues() {
            return this.configurationValues;
        }
        
        private void addCacheRegionDefinition(final CacheRegionDefinition cacheRegionDefinition) {
            if (this.cacheRegionDefinitions == null) {
                this.cacheRegionDefinitions = new ArrayList<CacheRegionDefinition>();
            }
            this.cacheRegionDefinitions.add(cacheRegionDefinition);
        }
    }
}
