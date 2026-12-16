// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaModule;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import java.util.NoSuchElementException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.net.URLConnection;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.dispatcher.JavaDispatcher;
import java.net.URLStreamHandler;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URLEncoder;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.util.Enumeration;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.GraalImageCode;
import java.util.LinkedHashMap;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.security.AccessControlContext;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.security.ProtectionDomain;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import java.net.URL;

public class ByteArrayClassLoader extends InjectionClassLoader
{
    public static final String URL_SCHEMA = "bytebuddy";
    private static final int FROM_BEGINNING = 0;
    @AlwaysNull
    private static final URL NO_URL;
    private static final PackageLookupStrategy PACKAGE_LOOKUP_STRATEGY;
    protected static final SynchronizationStrategy.Initializable SYNCHRONIZATION_STRATEGY;
    protected final ConcurrentMap<String, byte[]> typeDefinitions;
    protected final PersistenceHandler persistenceHandler;
    @MaybeNull
    protected final ProtectionDomain protectionDomain;
    protected final PackageDefinitionStrategy packageDefinitionStrategy;
    protected final ClassFilePostProcessor classFilePostProcessor;
    @MaybeNull
    protected final Object accessControlContext;
    private static final boolean ACCESS_CONTROLLER;
    
    @SuppressFBWarnings(value = { "DP_DO_INSIDE_DO_PRIVILEGED" }, justification = "Must be invoked from targeting class loader type.")
    private static void doRegisterAsParallelCapable() {
        try {
            final Method method = ClassLoader.class.getDeclaredMethod("registerAsParallelCapable", (Class<?>[])new Class[0]);
            method.setAccessible(true);
            method.invoke(null, new Object[0]);
        }
        catch (final Throwable t) {}
    }
    
    @AccessControllerPlugin.Enhance
    private static <T> T doPrivileged(final PrivilegedAction<T> action) {
        if (ByteArrayClassLoader.ACCESS_CONTROLLER) {
            return AccessController.doPrivileged(action);
        }
        return action.run();
    }
    
    public ByteArrayClassLoader(@MaybeNull final ClassLoader parent, final Map<String, byte[]> typeDefinitions) {
        this(parent, true, typeDefinitions);
    }
    
    public ByteArrayClassLoader(@MaybeNull final ClassLoader parent, final boolean sealed, final Map<String, byte[]> typeDefinitions) {
        this(parent, sealed, typeDefinitions, PersistenceHandler.LATENT);
    }
    
    public ByteArrayClassLoader(@MaybeNull final ClassLoader parent, final Map<String, byte[]> typeDefinitions, final PersistenceHandler persistenceHandler) {
        this(parent, true, typeDefinitions, persistenceHandler);
    }
    
    public ByteArrayClassLoader(@MaybeNull final ClassLoader parent, final boolean sealed, final Map<String, byte[]> typeDefinitions, final PersistenceHandler persistenceHandler) {
        this(parent, sealed, typeDefinitions, ClassLoadingStrategy.NO_PROTECTION_DOMAIN, persistenceHandler, PackageDefinitionStrategy.Trivial.INSTANCE);
    }
    
    public ByteArrayClassLoader(@MaybeNull final ClassLoader parent, final Map<String, byte[]> typeDefinitions, @MaybeNull final ProtectionDomain protectionDomain, final PersistenceHandler persistenceHandler, final PackageDefinitionStrategy packageDefinitionStrategy) {
        this(parent, true, typeDefinitions, protectionDomain, persistenceHandler, packageDefinitionStrategy);
    }
    
    public ByteArrayClassLoader(@MaybeNull final ClassLoader parent, final boolean sealed, final Map<String, byte[]> typeDefinitions, @MaybeNull final ProtectionDomain protectionDomain, final PersistenceHandler persistenceHandler, final PackageDefinitionStrategy packageDefinitionStrategy) {
        this(parent, sealed, typeDefinitions, protectionDomain, persistenceHandler, packageDefinitionStrategy, ClassFilePostProcessor.NoOp.INSTANCE);
    }
    
    public ByteArrayClassLoader(@MaybeNull final ClassLoader parent, final Map<String, byte[]> typeDefinitions, @MaybeNull final ProtectionDomain protectionDomain, final PersistenceHandler persistenceHandler, final PackageDefinitionStrategy packageDefinitionStrategy, final ClassFilePostProcessor classFilePostProcessor) {
        this(parent, true, typeDefinitions, protectionDomain, persistenceHandler, packageDefinitionStrategy, classFilePostProcessor);
    }
    
