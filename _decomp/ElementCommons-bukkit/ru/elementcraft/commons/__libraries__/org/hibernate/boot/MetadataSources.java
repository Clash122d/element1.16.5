// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.net.URL;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.InputStreamAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.SerializationException;
import java.io.File;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.XmlSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal.XmlSources;
import java.util.HashMap;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuilderImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuilderFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.MetadataBuilderImpl;
import java.util.Collection;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.BootstrapServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.BootstrapServiceRegistryBuilder;
import java.util.Map;
import java.util.LinkedHashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.BindableMappingDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binding;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.XmlMappingBinderAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import java.io.Serializable;

public class MetadataSources implements Serializable
{
    private static final CoreMessageLogger LOG;
    private final ServiceRegistry serviceRegistry;
    private final ClassLoaderService classLoaderService;
    private XmlMappingBinderAccess xmlMappingBinderAccess;
    private List<Binding<BindableMappingDescriptor>> xmlBindings;
    private LinkedHashSet<Class<?>> annotatedClasses;
    private LinkedHashSet<String> annotatedClassNames;
    private LinkedHashSet<String> annotatedPackages;
    private Map<String, Class<?>> extraQueryImports;
    
    public MetadataSources() {
        this(new BootstrapServiceRegistryBuilder().build());
    }
    
    public MetadataSources(final ServiceRegistry serviceRegistry) {
        this(serviceRegistry, null);
    }
    
    public MetadataSources(final ServiceRegistry serviceRegistry, final XmlMappingBinderAccess xmlMappingBinderAccess) {
        if (!isExpectedServiceRegistryType(serviceRegistry) && MetadataSources.LOG.isDebugEnabled()) {
            MetadataSources.LOG.debugf("Unexpected ServiceRegistry type [%s] encountered during building of MetadataSources; may cause problems later attempting to construct MetadataBuilder", serviceRegistry.getClass().getName());
        }
        this.serviceRegistry = serviceRegistry;
        this.classLoaderService = serviceRegistry.getService(ClassLoaderService.class);
        this.xmlMappingBinderAccess = xmlMappingBinderAccess;
    }
    
    protected static boolean isExpectedServiceRegistryType(final ServiceRegistry serviceRegistry) {
        return serviceRegistry instanceof BootstrapServiceRegistry || serviceRegistry instanceof StandardServiceRegistry;
    }
    
    public XmlMappingBinderAccess getXmlMappingBinderAccess() {
        if (this.xmlMappingBinderAccess == null) {
            this.xmlMappingBinderAccess = new XmlMappingBinderAccess(this.serviceRegistry);
        }
        return this.xmlMappingBinderAccess;
    }
    
    public List<Binding<BindableMappingDescriptor>> getXmlBindings() {
        return (this.xmlBindings == null) ? Collections.emptyList() : this.xmlBindings;
    }
    
    public Collection<String> getAnnotatedPackages() {
        return (Collection<String>)((this.annotatedPackages == null) ? Collections.emptySet() : this.annotatedPackages);
    }
    
    public Collection<Class<?>> getAnnotatedClasses() {
        return (Collection<Class<?>>)((this.annotatedClasses == null) ? Collections.emptySet() : this.annotatedClasses);
    }
    
    public Collection<String> getAnnotatedClassNames() {
        return (Collection<String>)((this.annotatedClassNames == null) ? Collections.emptySet() : this.annotatedClassNames);
    }
    
    public Map<String, Class<?>> getExtraQueryImports() {
        return this.extraQueryImports;
    }
    
    public ServiceRegistry getServiceRegistry() {
        return this.serviceRegistry;
    }
    
    public MetadataBuilder getMetadataBuilder() {
        return this.getCustomBuilderOrDefault(new MetadataBuilderImpl(this));
    }
    
    @Internal
    public MetadataBuilder getMetadataBuilder(final StandardServiceRegistry serviceRegistry) {
        return this.getCustomBuilderOrDefault(new MetadataBuilderImpl(this, serviceRegistry));
    }
    
