// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.MetadataProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.JPAXMLOverriddenMetadataProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.Scanner;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.util.Collection;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.ReflectionManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.ClassLoaderAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeBeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.ManagedTypeRepresentationResolverStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.internal.StandardScanOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.MutableJpaComplianceImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ManagedTypeRepresentationResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.CacheRegionDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.AuxiliaryDatabaseObject;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.jboss.jandex.IndexView;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveDescriptorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.JavaReflectionManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.BeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.MutableJpaCompliance;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;

public class BootstrapContextImpl implements BootstrapContext
{
    private static final Logger log;
    private final StandardServiceRegistry serviceRegistry;
    private final MetadataBuildingOptions metadataBuildingOptions;
    private final TypeConfiguration typeConfiguration;
    private final SqmFunctionRegistry sqmFunctionRegistry;
    private final MutableJpaCompliance jpaCompliance;
    private final ClassLoaderAccessImpl classLoaderAccess;
    private final BeanInstanceProducer beanInstanceProducer;
    private boolean isJpaBootstrap;
    private final JavaReflectionManager hcannReflectionManager;
    private final ClassmateContext classmateContext;
    private ScanOptions scanOptions;
    private ScanEnvironment scanEnvironment;
    private Object scannerSetting;
    private ArchiveDescriptorFactory archiveDescriptorFactory;
    private IndexView jandexView;
    private HashMap<String, SqmFunctionDescriptor> sqlFunctionMap;
    private ArrayList<AuxiliaryDatabaseObject> auxiliaryDatabaseObjectList;
    private HashMap<Class<?>, ConverterDescriptor> attributeConverterDescriptorMap;
    private ArrayList<CacheRegionDefinition> cacheRegionDefinitions;
    private final ManagedTypeRepresentationResolver representationStrategySelector;
    private final Map<String, BasicType<?>> adHocBasicTypeRegistrations;
    
    public BootstrapContextImpl(final StandardServiceRegistry serviceRegistry, final MetadataBuildingOptions metadataBuildingOptions) {
        this.adHocBasicTypeRegistrations = new HashMap<String, BasicType<?>>();
        this.serviceRegistry = serviceRegistry;
        this.classmateContext = new ClassmateContext();
        this.metadataBuildingOptions = metadataBuildingOptions;
        this.classLoaderAccess = new ClassLoaderAccessImpl(serviceRegistry.getService(ClassLoaderService.class));
        this.hcannReflectionManager = this.generateHcannReflectionManager();
        final StrategySelector strategySelector = serviceRegistry.requireService(StrategySelector.class);
        final ConfigurationService configService = serviceRegistry.requireService(ConfigurationService.class);
        this.jpaCompliance = new MutableJpaComplianceImpl(configService.getSettings());
        this.scanOptions = new StandardScanOptions(configService.getSettings().get("hibernate.archive.autodetection"), false);
        this.scannerSetting = configService.getSettings().get("hibernate.archive.scanner");
        this.archiveDescriptorFactory = strategySelector.resolveStrategy(ArchiveDescriptorFactory.class, configService.getSettings().get("hibernate.archive.interpreter"));
        this.representationStrategySelector = ManagedTypeRepresentationResolverStandard.INSTANCE;
        this.typeConfiguration = new TypeConfiguration();
        this.beanInstanceProducer = new TypeBeanInstanceProducer(configService);
        this.sqmFunctionRegistry = new SqmFunctionRegistry();
    }
    
    @Override
    public StandardServiceRegistry getServiceRegistry() {
        return this.serviceRegistry;
    }
    
    @Override
    public MutableJpaCompliance getJpaCompliance() {
        return this.jpaCompliance;
    }
    
    @Override
    public TypeConfiguration getTypeConfiguration() {
        return this.typeConfiguration;
    }
    
    @Override
    public SqmFunctionRegistry getFunctionRegistry() {
        return this.sqmFunctionRegistry;
    }
    
    @Override
    public BeanInstanceProducer getCustomTypeProducer() {
        return this.beanInstanceProducer;
    }
    
    @Override
    public MetadataBuildingOptions getMetadataBuildingOptions() {
        return this.metadataBuildingOptions;
    }
    
    @Override
    public boolean isJpaBootstrap() {
        return this.isJpaBootstrap;
    }
    
    @Override
    public void markAsJpaBootstrap() {
        this.isJpaBootstrap = true;
    }
    
    @Override
    public ClassLoader getJpaTempClassLoader() {
        return this.classLoaderAccess.getJpaTempClassLoader();
    }
    
    @Override
    public ClassLoaderAccess getClassLoaderAccess() {
        return this.classLoaderAccess;
    }
    
    @Override
    public ClassmateContext getClassmateContext() {
        return this.classmateContext;
    }
    
    @Override
    public ArchiveDescriptorFactory getArchiveDescriptorFactory() {
        return this.archiveDescriptorFactory;
    }
    
    @Override
    public ScanOptions getScanOptions() {
        return this.scanOptions;
    }
    
    @Override
    public ScanEnvironment getScanEnvironment() {
        return this.scanEnvironment;
    }
    
    @Override
    public Object getScanner() {
        return this.scannerSetting;
    }
    
    @Override
    public ReflectionManager getReflectionManager() {
        return this.hcannReflectionManager;
    }
    
    @Override
    public IndexView getJandexView() {
        return this.jandexView;
    }
    
    @Override
    public Map<String, SqmFunctionDescriptor> getSqlFunctions() {
        return (this.sqlFunctionMap == null) ? Collections.emptyMap() : this.sqlFunctionMap;
    }
    
