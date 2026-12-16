// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.annotations;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.MappedSuperclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.InheritanceState;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.AnnotationBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.JpaOrmXmlPersistenceUnitDefaultAware;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Converter;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEntityMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.BindableMappingDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binding;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.MetadataProviderInjector;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.JPAXMLOverriddenMetadataProvider;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.spi.ManagedResources;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import java.util.List;
import java.util.LinkedHashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.ReflectionManager;
import ru.elementcraft.commons.__libraries__.org.jboss.jandex.IndexView;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.MetadataBuildingContextRootImpl;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.MetadataSourceProcessor;

public class AnnotationMetadataSourceProcessorImpl implements MetadataSourceProcessor
{
    private static final Logger log;
    private final MetadataBuildingContextRootImpl rootMetadataBuildingContext;
    private final IndexView jandexView;
    private final ReflectionManager reflectionManager;
    private final LinkedHashSet<String> annotatedPackages;
    private final List<XClass> xClasses;
    private final ClassLoaderService classLoaderService;
    
    public AnnotationMetadataSourceProcessorImpl(final ManagedResources managedResources, final MetadataBuildingContextRootImpl rootMetadataBuildingContext, final IndexView jandexView) {
        this.annotatedPackages = new LinkedHashSet<String>();
        this.xClasses = new ArrayList<XClass>();
        this.rootMetadataBuildingContext = rootMetadataBuildingContext;
        this.jandexView = jandexView;
        this.reflectionManager = rootMetadataBuildingContext.getBootstrapContext().getReflectionManager();
        if (CollectionHelper.isNotEmpty(managedResources.getAnnotatedPackageNames())) {
            this.annotatedPackages.addAll((Collection<?>)managedResources.getAnnotatedPackageNames());
        }
        final ConverterRegistry converterRegistry = rootMetadataBuildingContext.getMetadataCollector().getConverterRegistry();
        this.classLoaderService = rootMetadataBuildingContext.getBuildingOptions().getServiceRegistry().requireService(ClassLoaderService.class);
        final MetadataBuildingOptions metadataBuildingOptions = rootMetadataBuildingContext.getBuildingOptions();
        if (metadataBuildingOptions.isXmlMappingEnabled()) {
            final JPAXMLOverriddenMetadataProvider jpaMetadataProvider = (JPAXMLOverriddenMetadataProvider)((MetadataProviderInjector)this.reflectionManager).getMetadataProvider();
            for (final Binding<?> xmlBinding : managedResources.getXmlMappingBindings()) {
                final Object root = xmlBinding.getRoot();
                if (!(root instanceof JaxbEntityMappings)) {
                    continue;
                }
                final JaxbEntityMappings entityMappings = (JaxbEntityMappings)xmlBinding.getRoot();
                final List<String> classNames = jpaMetadataProvider.getXMLContext().addDocument(entityMappings);
                for (final String className : classNames) {
                    this.xClasses.add(this.toXClass(className, this.reflectionManager, this.classLoaderService));
                }
            }
            jpaMetadataProvider.getXMLContext().applyDiscoveredAttributeConverters(converterRegistry);
        }
        for (final String className2 : managedResources.getAnnotatedClassNames()) {
            final Class<?> annotatedClass = this.classLoaderService.classForName(className2);
            this.categorizeAnnotatedClass(annotatedClass, converterRegistry);
        }
        for (final Class<?> annotatedClass2 : managedResources.getAnnotatedClassReferences()) {
            this.categorizeAnnotatedClass(annotatedClass2, converterRegistry);
        }
    }
    