    private MetadataBuilder getCustomBuilderOrDefault(final MetadataBuilderImpl defaultBuilder) {
        final Collection<MetadataBuilderFactory> discoveredBuilderFactories = this.serviceRegistry.requireService(ClassLoaderService.class).loadJavaServices(MetadataBuilderFactory.class);
        MetadataBuilder builder = null;
        List<String> activeFactoryNames = null;
        for (final MetadataBuilderFactory discoveredBuilderFactory : discoveredBuilderFactories) {
            final MetadataBuilder returnedBuilder = discoveredBuilderFactory.getMetadataBuilder(this, defaultBuilder);
            if (returnedBuilder != null) {
                if (activeFactoryNames == null) {
                    activeFactoryNames = new ArrayList<String>();
                }
                activeFactoryNames.add(discoveredBuilderFactory.getClass().getName());
                builder = returnedBuilder;
            }
        }
        if (activeFactoryNames != null && activeFactoryNames.size() > 1) {
            throw new HibernateException("Multiple active MetadataBuilder definitions were discovered : " + String.join(", ", activeFactoryNames));
        }
        return (builder != null) ? builder : defaultBuilder;
    }
    
    public Metadata buildMetadata() {
        return this.getMetadataBuilder().build();
    }
    
    public Metadata buildMetadata(final StandardServiceRegistry serviceRegistry) {
        return this.getMetadataBuilder(serviceRegistry).build();
    }
    
    public MetadataSources addAnnotatedClass(final Class<?> annotatedClass) {
        if (this.annotatedClasses == null) {
            this.annotatedClasses = new LinkedHashSet<Class<?>>();
        }
        this.annotatedClasses.add(annotatedClass);
        return this;
    }
    
    public MetadataSources addAnnotatedClasses(final Class<?>... annotatedClasses) {
        if (annotatedClasses != null && annotatedClasses.length > 0) {
            if (this.annotatedClasses == null) {
                this.annotatedClasses = new LinkedHashSet<Class<?>>();
            }
            Collections.addAll(this.annotatedClasses, annotatedClasses);
        }
        return this;
    }
    
    public MetadataSources addAnnotatedClassName(final String annotatedClassName) {
        if (this.annotatedClassNames == null) {
            this.annotatedClassNames = new LinkedHashSet<String>();
        }
        this.annotatedClassNames.add(annotatedClassName);
        return this;
    }
    
    public MetadataSources addAnnotatedClassNames(final String... annotatedClassNames) {
        if (annotatedClassNames != null && annotatedClassNames.length > 0) {
            Collections.addAll(this.annotatedClassNames, annotatedClassNames);
        }
        return this;
    }
    
    public MetadataSources addQueryImport(final String importedName, final Class<?> target) {
        if (this.extraQueryImports == null) {
            this.extraQueryImports = new HashMap<String, Class<?>>();
        }
        this.extraQueryImports.put(importedName, target);
        return this;
    }
    
    public MetadataSources addPackage(String packageName) {
        if (packageName == null) {
            throw new IllegalArgumentException("The specified package name cannot be null");
        }
        if (packageName.endsWith(".")) {
            packageName = packageName.substring(0, packageName.length() - 1);
        }
        this.addPackageInternal(packageName);
        return this;
    }
    
    private void addPackageInternal(final String packageName) {
        if (this.annotatedPackages == null) {
            this.annotatedPackages = new LinkedHashSet<String>();
        }
        this.annotatedPackages.add(packageName);
    }
    
    public MetadataSources addPackage(final Package packageRef) {
        this.addPackageInternal(packageRef.getName());
        return this;
    }
    
    public MetadataSources addResource(final String name) {
        final XmlSource xmlSource = XmlSources.fromResource(name, this.classLoaderService);
        final XmlMappingBinderAccess binderAccess = this.getXmlMappingBinderAccess();
        this.getXmlBindingsForWrite().add(xmlSource.doBind(binderAccess.getMappingBinder()));
        return this;
    }
    
    public MetadataSources addFile(final String path) {
        this.addFile(new File(path));
        return this;
    }
    
    public MetadataSources addFile(final File file) {
        final XmlSource xmlSource = XmlSources.fromFile(file);
        final XmlMappingBinderAccess binderAccess = this.getXmlMappingBinderAccess();
        this.getXmlBindingsForWrite().add(xmlSource.doBind(binderAccess.getMappingBinder()));
        return this;
    }
    
