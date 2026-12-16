// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal.ClassBasedConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEntityListeners;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbMappedSuperclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEntity;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbPersistenceUnitDefaults;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbPersistenceUnitMetadata;
import java.util.Collection;
import java.util.ArrayList;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEntityMappings;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEntityListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.ManagedType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.ClassmateContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.ClassLoaderAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import java.io.Serializable;

public class XMLContext implements Serializable
{
    private static final CoreMessageLogger LOG;
    private final ClassLoaderAccess classLoaderAccess;
    private final ClassmateContext classmateContext;
    private Default globalDefaults;
    private final Map<String, ManagedType> managedTypeOverride;
    private final Map<String, JaxbEntityListener> entityListenerOverride;
    private final Map<String, Default> defaultsOverride;
    private final List<JaxbEntityMappings> defaultElements;
    private final List<String> defaultEntityListeners;
    private boolean hasContext;
    private final List<ConverterDescriptor> converterDescriptors;
    
    public XMLContext(final BootstrapContext bootstrapContext) {
        this(bootstrapContext.getClassLoaderAccess(), bootstrapContext.getClassmateContext());
    }
    
    public XMLContext(final ClassLoaderAccess classLoaderAccess, final ClassmateContext classmateContext) {
        this.managedTypeOverride = new HashMap<String, ManagedType>();
        this.entityListenerOverride = new HashMap<String, JaxbEntityListener>();
        this.defaultsOverride = new HashMap<String, Default>();
        this.defaultElements = new ArrayList<JaxbEntityMappings>();
        this.defaultEntityListeners = new ArrayList<String>();
        this.hasContext = false;
        this.converterDescriptors = new ArrayList<ConverterDescriptor>();
        this.classLoaderAccess = classLoaderAccess;
        this.classmateContext = classmateContext;
    }
    
    public List<String> addDocument(final JaxbEntityMappings entityMappings) {
        this.hasContext = true;
        final List<String> addedClasses = new ArrayList<String>();
        final JaxbPersistenceUnitMetadata metadata = entityMappings.getPersistenceUnitMetadata();
        if (metadata != null) {
            if (this.globalDefaults == null) {
                (this.globalDefaults = new Default()).setMetadataComplete((metadata.getXmlMappingMetadataComplete() != null) ? Boolean.TRUE : null);
                final JaxbPersistenceUnitDefaults defaultElement = metadata.getPersistenceUnitDefaults();
                if (defaultElement != null) {
                    this.globalDefaults.setSchema(defaultElement.getSchema());
                    this.globalDefaults.setCatalog(defaultElement.getCatalog());
                    this.globalDefaults.setAccess(defaultElement.getAccess());
                    this.globalDefaults.setCascadePersist((defaultElement.getCascadePersist() != null) ? Boolean.TRUE : null);
                    this.globalDefaults.setDelimitedIdentifiers((defaultElement.getDelimitedIdentifiers() != null) ? Boolean.TRUE : null);
                    this.defaultEntityListeners.addAll(this.addEntityListenerClasses(defaultElement.getEntityListeners(), null, addedClasses));
                }
            }
            else {
                XMLContext.LOG.duplicateMetadata();
            }
        }
        final Default entityMappingDefault = new Default();
        final String packageName = entityMappings.getPackage();
        entityMappingDefault.setPackageName(packageName);
        entityMappingDefault.setSchema(entityMappings.getSchema());
        entityMappingDefault.setCatalog(entityMappings.getCatalog());
        entityMappingDefault.setAccess(entityMappings.getAccess());
        this.defaultElements.add(entityMappings);
        this.setLocalAttributeConverterDefinitions(entityMappings.getConverters(), packageName);
        this.addClass(entityMappings.getEntities(), packageName, entityMappingDefault, addedClasses);
        this.addClass(entityMappings.getMappedSuperclasses(), packageName, entityMappingDefault, addedClasses);
        this.addClass(entityMappings.getEmbeddables(), packageName, entityMappingDefault, addedClasses);
        return addedClasses;
    }
    