    public static void processAdditionalMappings(final List<Class<?>> additionalClasses, final List<JaxbEntityMappings> additionalJaxbMappings, final MetadataBuildingContextRootImpl rootMetadataBuildingContext) {
        final AnnotationMetadataSourceProcessorImpl processor = new AnnotationMetadataSourceProcessorImpl(rootMetadataBuildingContext);
        if (additionalJaxbMappings != null && rootMetadataBuildingContext.getBuildingOptions().isXmlMappingEnabled()) {
            final ConverterRegistry converterRegistry = rootMetadataBuildingContext.getMetadataCollector().getConverterRegistry();
            final MetadataProviderInjector injector = (MetadataProviderInjector)processor.reflectionManager;
            final JPAXMLOverriddenMetadataProvider metadataProvider = (JPAXMLOverriddenMetadataProvider)injector.getMetadataProvider();
            for (int i = 0; i < additionalJaxbMappings.size(); ++i) {
                final List<String> classNames = metadataProvider.getXMLContext().addDocument(additionalJaxbMappings.get(i));
                for (final String className : classNames) {
                    final XClass xClass = processor.toXClass(className, processor.reflectionManager, processor.classLoaderService);
                    processor.xClasses.add(xClass);
                }
            }
            metadataProvider.getXMLContext().applyDiscoveredAttributeConverters(converterRegistry);
        }
        for (int j = 0; j < additionalClasses.size(); ++j) {
            final XClass xClass2 = processor.reflectionManager.toXClass(additionalClasses.get(j));
            if (!xClass2.isAnnotationPresent(Entity.class)) {
                AnnotationMetadataSourceProcessorImpl.log.debugf("@Entity not found on additional entity class - `%s`", new Object[0]);
            }
            else {
                processor.xClasses.add(xClass2);
            }
        }
        processor.processEntityHierarchies(new LinkedHashSet<String>());
    }
    
    private AnnotationMetadataSourceProcessorImpl(final MetadataBuildingContextRootImpl rootMetadataBuildingContext) {
        this.annotatedPackages = new LinkedHashSet<String>();
        this.xClasses = new ArrayList<XClass>();
        this.rootMetadataBuildingContext = rootMetadataBuildingContext;
        this.jandexView = null;
        this.reflectionManager = rootMetadataBuildingContext.getBootstrapContext().getReflectionManager();
        this.classLoaderService = rootMetadataBuildingContext.getBuildingOptions().getServiceRegistry().getService(ClassLoaderService.class);
    }
    
    private void categorizeAnnotatedClass(final Class<?> annotatedClass, final ConverterRegistry converterRegistry) {
        final XClass xClass = this.reflectionManager.toXClass(annotatedClass);
        if (xClass.isAnnotationPresent(Converter.class)) {
            converterRegistry.addAttributeConverter((Class<? extends AttributeConverter<?, ?>>)annotatedClass);
        }
        else {
            this.xClasses.add(xClass);
        }
    }
    
    private XClass toXClass(final String className, final ReflectionManager reflectionManager, final ClassLoaderService cls) {
        return reflectionManager.toXClass(cls.classForName(className));
    }
    
    @Override
    public void prepare() {
        ((JpaOrmXmlPersistenceUnitDefaultAware)this.rootMetadataBuildingContext.getBuildingOptions()).apply(new JpaOrmXmlPersistenceUnitDefaultAware.JpaOrmXmlPersistenceUnitDefaults() {
            final Map<?, ?> persistenceUnitDefaults = AnnotationMetadataSourceProcessorImpl.this.reflectionManager.getDefaults();
            
            @Override
            public String getDefaultSchemaName() {
                return StringHelper.nullIfEmpty((String)this.persistenceUnitDefaults.get("schema"));
            }
            
            @Override
            public String getDefaultCatalogName() {
                return StringHelper.nullIfEmpty((String)this.persistenceUnitDefaults.get("catalog"));
            }
            
            @Override
            public boolean shouldImplicitlyQuoteIdentifiers() {
                final Object isDelimited = this.persistenceUnitDefaults.get("delimited-identifier");
                return isDelimited == Boolean.TRUE;
            }
        });
        this.rootMetadataBuildingContext.getMetadataCollector().getDatabase().adjustDefaultNamespace(this.rootMetadataBuildingContext.getBuildingOptions().getMappingDefaults().getImplicitCatalogName(), this.rootMetadataBuildingContext.getBuildingOptions().getMappingDefaults().getImplicitSchemaName());
        AnnotationBinder.bindDefaults(this.rootMetadataBuildingContext);
        for (final String annotatedPackage : this.annotatedPackages) {
            AnnotationBinder.bindPackage(this.classLoaderService, annotatedPackage, this.rootMetadataBuildingContext);
        }
    }
    
    @Override
    public void processTypeDefinitions() {
    }
    
    @Override
    public void processQueryRenames() {
    }
    
