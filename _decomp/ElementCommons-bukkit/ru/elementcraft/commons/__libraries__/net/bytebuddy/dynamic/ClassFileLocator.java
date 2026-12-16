// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import java.lang.instrument.UnmodifiableClassException;
import java.lang.reflect.Field;
import java.util.Vector;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import java.security.ProtectionDomain;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.dispatcher.JavaDispatcher;
import java.lang.instrument.ClassFileTransformer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.agent.builder.AgentBuilder;
import java.lang.instrument.Instrumentation;
import java.io.FileInputStream;
import java.util.zip.ZipFile;
import java.util.zip.ZipEntry;
import java.util.regex.Pattern;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.SortedSet;
import java.util.jar.Manifest;
import java.util.jar.JarEntry;
import java.util.TreeSet;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import java.io.File;
import java.util.jar.JarFile;
import java.util.List;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.lang.reflect.Method;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaModule;
import java.lang.ref.WeakReference;
import java.net.URLClassLoader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import java.net.URL;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.StreamDrainer;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Iterator;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.util.Collections;
import java.util.Map;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.io.IOException;
import java.io.Closeable;

public interface ClassFileLocator extends Closeable
{
    public static final String CLASS_FILE_EXTENSION = ".class";
    public static final String META_INF_VERSIONS = "META-INF/versions/";
    
    Resolution locate(final String p0) throws IOException;
    
    public enum NoOp implements ClassFileLocator
    {
        INSTANCE;
        
        public Resolution locate(final String name) {
            return new Resolution.Illegal(name);
        }
        