    public ByteArrayClassLoader(@MaybeNull final ClassLoader parent, final boolean sealed, final Map<String, byte[]> typeDefinitions, @MaybeNull final ProtectionDomain protectionDomain, final PersistenceHandler persistenceHandler, final PackageDefinitionStrategy packageDefinitionStrategy, final ClassFilePostProcessor classFilePostProcessor) {
        super(parent, sealed);
        this.typeDefinitions = new ConcurrentHashMap<String, byte[]>(typeDefinitions);
        this.protectionDomain = protectionDomain;
        this.persistenceHandler = persistenceHandler;
        this.packageDefinitionStrategy = packageDefinitionStrategy;
        this.classFilePostProcessor = classFilePostProcessor;
        this.accessControlContext = getContext();
    }
    
    @MaybeNull
    @AccessControllerPlugin.Enhance
    private static Object getContext() {
        if (ByteArrayClassLoader.ACCESS_CONTROLLER) {
            return AccessController.getContext();
        }
        return null;
    }
    
    @AccessControllerPlugin.Enhance
    private static <T> T doPrivileged(final PrivilegedAction<T> action, @MaybeNull final Object context) {
        if (ByteArrayClassLoader.ACCESS_CONTROLLER) {
            return AccessController.doPrivileged(action, (AccessControlContext)context);
        }
        return action.run();
    }
    