    @Override
    public Collection<AuxiliaryDatabaseObject> getAuxiliaryDatabaseObjectList() {
        return (Collection<AuxiliaryDatabaseObject>)((this.auxiliaryDatabaseObjectList == null) ? Collections.emptyList() : this.auxiliaryDatabaseObjectList);
    }
    
    @Override
    public Collection<ConverterDescriptor> getAttributeConverters() {
        return (Collection<ConverterDescriptor>)((this.attributeConverterDescriptorMap != null) ? this.attributeConverterDescriptorMap.values() : Collections.emptyList());
    }
    
    @Override
    public Collection<CacheRegionDefinition> getCacheRegionDefinitions() {
        return (Collection<CacheRegionDefinition>)((this.cacheRegionDefinitions == null) ? Collections.emptyList() : this.cacheRegionDefinitions);
    }
    
    @Override
    public void registerAdHocBasicType(final BasicType<?> basicType) {
        this.adHocBasicTypeRegistrations.put(basicType.getName(), basicType);
    }
    
    @Override
    public <T> BasicType<T> resolveAdHocBasicType(final String key) {
        return (BasicType)this.adHocBasicTypeRegistrations.get(key);
    }
    
    @Override
    public void release() {
        this.classmateContext.release();
        this.classLoaderAccess.release();
        this.scanOptions = null;
        this.scanEnvironment = null;
        this.scannerSetting = null;
        this.archiveDescriptorFactory = null;
        this.jandexView = null;
        if (this.sqlFunctionMap != null) {
            this.sqlFunctionMap.clear();
        }
        if (this.auxiliaryDatabaseObjectList != null) {
            this.auxiliaryDatabaseObjectList.clear();
        }
        if (this.attributeConverterDescriptorMap != null) {
            this.attributeConverterDescriptorMap.clear();
        }
        if (this.cacheRegionDefinitions != null) {
            this.cacheRegionDefinitions.clear();
        }
    }
    
    @Override
    public ManagedTypeRepresentationResolver getRepresentationStrategySelector() {
        return this.representationStrategySelector;
    }
    
    public void addAttributeConverterDescriptor(final ConverterDescriptor descriptor) {
        if (this.attributeConverterDescriptorMap == null) {
            this.attributeConverterDescriptorMap = new HashMap<Class<?>, ConverterDescriptor>();
        }
        final Object old = this.attributeConverterDescriptorMap.put(descriptor.getAttributeConverterClass(), descriptor);
        if (old != null) {
            throw new AssertionFailure(String.format("AttributeConverter class [%s] registered multiple times", descriptor.getAttributeConverterClass()));
        }
    }
    
    void injectJpaTempClassLoader(final ClassLoader jpaTempClassLoader) {
        BootstrapContextImpl.log.debugf("Injecting JPA temp ClassLoader [%s] into BootstrapContext; was [%s]", jpaTempClassLoader, this.getJpaTempClassLoader());
        this.classLoaderAccess.injectTempClassLoader(jpaTempClassLoader);
    }
    
    void injectScanOptions(final ScanOptions scanOptions) {
        BootstrapContextImpl.log.debugf("Injecting ScanOptions [%s] into BootstrapContext; was [%s]", scanOptions, this.scanOptions);
        this.scanOptions = scanOptions;
    }
    
    void injectScanEnvironment(final ScanEnvironment scanEnvironment) {
        BootstrapContextImpl.log.debugf("Injecting ScanEnvironment [%s] into BootstrapContext; was [%s]", scanEnvironment, this.scanEnvironment);
        this.scanEnvironment = scanEnvironment;
    }
    
    void injectScanner(final Scanner scanner) {
        BootstrapContextImpl.log.debugf("Injecting Scanner [%s] into BootstrapContext; was [%s]", scanner, this.scannerSetting);
        this.scannerSetting = scanner;
    }
    
    void injectArchiveDescriptorFactory(final ArchiveDescriptorFactory factory) {
        BootstrapContextImpl.log.debugf("Injecting ArchiveDescriptorFactory [%s] into BootstrapContext; was [%s]", factory, this.archiveDescriptorFactory);
        this.archiveDescriptorFactory = factory;
    }
    
    void injectJandexView(final IndexView jandexView) {
        BootstrapContextImpl.log.debugf("Injecting Jandex IndexView [%s] into BootstrapContext; was [%s]", jandexView, this.jandexView);
        this.jandexView = jandexView;
    }
    
    public void addSqlFunction(final String functionName, final SqmFunctionDescriptor function) {
        if (this.sqlFunctionMap == null) {
            this.sqlFunctionMap = new HashMap<String, SqmFunctionDescriptor>();
        }
        this.sqlFunctionMap.put(functionName, function);
    }
    
    public void addAuxiliaryDatabaseObject(final AuxiliaryDatabaseObject auxiliaryDatabaseObject) {
        if (this.auxiliaryDatabaseObjectList == null) {
            this.auxiliaryDatabaseObjectList = new ArrayList<AuxiliaryDatabaseObject>();
        }
        this.auxiliaryDatabaseObjectList.add(auxiliaryDatabaseObject);
    }
    
    public void addCacheRegionDefinition(final CacheRegionDefinition cacheRegionDefinition) {
        if (this.cacheRegionDefinitions == null) {
            this.cacheRegionDefinitions = new ArrayList<CacheRegionDefinition>();
        }
        this.cacheRegionDefinitions.add(cacheRegionDefinition);
    }
    
    private JavaReflectionManager generateHcannReflectionManager() {
        final JavaReflectionManager reflectionManager = new JavaReflectionManager();
        reflectionManager.setMetadataProvider(new JPAXMLOverriddenMetadataProvider(this));
        return reflectionManager;
    }
    
    static {
        log = Logger.getLogger(BootstrapContextImpl.class);
    }
}