    private void addClass(final List<? extends ManagedType> managedTypes, final String packageName, final Default defaults, final List<String> addedClasses) {
        for (final ManagedType element : managedTypes) {
            final String className = buildSafeClassName(element.getClazz(), packageName);
            if (this.managedTypeOverride.containsKey(className)) {
                throw new IllegalStateException("Duplicate XML entry for " + className);
            }
            addedClasses.add(className);
            this.managedTypeOverride.put(className, element);
            final Default mergedDefaults = new Default();
            mergedDefaults.overrideWithCatalogAndSchema(defaults);
            final Default fileDefaults = new Default();
            fileDefaults.setMetadataComplete(element.isMetadataComplete());
            fileDefaults.setAccess(element.getAccess());
            mergedDefaults.overrideWithCatalogAndSchema(fileDefaults);
            this.defaultsOverride.put(className, mergedDefaults);
            XMLContext.LOG.debugf("Adding XML overriding information for %s", className);
            if (element instanceof JaxbEntity) {
                this.addEntityListenerClasses(((JaxbEntity)element).getEntityListeners(), packageName, addedClasses);
            }
            else {
                if (!(element instanceof JaxbMappedSuperclass)) {
                    continue;
                }
                this.addEntityListenerClasses(((JaxbMappedSuperclass)element).getEntityListeners(), packageName, addedClasses);
            }
        }
    }
    
    private List<String> addEntityListenerClasses(final JaxbEntityListeners listeners, final String packageName, final List<String> addedClasses) {
        final List<String> localAddedClasses = new ArrayList<String>();
        if (listeners != null) {
            final List<JaxbEntityListener> elements = listeners.getEntityListener();
            for (final JaxbEntityListener listener : elements) {
                final String listenerClassName = buildSafeClassName(listener.getClazz(), packageName);
                if (this.entityListenerOverride.containsKey(listenerClassName)) {
                    XMLContext.LOG.duplicateListener(listenerClassName);
                }
                else {
                    localAddedClasses.add(listenerClassName);
                    this.entityListenerOverride.put(listenerClassName, listener);
                }
            }
        }
        XMLContext.LOG.debugf("Adding XML overriding information for listeners: %s", localAddedClasses);
        addedClasses.addAll(localAddedClasses);
        return localAddedClasses;
    }
    
    private void setLocalAttributeConverterDefinitions(final List<JaxbConverter> converterElements, final String packageName) {
        for (final JaxbConverter converterElement : converterElements) {
            final String className = converterElement.getClazz();
            final boolean autoApply = Boolean.TRUE.equals(converterElement.isAutoApply());
            try {
                final Class<? extends AttributeConverter<?, ?>> attributeConverterClass = this.classLoaderAccess.classForName(buildSafeClassName(className, packageName));
                this.converterDescriptors.add(new ClassBasedConverterDescriptor(attributeConverterClass, autoApply, this.classmateContext));
            }
            catch (final ClassLoadingException e) {
                throw new AnnotationException("Unable to locate specified AttributeConverter implementation class : " + className, (Throwable)e);
            }
            catch (final Exception e2) {
                throw new AnnotationException("Unable to instantiate specified AttributeConverter implementation class : " + className, (Throwable)e2);
            }
        }
    }
    
    public static String buildSafeClassName(String className, final String defaultPackageName) {
        if (className.indexOf(46) < 0 && StringHelper.isNotEmpty(defaultPackageName)) {
            className = StringHelper.qualify(defaultPackageName, className);
        }
        return className;
    }
    
    public static String buildSafeClassName(final String className, final Default defaults) {
        return buildSafeClassName(className, defaults.getPackageName());
    }
    
    public Default getDefaultWithoutGlobalCatalogAndSchema(final String className) {
        final Default xmlDefault = new Default();
        xmlDefault.overrideWithoutCatalogAndSchema(this.globalDefaults);
        if (className != null) {
            final Default entityMappingOverriding = this.defaultsOverride.get(className);
            xmlDefault.overrideWithCatalogAndSchema(entityMappingOverriding);
        }
        return xmlDefault;
    }
    