    private static Object methodHandle() throws Exception {
        return Class.forName("java.lang.invoke.MethodHandles").getMethod("lookup", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
    }
    
    public static Map<TypeDescription, Class<?>> load(@MaybeNull final ClassLoader classLoader, final Map<TypeDescription, byte[]> types) {
        return load(classLoader, types, ClassLoadingStrategy.NO_PROTECTION_DOMAIN, PersistenceHandler.LATENT, PackageDefinitionStrategy.Trivial.INSTANCE, false, true);
    }
    
    @SuppressFBWarnings(value = { "DP_CREATE_CLASSLOADER_INSIDE_DO_PRIVILEGED" }, justification = "Assuring privilege is explicit user responsibility.")
    public static Map<TypeDescription, Class<?>> load(@MaybeNull ClassLoader classLoader, final Map<TypeDescription, byte[]> types, @MaybeNull final ProtectionDomain protectionDomain, final PersistenceHandler persistenceHandler, final PackageDefinitionStrategy packageDefinitionStrategy, final boolean forbidExisting, final boolean sealed) {
        final Map<String, byte[]> typesByName = new HashMap<String, byte[]>();
        for (final Map.Entry<TypeDescription, byte[]> entry : types.entrySet()) {
            typesByName.put(entry.getKey().getName(), entry.getValue());
        }
        classLoader = new ByteArrayClassLoader(classLoader, sealed, typesByName, protectionDomain, persistenceHandler, packageDefinitionStrategy, ClassFilePostProcessor.NoOp.INSTANCE);
        final Map<TypeDescription, Class<?>> result = new LinkedHashMap<TypeDescription, Class<?>>();
        for (final TypeDescription typeDescription : types.keySet()) {
            try {
                final Class<?> type = Class.forName(typeDescription.getName(), false, classLoader);
                if (!GraalImageCode.getCurrent().isNativeImageExecution() && forbidExisting && type.getClassLoader() != classLoader) {
                    throw new IllegalStateException("Class already loaded: " + type);
                }
                result.put(typeDescription, type);
            }
            catch (final ClassNotFoundException exception) {
                throw new IllegalStateException("Cannot load class " + typeDescription, exception);
            }
        }
        return result;
    }
    
    @Override
    protected Map<String, Class<?>> doDefineClasses(final Map<String, byte[]> typeDefinitions) throws ClassNotFoundException {
        final Map<String, byte[]> previous = new HashMap<String, byte[]>();
        for (final Map.Entry<String, byte[]> entry : typeDefinitions.entrySet()) {
            previous.put(entry.getKey(), this.typeDefinitions.putIfAbsent(entry.getKey(), entry.getValue()));
        }
        try {
            final Map<String, Class<?>> types = new LinkedHashMap<String, Class<?>>();
            for (final String name : typeDefinitions.keySet()) {
                synchronized (ByteArrayClassLoader.SYNCHRONIZATION_STRATEGY.initialize().getClassLoadingLock(this, name)) {
                    types.put(name, this.loadClass(name));
                }
            }
            return types;
        }
        finally {
            for (final Map.Entry<String, byte[]> entry2 : previous.entrySet()) {
                if (entry2.getValue() == null) {
                    this.persistenceHandler.release(entry2.getKey(), this.typeDefinitions);
                }
                else {
                    this.typeDefinitions.put(entry2.getKey(), entry2.getValue());
                }
            }
        }
    }
    
    @Override
    protected Class<?> findClass(final String name) throws ClassNotFoundException {
        final byte[] binaryRepresentation = this.persistenceHandler.lookup(name, this.typeDefinitions);
        if (binaryRepresentation == null) {
            throw new ClassNotFoundException(name);
        }
        return doPrivileged((PrivilegedAction<Class<?>>)new ClassDefinitionAction(name, this.classFilePostProcessor.transform(this, name, this.protectionDomain, binaryRepresentation)), this.accessControlContext);
    }
    
    @MaybeNull
    @Override
    protected URL findResource(final String name) {
        return this.persistenceHandler.url(name, this.typeDefinitions);
    }
    
    @Override
    protected Enumeration<URL> findResources(final String name) {
        final URL url = this.persistenceHandler.url(name, this.typeDefinitions);
        return (url == null) ? EmptyEnumeration.INSTANCE : new SingletonEnumeration(url);
    }
    
    @MaybeNull
    private Package doGetPackage(final String name) {
        return this.getPackage(name);
    }
    
    static {
        try {
            Class.forName("java.security.AccessController", false, null);
            ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.securitymanager", "true"));
        }
        catch (final ClassNotFoundException ex) {
            ACCESS_CONTROLLER = false;
        }
        catch (final SecurityException ex2) {
            ACCESS_CONTROLLER = true;
        }
        NO_URL = null;
        PACKAGE_LOOKUP_STRATEGY = doPrivileged((PrivilegedAction<PackageLookupStrategy>)PackageLookupStrategy.CreationAction.INSTANCE);
        SYNCHRONIZATION_STRATEGY = doPrivileged((PrivilegedAction<SynchronizationStrategy.Initializable>)SynchronizationStrategy.CreationAction.INSTANCE);
        doRegisterAsParallelCapable();
    }
    
    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
    protected class ClassDefinitionAction implements PrivilegedAction<Class<?>>
    {
        private final String name;
        private final byte[] binaryRepresentation;
        final /* synthetic */ ByteArrayClassLoader this$0;
        
        protected ClassDefinitionAction(final String name, final byte[] binaryRepresentation) {
            this.name = name;
            this.binaryRepresentation = binaryRepresentation;
        }
        
        public Class<?> run() {
            final int packageIndex = this.name.lastIndexOf(46);
            if (packageIndex != -1) {
                final String packageName = this.name.substring(0, packageIndex);
                final PackageDefinitionStrategy.Definition definition = ByteArrayClassLoader.this.packageDefinitionStrategy.define(ByteArrayClassLoader.this, packageName, this.name);
                if (definition.isDefined()) {
                    final Package definedPackage = ByteArrayClassLoader.PACKAGE_LOOKUP_STRATEGY.apply(ByteArrayClassLoader.this, packageName);
                    if (definedPackage == null) {
                        ClassLoader.this.definePackage(packageName, definition.getSpecificationTitle(), definition.getSpecificationVersion(), definition.getSpecificationVendor(), definition.getImplementationTitle(), definition.getImplementationVersion(), definition.getImplementationVendor(), definition.getSealBase());
                    }
                    else if (!definition.isCompatibleTo(definedPackage)) {
                        throw new SecurityException("Sealing violation for package " + packageName);
                    }
                }
            }
            return ClassLoader.this.defineClass(this.name, this.binaryRepresentation, 0, this.binaryRepresentation.length, ByteArrayClassLoader.this.protectionDomain);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((ClassDefinitionAction)o).name) && Arrays.equals(this.binaryRepresentation, ((ClassDefinitionAction)o).binaryRepresentation) && ByteArrayClassLoader.this.equals(((ClassDefinitionAction)o).this$0));
        }
        