        public void close() {
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public abstract static class MultiReleaseAware implements ClassFileLocator
    {
        private static final String MULTI_RELEASE_ATTRIBUTE = "Multi-Release";
        protected static final int[] NO_MULTI_RELEASE;
        private final int[] version;
        
        protected MultiReleaseAware(final int[] version) {
            this.version = version;
        }
        
        public Resolution locate(final String name) throws IOException {
            final String path = name.replace('.', '/') + ".class";
            for (int index = 0; index < this.version.length + 1; ++index) {
                final byte[] binaryRepresentation = this.doLocate((index == this.version.length) ? path : ("META-INF/versions/" + this.version[index] + "/" + path));
                if (binaryRepresentation != null) {
                    return new Resolution.Explicit(binaryRepresentation);
                }
            }
            return new Resolution.Illegal(name);
        }
        
        @MaybeNull
        protected abstract byte[] doLocate(final String p0) throws IOException;
        
        static {
            NO_MULTI_RELEASE = new int[0];
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && Arrays.equals(this.version, ((MultiReleaseAware)o).version));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + Arrays.hashCode(this.version);
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Simple implements ClassFileLocator
    {
        private final Map<String, byte[]> classFiles;
        
        public Simple(final Map<String, byte[]> classFiles) {
            this.classFiles = classFiles;
        }
        
        public static ClassFileLocator of(final String typeName, final byte[] binaryRepresentation) {
            return new Simple(Collections.singletonMap(typeName, binaryRepresentation));
        }
        
        public static ClassFileLocator of(final DynamicType dynamicType) {
            return of(dynamicType.getAllTypes());
        }
        
        public static ClassFileLocator of(final Map<TypeDescription, byte[]> binaryRepresentations) {
            final Map<String, byte[]> classFiles = new HashMap<String, byte[]>();
            for (final Map.Entry<TypeDescription, byte[]> entry : binaryRepresentations.entrySet()) {
                classFiles.put(entry.getKey().getName(), entry.getValue());
            }
            return new Simple(classFiles);
        }
        
        public static ClassFileLocator ofResources(final Map<String, byte[]> binaryRepresentations) {
            final Map<String, byte[]> classFiles = new HashMap<String, byte[]>();
            for (final Map.Entry<String, byte[]> entry : binaryRepresentations.entrySet()) {
                if (entry.getKey().endsWith(".class")) {
                    classFiles.put(entry.getKey().substring(0, entry.getKey().length() - ".class".length()).replace('/', '.'), entry.getValue());
                }
            }
            return new Simple(classFiles);
        }
        
        public Resolution locate(final String name) {
            final byte[] binaryRepresentation = this.classFiles.get(name);
            return (binaryRepresentation == null) ? new Resolution.Illegal(name) : new Resolution.Explicit(binaryRepresentation);
        }
        
        public void close() {
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.classFiles.equals(((Simple)o).classFiles));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.classFiles.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForClassLoader implements ClassFileLocator
    {
        private static final ClassLoader BOOT_LOADER_PROXY;
        private final ClassLoader classLoader;
        private static final boolean ACCESS_CONTROLLER;
        
        protected ForClassLoader(final ClassLoader classLoader) {
            this.classLoader = classLoader;
        }
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedAction<T> action) {
            if (ForClassLoader.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action);
            }
            return action.run();
        }
        
        public static ClassFileLocator ofSystemLoader() {
            return new ForClassLoader(ClassLoader.getSystemClassLoader());
        }
        
        public static ClassFileLocator ofPlatformLoader() {
            return of(ClassLoader.getSystemClassLoader().getParent());
        }
        
        public static ClassFileLocator ofBootLoader() {
            return new ForClassLoader(ForClassLoader.BOOT_LOADER_PROXY);
        }
        
        public static ClassFileLocator of(@MaybeNull final ClassLoader classLoader) {
            return new ForClassLoader((classLoader == null) ? ForClassLoader.BOOT_LOADER_PROXY : classLoader);
        }
        
        public static byte[] read(final Class<?> type) {
            try {
                final ClassLoader classLoader = type.getClassLoader();
                return locate((classLoader == null) ? ForClassLoader.BOOT_LOADER_PROXY : classLoader, TypeDescription.ForLoadedType.getName(type)).resolve();
            }
            catch (final IOException exception) {
                throw new IllegalStateException("Cannot read class file for " + type, exception);
            }
        }
        
        public static Map<Class<?>, byte[]> read(final Class<?>... type) {
            return read(Arrays.asList(type));
        }
        
        public static Map<Class<?>, byte[]> read(final Collection<? extends Class<?>> types) {
            final Map<Class<?>, byte[]> result = new HashMap<Class<?>, byte[]>();
            for (final Class<?> type : types) {
                result.put(type, read(type));
            }
            return result;
        }
        
        public static Map<String, byte[]> readToNames(final Class<?>... type) {
            return readToNames(Arrays.asList(type));
        }
        
        public static Map<String, byte[]> readToNames(final Collection<? extends Class<?>> types) {
            final Map<String, byte[]> result = new HashMap<String, byte[]>();
            for (final Class<?> type : types) {
                result.put(type.getName(), read(type));
            }
            return result;
        }
        
        public Resolution locate(final String name) throws IOException {
            return locate(this.classLoader, name);
        }
        
        public void close() {
        }
        
        protected static Resolution locate(final ClassLoader classLoader, final String name) throws IOException {
            final InputStream inputStream = classLoader.getResourceAsStream(name.replace('.', '/') + ".class");
            if (inputStream != null) {
                try {
                    return new Resolution.Explicit(StreamDrainer.DEFAULT.drain(inputStream));
                }
                finally {
                    inputStream.close();
                }
            }
            return new Resolution.Illegal(name);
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
            BOOT_LOADER_PROXY = doPrivileged((PrivilegedAction<ClassLoader>)BootLoaderProxyCreationAction.INSTANCE);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.classLoader.equals(((ForClassLoader)o).classLoader));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.classLoader.hashCode();
        }
        
        protected enum BootLoaderProxyCreationAction implements PrivilegedAction<ClassLoader>
        {
            INSTANCE;
            
            public ClassLoader run() {
                return new URLClassLoader(new URL[0], ClassLoadingStrategy.BOOTSTRAP_LOADER);
            }
        }
        
        public static class WeaklyReferenced extends WeakReference<ClassLoader> implements ClassFileLocator
        {
            private final int hashCode;
            
            protected WeaklyReferenced(final ClassLoader classLoader) {
                super(classLoader);
                this.hashCode = System.identityHashCode(classLoader);
            }
            
            public static ClassFileLocator of(@MaybeNull final ClassLoader classLoader) {
                return (classLoader == null || classLoader == ClassLoader.getSystemClassLoader() || classLoader == ClassLoader.getSystemClassLoader().getParent()) ? ForClassLoader.of(classLoader) : new WeaklyReferenced(classLoader);
            }
            
            public Resolution locate(final String name) throws IOException {
                final ClassLoader classLoader = this.get();
                return (classLoader == null) ? new Resolution.Illegal(name) : ForClassLoader.locate(classLoader, name);
            }
            
            public void close() {
            }
            
            @Override
            public int hashCode() {
                return this.hashCode;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object other) {
                if (this == other) {
                    return true;
                }
                if (other == null || this.getClass() != other.getClass()) {
                    return false;
                }
                final WeaklyReferenced weaklyReferenced = (WeaklyReferenced)other;
                final ClassLoader classLoader = weaklyReferenced.get();
                return classLoader != null && this.get() == classLoader;
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForModule implements ClassFileLocator
    {
        private static final Object[] NO_ARGUMENT;
        private final JavaModule module;
        
        protected ForModule(final JavaModule module) {
            this.module = module;
        }
        
        @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Exception should always be wrapped for clarity")
        public static ClassFileLocator ofBootLayer() {
            try {
                final Map<String, ClassFileLocator> bootModules = new HashMap<String, ClassFileLocator>();
                final Class<?> layerType = Class.forName("java.lang.ModuleLayer");
                final Method getPackages = JavaType.MODULE.load().getMethod("getPackages", (Class<?>[])new Class[0]);
                for (final Object rawModule : (Set)layerType.getMethod("modules", (Class<?>[])new Class[0]).invoke(layerType.getMethod("boot", (Class<?>[])new Class[0]).invoke(null, new Object[0]), new Object[0])) {
                    final ClassFileLocator classFileLocator = of(JavaModule.of(rawModule));
                    for (final Object packageName : (Set)getPackages.invoke(rawModule, ForModule.NO_ARGUMENT)) {
                        bootModules.put((String)packageName, classFileLocator);
                    }
                }
                return new PackageDiscriminating(bootModules);
            }
            catch (final Exception exception) {
                throw new IllegalStateException("Cannot process boot layer", exception);
            }
        }
        
        public static ClassFileLocator of(final JavaModule module) {
            return module.isNamed() ? new ForModule(module) : ForClassLoader.of(module.getClassLoader());
        }
        
        public Resolution locate(final String name) throws IOException {
            return locate(this.module, name);
        }
        
        protected static Resolution locate(final JavaModule module, final String typeName) throws IOException {
            final InputStream inputStream = module.getResourceAsStream(typeName.replace('.', '/') + ".class");
            if (inputStream != null) {
                try {
                    return new Resolution.Explicit(StreamDrainer.DEFAULT.drain(inputStream));
                }
                finally {
                    inputStream.close();
                }
            }
            return new Resolution.Illegal(typeName);
        }
        
        public void close() {
        }
        
        static {
            NO_ARGUMENT = new Object[0];
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.module.equals(((ForModule)o).module));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.module.hashCode();
        }
        
        public static class WeaklyReferenced extends WeakReference<Object> implements ClassFileLocator
        {
            private final int hashCode;
            
            protected WeaklyReferenced(final Object module) {
                super(module);
                this.hashCode = System.identityHashCode(module);
            }
            
            public static ClassFileLocator of(final JavaModule module) {
                if (module.isNamed()) {
                    return (module.getClassLoader() == null || module.getClassLoader() == ClassLoader.getSystemClassLoader() || module.getClassLoader() == ClassLoader.getSystemClassLoader().getParent()) ? new ForModule(module) : new WeaklyReferenced(module.unwrap());
                }
                return ForClassLoader.WeaklyReferenced.of(module.getClassLoader());
            }
            
            public Resolution locate(final String name) throws IOException {
                final Object module = this.get();
                return (module == null) ? new Resolution.Illegal(name) : ForModule.locate(JavaModule.of(module), name);
            }
            
            public void close() {
            }
            
            @Override
            public int hashCode() {
                return this.hashCode;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object other) {
                if (this == other) {
                    return true;
                }
                if (other == null || this.getClass() != other.getClass()) {
                    return false;
                }
                final WeaklyReferenced weaklyReferenced = (WeaklyReferenced)other;
                final Object module = weaklyReferenced.get();
                return module != null && this.get() == module;
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForJarFile extends MultiReleaseAware
    {
        private static final List<String> RUNTIME_LOCATIONS;
        private final JarFile jarFile;
        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
        private final boolean close;
        
        public ForJarFile(final JarFile jarFile) {
            this(ForJarFile.NO_MULTI_RELEASE, jarFile, false);
        }
        
        protected ForJarFile(final int[] version, final JarFile jarFile, final boolean close) {
            super(version);
            this.jarFile = jarFile;
            this.close = close;
        }
        
        public static ClassFileLocator of(final File file) throws IOException {
            return new ForJarFile(MultiReleaseAware.NO_MULTI_RELEASE, new JarFile(file, false, 1), true);
        }
        
        public static ClassFileLocator of(final File file, final ClassFileVersion classFileVersion) throws IOException {
            return of(new JarFile(file, false, 1), classFileVersion, true);
        }
        
        public static ClassFileLocator of(final JarFile jarFile, final ClassFileVersion classFileVersion) throws IOException {
            return of(jarFile, classFileVersion, false);
        }
        
        private static ClassFileLocator of(final JarFile jarFile, final ClassFileVersion classFileVersion, final boolean close) throws IOException {
            if (classFileVersion.getJavaVersion() < 9) {
                return new ForJarFile(jarFile);
            }
            final Manifest manifest = jarFile.getManifest();
            int[] version;
            if (manifest != null && Boolean.parseBoolean(manifest.getMainAttributes().getValue("Multi-Release"))) {
                final SortedSet<Integer> versions = new TreeSet<Integer>();
                final Enumeration<JarEntry> enumeration = jarFile.entries();
                while (enumeration.hasMoreElements()) {
                    final String name = enumeration.nextElement().getName();
                    if (name.endsWith(".class") && name.startsWith("META-INF/versions/")) {
                        try {
                            final int candidate = Integer.parseInt(name.substring("META-INF/versions/".length(), name.indexOf(47, "META-INF/versions/".length())));
                            if (candidate <= 7 || candidate > classFileVersion.getJavaVersion()) {
                                continue;
                            }
                            versions.add(candidate);
                        }
                        catch (final NumberFormatException ex) {}
                    }
                }
                version = new int[versions.size()];
                final Iterator<Integer> iterator = versions.iterator();
                for (int index = 0; index < versions.size(); ++index) {
                    version[versions.size() - index - 1] = iterator.next();
                }
            }
            else {
                version = MultiReleaseAware.NO_MULTI_RELEASE;
            }
            return new ForJarFile(version, jarFile, close);
        }
        
        public static ClassFileLocator ofClassPath() throws IOException {
            return ofClassPath(System.getProperty("java.class.path"));
        }
        
        public static ClassFileLocator ofClassPath(final String classPath) throws IOException {
            final ClassFileVersion classFileVersion = ClassFileVersion.ofThisVm();
            final List<ClassFileLocator> classFileLocators = new ArrayList<ClassFileLocator>();
            for (final String element : Pattern.compile(File.pathSeparator, 16).split(classPath)) {
                final File file = new File(element);
                if (file.isDirectory()) {
                    classFileLocators.add(ForFolder.of(file, classFileVersion));
                }
                else if (file.isFile()) {
                    classFileLocators.add(of(file, classFileVersion));
                }
            }
            return new Compound(classFileLocators);
        }
        
        public static ClassFileLocator ofRuntimeJar() throws IOException {
            final String javaHome = System.getProperty("java.home").replace('\\', '/');
            File runtimeJar = null;
            for (final String location : ForJarFile.RUNTIME_LOCATIONS) {
                final File candidate = new File(javaHome, location);
                if (candidate.isFile()) {
                    runtimeJar = candidate;
                    break;
                }
            }
            if (runtimeJar == null) {
                throw new IllegalStateException("Runtime jar does not exist in " + javaHome + " for any of " + ForJarFile.RUNTIME_LOCATIONS);
            }
            return of(runtimeJar);
        }
        
        @MaybeNull
        @SuppressFBWarnings(value = { "PZLA_PREFER_ZERO_LENGTH_ARRAYS" }, justification = "Null value indicates failed lookup.")
        @Override
        protected byte[] doLocate(final String path) throws IOException {
            final ZipEntry zipEntry = this.jarFile.getEntry(path);
            if (zipEntry == null) {
                return null;
            }
            final InputStream inputStream = this.jarFile.getInputStream(zipEntry);
            try {
                return StreamDrainer.DEFAULT.drain(inputStream);
            }
            finally {
                inputStream.close();
            }
        }
        
        public void close() throws IOException {
            if (this.close) {
                this.jarFile.close();
            }
        }
        
        static {
            RUNTIME_LOCATIONS = Arrays.asList("lib/rt.jar", "../lib/rt.jar", "../Classes/classes.jar");
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.jarFile.equals(((ForJarFile)o).jarFile)));
        }
        
        @Override
        public int hashCode() {
            return super.hashCode() * 31 + this.jarFile.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForModuleFile implements ClassFileLocator
    {
        private static final String JMOD_FILE_EXTENSION = ".jmod";
        private static final List<String> BOOT_LOCATIONS;
        private final ZipFile zipFile;
        
        public ForModuleFile(final ZipFile zipFile) {
            this.zipFile = zipFile;
        }
        
        public static ClassFileLocator ofBootPath() throws IOException {
            final String javaHome = System.getProperty("java.home").replace('\\', '/');
            File bootPath = null;
            for (final String location : ForModuleFile.BOOT_LOCATIONS) {
                final File candidate = new File(javaHome, location);
                if (candidate.isDirectory()) {
                    bootPath = candidate;
                    break;
                }
            }
            if (bootPath == null) {
                throw new IllegalStateException("Boot modules do not exist in " + javaHome + " for any of " + ForModuleFile.BOOT_LOCATIONS);
            }
            return ofBootPath(bootPath);
        }
        
        public static ClassFileLocator ofBootPath(final File bootPath) throws IOException {
            final File[] module = bootPath.listFiles();
            if (module == null) {
                return NoOp.INSTANCE;
            }
            final ClassFileVersion classFileVersion = ClassFileVersion.ofThisVm();
            final List<ClassFileLocator> classFileLocators = new ArrayList<ClassFileLocator>(module.length);
            for (final File aModule : module) {
                if (aModule.isFile()) {
                    classFileLocators.add(of(aModule));
                }
                else if (aModule.isDirectory()) {
                    classFileLocators.add(ForFolder.of(aModule, classFileVersion));
                }
            }
            return new Compound(classFileLocators);
        }
        
        public static ClassFileLocator ofModulePath() throws IOException {
            final String modulePath = System.getProperty("jdk.module.path");
            return (modulePath == null) ? NoOp.INSTANCE : ofModulePath(modulePath);
        }
        
        public static ClassFileLocator ofModulePath(final String modulePath) throws IOException {
            return ofModulePath(modulePath, System.getProperty("user.dir"));
        }
        
        public static ClassFileLocator ofModulePath(final String modulePath, final String baseFolder) throws IOException {
            final ClassFileVersion classFileVersion = ClassFileVersion.ofThisVm();
            final List<ClassFileLocator> classFileLocators = new ArrayList<ClassFileLocator>();
            for (final String element : Pattern.compile(System.getProperty("path.separator"), 16).split(modulePath)) {
                final File file = new File(baseFolder, element);
                if (file.isDirectory()) {
                    final File[] module = file.listFiles();
                    if (module != null) {
                        for (final File aModule : module) {
                            if (aModule.isDirectory()) {
                                classFileLocators.add(ForFolder.of(aModule, classFileVersion));
                            }
                            else if (aModule.isFile()) {
                                classFileLocators.add(aModule.getName().endsWith(".jmod") ? of(aModule) : ForJarFile.of(aModule, classFileVersion));
                            }
                        }
                    }
                }
                else if (file.isFile()) {
                    classFileLocators.add(file.getName().endsWith(".jmod") ? of(file) : ForJarFile.of(file));
                }
            }
            return new Compound(classFileLocators);
        }
        
        public static ClassFileLocator of(final File file) throws IOException {
            return new ForModuleFile(new ZipFile(file));
        }
        
        public Resolution locate(final String name) throws IOException {
            final ZipEntry zipEntry = this.zipFile.getEntry("classes/" + name.replace('.', '/') + ".class");
            if (zipEntry == null) {
                return new Resolution.Illegal(name);
            }
            final InputStream inputStream = this.zipFile.getInputStream(zipEntry);
            try {
                return new Resolution.Explicit(StreamDrainer.DEFAULT.drain(inputStream));
            }
            finally {
                inputStream.close();
            }
        }
        
        public void close() throws IOException {
            this.zipFile.close();
        }
        
        static {
            BOOT_LOCATIONS = Arrays.asList("jmods", "../jmods", "modules");
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.zipFile.equals(((ForModuleFile)o).zipFile));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.zipFile.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForFolder extends MultiReleaseAware
    {
        private final File folder;
        
        public ForFolder(final File folder) {
            this(ForFolder.NO_MULTI_RELEASE, folder);
        }
        
        protected ForFolder(final int[] version, final File folder) {
            super(version);
            this.folder = folder;
        }
        
        public static ClassFileLocator of(final File folder, final ClassFileVersion classFileVersion) throws IOException {
            if (classFileVersion.getJavaVersion() < 9) {
                return new ForFolder(ForFolder.NO_MULTI_RELEASE, folder);
            }
            final File manifest = new File(folder, "META-INF/MANIFEST.MF");
            boolean multiRelease;
            if (manifest.exists()) {
                final InputStream inputStream = new FileInputStream(manifest);
                try {
                    multiRelease = Boolean.parseBoolean(new Manifest(inputStream).getMainAttributes().getValue("Multi-Release"));
                }
                finally {
                    inputStream.close();
                }
            }
            else {
                multiRelease = false;
            }
            int[] version;
            if (multiRelease) {
                final File[] file = new File(folder, "META-INF/versions/").listFiles();
                if (file != null) {
                    final SortedSet<Integer> versions = new TreeSet<Integer>();
                    for (int index = 0; index < file.length; ++index) {
                        try {
                            final int candidate = Integer.parseInt(file[index].getName());
                            if (candidate > 7 && candidate <= classFileVersion.getJavaVersion()) {
                                versions.add(candidate);
                            }
                        }
                        catch (final NumberFormatException ex) {}
                    }
                    version = new int[versions.size()];
                    final Iterator<Integer> iterator = versions.iterator();
                    for (int index2 = 0; index2 < versions.size(); ++index2) {
                        version[versions.size() - index2 - 1] = iterator.next();
                    }
                }
                else {
                    version = ForFolder.NO_MULTI_RELEASE;
                }
            }
            else {
                version = ForFolder.NO_MULTI_RELEASE;
            }
            return new ForFolder(version, folder);
        }
        
        @MaybeNull
        @SuppressFBWarnings(value = { "PZLA_PREFER_ZERO_LENGTH_ARRAYS" }, justification = "Null value indicates failed lookup.")
        @Override
        protected byte[] doLocate(final String path) throws IOException {
            final File file = new File(this.folder, path);
            if (file.exists()) {
                final InputStream inputStream = new FileInputStream(file);
                try {
                    return StreamDrainer.DEFAULT.drain(inputStream);
                }
                finally {
                    inputStream.close();
                }
            }
            return null;
        }
        
        public void close() {
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.folder.equals(((ForFolder)o).folder)));
        }
        
        @Override
        public int hashCode() {
            return super.hashCode() * 31 + this.folder.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForUrl implements ClassFileLocator
    {
        private final ClassLoader classLoader;
        private static final boolean ACCESS_CONTROLLER;
        
        public ForUrl(final URL... url) {
            this.classLoader = doPrivileged((PrivilegedAction<ClassLoader>)new ClassLoaderCreationAction(url));
        }
        
        public ForUrl(final Collection<? extends URL> urls) {
            this((URL[])urls.toArray(new URL[0]));
        }
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedAction<T> action) {
            if (ForUrl.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action);
            }
            return action.run();
        }
        
        public Resolution locate(final String name) throws IOException {
            return ForClassLoader.locate(this.classLoader, name);
        }
        
        public void close() throws IOException {
            if (this.classLoader instanceof Closeable) {
                ((Closeable)this.classLoader).close();
            }
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.classLoader.equals(((ForUrl)o).classLoader));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.classLoader.hashCode();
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
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class ClassLoaderCreationAction implements PrivilegedAction<ClassLoader>
        {
            private final URL[] url;
            
            protected ClassLoaderCreationAction(final URL[] url) {
                this.url = url;
            }
            
            public ClassLoader run() {
                return new URLClassLoader(this.url, ClassLoadingStrategy.BOOTSTRAP_LOADER);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && Arrays.equals(this.url, ((ClassLoaderCreationAction)o).url));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + Arrays.hashCode(this.url);
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForInstrumentation implements ClassFileLocator
    {
        private static final Dispatcher DISPATCHER;
        private final Instrumentation instrumentation;
        private final ClassLoadingDelegate classLoadingDelegate;
        private static final boolean ACCESS_CONTROLLER;
        
        public ForInstrumentation(final Instrumentation instrumentation, @MaybeNull final ClassLoader classLoader) {
            this(instrumentation, ClassLoadingDelegate.Default.of(classLoader));
        }
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedAction<T> action) {
            if (ForInstrumentation.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action);
            }
            return action.run();
        }
        
        public ForInstrumentation(final Instrumentation instrumentation, final ClassLoadingDelegate classLoadingDelegate) {
            if (!ForInstrumentation.DISPATCHER.isRetransformClassesSupported(instrumentation)) {
                throw new IllegalArgumentException(instrumentation + " does not support retransformation");
            }
            this.instrumentation = instrumentation;
            this.classLoadingDelegate = classLoadingDelegate;
        }
        
        private static Instrumentation resolveByteBuddyAgentInstrumentation() {
            try {
                final Class<?> installer = ClassLoader.getSystemClassLoader().loadClass("ru.elementcraft.commons.__libraries__.net.bytebuddy.agent.Installer");
                final JavaModule source = JavaModule.ofType(AgentBuilder.class);
                final JavaModule target = JavaModule.ofType(installer);
                if (source != null && !source.canRead(target)) {
                    final Class<?> module = Class.forName("java.lang.Module");
                    module.getMethod("addReads", module).invoke(source.unwrap(), target.unwrap());
                }
                return (Instrumentation)installer.getMethod("getInstrumentation", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
            }
            catch (final RuntimeException exception) {
                throw exception;
            }
            catch (final Exception exception2) {
                throw new IllegalStateException("The Byte Buddy agent is not installed or not accessible", exception2);
            }
        }
        
        public static ClassFileLocator fromInstalledAgent(@MaybeNull final ClassLoader classLoader) {
            return new ForInstrumentation(resolveByteBuddyAgentInstrumentation(), classLoader);
        }
        
        public static ClassFileLocator of(final Instrumentation instrumentation, final Class<?> type) {
            return new ForInstrumentation(instrumentation, ClassLoadingDelegate.Explicit.of(type));
        }
        
        public Resolution locate(final String name) {
            try {
                final ExtractionClassFileTransformer classFileTransformer = new ExtractionClassFileTransformer(this.classLoadingDelegate.getClassLoader(), name);
                ForInstrumentation.DISPATCHER.addTransformer(this.instrumentation, classFileTransformer, true);
                try {
                    ForInstrumentation.DISPATCHER.retransformClasses(this.instrumentation, new Class[] { this.classLoadingDelegate.locate(name) });
                    final byte[] binaryRepresentation = classFileTransformer.getBinaryRepresentation();
                    return (binaryRepresentation == null) ? new Resolution.Illegal(name) : new Resolution.Explicit(binaryRepresentation);
                }
                finally {
                    this.instrumentation.removeTransformer(classFileTransformer);
                }
            }
            catch (final RuntimeException exception) {
                throw exception;
            }
            catch (final Exception ignored) {
                return new Resolution.Illegal(name);
            }
        }
        
        public void close() {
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
            return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentation.equals(((ForInstrumentation)o).instrumentation) && this.classLoadingDelegate.equals(((ForInstrumentation)o).classLoadingDelegate));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.instrumentation.hashCode()) * 31 + this.classLoadingDelegate.hashCode();
        }
        
        protected static class ExtractionClassFileTransformer implements ClassFileTransformer
        {
            @AlwaysNull
            private static final byte[] DO_NOT_TRANSFORM;
            @MaybeNull
            private final ClassLoader classLoader;
            private final String typeName;
            @MaybeNull
            @SuppressFBWarnings(value = { "VO_VOLATILE_REFERENCE_TO_ARRAY" }, justification = "The array is not to be modified by contract")
            private volatile byte[] binaryRepresentation;
            
            protected ExtractionClassFileTransformer(@MaybeNull final ClassLoader classLoader, final String typeName) {
                this.classLoader = classLoader;
                this.typeName = typeName;
            }
            
            @MaybeNull
            @SuppressFBWarnings(value = { "EI_EXPOSE_REP", "EI_EXPOSE_REP2" }, justification = "The array is not modified by class contract.")
            public byte[] transform(@MaybeNull final ClassLoader classLoader, @MaybeNull final String internalName, @MaybeNull final Class<?> redefinedType, final ProtectionDomain protectionDomain, final byte[] binaryRepresentation) {
                if (internalName != null && ElementMatchers.isChildOf(this.classLoader).matches(classLoader) && this.typeName.equals(internalName.replace('/', '.'))) {
                    this.binaryRepresentation = binaryRepresentation.clone();
                }
                return ExtractionClassFileTransformer.DO_NOT_TRANSFORM;
            }
            
            @MaybeNull
            @SuppressFBWarnings(value = { "EI_EXPOSE_REP" }, justification = "The array is not to be modified by contract")
            protected byte[] getBinaryRepresentation() {
                return this.binaryRepresentation;
            }
            
            static {
                DO_NOT_TRANSFORM = null;
            }
        }
        
        public interface ClassLoadingDelegate
        {
            Class<?> locate(final String p0) throws ClassNotFoundException;
            
            @MaybeNull
            ClassLoader getClassLoader();
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Default implements ClassLoadingDelegate
            {
                private static final ClassLoader BOOT_LOADER_PROXY;
                protected final ClassLoader classLoader;
                
                protected Default(final ClassLoader classLoader) {
                    this.classLoader = classLoader;
                }
                
                public static ClassLoadingDelegate of(@MaybeNull final ClassLoader classLoader) {
                    return ForDelegatingClassLoader.isDelegating(classLoader) ? new ForDelegatingClassLoader(classLoader) : new Default((classLoader == null) ? Default.BOOT_LOADER_PROXY : classLoader);
                }
                
                public Class<?> locate(final String name) throws ClassNotFoundException {
                    return this.classLoader.loadClass(name);
                }
                
                @MaybeNull
                public ClassLoader getClassLoader() {
                    return (this.classLoader == Default.BOOT_LOADER_PROXY) ? ClassLoadingStrategy.BOOTSTRAP_LOADER : this.classLoader;
                }
                
                static {
                    BOOT_LOADER_PROXY = (ClassLoader)doPrivileged((PrivilegedAction<Object>)BootLoaderProxyCreationAction.INSTANCE);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.classLoader.equals(((Default)o).classLoader));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.classLoader.hashCode();
                }
                
                protected enum BootLoaderProxyCreationAction implements PrivilegedAction<ClassLoader>
                {
                    INSTANCE;
                    
                    public ClassLoader run() {
                        return new URLClassLoader(new URL[0], ClassLoadingStrategy.BOOTSTRAP_LOADER);
                    }
                }
            }
            
            public static class ForDelegatingClassLoader extends Default
            {
                private static final String DELEGATING_CLASS_LOADER_NAME = "sun.reflect.DelegatingClassLoader";
                private static final int ONLY = 0;
                private static final Dispatcher.Initializable DISPATCHER;
                private static final boolean ACCESS_CONTROLLER;
                
                protected ForDelegatingClassLoader(final ClassLoader classLoader) {
                    super(classLoader);
                }
                
                @AccessControllerPlugin.Enhance
                private static <T> T doPrivileged(final PrivilegedAction<T> action) {
                    if (ForDelegatingClassLoader.ACCESS_CONTROLLER) {
                        return AccessController.doPrivileged(action);
                    }
                    return action.run();
                }
                
                protected static boolean isDelegating(@MaybeNull final ClassLoader classLoader) {
                    return classLoader != null && classLoader.getClass().getName().equals("sun.reflect.DelegatingClassLoader");
                }
                
                @Override
                public Class<?> locate(final String name) throws ClassNotFoundException {
                    Vector<Class<?>> classes;
                    try {
                        classes = ForDelegatingClassLoader.DISPATCHER.initialize().extract(this.classLoader);
                    }
                    catch (final RuntimeException ignored) {
                        return super.locate(name);
                    }
                    if (classes.size() != 1) {
                        return super.locate(name);
                    }
                    final Class<?> type = classes.get(0);
                    return TypeDescription.ForLoadedType.getName(type).equals(name) ? type : super.locate(name);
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
                    DISPATCHER = doPrivileged((PrivilegedAction<Dispatcher.Initializable>)Dispatcher.CreationAction.INSTANCE);
                }
                
                protected interface Dispatcher
                {
                    Vector<Class<?>> extract(final ClassLoader p0);
                    
                    public enum CreationAction implements PrivilegedAction<Initializable>
                    {
                        INSTANCE;
                        
                        public Initializable run() {
                            try {
                                return new Resolved(ClassLoader.class.getDeclaredField("classes"));
                            }
                            catch (final Exception exception) {
                                return new Unresolved(exception.getMessage());
                            }
                        }
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    public static class Resolved implements Dispatcher, Initializable, PrivilegedAction<Dispatcher>
                    {
                        private final Field field;
                        private static final boolean ACCESS_CONTROLLER;
                        
                        public Resolved(final Field field) {
                            this.field = field;
                        }
                        
                        @AccessControllerPlugin.Enhance
                        private static <T> T doPrivileged(final PrivilegedAction<T> action) {
                            if (Resolved.ACCESS_CONTROLLER) {
                                return AccessController.doPrivileged(action);
                            }
                            return action.run();
                        }
                        
                        public Dispatcher initialize() {
                            return doPrivileged((PrivilegedAction<Dispatcher>)this);
                        }
                        
                        public Vector<Class<?>> extract(final ClassLoader classLoader) {
                            try {
                                return (Vector)this.field.get(classLoader);
                            }
                            catch (final IllegalAccessException exception) {
                                throw new IllegalStateException("Cannot access field", exception);
                            }
                        }
                        
                        public Dispatcher run() {
                            this.field.setAccessible(true);
                            return this;
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.field.equals(((Resolved)o).field));
                        }
                        
                        @Override
                        public int hashCode() {
                            return this.getClass().hashCode() * 31 + this.field.hashCode();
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
                        }
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    public static class Unresolved implements Initializable
                    {
                        private final String message;
                        
                        public Unresolved(final String message) {
                            this.message = message;
                        }
                        
                        public Dispatcher initialize() {
                            throw new UnsupportedOperationException("Could not locate classes vector: " + this.message);
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.message.equals(((Unresolved)o).message));
                        }
                        
                        @Override
                        public int hashCode() {
                            return this.getClass().hashCode() * 31 + this.message.hashCode();
                        }
                    }
                    
                    public interface Initializable
                    {
                        Dispatcher initialize();
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Explicit implements ClassLoadingDelegate
            {
                private final ClassLoadingDelegate fallbackDelegate;
                private final Map<String, Class<?>> types;
                
                public Explicit(@MaybeNull final ClassLoader classLoader, final Collection<? extends Class<?>> types) {
                    this(Default.of(classLoader), types);
                }
                
                public Explicit(final ClassLoadingDelegate fallbackDelegate, final Collection<? extends Class<?>> types) {
                    this.fallbackDelegate = fallbackDelegate;
                    this.types = new HashMap<String, Class<?>>();
                    for (final Class<?> type : types) {
                        this.types.put(TypeDescription.ForLoadedType.getName(type), type);
                    }
                }
                
                public static ClassLoadingDelegate of(final Class<?> type) {
                    return new Explicit(type.getClassLoader(), Collections.singleton(type));
                }
                
                public Class<?> locate(final String name) throws ClassNotFoundException {
                    final Class<?> type = this.types.get(name);
                    return (type == null) ? this.fallbackDelegate.locate(name) : type;
                }
                
                @MaybeNull
                public ClassLoader getClassLoader() {
                    return this.fallbackDelegate.getClassLoader();
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.fallbackDelegate.equals(((Explicit)o).fallbackDelegate) && this.types.equals(((Explicit)o).types));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.fallbackDelegate.hashCode()) * 31 + this.types.hashCode();
                }
            }
        }
        
        @JavaDispatcher.Proxied("java.lang.instrument.Instrumentation")
        protected interface Dispatcher
        {
            @JavaDispatcher.Proxied("isRetransformClassesSupported")
            boolean isRetransformClassesSupported(final Instrumentation p0);
            
            @JavaDispatcher.Proxied("addTransformer")
            void addTransformer(final Instrumentation p0, final ClassFileTransformer p1, final boolean p2);
            
            @JavaDispatcher.Proxied("retransformClasses")
            void retransformClasses(final Instrumentation p0, final Class<?>[] p1) throws UnmodifiableClassException;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class PackageDiscriminating implements ClassFileLocator
    {
        private final Map<String, ClassFileLocator> classFileLocators;
        
        public PackageDiscriminating(final Map<String, ClassFileLocator> classFileLocators) {
            this.classFileLocators = classFileLocators;
        }
        
        public Resolution locate(final String name) throws IOException {
            final int packageIndex = name.lastIndexOf(46);
            final ClassFileLocator classFileLocator = this.classFileLocators.get((packageIndex == -1) ? "" : name.substring(0, packageIndex));
            return (classFileLocator == null) ? new Resolution.Illegal(name) : classFileLocator.locate(name);
        }
        
        public void close() throws IOException {
            for (final ClassFileLocator classFileLocator : this.classFileLocators.values()) {
                classFileLocator.close();
            }
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.classFileLocators.equals(((PackageDiscriminating)o).classFileLocators));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.classFileLocators.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Filtering implements ClassFileLocator
    {
        private final ElementMatcher<? super String> matcher;
        private final ClassFileLocator delegate;
        
        public Filtering(final ElementMatcher<? super String> matcher, final ClassFileLocator delegate) {
            this.matcher = matcher;
            this.delegate = delegate;
        }
        
        public Resolution locate(final String name) throws IOException {
            return this.matcher.matches(name) ? this.delegate.locate(name) : new Resolution.Illegal(name);
        }
        
        public void close() throws IOException {
            this.delegate.close();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((Filtering)o).matcher) && this.delegate.equals(((Filtering)o).delegate));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.delegate.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Compound implements ClassFileLocator, Closeable
    {
        private final List<ClassFileLocator> classFileLocators;
        
        public Compound(final ClassFileLocator... classFileLocator) {
            this(Arrays.asList(classFileLocator));
        }
        
        public Compound(final List<? extends ClassFileLocator> classFileLocators) {
            this.classFileLocators = new ArrayList<ClassFileLocator>();
            for (final ClassFileLocator classFileLocator : classFileLocators) {
                if (classFileLocator instanceof Compound) {
                    this.classFileLocators.addAll(((Compound)classFileLocator).classFileLocators);
                }
                else {
                    if (classFileLocator instanceof NoOp) {
                        continue;
                    }
                    this.classFileLocators.add(classFileLocator);
                }
            }
        }
        
        public Resolution locate(final String name) throws IOException {
            for (final ClassFileLocator classFileLocator : this.classFileLocators) {
                final Resolution resolution = classFileLocator.locate(name);
                if (resolution.isResolved()) {
                    return resolution;
                }
            }
            return new Resolution.Illegal(name);
        }
        
        public void close() throws IOException {
            for (final ClassFileLocator classFileLocator : this.classFileLocators) {
                classFileLocator.close();
            }
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.classFileLocators.equals(((Compound)o).classFileLocators));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.classFileLocators.hashCode();
        }
    }
    
    public interface Resolution
    {
        boolean isResolved();
        
        byte[] resolve();
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Illegal implements Resolution
        {
            private final String typeName;
            
            public Illegal(final String typeName) {
                this.typeName = typeName;
            }
            
            public boolean isResolved() {
                return false;
            }
            
            public byte[] resolve() {
                throw new IllegalStateException("Could not locate class file for " + this.typeName);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.typeName.equals(((Illegal)o).typeName));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.typeName.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Explicit implements Resolution
        {
            private final byte[] binaryRepresentation;
            
            @SuppressFBWarnings(value = { "EI_EXPOSE_REP2" }, justification = "The array is not modified by class contract.")
            public Explicit(final byte[] binaryRepresentation) {
                this.binaryRepresentation = binaryRepresentation;
            }
            
            public boolean isResolved() {
                return true;
            }
            
            @SuppressFBWarnings(value = { "EI_EXPOSE_REP" }, justification = "The array is not modified by class contract.")
            public byte[] resolve() {
                return this.binaryRepresentation;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && Arrays.equals(this.binaryRepresentation, ((Explicit)o).binaryRepresentation));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + Arrays.hashCode(this.binaryRepresentation);
            }
        }
    }
}