    @Override
    public void processNamedQueries() {
    }
    
    @Override
    public void processAuxiliaryDatabaseObjectDefinitions() {
    }
    
    @Override
    public void processIdentifierGenerators() {
    }
    
    @Override
    public void processFilterDefinitions() {
    }
    
    @Override
    public void processFetchProfiles() {
    }
    
    @Override
    public void prepareForEntityHierarchyProcessing() {
    }
    
    @Override
    public void processEntityHierarchies(final Set<String> processedEntityNames) {
        final List<XClass> orderedClasses = this.orderAndFillHierarchy(this.xClasses);
        final Map<XClass, InheritanceState> inheritanceStatePerClass = AnnotationBinder.buildInheritanceStates(orderedClasses, this.rootMetadataBuildingContext);
        for (final XClass clazz : orderedClasses) {
            if (processedEntityNames.contains(clazz.getName())) {
                AnnotationMetadataSourceProcessorImpl.log.debugf("Skipping annotated class processing of entity [%s], as it has already been processed", clazz);
            }
            else {
                AnnotationBinder.bindClass(clazz, inheritanceStatePerClass, this.rootMetadataBuildingContext);
                AnnotationBinder.bindFetchProfilesForClass(clazz, this.rootMetadataBuildingContext);
                processedEntityNames.add(clazz.getName());
            }
        }
    }
    
    private List<XClass> orderAndFillHierarchy(final List<XClass> classes) {
        final boolean debug = AnnotationMetadataSourceProcessorImpl.log.isDebugEnabled();
        final LinkedHashSet<XClass> orderedClasses = CollectionHelper.linkedSetOfSize(classes.size() * 2);
        final List<XClass> clazzHierarchy = new ArrayList<XClass>();
        for (final XClass clazz : classes) {
            if (clazz.isAnnotationPresent(MappedSuperclass.class)) {
                if (!debug) {
                    continue;
                }
                AnnotationMetadataSourceProcessorImpl.log.debugf("Skipping explicit MappedSuperclass %s, the class will be discovered analyzing the implementing class", clazz);
            }
            else {
                if (orderedClasses.contains(clazz)) {
                    continue;
                }
                clazzHierarchy.clear();
                clazzHierarchy.add(clazz);
                for (XClass superClass = clazz.getSuperclass(); superClass != null && !this.reflectionManager.equals(superClass, Object.class); superClass = superClass.getSuperclass()) {
                    if (superClass.isAnnotationPresent(Entity.class) || superClass.isAnnotationPresent(MappedSuperclass.class)) {
                        if (orderedClasses.contains(superClass)) {
                            break;
                        }
                        clazzHierarchy.add(superClass);
                    }
                }
                for (int i = clazzHierarchy.size() - 1; i >= 0; --i) {
                    orderedClasses.add(clazzHierarchy.get(i));
                }
            }
        }
        final ArrayList<XClass> workingCopy = new ArrayList<XClass>(orderedClasses);
        final List<XClass> newList = new ArrayList<XClass>(orderedClasses.size());
        while (!workingCopy.isEmpty()) {
            final XClass clazz2 = workingCopy.get(0);
            this.orderHierarchy(workingCopy, newList, orderedClasses, clazz2);
        }
        return newList;
    }
    
    private void orderHierarchy(final List<XClass> copy, final List<XClass> newList, final LinkedHashSet<XClass> original, final XClass clazz) {
        if (clazz != null && !Object.class.getName().equals(clazz.getName())) {
            this.orderHierarchy(copy, newList, original, clazz.getSuperclass());
            if (original.contains(clazz)) {
                if (!newList.contains(clazz)) {
                    newList.add(clazz);
                }
                copy.remove(clazz);
            }
        }
    }
    
    @Override
    public void postProcessEntityHierarchies() {
        for (final String annotatedPackage : this.annotatedPackages) {
            AnnotationBinder.bindFetchProfilesForPackage(this.classLoaderService, annotatedPackage, this.rootMetadataBuildingContext);
        }
    }
    
    @Override
    public void processResultSetMappings() {
    }
    
    @Override
    public void finishUp() {
    }
    
    static {
        log = Logger.getLogger(AnnotationMetadataSourceProcessorImpl.class);
    }
}