        @Override
        public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + Arrays.hashCode(this.binaryRepresentation)) * 31 + ByteArrayClassLoader.this.hashCode();
        }
    }
    
    public enum PersistenceHandler
    {
        MANIFEST(true) {
            @Override
            protected byte[] lookup(final String name, final ConcurrentMap<String, byte[]> typeDefinitions) {
                return typeDefinitions.get(name);
            }
            
            @Override
            protected URL url(String resourceName, final ConcurrentMap<String, byte[]> typeDefinitions) {
                if (!resourceName.endsWith(".class")) {
                    return ByteArrayClassLoader.NO_URL;
                }
                if (resourceName.startsWith("/")) {
                    resourceName = resourceName.substring(1);
                }
                final String typeName = resourceName.replace('/', '.').substring(0, resourceName.length() - ".class".length());
                final byte[] binaryRepresentation = typeDefinitions.get(typeName);
                return (URL)((binaryRepresentation == null) ? ByteArrayClassLoader.NO_URL : doPrivileged((PrivilegedAction<Object>)new UrlDefinitionAction(resourceName, binaryRepresentation)));
            }
            
            @Override
            protected void release(final String name, final ConcurrentMap<String, byte[]> typeDefinitions) {
            }
        }, 
        LATENT(false) {
            @Override
            protected byte[] lookup(final String name, final ConcurrentMap<String, byte[]> typeDefinitions) {
                return typeDefinitions.remove(name);
            }
            
            @Override
            protected URL url(final String resourceName, final ConcurrentMap<String, byte[]> typeDefinitions) {
                return ByteArrayClassLoader.NO_URL;
            }
            
            @Override
            protected void release(final String name, final ConcurrentMap<String, byte[]> typeDefinitions) {
                typeDefinitions.remove(name);
            }
        };
        
        private static final String CLASS_FILE_SUFFIX = ".class";
        private final boolean manifest;
        
        private PersistenceHandler(final boolean manifest) {
            this.manifest = manifest;
        }
        
        public boolean isManifest() {
            return this.manifest;
        }
        
        @MaybeNull
        protected abstract byte[] lookup(final String p0, final ConcurrentMap<String, byte[]> p1);
        
        @MaybeNull
        protected abstract URL url(final String p0, final ConcurrentMap<String, byte[]> p1);
        
        protected abstract void release(final String p0, final ConcurrentMap<String, byte[]> p1);
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class UrlDefinitionAction implements PrivilegedAction<URL>
        {
            private static final Dispatcher DISPATCHER;
            private static final String ENCODING = "UTF-8";
            private static final int NO_PORT = -1;
            private static final String NO_FILE = "";
            private final String typeName;
            private final byte[] binaryRepresentation;
            private static final boolean ACCESS_CONTROLLER;
            
            protected UrlDefinitionAction(final String typeName, final byte[] binaryRepresentation) {
                this.typeName = typeName;
                this.binaryRepresentation = binaryRepresentation;
            }
            
            @AccessControllerPlugin.Enhance
            private static <T> T doPrivileged(final PrivilegedAction<T> action) {
                if (UrlDefinitionAction.ACCESS_CONTROLLER) {
                    return AccessController.doPrivileged(action);
                }
                return action.run();
            }
            
            public URL run() {
                try {
                    final String path = URLEncoder.encode(this.typeName.replace('.', '/'), "UTF-8");
                    final URLStreamHandler handler = new ByteArrayUrlStreamHandler(this.binaryRepresentation);
                    final URL url = UrlDefinitionAction.DISPATCHER.of(URI.create("bytebuddy://" + path), handler);
                    return (url == null) ? UrlDefinitionAction.DISPATCHER.make("bytebuddy", path, -1, "", handler) : url;
                }
                catch (final MalformedURLException exception) {
                    throw new IllegalStateException("Cannot create URL for " + this.typeName, exception);
                }
                catch (final UnsupportedEncodingException exception2) {
                    throw new IllegalStateException("Could not find encoding: UTF-8", exception2);
                }
            }
            
            static {
                try {
                    Class.forName("java.security.AccessController", false, null);
                    ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.securitymanager", "true"));
                }
                catch (final ClassNotFoundException ex) {
                    ACCESS_CONTROLLER = false;
                }
                catch (final SecurityException ex2) {
                    ACCESS_CONTROLLER = true;
                }
                DISPATCHER = doPrivileged((PrivilegedAction<Dispatcher>)JavaDispatcher.of((Class<T>)Dispatcher.class));
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.typeName.equals(((UrlDefinitionAction)o).typeName) && Arrays.equals(this.binaryRepresentation, ((UrlDefinitionAction)o).binaryRepresentation));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.typeName.hashCode()) * 31 + Arrays.hashCode(this.binaryRepresentation);
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class ByteArrayUrlStreamHandler extends URLStreamHandler
            {
                private final byte[] binaryRepresentation;
                
                protected ByteArrayUrlStreamHandler(final byte[] binaryRepresentation) {
                    this.binaryRepresentation = binaryRepresentation;
                }
                
                @Override
                protected URLConnection openConnection(final URL url) {
                    return new ByteArrayUrlConnection(url, new ByteArrayInputStream(this.binaryRepresentation));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && Arrays.equals(this.binaryRepresentation, ((ByteArrayUrlStreamHandler)o).binaryRepresentation));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + Arrays.hashCode(this.binaryRepresentation);
                }
                
                protected static class ByteArrayUrlConnection extends URLConnection
                {
                    private final InputStream inputStream;
                    
                    protected ByteArrayUrlConnection(final URL url, final InputStream inputStream) {
                        super(url);
                        this.inputStream = inputStream;
                    }
                    
                    @Override
                    public void connect() {
                        this.connected = true;
                    }
                    
                    @Override
                    public InputStream getInputStream() {
                        this.connect();
                        return this.inputStream;
                    }
                }
            }
            
            @JavaDispatcher.Proxied("java.net.URL")
            protected interface Dispatcher
            {
                @JavaDispatcher.IsConstructor
                @JavaDispatcher.Proxied("make")
                URL make(final String p0, final String p1, final int p2, final String p3, final URLStreamHandler p4) throws MalformedURLException;
                
                @MaybeNull
                @JavaDispatcher.IsStatic
                @JavaDispatcher.Defaults
                @JavaDispatcher.Proxied("of")
                URL of(final URI p0, final URLStreamHandler p1) throws MalformedURLException;
            }
        }
    }
    
    public static class ChildFirst extends ByteArrayClassLoader
    {
        private static final String CLASS_FILE_SUFFIX = ".class";
        
        @SuppressFBWarnings(value = { "DP_DO_INSIDE_DO_PRIVILEGED" }, justification = "Must be invoked from targeting class loader type.")
        private static void doRegisterAsParallelCapable() {
            try {
                final Method method = ClassLoader.class.getDeclaredMethod("registerAsParallelCapable", (Class<?>[])new Class[0]);
                method.setAccessible(true);
                method.invoke(null, new Object[0]);
            }
            catch (final Throwable t) {}
        }
        
        public ChildFirst(@MaybeNull final ClassLoader parent, final Map<String, byte[]> typeDefinitions) {
            super(parent, typeDefinitions);
        }
        
        public ChildFirst(@MaybeNull final ClassLoader parent, final boolean sealed, final Map<String, byte[]> typeDefinitions) {
            super(parent, sealed, typeDefinitions);
        }
        
        public ChildFirst(@MaybeNull final ClassLoader parent, final Map<String, byte[]> typeDefinitions, final PersistenceHandler persistenceHandler) {
            super(parent, typeDefinitions, persistenceHandler);
        }
        
        public ChildFirst(@MaybeNull final ClassLoader parent, final boolean sealed, final Map<String, byte[]> typeDefinitions, final PersistenceHandler persistenceHandler) {
            super(parent, sealed, typeDefinitions, persistenceHandler);
        }
        
        public ChildFirst(@MaybeNull final ClassLoader parent, final Map<String, byte[]> typeDefinitions, @MaybeNull final ProtectionDomain protectionDomain, final PersistenceHandler persistenceHandler, final PackageDefinitionStrategy packageDefinitionStrategy) {
            super(parent, typeDefinitions, protectionDomain, persistenceHandler, packageDefinitionStrategy);
        }
        
        public ChildFirst(@MaybeNull final ClassLoader parent, final boolean sealed, final Map<String, byte[]> typeDefinitions, @MaybeNull final ProtectionDomain protectionDomain, final PersistenceHandler persistenceHandler, final PackageDefinitionStrategy packageDefinitionStrategy) {
            super(parent, sealed, typeDefinitions, protectionDomain, persistenceHandler, packageDefinitionStrategy);
        }
        
        public ChildFirst(@MaybeNull final ClassLoader parent, final Map<String, byte[]> typeDefinitions, @MaybeNull final ProtectionDomain protectionDomain, final PersistenceHandler persistenceHandler, final PackageDefinitionStrategy packageDefinitionStrategy, final ClassFilePostProcessor classFilePostProcessor) {
            super(parent, typeDefinitions, protectionDomain, persistenceHandler, packageDefinitionStrategy, classFilePostProcessor);
        }
        
        public ChildFirst(@MaybeNull final ClassLoader parent, final boolean sealed, final Map<String, byte[]> typeDefinitions, @MaybeNull final ProtectionDomain protectionDomain, final PersistenceHandler persistenceHandler, final PackageDefinitionStrategy packageDefinitionStrategy, final ClassFilePostProcessor classFilePostProcessor) {
            super(parent, sealed, typeDefinitions, protectionDomain, persistenceHandler, packageDefinitionStrategy, classFilePostProcessor);
        }
        
        public static Map<TypeDescription, Class<?>> load(@MaybeNull final ClassLoader classLoader, final Map<TypeDescription, byte[]> types) {
            return load(classLoader, types, ClassLoadingStrategy.NO_PROTECTION_DOMAIN, PersistenceHandler.LATENT, PackageDefinitionStrategy.Trivial.INSTANCE, false, true);
        }
        
        @SuppressFBWarnings(value = { "DP_CREATE_CLASSLOADER_INSIDE_DO_PRIVILEGED" }, justification = "Assuring privilege is explicit user responsibility.")
        public static Map<TypeDescription, Class<?>> load(@MaybeNull ClassLoader classLoader, final Map<TypeDescription, byte[]> types, @MaybeNull final ProtectionDomain protectionDomain, final PersistenceHandler persistenceHandler, final PackageDefinitionStrategy packageDefinitionStrategy, final boolean forbidExisting, final boolean sealed) {
            final Map<String, byte[]> typesByName = new HashMap<String, byte[]>();
            for (final Map.Entry<TypeDescription, byte[]> entry : types.entrySet()) {
                typesByName.put(entry.getKey().getName(), entry.getValue());
            }
            classLoader = new ChildFirst(classLoader, sealed, typesByName, protectionDomain, persistenceHandler, packageDefinitionStrategy, ClassFilePostProcessor.NoOp.INSTANCE);
            final Map<TypeDescription, Class<?>> result = new LinkedHashMap<TypeDescription, Class<?>>();
            for (final TypeDescription typeDescription : types.keySet()) {
                try {
                    final Class<?> type = Class.forName(typeDescription.getName(), false, classLoader);
                    if (!GraalImageCode.getCurrent().isNativeImageExecution() && forbidExisting && type.getClassLoader() != classLoader) {
                        throw new IllegalStateException("Class already loaded: " + type);
                    }
                    result.put(typeDescription, type);
                }
                catch (final ClassNotFoundException exception) {
                    throw new IllegalStateException("Cannot load class " + typeDescription, exception);
                }
            }
            return result;
        }
        
        @Override
        protected Class<?> loadClass(final String name, final boolean resolve) throws ClassNotFoundException {
            synchronized (ChildFirst.SYNCHRONIZATION_STRATEGY.initialize().getClassLoadingLock(this, name)) {
                Class<?> type = this.findLoadedClass(name);
                if (type != null) {
                    return type;
                }
                try {
                    type = this.findClass(name);
                    if (resolve) {
                        this.resolveClass(type);
                    }
                    return type;
                }
                catch (final ClassNotFoundException exception) {
                    return super.loadClass(name, resolve);
                }
            }
        }
        
        @Override
        public URL getResource(final String name) {
            final URL url = this.persistenceHandler.url(name, this.typeDefinitions);
            return (url != null || this.isShadowed(name)) ? url : super.getResource(name);
        }
        
        @Override
        public Enumeration<URL> getResources(final String name) throws IOException {
            final URL url = this.persistenceHandler.url(name, this.typeDefinitions);
            return (url == null) ? super.getResources(name) : new PrependingEnumeration(url, super.getResources(name));
        }
        
        private boolean isShadowed(final String resource) {
            if (this.persistenceHandler.isManifest() || !resource.endsWith(".class")) {
                return false;
            }
            final String name = resource.replace('/', '.').substring(0, resource.length() - ".class".length());
            synchronized (ChildFirst.SYNCHRONIZATION_STRATEGY.initialize().getClassLoadingLock(this, name)) {
                if (this.typeDefinitions.containsKey(name)) {
                    return true;
                }
                final Class<?> loadedClass = this.findLoadedClass(name);
                return loadedClass != null && loadedClass.getClassLoader() == this;
            }
        }
        
        static {
            doRegisterAsParallelCapable();
        }
        
        protected static class PrependingEnumeration implements Enumeration<URL>
        {
            @MaybeNull
            private URL nextElement;
            private final Enumeration<URL> enumeration;
            
            protected PrependingEnumeration(final URL url, final Enumeration<URL> enumeration) {
                this.nextElement = url;
                this.enumeration = enumeration;
            }
            
            public boolean hasMoreElements() {
                return this.nextElement != null && this.enumeration.hasMoreElements();
            }
            
            public URL nextElement() {
                if (this.nextElement != null && this.enumeration.hasMoreElements()) {
                    try {
                        return this.nextElement;
                    }
                    finally {
                        this.nextElement = this.enumeration.nextElement();
                    }
                }
                throw new NoSuchElementException();
            }
        }
    }
    
    protected enum EmptyEnumeration implements Enumeration<URL>
    {
        INSTANCE;
        
        public boolean hasMoreElements() {
            return false;
        }
        
        public URL nextElement() {
            throw new NoSuchElementException();
        }
    }
    
    protected static class SingletonEnumeration implements Enumeration<URL>
    {
        @MaybeNull
        private URL element;
        
        protected SingletonEnumeration(final URL element) {
            this.element = element;
        }
        
        public boolean hasMoreElements() {
            return this.element != null;
        }
        
        public URL nextElement() {
            if (this.element == null) {
                throw new NoSuchElementException();
            }
            try {
                return this.element;
            }
            finally {
                this.element = null;
            }
        }
    }
    
    protected interface SynchronizationStrategy
    {
        Object getClassLoadingLock(final ByteArrayClassLoader p0, final String p1);
        
        public enum CreationAction implements PrivilegedAction<Initializable>
        {
            INSTANCE;
            
            @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Exception should not be rethrown but trigger a fallback.")
            public Initializable run() {
                try {
                    try {
                        final Class<?> methodType = Class.forName("java.lang.invoke.MethodType");
                        final Class<?> methodHandle = Class.forName("java.lang.invoke.MethodHandle");
                        return new ForJava8CapableVm(Class.forName("java.lang.invoke.MethodHandles$Lookup").getMethod("findVirtual", Class.class, String.class, methodType).invoke(methodHandle(), ClassLoader.class, "getClassLoadingLock", methodType.getMethod("methodType", Class.class, Class[].class).invoke(null, Object.class, new Class[] { String.class })), methodHandle.getMethod("bindTo", Object.class), methodHandle.getMethod("invokeWithArguments", Object[].class));
                    }
                    catch (final Exception ignored) {
                        SynchronizationStrategy instance;
                        if (ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5).isAtLeast(ClassFileVersion.JAVA_V9) && ByteArrayClassLoader.class.getClassLoader() == null) {
                            instance = ForLegacyVm.INSTANCE;
                        }
                        else {
                            final Class<ClassLoader> clazz;
                            final String name;
                            final Class[] parameterTypes;
                            instance = new ForJava7CapableVm(clazz.getDeclaredMethod(name, (Class[])parameterTypes));
                            clazz = ClassLoader.class;
                            name = "getClassLoadingLock";
                            parameterTypes = new Class[] { String.class };
                        }
                        return (Initializable)instance;
                    }
                }
                catch (final Exception ignored) {
                    return ForLegacyVm.INSTANCE;
                }
            }
        }
        
        public enum ForLegacyVm implements SynchronizationStrategy, Initializable
        {
            INSTANCE;
            
            public Object getClassLoadingLock(final ByteArrayClassLoader classLoader, final String name) {
                return classLoader;
            }
            
            public SynchronizationStrategy initialize() {
                return this;
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForJava7CapableVm implements SynchronizationStrategy, Initializable
        {
            private final Method method;
            
            protected ForJava7CapableVm(final Method method) {
                this.method = method;
            }
            
            public Object getClassLoadingLock(final ByteArrayClassLoader classLoader, final String name) {
                try {
                    return this.method.invoke(classLoader, name);
                }
                catch (final IllegalAccessException exception) {
                    throw new IllegalStateException(exception);
                }
                catch (final InvocationTargetException exception2) {
                    throw new IllegalStateException(exception2.getTargetException());
                }
            }
            
            @SuppressFBWarnings(value = { "DP_DO_INSIDE_DO_PRIVILEGED" }, justification = "Assuring privilege is explicit user responsibility.")
            public SynchronizationStrategy initialize() {
                try {
                    this.method.setAccessible(true);
                    return this;
                }
                catch (final Exception ignored) {
                    return ForLegacyVm.INSTANCE;
                }
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.method.equals(((ForJava7CapableVm)o).method));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.method.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForJava8CapableVm implements SynchronizationStrategy, Initializable
        {
            private final Object methodHandle;
            private final Method bindTo;
            private final Method invokeWithArguments;
            
            protected ForJava8CapableVm(final Object methodHandle, final Method bindTo, final Method invokeWithArguments) {
                this.methodHandle = methodHandle;
                this.bindTo = bindTo;
                this.invokeWithArguments = invokeWithArguments;
            }
            
            public SynchronizationStrategy initialize() {
                return this;
            }
            
            public Object getClassLoadingLock(final ByteArrayClassLoader classLoader, final String name) {
                try {
                    return this.invokeWithArguments.invoke(this.bindTo.invoke(this.methodHandle, classLoader), new Object[] { name });
                }
                catch (final IllegalAccessException exception) {
                    throw new IllegalStateException(exception);
                }
                catch (final InvocationTargetException exception2) {
                    throw new IllegalStateException(exception2.getTargetException());
                }
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.methodHandle.equals(((ForJava8CapableVm)o).methodHandle) && this.bindTo.equals(((ForJava8CapableVm)o).bindTo) && this.invokeWithArguments.equals(((ForJava8CapableVm)o).invokeWithArguments));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.methodHandle.hashCode()) * 31 + this.bindTo.hashCode()) * 31 + this.invokeWithArguments.hashCode();
            }
        }
        
        public interface Initializable
        {
            SynchronizationStrategy initialize();
        }
    }
    
    protected interface PackageLookupStrategy
    {
        @MaybeNull
        Package apply(final ByteArrayClassLoader p0, final String p1);
        
        public enum CreationAction implements PrivilegedAction<PackageLookupStrategy>
        {
            INSTANCE;
            
            @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Exception should not be rethrown but trigger a fallback.")
            public PackageLookupStrategy run() {
                if (JavaModule.isSupported()) {
                    try {
                        return new ForJava9CapableVm(ClassLoader.class.getMethod("getDefinedPackage", String.class));
                    }
                    catch (final Exception ignored) {
                        return ForLegacyVm.INSTANCE;
                    }
                }
                return ForLegacyVm.INSTANCE;
            }
        }
        
        public enum ForLegacyVm implements PackageLookupStrategy
        {
            INSTANCE;
            
            @MaybeNull
            public Package apply(final ByteArrayClassLoader classLoader, final String name) {
                return classLoader.doGetPackage(name);
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForJava9CapableVm implements PackageLookupStrategy
        {
            private final Method getDefinedPackage;
            
            protected ForJava9CapableVm(final Method getDefinedPackage) {
                this.getDefinedPackage = getDefinedPackage;
            }
            
            @MaybeNull
            public Package apply(final ByteArrayClassLoader classLoader, final String name) {
                try {
                    return (Package)this.getDefinedPackage.invoke(classLoader, name);
                }
                catch (final IllegalAccessException exception) {
                    throw new IllegalStateException(exception);
                }
                catch (final InvocationTargetException exception2) {
                    throw new IllegalStateException(exception2.getTargetException());
                }
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.getDefinedPackage.equals(((ForJava9CapableVm)o).getDefinedPackage));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.getDefinedPackage.hashCode();
            }
        }
    }
}