    public MetadataSources addXmlBinding(final Binding<?> binding) {
        this.getXmlBindingsForWrite().add((Binding<BindableMappingDescriptor>)binding);
        return this;
    }
    
    public MetadataSources addCacheableFile(final String path) {
        this.addCacheableFile(new File(path));
        return this;
    }
    
    public MetadataSources addCacheableFile(final String path, final File cacheDirectory) {
        this.addCacheableFile(new File(path), cacheDirectory);
        return this;
    }
    
    public MetadataSources addCacheableFile(final File file) {
        return this.addCacheableFile(file, file.getParentFile());
    }
    
    public MetadataSources addCacheableFile(final File file, final File cacheDirectory) {
        final XmlSource xmlSource = XmlSources.fromCacheableFile(file, cacheDirectory);
        final XmlMappingBinderAccess binderAccess = this.getXmlMappingBinderAccess();
        this.getXmlBindingsForWrite().add(xmlSource.doBind(binderAccess.getMappingBinder()));
        return this;
    }
    
    public MetadataSources addCacheableFileStrictly(final File file) throws SerializationException {
        final XmlSource xmlSource = XmlSources.fromCacheableFile(file, true);
        final XmlMappingBinderAccess binderAccess = this.getXmlMappingBinderAccess();
        this.getXmlBindingsForWrite().add(xmlSource.doBind(binderAccess.getMappingBinder()));
        return this;
    }
    
    public MetadataSources addCacheableFileStrictly(final File file, final File cacheDir) throws SerializationException {
        final XmlSource xmlSource = XmlSources.fromCacheableFile(file, cacheDir, true);
        final XmlMappingBinderAccess binderAccess = this.getXmlMappingBinderAccess();
        this.getXmlBindingsForWrite().add(xmlSource.doBind(binderAccess.getMappingBinder()));
        return this;
    }
    
    public MetadataSources addInputStream(final InputStreamAccess xmlInputStreamAccess) {
        final XmlSource xmlSource = XmlSources.fromStream(xmlInputStreamAccess);
        final XmlMappingBinderAccess binderAccess = this.getXmlMappingBinderAccess();
        this.getXmlBindingsForWrite().add(xmlSource.doBind(binderAccess.getMappingBinder()));
        return this;
    }
    
    public MetadataSources addInputStream(final InputStream xmlInputStream) {
        final XmlSource xmlSource = XmlSources.fromStream(xmlInputStream);
        final XmlMappingBinderAccess binderAccess = this.getXmlMappingBinderAccess();
        this.getXmlBindingsForWrite().add(xmlSource.doBind(binderAccess.getMappingBinder()));
        return this;
    }
    
    public MetadataSources addURL(final URL url) {
        final XmlSource xmlSource = XmlSources.fromUrl(url);
        final XmlMappingBinderAccess binderAccess = this.getXmlMappingBinderAccess();
        this.getXmlBindingsForWrite().add(xmlSource.doBind(binderAccess.getMappingBinder()));
        return this;
    }
    
    public MetadataSources addJar(final File jar) {
        final XmlMappingBinderAccess binderAccess = this.getXmlMappingBinderAccess();
        XmlSources.fromJar(jar, xmlSource -> this.getXmlBindingsForWrite().add(xmlSource.doBind(binderAccess.getMappingBinder())));
        return this;
    }
    
    private List<Binding<BindableMappingDescriptor>> getXmlBindingsForWrite() {
        if (this.xmlBindings == null) {
            this.xmlBindings = new ArrayList<Binding<BindableMappingDescriptor>>();
        }
        return this.xmlBindings;
    }
    
    public MetadataSources addDirectory(final File dir) {
        final File[] files = dir.listFiles();
        if (files != null && files.length > 0) {
            for (final File file : files) {
                if (file.isDirectory()) {
                    this.addDirectory(file);
                }
                else if (file.getName().endsWith(".hbm.xml")) {
                    this.addFile(file);
                }
            }
        }
        return this;
    }
    
    static {
        LOG = CoreLogging.messageLogger(MetadataSources.class);
    }
}