    public Default getDefaultWithGlobalCatalogAndSchema() {
        final Default xmlDefault = new Default();
        xmlDefault.overrideWithCatalogAndSchema(this.globalDefaults);
        return xmlDefault;
    }
    
    public ManagedType getManagedTypeOverride(final String className) {
        return this.managedTypeOverride.get(className);
    }
    
    public JaxbEntityListener getEntityListenerOverride(final String className) {
        return this.entityListenerOverride.get(className);
    }
    
    public List<JaxbEntityMappings> getAllDocuments() {
        return this.defaultElements;
    }
    
    public boolean hasContext() {
        return this.hasContext;
    }
    
    public void applyDiscoveredAttributeConverters(final ConverterRegistry converterRegistry) {
        for (final ConverterDescriptor descriptor : this.converterDescriptors) {
            converterRegistry.addAttributeConverter(descriptor);
        }
        this.converterDescriptors.clear();
    }
    
    public List<String> getDefaultEntityListeners() {
        return this.defaultEntityListeners;
    }
    
    static {
        LOG = CoreLogging.messageLogger(XMLContext.class);
    }
    
    public static class Default implements Serializable
    {
        private AccessType access;
        private String packageName;
        private String schema;
        private String catalog;
        private Boolean metadataComplete;
        private Boolean cascadePersist;
        private Boolean delimitedIdentifier;
        
        public AccessType getAccess() {
            return this.access;
        }
        
        protected void setAccess(final AccessType access) {
            this.access = access;
        }
        
        public String getCatalog() {
            return this.catalog;
        }
        
        protected void setCatalog(final String catalog) {
            this.catalog = catalog;
        }
        
        public String getPackageName() {
            return this.packageName;
        }
        
        protected void setPackageName(final String packageName) {
            this.packageName = packageName;
        }
        
        public String getSchema() {
            return this.schema;
        }
        
        protected void setSchema(final String schema) {
            this.schema = schema;
        }
        
        public Boolean getMetadataComplete() {
            return this.metadataComplete;
        }
        
        public boolean canUseJavaAnnotations() {
            return this.metadataComplete == null || !this.metadataComplete;
        }
        
        protected void setMetadataComplete(final Boolean metadataComplete) {
            this.metadataComplete = metadataComplete;
        }
        
        public Boolean getCascadePersist() {
            return this.cascadePersist;
        }
        
        void setCascadePersist(final Boolean cascadePersist) {
            this.cascadePersist = cascadePersist;
        }
        
        public void overrideWithCatalogAndSchema(final Default override) {
            this.overrideWithoutCatalogAndSchema(override);
            if (override != null) {
                if (override.getSchema() != null) {
                    this.schema = override.getSchema();
                }
                if (override.getCatalog() != null) {
                    this.catalog = override.getCatalog();
                }
            }
        }
        
        public void overrideWithoutCatalogAndSchema(final Default globalDefault) {
            if (globalDefault != null) {
                if (globalDefault.getAccess() != null) {
                    this.access = globalDefault.getAccess();
                }
                if (globalDefault.getPackageName() != null) {
                    this.packageName = globalDefault.getPackageName();
                }
                if (globalDefault.getDelimitedIdentifier() != null) {
                    this.delimitedIdentifier = globalDefault.getDelimitedIdentifier();
                }
                if (globalDefault.getMetadataComplete() != null) {
                    this.metadataComplete = globalDefault.getMetadataComplete();
                }
                if (globalDefault.getCascadePersist() != null) {
                    this.cascadePersist = globalDefault.getCascadePersist();
                }
            }
        }
        
        public void setDelimitedIdentifiers(final Boolean delimitedIdentifier) {
            this.delimitedIdentifier = delimitedIdentifier;
        }
        
        public Boolean getDelimitedIdentifier() {
            return this.delimitedIdentifier;
        }
    }
}
