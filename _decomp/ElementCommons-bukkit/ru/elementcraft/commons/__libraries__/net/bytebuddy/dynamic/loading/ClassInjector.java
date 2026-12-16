// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading;

import ru.elementcraft.commons.__libraries__.com.sun.jna.LastErrorException;
import ru.elementcraft.commons.__libraries__.com.sun.jna.Library;
import ru.elementcraft.commons.__libraries__.com.sun.jna.JNIEnv;
import ru.elementcraft.commons.__libraries__.com.sun.jna.NativeLibrary;
import ru.elementcraft.commons.__libraries__.com.sun.jna.FunctionMapper;
import ru.elementcraft.commons.__libraries__.com.sun.jna.Native;
import ru.elementcraft.commons.__libraries__.com.sun.jna.Platform;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;
import java.util.jar.JarEntry;
import java.io.OutputStream;
import java.util.jar.JarOutputStream;
import java.io.FileOutputStream;
import java.util.HashSet;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.RandomString;
import java.io.File;
import java.util.Collections;
import java.lang.instrument.Instrumentation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.PackageDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.AsmVisitorWrapper;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.MemberRemoval;
import java.lang.reflect.AccessibleObject;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.FixedValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.MethodCall;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Visibility;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeValidation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ByteBuddy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.GraalImageCode;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.UnknownNull;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaModule;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.privilege.GetMethodAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.dispatcher.JavaDispatcher;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.security.ProtectionDomain;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.util.LinkedHashMap;
import java.util.Iterator;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.lang.reflect.ReflectPermission;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.util.Set;
import java.security.Permission;

public interface ClassInjector
{
    public static final Permission SUPPRESS_ACCESS_CHECKS = new ReflectPermission("suppressAccessChecks");
    public static final boolean ALLOW_EXISTING_TYPES = false;
    
    boolean isAlive();
    
    Map<TypeDescription, Class<?>> inject(final Set<? extends TypeDescription> p0, final ClassFileLocator p1);
    
    Map<String, Class<?>> injectRaw(final Set<String> p0, final ClassFileLocator p1);
    
    Map<TypeDescription, Class<?>> inject(final Map<? extends TypeDescription, byte[]> p0);
    
    Map<String, Class<?>> injectRaw(final Map<String, byte[]> p0);
    
    public abstract static class AbstractBase implements ClassInjector
    {
        public Map<TypeDescription, Class<?>> inject(final Set<? extends TypeDescription> types, final ClassFileLocator classFileLocator) {
            final Set<String> names = new LinkedHashSet<String>();
            for (final TypeDescription type : types) {
                names.add(type.getName());
            }
            final Map<String, Class<?>> loadedTypes = this.injectRaw(names, classFileLocator);
            final Map<TypeDescription, Class<?>> result = new HashMap<TypeDescription, Class<?>>();
            for (final TypeDescription type2 : types) {
                result.put(type2, loadedTypes.get(type2.getName()));
            }
            return result;
        }
        
        public Map<TypeDescription, Class<?>> inject(final Map<? extends TypeDescription, byte[]> types) {
            final Map<String, byte[]> binaryRepresentations = new LinkedHashMap<String, byte[]>();
            for (final Map.Entry<? extends TypeDescription, byte[]> entry : types.entrySet()) {
                binaryRepresentations.put(((TypeDescription)entry.getKey()).getName(), entry.getValue());
            }
            final Map<String, Class<?>> loadedTypes = this.injectRaw(binaryRepresentations);
            final Map<TypeDescription, Class<?>> result = new HashMap<TypeDescription, Class<?>>();
            for (final TypeDescription typeDescription : types.keySet()) {
                result.put(typeDescription, loadedTypes.get(typeDescription.getName()));
            }
            return result;
        }
        
        public Map<String, Class<?>> injectRaw(final Map<String, byte[]> types) {
            return this.injectRaw(types.keySet(), new ClassFileLocator.Simple(types));
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class UsingReflection extends AbstractBase
    {
        private static final Initializable DISPATCHER;
        private static final System SYSTEM;
        private static final Method CHECK_PERMISSION;
        private final ClassLoader classLoader;
        @MaybeNull
        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
        private final ProtectionDomain protectionDomain;
        private final PackageDefinitionStrategy packageDefinitionStrategy;
        private final boolean forbidExisting;
        private static final boolean ACCESS_CONTROLLER;
        
        public UsingReflection(final ClassLoader classLoader) {
            this(classLoader, ClassLoadingStrategy.NO_PROTECTION_DOMAIN);
        }
        
        public UsingReflection(final ClassLoader classLoader, @MaybeNull final ProtectionDomain protectionDomain) {
            this(classLoader, protectionDomain, PackageDefinitionStrategy.Trivial.INSTANCE, false);
        }
        
        public UsingReflection(final ClassLoader classLoader, @MaybeNull final ProtectionDomain protectionDomain, final PackageDefinitionStrategy packageDefinitionStrategy, final boolean forbidExisting) {
            if (classLoader == null) {
                throw new IllegalArgumentException("Cannot inject classes into the bootstrap class loader");
            }
            this.classLoader = classLoader;
            this.protectionDomain = protectionDomain;
            this.packageDefinitionStrategy = packageDefinitionStrategy;
            this.forbidExisting = forbidExisting;
        }
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedAction<T> action) {
            if (UsingReflection.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action);
            }
            return action.run();
        }
        
        public boolean isAlive() {
            return isAvailable();
        }
        
        public Map<String, Class<?>> injectRaw(final Set<String> names, final ClassFileLocator classFileLocator) {
            final Dispatcher dispatcher = UsingReflection.DISPATCHER.initialize();
            final Map<String, Class<?>> result = new HashMap<String, Class<?>>();
            for (final String name : names) {
                synchronized (dispatcher.getClassLoadingLock(this.classLoader, name)) {
                    Class<?> type = dispatcher.findClass(this.classLoader, name);
                    if (type == null) {
                        final int packageIndex = name.lastIndexOf(46);
                        if (packageIndex != -1) {
                            final String packageName = name.substring(0, packageIndex);
                            final PackageDefinitionStrategy.Definition definition = this.packageDefinitionStrategy.define(this.classLoader, packageName, name);
                            if (definition.isDefined()) {
                                Package definedPackage = dispatcher.getDefinedPackage(this.classLoader, packageName);
                                if (definedPackage == null) {
                                    try {
                                        dispatcher.definePackage(this.classLoader, packageName, definition.getSpecificationTitle(), definition.getSpecificationVersion(), definition.getSpecificationVendor(), definition.getImplementationTitle(), definition.getImplementationVersion(), definition.getImplementationVendor(), definition.getSealBase());
                                    }
                                    catch (final IllegalStateException exception) {
                                        definedPackage = dispatcher.getPackage(this.classLoader, packageName);
                                        if (definedPackage == null) {
                                            throw exception;
                                        }
                                        if (!definition.isCompatibleTo(definedPackage)) {
                                            throw new SecurityException("Sealing violation for package " + packageName + " (getPackage fallback)");
                                        }
                                    }
                                }
                                else if (!definition.isCompatibleTo(definedPackage)) {
                                    throw new SecurityException("Sealing violation for package " + packageName);
                                }
                            }
                        }
                        try {
                            type = dispatcher.defineClass(this.classLoader, name, classFileLocator.locate(name).resolve(), this.protectionDomain);
                        }
                        catch (final IOException exception2) {
                            throw new IllegalStateException("Could not resolve type description for " + name, exception2);
                        }
                    }
                    else if (this.forbidExisting) {
                        throw new IllegalStateException("Cannot inject already loaded type: " + type);
                    }
                    result.put(name, type);
                }
            }
            return result;
        }
        
        public static boolean isAvailable() {
            return UsingReflection.DISPATCHER.isAvailable();
        }
        
        public static ClassInjector ofSystemClassLoader() {
            return new UsingReflection(ClassLoader.getSystemClassLoader());
        }
        
        static {
            try {
                Class.forName("java.security.AccessController", false, null);
                ACCESS_CONTROLLER = Boolean.parseBoolean(java.lang.System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.securitymanager", "true"));
            }
            catch (final ClassNotFoundException ex) {
                ACCESS_CONTROLLER = false;
            }
            catch (final SecurityException ex2) {
                ACCESS_CONTROLLER = true;
            }
            DISPATCHER = doPrivileged((PrivilegedAction<Initializable>)Dispatcher.CreationAction.INSTANCE);
            SYSTEM = doPrivileged((PrivilegedAction<System>)JavaDispatcher.of((Class<T>)System.class));
            CHECK_PERMISSION = doPrivileged((PrivilegedAction<Method>)new GetMethodAction("java.lang.SecurityManager", "checkPermission", (Class<?>[])new Class[] { Permission.class }));
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null) {
                return false;
            }
            if (this.getClass() != o.getClass()) {
                return false;
            }
            if (this.forbidExisting != ((UsingReflection)o).forbidExisting) {
                return false;
            }
            if (!this.classLoader.equals(((UsingReflection)o).classLoader)) {
                return false;
            }
            final ProtectionDomain protectionDomain = this.protectionDomain;
            final ProtectionDomain protectionDomain2 = ((UsingReflection)o).protectionDomain;
            final ProtectionDomain protectionDomain4;
            final ProtectionDomain protectionDomain3 = protectionDomain4 = protectionDomain;
            if (protectionDomain2 != null) {
                if (protectionDomain4 != null) {
                    if (!protectionDomain3.equals(protectionDomain2)) {
                        return false;
                    }
                    return this.packageDefinitionStrategy.equals(((UsingReflection)o).packageDefinitionStrategy);
                }
            }
            else if (protectionDomain4 == null) {
                return this.packageDefinitionStrategy.equals(((UsingReflection)o).packageDefinitionStrategy);
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            final int n = (this.getClass().hashCode() * 31 + this.classLoader.hashCode()) * 31;
            final ProtectionDomain protectionDomain = this.protectionDomain;
            if (protectionDomain != null) {
                final int n2 = n + protectionDomain.hashCode();
            }
            return (n * 31 + this.packageDefinitionStrategy.hashCode()) * 31 + (this.forbidExisting ? 1 : 0);
        }
        
        protected interface Dispatcher
        {
            @AlwaysNull
            public static final Class<?> UNDEFINED = null;
            
            Object getClassLoadingLock(final ClassLoader p0, final String p1);
            
            @MaybeNull
            Class<?> findClass(final ClassLoader p0, final String p1);
            
            Class<?> defineClass(final ClassLoader p0, final String p1, final byte[] p2, @MaybeNull final ProtectionDomain p3);
            
            @MaybeNull
            Package getDefinedPackage(final ClassLoader p0, final String p1);
            
            @MaybeNull
            Package getPackage(final ClassLoader p0, final String p1);
            
            Package definePackage(final ClassLoader p0, final String p1, @MaybeNull final String p2, @MaybeNull final String p3, @MaybeNull final String p4, @MaybeNull final String p5, @MaybeNull final String p6, @MaybeNull final String p7, @MaybeNull final URL p8);
            
            public enum CreationAction implements PrivilegedAction<Initializable>
            {
                INSTANCE;
                
                @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Exception should not be rethrown but trigger a fallback.")
                public Initializable run() {
                    try {
                        if (JavaModule.isSupported()) {
                            return UsingUnsafe.isAvailable() ? UsingUnsafeInjection.make() : UsingUnsafeOverride.make();
                        }
                        return Direct.make();
                    }
                    catch (final InvocationTargetException exception) {
                        return new Initializable.Unavailable(exception.getTargetException().getMessage());
                    }
                    catch (final Exception exception2) {
                        return new Initializable.Unavailable(exception2.getMessage());
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public abstract static class Direct implements Dispatcher, Initializable
            {
                protected final Method findLoadedClass;
                protected final Method defineClass;
                @UnknownNull
                protected final Method getDefinedPackage;
                protected final Method getPackage;
                protected final Method definePackage;
                
                protected Direct(final Method findLoadedClass, final Method defineClass, @MaybeNull final Method getDefinedPackage, final Method getPackage, final Method definePackage) {
                    this.findLoadedClass = findLoadedClass;
                    this.defineClass = defineClass;
                    this.getDefinedPackage = getDefinedPackage;
                    this.getPackage = getPackage;
                    this.definePackage = definePackage;
                }
                
                @SuppressFBWarnings(value = { "DP_DO_INSIDE_DO_PRIVILEGED" }, justification = "Assuring privilege is explicit user responsibility.")
                protected static Initializable make() throws Exception {
                    Method getDefinedPackage;
                    if (JavaModule.isSupported()) {
                        try {
                            getDefinedPackage = ClassLoader.class.getMethod("getDefinedPackage", String.class);
                        }
                        catch (final NoSuchMethodException ignored) {
                            getDefinedPackage = null;
                        }
                    }
                    else {
                        getDefinedPackage = null;
                    }
                    final Method getPackage = ClassLoader.class.getDeclaredMethod("getPackage", String.class);
                    getPackage.setAccessible(true);
                    final Method findLoadedClass = ClassLoader.class.getDeclaredMethod("findLoadedClass", String.class);
                    findLoadedClass.setAccessible(true);
                    final Method defineClass = ClassLoader.class.getDeclaredMethod("defineClass", String.class, byte[].class, Integer.TYPE, Integer.TYPE, ProtectionDomain.class);
                    defineClass.setAccessible(true);
                    final Method definePackage = ClassLoader.class.getDeclaredMethod("definePackage", String.class, String.class, String.class, String.class, String.class, String.class, String.class, URL.class);
                    definePackage.setAccessible(true);
                    try {
                        final Method getClassLoadingLock = ClassLoader.class.getDeclaredMethod("getClassLoadingLock", String.class);
                        getClassLoadingLock.setAccessible(true);
                        return new ForJava7CapableVm(findLoadedClass, defineClass, getDefinedPackage, getPackage, definePackage, getClassLoadingLock);
                    }
                    catch (final NoSuchMethodException ignored2) {
                        return new ForLegacyVm(findLoadedClass, defineClass, getDefinedPackage, getPackage, definePackage);
                    }
                }
                
                public boolean isAvailable() {
                    return true;
                }
                
                public Dispatcher initialize() {
                    final Object securityManager = UsingReflection.SYSTEM.getSecurityManager();
                    if (securityManager != null) {
                        try {
                            UsingReflection.CHECK_PERMISSION.invoke(securityManager, ClassInjector.SUPPRESS_ACCESS_CHECKS);
                        }
                        catch (final InvocationTargetException exception) {
                            return new Dispatcher.Unavailable(exception.getTargetException().getMessage());
                        }
                        catch (final Exception exception2) {
                            return new Dispatcher.Unavailable(exception2.getMessage());
                        }
                    }
                    return this;
                }
                
                public Class<?> findClass(final ClassLoader classLoader, final String name) {
                    try {
                        return (Class)this.findLoadedClass.invoke(classLoader, name);
                    }
                    catch (final IllegalAccessException exception) {
                        throw new IllegalStateException(exception);
                    }
                    catch (final InvocationTargetException exception2) {
                        throw new IllegalStateException(exception2.getTargetException());
                    }
                }
                
                public Class<?> defineClass(final ClassLoader classLoader, final String name, final byte[] binaryRepresentation, @MaybeNull final ProtectionDomain protectionDomain) {
                    try {
                        return (Class)this.defineClass.invoke(classLoader, name, binaryRepresentation, 0, binaryRepresentation.length, protectionDomain);
                    }
                    catch (final IllegalAccessException exception) {
                        throw new IllegalStateException(exception);
                    }
                    catch (final InvocationTargetException exception2) {
                        throw new IllegalStateException(exception2.getTargetException());
                    }
                }
                
                @MaybeNull
                public Package getDefinedPackage(final ClassLoader classLoader, final String name) {
                    if (this.getDefinedPackage == null) {
                        return this.getPackage(classLoader, name);
                    }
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
                
                public Package getPackage(final ClassLoader classLoader, final String name) {
                    try {
                        return (Package)this.getPackage.invoke(classLoader, name);
                    }
                    catch (final IllegalAccessException exception) {
                        throw new IllegalStateException(exception);
                    }
                    catch (final InvocationTargetException exception2) {
                        throw new IllegalStateException(exception2.getTargetException());
                    }
                }
                
                public Package definePackage(final ClassLoader classLoader, final String name, @MaybeNull final String specificationTitle, @MaybeNull final String specificationVersion, @MaybeNull final String specificationVendor, @MaybeNull final String implementationTitle, @MaybeNull final String implementationVersion, @MaybeNull final String implementationVendor, @MaybeNull final URL sealBase) {
                    try {
                        return (Package)this.definePackage.invoke(classLoader, name, specificationTitle, specificationVersion, specificationVendor, implementationTitle, implementationVersion, implementationVendor, sealBase);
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
                    return this == o || (o != null && this.getClass() == o.getClass() && this.findLoadedClass.equals(((Direct)o).findLoadedClass) && this.defineClass.equals(((Direct)o).defineClass) && this.getDefinedPackage.equals(((Direct)o).getDefinedPackage) && this.getPackage.equals(((Direct)o).getPackage) && this.definePackage.equals(((Direct)o).definePackage));
                }
                
                @Override
                public int hashCode() {
                    return ((((this.getClass().hashCode() * 31 + this.findLoadedClass.hashCode()) * 31 + this.defineClass.hashCode()) * 31 + this.getDefinedPackage.hashCode()) * 31 + this.getPackage.hashCode()) * 31 + this.definePackage.hashCode();
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class ForJava7CapableVm extends Direct
                {
                    private final Method getClassLoadingLock;
                    
                    protected ForJava7CapableVm(final Method findLoadedClass, final Method defineClass, @MaybeNull final Method getDefinedPackage, final Method getPackage, final Method definePackage, final Method getClassLoadingLock) {
                        super(findLoadedClass, defineClass, getDefinedPackage, getPackage, definePackage);
                        this.getClassLoadingLock = getClassLoadingLock;
                    }
                    
                    public Object getClassLoadingLock(final ClassLoader classLoader, final String name) {
                        try {
                            return this.getClassLoadingLock.invoke(classLoader, name);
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
                        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.getClassLoadingLock.equals(((ForJava7CapableVm)o).getClassLoadingLock)));
                    }
                    
                    @Override
                    public int hashCode() {
                        return super.hashCode() * 31 + this.getClassLoadingLock.hashCode();
                    }
                }
                
                protected static class ForLegacyVm extends Direct
                {
                    protected ForLegacyVm(final Method findLoadedClass, final Method defineClass, @MaybeNull final Method getDefinedPackage, final Method getPackage, final Method definePackage) {
                        super(findLoadedClass, defineClass, getDefinedPackage, getPackage, definePackage);
                    }
                    
                    public Object getClassLoadingLock(final ClassLoader classLoader, final String name) {
                        return classLoader;
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class UsingUnsafeInjection implements Dispatcher, Initializable
            {
                private final Object accessor;
                private final Method findLoadedClass;
                private final Method defineClass;
                @UnknownNull
                private final Method getDefinedPackage;
                private final Method getPackage;
                private final Method definePackage;
                private final Method getClassLoadingLock;
                
                protected UsingUnsafeInjection(final Object accessor, final Method findLoadedClass, final Method defineClass, @MaybeNull final Method getDefinedPackage, final Method getPackage, final Method definePackage, final Method getClassLoadingLock) {
                    this.accessor = accessor;
                    this.findLoadedClass = findLoadedClass;
                    this.defineClass = defineClass;
                    this.getDefinedPackage = getDefinedPackage;
                    this.getPackage = getPackage;
                    this.definePackage = definePackage;
                    this.getClassLoadingLock = getClassLoadingLock;
                }
                
                @SuppressFBWarnings(value = { "DP_DO_INSIDE_DO_PRIVILEGED" }, justification = "Assuring privilege is explicit user responsibility.")
                protected static Initializable make() throws Exception {
                    if (Boolean.parseBoolean(java.lang.System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.safe", Boolean.toString(GraalImageCode.getCurrent().isDefined())))) {
                        return new Initializable.Unavailable("Use of Unsafe was disabled by system property");
                    }
                    final Class<?> unsafe = Class.forName("sun.misc.Unsafe");
                    final Field theUnsafe = unsafe.getDeclaredField("theUnsafe");
                    theUnsafe.setAccessible(true);
                    final Object unsafeInstance = theUnsafe.get(null);
                    Method getDefinedPackage;
                    if (JavaModule.isSupported()) {
                        try {
                            getDefinedPackage = ClassLoader.class.getDeclaredMethod("getDefinedPackage", String.class);
                        }
                        catch (final NoSuchMethodException ignored) {
                            getDefinedPackage = null;
                        }
                    }
                    else {
                        getDefinedPackage = null;
                    }
                    DynamicType.Builder<?> builder = new ByteBuddy().with(TypeValidation.DISABLED).subclass(Object.class, ConstructorStrategy.Default.NO_CONSTRUCTORS).name(ClassLoader.class.getName() + "$ByteBuddyAccessor$V1").defineMethod("findLoadedClass", Class.class, Visibility.PUBLIC).withParameters(ClassLoader.class, String.class).intercept(MethodCall.invoke(ClassLoader.class.getDeclaredMethod("findLoadedClass", String.class)).onArgument(0).withArgument(1)).defineMethod("defineClass", Class.class, Visibility.PUBLIC).withParameters(ClassLoader.class, String.class, byte[].class, Integer.TYPE, Integer.TYPE, ProtectionDomain.class).intercept(MethodCall.invoke(ClassLoader.class.getDeclaredMethod("defineClass", String.class, byte[].class, Integer.TYPE, Integer.TYPE, ProtectionDomain.class)).onArgument(0).withArgument(1, 2, 3, 4, 5)).defineMethod("getPackage", Package.class, Visibility.PUBLIC).withParameters(ClassLoader.class, String.class).intercept(MethodCall.invoke(ClassLoader.class.getDeclaredMethod("getPackage", String.class)).onArgument(0).withArgument(1)).defineMethod("definePackage", Package.class, Visibility.PUBLIC).withParameters(ClassLoader.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, URL.class).intercept(MethodCall.invoke(ClassLoader.class.getDeclaredMethod("definePackage", String.class, String.class, String.class, String.class, String.class, String.class, String.class, URL.class)).onArgument(0).withArgument(1, 2, 3, 4, 5, 6, 7, 8));
                    if (getDefinedPackage != null) {
                        builder = builder.defineMethod("getDefinedPackage", Package.class, Visibility.PUBLIC).withParameters(ClassLoader.class, String.class).intercept(MethodCall.invoke(getDefinedPackage).onArgument(0).withArgument(1));
                    }
                    try {
                        builder = builder.defineMethod("getClassLoadingLock", Object.class, Visibility.PUBLIC).withParameters(ClassLoader.class, String.class).intercept(MethodCall.invoke(ClassLoader.class.getDeclaredMethod("getClassLoadingLock", String.class)).onArgument(0).withArgument(1));
                    }
                    catch (final NoSuchMethodException ignored2) {
                        builder = builder.defineMethod("getClassLoadingLock", Object.class, Visibility.PUBLIC).withParameters(ClassLoader.class, String.class).intercept(FixedValue.argument(0));
                    }
                    final Class<?> type = builder.make().load(ClassLoadingStrategy.BOOTSTRAP_LOADER, new ClassLoadingStrategy.ForUnsafeInjection()).getLoaded();
                    return new UsingUnsafeInjection(unsafe.getMethod("allocateInstance", Class.class).invoke(unsafeInstance, type), type.getMethod("findLoadedClass", ClassLoader.class, String.class), type.getMethod("defineClass", ClassLoader.class, String.class, byte[].class, Integer.TYPE, Integer.TYPE, ProtectionDomain.class), (getDefinedPackage != null) ? type.getMethod("getDefinedPackage", ClassLoader.class, String.class) : null, type.getMethod("getPackage", ClassLoader.class, String.class), type.getMethod("definePackage", ClassLoader.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, URL.class), type.getMethod("getClassLoadingLock", ClassLoader.class, String.class));
                }
                
                public boolean isAvailable() {
                    return true;
                }
                
                public Dispatcher initialize() {
                    final Object securityManager = UsingReflection.SYSTEM.getSecurityManager();
                    if (securityManager != null) {
                        try {
                            UsingReflection.CHECK_PERMISSION.invoke(securityManager, ClassInjector.SUPPRESS_ACCESS_CHECKS);
                        }
                        catch (final InvocationTargetException exception) {
                            return new Dispatcher.Unavailable(exception.getTargetException().getMessage());
                        }
                        catch (final Exception exception2) {
                            return new Dispatcher.Unavailable(exception2.getMessage());
                        }
                    }
                    return this;
                }
                
                public Object getClassLoadingLock(final ClassLoader classLoader, final String name) {
                    try {
                        return this.getClassLoadingLock.invoke(this.accessor, classLoader, name);
                    }
                    catch (final IllegalAccessException exception) {
                        throw new IllegalStateException(exception);
                    }
                    catch (final InvocationTargetException exception2) {
                        throw new IllegalStateException(exception2.getTargetException());
                    }
                }
                
                public Class<?> findClass(final ClassLoader classLoader, final String name) {
                    try {
                        return (Class)this.findLoadedClass.invoke(this.accessor, classLoader, name);
                    }
                    catch (final IllegalAccessException exception) {
                        throw new IllegalStateException(exception);
                    }
                    catch (final InvocationTargetException exception2) {
                        throw new IllegalStateException(exception2.getTargetException());
                    }
                }
                
                public Class<?> defineClass(final ClassLoader classLoader, final String name, final byte[] binaryRepresentation, @MaybeNull final ProtectionDomain protectionDomain) {
                    try {
                        return (Class)this.defineClass.invoke(this.accessor, classLoader, name, binaryRepresentation, 0, binaryRepresentation.length, protectionDomain);
                    }
                    catch (final IllegalAccessException exception) {
                        throw new IllegalStateException(exception);
                    }
                    catch (final InvocationTargetException exception2) {
                        throw new IllegalStateException(exception2.getTargetException());
                    }
                }
                
                @MaybeNull
                public Package getDefinedPackage(final ClassLoader classLoader, final String name) {
                    if (this.getDefinedPackage == null) {
                        return this.getPackage(classLoader, name);
                    }
                    try {
                        return (Package)this.getDefinedPackage.invoke(this.accessor, classLoader, name);
                    }
                    catch (final IllegalAccessException exception) {
                        throw new IllegalStateException(exception);
                    }
                    catch (final InvocationTargetException exception2) {
                        throw new IllegalStateException(exception2.getTargetException());
                    }
                }
                
                public Package getPackage(final ClassLoader classLoader, final String name) {
                    try {
                        return (Package)this.getPackage.invoke(this.accessor, classLoader, name);
                    }
                    catch (final IllegalAccessException exception) {
                        throw new IllegalStateException(exception);
                    }
                    catch (final InvocationTargetException exception2) {
                        throw new IllegalStateException(exception2.getTargetException());
                    }
                }
                
                public Package definePackage(final ClassLoader classLoader, final String name, @MaybeNull final String specificationTitle, @MaybeNull final String specificationVersion, @MaybeNull final String specificationVendor, @MaybeNull final String implementationTitle, @MaybeNull final String implementationVersion, @MaybeNull final String implementationVendor, @MaybeNull final URL sealBase) {
                    try {
                        return (Package)this.definePackage.invoke(this.accessor, classLoader, name, specificationTitle, specificationVersion, specificationVendor, implementationTitle, implementationVersion, implementationVendor, sealBase);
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
                    return this == o || (o != null && this.getClass() == o.getClass() && this.accessor.equals(((UsingUnsafeInjection)o).accessor) && this.findLoadedClass.equals(((UsingUnsafeInjection)o).findLoadedClass) && this.defineClass.equals(((UsingUnsafeInjection)o).defineClass) && this.getDefinedPackage.equals(((UsingUnsafeInjection)o).getDefinedPackage) && this.getPackage.equals(((UsingUnsafeInjection)o).getPackage) && this.definePackage.equals(((UsingUnsafeInjection)o).definePackage) && this.getClassLoadingLock.equals(((UsingUnsafeInjection)o).getClassLoadingLock));
                }
                
                @Override
                public int hashCode() {
                    return ((((((this.getClass().hashCode() * 31 + this.accessor.hashCode()) * 31 + this.findLoadedClass.hashCode()) * 31 + this.defineClass.hashCode()) * 31 + this.getDefinedPackage.hashCode()) * 31 + this.getPackage.hashCode()) * 31 + this.definePackage.hashCode()) * 31 + this.getClassLoadingLock.hashCode();
                }
            }
            
            public abstract static class UsingUnsafeOverride implements Dispatcher, Initializable
            {
                protected final Method findLoadedClass;
                protected final Method defineClass;
                @MaybeNull
                protected final Method getDefinedPackage;
                protected final Method getPackage;
                protected final Method definePackage;
                
                protected UsingUnsafeOverride(final Method findLoadedClass, final Method defineClass, @MaybeNull final Method getDefinedPackage, final Method getPackage, final Method definePackage) {
                    this.findLoadedClass = findLoadedClass;
                    this.defineClass = defineClass;
                    this.getDefinedPackage = getDefinedPackage;
                    this.getPackage = getPackage;
                    this.definePackage = definePackage;
                }
                
                @SuppressFBWarnings(value = { "DP_DO_INSIDE_DO_PRIVILEGED" }, justification = "Assuring privilege is explicit user responsibility.")
                protected static Initializable make() throws Exception {
                    if (Boolean.parseBoolean(java.lang.System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.safe", Boolean.toString(GraalImageCode.getCurrent().isDefined())))) {
                        return new Initializable.Unavailable("Use of Unsafe was disabled by system property");
                    }
                    final Class<?> unsafeType = Class.forName("sun.misc.Unsafe");
                    final Field theUnsafe = unsafeType.getDeclaredField("theUnsafe");
                    theUnsafe.setAccessible(true);
                    final Object unsafe = theUnsafe.get(null);
                    Field override;
                    try {
                        override = AccessibleObject.class.getDeclaredField("override");
                    }
                    catch (final NoSuchFieldException ignored) {
                        override = new ByteBuddy().redefine(AccessibleObject.class).name("ru.elementcraft.commons.__libraries__.net.bytebuddy.mirror." + AccessibleObject.class.getSimpleName()).noNestMate().visit(new MemberRemoval().stripInvokables(ElementMatchers.any())).make().load(AccessibleObject.class.getClassLoader(), ClassLoadingStrategy.Default.WRAPPER.with(AccessibleObject.class.getProtectionDomain())).getLoaded().getDeclaredField("override");
                    }
                    final long offset = (long)unsafeType.getMethod("objectFieldOffset", Field.class).invoke(unsafe, override);
                    final Method putBoolean = unsafeType.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE);
                    Method getDefinedPackage;
                    if (JavaModule.isSupported()) {
                        try {
                            getDefinedPackage = ClassLoader.class.getMethod("getDefinedPackage", String.class);
                        }
                        catch (final NoSuchMethodException ignored2) {
                            getDefinedPackage = null;
                        }
                    }
                    else {
                        getDefinedPackage = null;
                    }
                    final Method getPackage = ClassLoader.class.getDeclaredMethod("getPackage", String.class);
                    putBoolean.invoke(unsafe, getPackage, offset, true);
                    final Method findLoadedClass = ClassLoader.class.getDeclaredMethod("findLoadedClass", String.class);
                    final Method defineClass = ClassLoader.class.getDeclaredMethod("defineClass", String.class, byte[].class, Integer.TYPE, Integer.TYPE, ProtectionDomain.class);
                    final Method definePackage = ClassLoader.class.getDeclaredMethod("definePackage", String.class, String.class, String.class, String.class, String.class, String.class, String.class, URL.class);
                    putBoolean.invoke(unsafe, defineClass, offset, true);
                    putBoolean.invoke(unsafe, findLoadedClass, offset, true);
                    putBoolean.invoke(unsafe, definePackage, offset, true);
                    try {
                        final Method getClassLoadingLock = ClassLoader.class.getDeclaredMethod("getClassLoadingLock", String.class);
                        putBoolean.invoke(unsafe, getClassLoadingLock, offset, true);
                        return new ForJava7CapableVm(findLoadedClass, defineClass, getDefinedPackage, getPackage, definePackage, getClassLoadingLock);
                    }
                    catch (final NoSuchMethodException ignored3) {
                        return new ForLegacyVm(findLoadedClass, defineClass, getDefinedPackage, getPackage, definePackage);
                    }
                }
                
                public boolean isAvailable() {
                    return true;
                }
                
                public Dispatcher initialize() {
                    final Object securityManager = UsingReflection.SYSTEM.getSecurityManager();
                    if (securityManager != null) {
                        try {
                            UsingReflection.CHECK_PERMISSION.invoke(securityManager, ClassInjector.SUPPRESS_ACCESS_CHECKS);
                        }
                        catch (final InvocationTargetException exception) {
                            return new Dispatcher.Unavailable(exception.getTargetException().getMessage());
                        }
                        catch (final Exception exception2) {
                            return new Dispatcher.Unavailable(exception2.getMessage());
                        }
                    }
                    return this;
                }
                
                public Class<?> findClass(final ClassLoader classLoader, final String name) {
                    try {
                        return (Class)this.findLoadedClass.invoke(classLoader, name);
                    }
                    catch (final IllegalAccessException exception) {
                        throw new IllegalStateException(exception);
                    }
                    catch (final InvocationTargetException exception2) {
                        throw new IllegalStateException(exception2.getTargetException());
                    }
                }
                
                public Class<?> defineClass(final ClassLoader classLoader, final String name, final byte[] binaryRepresentation, @MaybeNull final ProtectionDomain protectionDomain) {
                    try {
                        return (Class)this.defineClass.invoke(classLoader, name, binaryRepresentation, 0, binaryRepresentation.length, protectionDomain);
                    }
                    catch (final IllegalAccessException exception) {
                        throw new IllegalStateException(exception);
                    }
                    catch (final InvocationTargetException exception2) {
                        throw new IllegalStateException(exception2.getTargetException());
                    }
                }
                
                @MaybeNull
                public Package getDefinedPackage(final ClassLoader classLoader, final String name) {
                    if (this.getDefinedPackage == null) {
                        return this.getPackage(classLoader, name);
                    }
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
                
                public Package getPackage(final ClassLoader classLoader, final String name) {
                    try {
                        return (Package)this.getPackage.invoke(classLoader, name);
                    }
                    catch (final IllegalAccessException exception) {
                        throw new IllegalStateException(exception);
                    }
                    catch (final InvocationTargetException exception2) {
                        throw new IllegalStateException(exception2.getTargetException());
                    }
                }
                
                public Package definePackage(final ClassLoader classLoader, final String name, @MaybeNull final String specificationTitle, @MaybeNull final String specificationVersion, @MaybeNull final String specificationVendor, @MaybeNull final String implementationTitle, @MaybeNull final String implementationVersion, @MaybeNull final String implementationVendor, @MaybeNull final URL sealBase) {
                    try {
                        return (Package)this.definePackage.invoke(classLoader, name, specificationTitle, specificationVersion, specificationVendor, implementationTitle, implementationVersion, implementationVendor, sealBase);
                    }
                    catch (final IllegalAccessException exception) {
                        throw new IllegalStateException(exception);
                    }
                    catch (final InvocationTargetException exception2) {
                        throw new IllegalStateException(exception2.getTargetException());
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class ForJava7CapableVm extends UsingUnsafeOverride
                {
                    private final Method getClassLoadingLock;
                    
                    protected ForJava7CapableVm(final Method findLoadedClass, final Method defineClass, @MaybeNull final Method getDefinedPackage, final Method getPackage, final Method definePackage, final Method getClassLoadingLock) {
                        super(findLoadedClass, defineClass, getDefinedPackage, getPackage, definePackage);
                        this.getClassLoadingLock = getClassLoadingLock;
                    }
                    
                    public Object getClassLoadingLock(final ClassLoader classLoader, final String name) {
                        try {
                            return this.getClassLoadingLock.invoke(classLoader, name);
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
                        return this == o || (o != null && this.getClass() == o.getClass() && this.getClassLoadingLock.equals(((ForJava7CapableVm)o).getClassLoadingLock));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.getClassLoadingLock.hashCode();
                    }
                }
                
                protected static class ForLegacyVm extends UsingUnsafeOverride
                {
                    protected ForLegacyVm(final Method findLoadedClass, final Method defineClass, @MaybeNull final Method getDefinedPackage, final Method getPackage, final Method definePackage) {
                        super(findLoadedClass, defineClass, getDefinedPackage, getPackage, definePackage);
                    }
                    
                    public Object getClassLoadingLock(final ClassLoader classLoader, final String name) {
                        return classLoader;
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Unavailable implements Dispatcher
            {
                private final String message;
                
                protected Unavailable(final String message) {
                    this.message = message;
                }
                
                public Object getClassLoadingLock(final ClassLoader classLoader, final String name) {
                    return classLoader;
                }
                
                public Class<?> findClass(final ClassLoader classLoader, final String name) {
                    try {
                        return classLoader.loadClass(name);
                    }
                    catch (final ClassNotFoundException ignored) {
                        return Unavailable.UNDEFINED;
                    }
                }
                
                public Class<?> defineClass(final ClassLoader classLoader, final String name, final byte[] binaryRepresentation, @MaybeNull final ProtectionDomain protectionDomain) {
                    throw new UnsupportedOperationException("Cannot define class using reflection: " + this.message);
                }
                
                public Package getDefinedPackage(final ClassLoader classLoader, final String name) {
                    throw new UnsupportedOperationException("Cannot get defined package using reflection: " + this.message);
                }
                
                public Package getPackage(final ClassLoader classLoader, final String name) {
                    throw new UnsupportedOperationException("Cannot get package using reflection: " + this.message);
                }
                
                public Package definePackage(final ClassLoader classLoader, final String name, @MaybeNull final String specificationTitle, @MaybeNull final String specificationVersion, @MaybeNull final String specificationVendor, @MaybeNull final String implementationTitle, @MaybeNull final String implementationVersion, @MaybeNull final String implementationVendor, @MaybeNull final URL sealBase) {
                    throw new UnsupportedOperationException("Cannot define package using injection: " + this.message);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.message.equals(((Unavailable)o).message));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.message.hashCode();
                }
            }
            
            public interface Initializable
            {
                boolean isAvailable();
                
                Dispatcher initialize();
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class Unavailable implements Dispatcher, Initializable
                {
                    private final String message;
                    
                    protected Unavailable(final String message) {
                        this.message = message;
                    }
                    
                    public boolean isAvailable() {
                        return false;
                    }
                    
                    public Dispatcher initialize() {
                        return this;
                    }
                    
                    public Object getClassLoadingLock(final ClassLoader classLoader, final String name) {
                        return classLoader;
                    }
                    
                    public Class<?> findClass(final ClassLoader classLoader, final String name) {
                        try {
                            return classLoader.loadClass(name);
                        }
                        catch (final ClassNotFoundException ignored) {
                            return Unavailable.UNDEFINED;
                        }
                    }
                    
                    public Class<?> defineClass(final ClassLoader classLoader, final String name, final byte[] binaryRepresentation, @MaybeNull final ProtectionDomain protectionDomain) {
                        throw new UnsupportedOperationException("Cannot define class using reflection: " + this.message);
                    }
                    
                    public Package getDefinedPackage(final ClassLoader classLoader, final String name) {
                        throw new UnsupportedOperationException("Cannot get defined package using reflection: " + this.message);
                    }
                    
                    public Package getPackage(final ClassLoader classLoader, final String name) {
                        throw new UnsupportedOperationException("Cannot get package using reflection: " + this.message);
                    }
                    
                    public Package definePackage(final ClassLoader classLoader, final String name, @MaybeNull final String specificationTitle, @MaybeNull final String specificationVersion, @MaybeNull final String specificationVendor, @MaybeNull final String implementationTitle, @MaybeNull final String implementationVersion, @MaybeNull final String implementationVendor, @MaybeNull final URL sealBase) {
                        throw new UnsupportedOperationException("Cannot define package using injection: " + this.message);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.message.equals(((Unavailable)o).message));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.message.hashCode();
                    }
                }
            }
        }
        
        @JavaDispatcher.Proxied("java.lang.System")
        protected interface System
        {
            @MaybeNull
            @JavaDispatcher.IsStatic
            @JavaDispatcher.Defaults
            @JavaDispatcher.Proxied("getSecurityManager")
            Object getSecurityManager();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class UsingLookup extends AbstractBase
    {
        private static final MethodHandles METHOD_HANDLES;
        private static final MethodHandles.Lookup METHOD_HANDLES_LOOKUP;
        private static final int PACKAGE_LOOKUP = 8;
        private final Object lookup;
        private static final boolean ACCESS_CONTROLLER;
        
        protected UsingLookup(final Object lookup) {
            this.lookup = lookup;
        }
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedAction<T> action) {
            if (UsingLookup.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action);
            }
            return action.run();
        }
        
        public static UsingLookup of(final Object lookup) {
            if (!isAvailable()) {
                throw new IllegalStateException("The current VM does not support class definition via method handle lookups");
            }
            if (!JavaType.METHOD_HANDLES_LOOKUP.isInstance(lookup)) {
                throw new IllegalArgumentException("Not a method handle lookup: " + lookup);
            }
            if ((UsingLookup.METHOD_HANDLES_LOOKUP.lookupModes(lookup) & 0x8) == 0x0) {
                throw new IllegalArgumentException("Lookup does not imply package-access: " + lookup);
            }
            return new UsingLookup(lookup);
        }
        
        public Class<?> lookupType() {
            return UsingLookup.METHOD_HANDLES_LOOKUP.lookupClass(this.lookup);
        }
        
        public UsingLookup in(final Class<?> type) {
            try {
                return new UsingLookup(UsingLookup.METHOD_HANDLES.privateLookupIn(type, this.lookup));
            }
            catch (final IllegalAccessException exception) {
                throw new IllegalStateException("Cannot access " + type.getName() + " from " + this.lookup, exception);
            }
        }
        
        public boolean isAlive() {
            return isAvailable();
        }
        
        public Map<String, Class<?>> injectRaw(final Set<String> names, final ClassFileLocator classFileLocator) {
            final PackageDescription target = TypeDescription.ForLoadedType.of(this.lookupType()).getPackage();
            if (target == null) {
                throw new IllegalArgumentException("Cannot inject array or primitive type");
            }
            final Map<String, Class<?>> result = new HashMap<String, Class<?>>();
            for (final String name : names) {
                final int index = name.lastIndexOf(46);
                if (!target.getName().equals((index == -1) ? "" : name.substring(0, index))) {
                    throw new IllegalArgumentException(name + " must be defined in the same package as " + this.lookup);
                }
                try {
                    result.put(name, UsingLookup.METHOD_HANDLES_LOOKUP.defineClass(this.lookup, classFileLocator.locate(name).resolve()));
                }
                catch (final Exception exception) {
                    throw new IllegalStateException(exception);
                }
            }
            return result;
        }
        
        public static boolean isAvailable() {
            return JavaType.MODULE.isAvailable();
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
            METHOD_HANDLES = doPrivileged((PrivilegedAction<MethodHandles>)JavaDispatcher.of((Class<T>)MethodHandles.class));
            METHOD_HANDLES_LOOKUP = doPrivileged((PrivilegedAction<MethodHandles.Lookup>)JavaDispatcher.of((Class<T>)MethodHandles.Lookup.class));
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.lookup.equals(((UsingLookup)o).lookup));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.lookup.hashCode();
        }
        
        @JavaDispatcher.Proxied("java.lang.invoke.MethodHandles")
        protected interface MethodHandles
        {
            @JavaDispatcher.IsStatic
            @JavaDispatcher.Proxied("privateLookupIn")
            Object privateLookupIn(final Class<?> p0, @JavaDispatcher.Proxied("java.lang.invoke.MethodHandles$Lookup") final Object p1) throws IllegalAccessException;
            
            @JavaDispatcher.Proxied("java.lang.invoke.MethodHandles$Lookup")
            public interface Lookup
            {
                @JavaDispatcher.Proxied("lookupClass")
                Class<?> lookupClass(final Object p0);
                
                @JavaDispatcher.Proxied("lookupModes")
                int lookupModes(final Object p0);
                
                @JavaDispatcher.Proxied("defineClass")
                Class<?> defineClass(final Object p0, final byte[] p1) throws IllegalAccessException;
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class UsingUnsafe extends AbstractBase
    {
        public static final String SAFE_PROPERTY = "ru.elementcraft.commons.__libraries__.net.bytebuddy.safe";
        private static final Dispatcher.Initializable DISPATCHER;
        private static final System SYSTEM;
        private static final Method CHECK_PERMISSION;
        private static final Object BOOTSTRAP_LOADER_LOCK;
        @MaybeNull
        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
        private final ClassLoader classLoader;
        @MaybeNull
        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
        private final ProtectionDomain protectionDomain;
        private final Dispatcher.Initializable dispatcher;
        private static final boolean ACCESS_CONTROLLER;
        
        public UsingUnsafe(@MaybeNull final ClassLoader classLoader) {
            this(classLoader, ClassLoadingStrategy.NO_PROTECTION_DOMAIN);
        }
        
        public UsingUnsafe(@MaybeNull final ClassLoader classLoader, @MaybeNull final ProtectionDomain protectionDomain) {
            this(classLoader, protectionDomain, UsingUnsafe.DISPATCHER);
        }
        
        protected UsingUnsafe(@MaybeNull final ClassLoader classLoader, @MaybeNull final ProtectionDomain protectionDomain, final Dispatcher.Initializable dispatcher) {
            this.classLoader = classLoader;
            this.protectionDomain = protectionDomain;
            this.dispatcher = dispatcher;
        }
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedAction<T> action) {
            if (UsingUnsafe.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action);
            }
            return action.run();
        }
        
        public boolean isAlive() {
            return this.dispatcher.isAvailable();
        }
        
        public Map<String, Class<?>> injectRaw(final Set<String> names, final ClassFileLocator classFileLocator) {
            final Dispatcher dispatcher = this.dispatcher.initialize();
            final Map<String, Class<?>> result = new HashMap<String, Class<?>>();
            final Object o;
            synchronized (o = ((this.classLoader == null) ? UsingUnsafe.BOOTSTRAP_LOADER_LOCK : this.classLoader)) {
                for (final String name : names) {
                    try {
                        result.put(name, Class.forName(name, false, this.classLoader));
                    }
                    catch (final ClassNotFoundException ignored) {
                        try {
                            result.put(name, dispatcher.defineClass(this.classLoader, name, classFileLocator.locate(name).resolve(), this.protectionDomain));
                        }
                        catch (final RuntimeException exception) {
                            try {
                                result.put(name, Class.forName(name, false, this.classLoader));
                            }
                            catch (final ClassNotFoundException ignored2) {
                                throw exception;
                            }
                        }
                        catch (final IOException exception2) {
                            throw new IllegalStateException("Failed to resolve binary representation of " + name, exception2);
                        }
                        catch (final Error error) {
                            try {
                                result.put(name, Class.forName(name, false, this.classLoader));
                            }
                            catch (final ClassNotFoundException ignored2) {
                                throw error;
                            }
                        }
                    }
                }
            }
            return result;
        }
        
        public static boolean isAvailable() {
            return UsingUnsafe.DISPATCHER.isAvailable();
        }
        
        public static ClassInjector ofSystemLoader() {
            return new UsingUnsafe(ClassLoader.getSystemClassLoader());
        }
        
        public static ClassInjector ofPlatformLoader() {
            return new UsingUnsafe(ClassLoader.getSystemClassLoader().getParent());
        }
        
        public static ClassInjector ofBootLoader() {
            return new UsingUnsafe(ClassLoadingStrategy.BOOTSTRAP_LOADER);
        }
        
        static {
            try {
                Class.forName("java.security.AccessController", false, null);
                ACCESS_CONTROLLER = Boolean.parseBoolean(java.lang.System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.securitymanager", "true"));
            }
            catch (final ClassNotFoundException ex) {
                ACCESS_CONTROLLER = false;
            }
            catch (final SecurityException ex2) {
                ACCESS_CONTROLLER = true;
            }
            DISPATCHER = doPrivileged((PrivilegedAction<Dispatcher.Initializable>)Dispatcher.CreationAction.INSTANCE);
            SYSTEM = doPrivileged((PrivilegedAction<System>)JavaDispatcher.of((Class<T>)System.class));
            CHECK_PERMISSION = doPrivileged((PrivilegedAction<Method>)new GetMethodAction("java.lang.SecurityManager", "checkPermission", (Class<?>[])new Class[] { Permission.class }));
            BOOTSTRAP_LOADER_LOCK = new Object();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null) {
                return false;
            }
            if (this.getClass() != o.getClass()) {
                return false;
            }
            final ClassLoader classLoader = this.classLoader;
            final ClassLoader classLoader2 = ((UsingUnsafe)o).classLoader;
            final ClassLoader classLoader4;
            final ClassLoader classLoader3 = classLoader4 = classLoader;
            Label_0065: {
                if (classLoader2 != null) {
                    if (classLoader4 != null) {
                        if (!classLoader3.equals(classLoader2)) {
                            return false;
                        }
                        break Label_0065;
                    }
                }
                else if (classLoader4 == null) {
                    break Label_0065;
                }
                return false;
            }
            final ProtectionDomain protectionDomain = this.protectionDomain;
            final ProtectionDomain protectionDomain2 = ((UsingUnsafe)o).protectionDomain;
            final ProtectionDomain protectionDomain4;
            final ProtectionDomain protectionDomain3 = protectionDomain4 = protectionDomain;
            if (protectionDomain2 != null) {
                if (protectionDomain4 != null) {
                    if (!protectionDomain3.equals(protectionDomain2)) {
                        return false;
                    }
                    return this.dispatcher.equals(((UsingUnsafe)o).dispatcher);
                }
            }
            else if (protectionDomain4 == null) {
                return this.dispatcher.equals(((UsingUnsafe)o).dispatcher);
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            final int n = this.getClass().hashCode() * 31;
            final ClassLoader classLoader = this.classLoader;
            if (classLoader != null) {
                final int n2 = n + classLoader.hashCode();
            }
            final int n3 = n * 31;
            final ProtectionDomain protectionDomain = this.protectionDomain;
            if (protectionDomain != null) {
                final int n4 = n3 + protectionDomain.hashCode();
            }
            return n3 * 31 + this.dispatcher.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Factory
        {
            private final Dispatcher.Initializable dispatcher;
            
            public Factory() {
                this(AccessResolver.Default.INSTANCE);
            }
            
            @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Exception should not be rethrown but trigger a fallback.")
            public Factory(final AccessResolver accessResolver) {
                Dispatcher.Initializable dispatcher;
                if (UsingUnsafe.DISPATCHER.isAvailable()) {
                    dispatcher = UsingUnsafe.DISPATCHER;
                }
                else {
                    try {
                        final Class<?> unsafeType = Class.forName("jdk.internal.misc.Unsafe");
                        final Field theUnsafe = unsafeType.getDeclaredField("theUnsafe");
                        accessResolver.apply(theUnsafe);
                        final Object unsafe = theUnsafe.get(null);
                        final Method defineClass = unsafeType.getMethod("defineClass", String.class, byte[].class, Integer.TYPE, Integer.TYPE, ClassLoader.class, ProtectionDomain.class);
                        accessResolver.apply(defineClass);
                        dispatcher = new Dispatcher.Enabled(unsafe, defineClass);
                    }
                    catch (final Exception exception) {
                        dispatcher = new Dispatcher.Unavailable(exception.getMessage());
                    }
                }
                this.dispatcher = dispatcher;
            }
            
            protected Factory(final Dispatcher.Initializable dispatcher) {
                this.dispatcher = dispatcher;
            }
            
            public static Factory resolve(final Instrumentation instrumentation) {
                return resolve(instrumentation, false);
            }
            
            @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION", "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Exception intends to trigger disabled injection strategy. Modules are assumed if module system is supported.")
            public static Factory resolve(final Instrumentation instrumentation, final boolean local) {
                if (UsingUnsafe.isAvailable() || !JavaModule.isSupported()) {
                    return new Factory();
                }
                try {
                    final Class<?> type = Class.forName("jdk.internal.misc.Unsafe");
                    final PackageDescription packageDescription = new PackageDescription.ForLoadedPackage(type.getPackage());
                    final JavaModule source = JavaModule.ofType(type);
                    final JavaModule target = JavaModule.ofType(UsingUnsafe.class);
                    if (source.isOpened(packageDescription, target)) {
                        return new Factory();
                    }
                    if (local) {
                        final JavaModule module = JavaModule.ofType(AccessResolver.Default.class);
                        UsingInstrumentation.redefineModule(instrumentation, source, Collections.singleton(module), Collections.emptyMap(), Collections.singletonMap(packageDescription.getName(), Collections.singleton(module)), Collections.emptySet(), Collections.emptyMap());
                        return new Factory();
                    }
                    final Class<? extends AccessResolver> resolver = (Class<? extends AccessResolver>)new ByteBuddy().subclass(AccessResolver.class).method(ElementMatchers.named("apply")).intercept(MethodCall.invoke(AccessibleObject.class.getMethod("setAccessible", Boolean.TYPE)).onArgument(0).with(new Object[] { true })).make().load(AccessResolver.class.getClassLoader(), ClassLoadingStrategy.Default.WRAPPER.with(AccessResolver.class.getProtectionDomain())).getLoaded();
                    final JavaModule module2 = JavaModule.ofType(resolver);
                    UsingInstrumentation.redefineModule(instrumentation, source, Collections.singleton(module2), Collections.emptyMap(), Collections.singletonMap(packageDescription.getName(), Collections.singleton(module2)), Collections.emptySet(), Collections.emptyMap());
                    return new Factory((AccessResolver)resolver.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]));
                }
                catch (final Exception exception) {
                    return new Factory(new Dispatcher.Unavailable(exception.getMessage()));
                }
            }
            
            public boolean isAvailable() {
                return this.dispatcher.isAvailable();
            }
            
            public ClassInjector make(@MaybeNull final ClassLoader classLoader) {
                return this.make(classLoader, ClassLoadingStrategy.NO_PROTECTION_DOMAIN);
            }
            
            public ClassInjector make(@MaybeNull final ClassLoader classLoader, @MaybeNull final ProtectionDomain protectionDomain) {
                return new UsingUnsafe(classLoader, protectionDomain, this.dispatcher);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.dispatcher.equals(((Factory)o).dispatcher));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.dispatcher.hashCode();
            }
            
            public interface AccessResolver
            {
                void apply(final AccessibleObject p0);
                
                public enum Default implements AccessResolver
                {
                    INSTANCE;
                    
                    public void apply(final AccessibleObject accessibleObject) {
                        accessibleObject.setAccessible(true);
                    }
                }
            }
        }
        
        @JavaDispatcher.Proxied("java.lang.System")
        protected interface System
        {
            @MaybeNull
            @JavaDispatcher.IsStatic
            @JavaDispatcher.Defaults
            @JavaDispatcher.Proxied("getSecurityManager")
            Object getSecurityManager();
        }
        
        protected interface Dispatcher
        {
            Class<?> defineClass(@MaybeNull final ClassLoader p0, final String p1, final byte[] p2, @MaybeNull final ProtectionDomain p3);
            
            public enum CreationAction implements PrivilegedAction<Initializable>
            {
                INSTANCE;
                
                @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Exception should not be rethrown but trigger a fallback.")
                public Initializable run() {
                    if (Boolean.parseBoolean(java.lang.System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.safe", Boolean.toString(GraalImageCode.getCurrent().isDefined())))) {
                        return new Unavailable("Use of Unsafe was disabled by system property");
                    }
                    try {
                        final Class<?> unsafeType = Class.forName("sun.misc.Unsafe");
                        final Field theUnsafe = unsafeType.getDeclaredField("theUnsafe");
                        theUnsafe.setAccessible(true);
                        final Object unsafe = theUnsafe.get(null);
                        try {
                            final Method defineClass = unsafeType.getMethod("defineClass", String.class, byte[].class, Integer.TYPE, Integer.TYPE, ClassLoader.class, ProtectionDomain.class);
                            defineClass.setAccessible(true);
                            return new Enabled(unsafe, defineClass);
                        }
                        catch (final Exception exception) {
                            try {
                                Field override;
                                try {
                                    override = AccessibleObject.class.getDeclaredField("override");
                                }
                                catch (final NoSuchFieldException ignored) {
                                    override = new ByteBuddy().redefine(AccessibleObject.class).name("ru.elementcraft.commons.__libraries__.net.bytebuddy.mirror." + AccessibleObject.class.getSimpleName()).noNestMate().visit(new MemberRemoval().stripInvokables(ElementMatchers.any())).make().load(AccessibleObject.class.getClassLoader(), ClassLoadingStrategy.Default.WRAPPER.with(AccessibleObject.class.getProtectionDomain())).getLoaded().getDeclaredField("override");
                                }
                                final long offset = (long)unsafeType.getMethod("objectFieldOffset", Field.class).invoke(unsafe, override);
                                final Method putBoolean = unsafeType.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE);
                                final Class<?> internalUnsafe = Class.forName("jdk.internal.misc.Unsafe");
                                final Field theUnsafeInternal = internalUnsafe.getDeclaredField("theUnsafe");
                                putBoolean.invoke(unsafe, theUnsafeInternal, offset, true);
                                final Method defineClassInternal = internalUnsafe.getMethod("defineClass", String.class, byte[].class, Integer.TYPE, Integer.TYPE, ClassLoader.class, ProtectionDomain.class);
                                putBoolean.invoke(unsafe, defineClassInternal, offset, true);
                                return new Enabled(theUnsafeInternal.get(null), defineClassInternal);
                            }
                            catch (final Exception ignored2) {
                                throw exception;
                            }
                        }
                    }
                    catch (final Exception exception2) {
                        return new Unavailable(exception2.getMessage());
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Enabled implements Dispatcher, Initializable
            {
                private final Object unsafe;
                private final Method defineClass;
                
                protected Enabled(final Object unsafe, final Method defineClass) {
                    this.unsafe = unsafe;
                    this.defineClass = defineClass;
                }
                
                public boolean isAvailable() {
                    return true;
                }
                
                public Dispatcher initialize() {
                    final Object securityManager = UsingUnsafe.SYSTEM.getSecurityManager();
                    if (securityManager != null) {
                        try {
                            UsingUnsafe.CHECK_PERMISSION.invoke(securityManager, ClassInjector.SUPPRESS_ACCESS_CHECKS);
                        }
                        catch (final InvocationTargetException exception) {
                            return new Unavailable(exception.getTargetException().getMessage());
                        }
                        catch (final Exception exception2) {
                            return new Unavailable(exception2.getMessage());
                        }
                    }
                    return this;
                }
                
                public Class<?> defineClass(@MaybeNull final ClassLoader classLoader, final String name, final byte[] binaryRepresentation, @MaybeNull final ProtectionDomain protectionDomain) {
                    try {
                        return (Class)this.defineClass.invoke(this.unsafe, name, binaryRepresentation, 0, binaryRepresentation.length, classLoader, protectionDomain);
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
                    return this == o || (o != null && this.getClass() == o.getClass() && this.unsafe.equals(((Enabled)o).unsafe) && this.defineClass.equals(((Enabled)o).defineClass));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.unsafe.hashCode()) * 31 + this.defineClass.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Unavailable implements Dispatcher, Initializable
            {
                private final String message;
                
                protected Unavailable(final String message) {
                    this.message = message;
                }
                
                public boolean isAvailable() {
                    return false;
                }
                
                public Dispatcher initialize() {
                    throw new UnsupportedOperationException("Could not access Unsafe class: " + this.message);
                }
                
                public Class<?> defineClass(@MaybeNull final ClassLoader classLoader, final String name, final byte[] binaryRepresentation, @MaybeNull final ProtectionDomain protectionDomain) {
                    throw new UnsupportedOperationException("Could not access Unsafe class: " + this.message);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.message.equals(((Unavailable)o).message));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.message.hashCode();
                }
            }
            
            public interface Initializable
            {
                boolean isAvailable();
                
                Dispatcher initialize();
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class UsingInstrumentation extends AbstractBase
    {
        private static final String JAR = "jar";
        private static final String CLASS_FILE_EXTENSION = ".class";
        private static final Dispatcher DISPATCHER;
        private final Instrumentation instrumentation;
        private final Target target;
        private final File folder;
        private final RandomString randomString;
        private static final boolean ACCESS_CONTROLLER;
        
        protected UsingInstrumentation(final File folder, final Target target, final Instrumentation instrumentation, final RandomString randomString) {
            this.folder = folder;
            this.target = target;
            this.instrumentation = instrumentation;
            this.randomString = randomString;
        }
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedAction<T> action) {
            if (UsingInstrumentation.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action);
            }
            return action.run();
        }
        
        public static void redefineModule(final Instrumentation instrumentation, final JavaModule target, final Set<JavaModule> reads, final Map<String, Set<JavaModule>> exports, final Map<String, Set<JavaModule>> opens, final Set<Class<?>> uses, final Map<Class<?>, List<Class<?>>> provides) {
            if (!UsingInstrumentation.DISPATCHER.isModifiableModule(instrumentation, target.unwrap())) {
                throw new IllegalArgumentException("Cannot modify module: " + target);
            }
            final Set<Object> unwrappedReads = new HashSet<Object>();
            for (final JavaModule read : reads) {
                unwrappedReads.add(read.unwrap());
            }
            final Map<String, Set<?>> unwrappedExports = new HashMap<String, Set<?>>();
            for (final Map.Entry<String, Set<JavaModule>> entry : exports.entrySet()) {
                final Set<Object> modules = new HashSet<Object>();
                for (final JavaModule module : entry.getValue()) {
                    modules.add(module.unwrap());
                }
                unwrappedExports.put(entry.getKey(), modules);
            }
            final Map<String, Set<?>> unwrappedOpens = new HashMap<String, Set<?>>();
            for (final Map.Entry<String, Set<JavaModule>> entry2 : opens.entrySet()) {
                final Set<Object> modules2 = new HashSet<Object>();
                for (final JavaModule module2 : entry2.getValue()) {
                    modules2.add(module2.unwrap());
                }
                unwrappedOpens.put(entry2.getKey(), modules2);
            }
            UsingInstrumentation.DISPATCHER.redefineModule(instrumentation, target.unwrap(), unwrappedReads, unwrappedExports, unwrappedOpens, uses, provides);
        }
        
        public static ClassInjector of(final File folder, final Target target, final Instrumentation instrumentation) {
            return new UsingInstrumentation(folder, target, instrumentation, new RandomString());
        }
        
        public boolean isAlive() {
            return isAvailable();
        }
        
        public Map<String, Class<?>> injectRaw(final Set<String> names, final ClassFileLocator classFileLocator) {
            final File file = new File(this.folder, "jar" + this.randomString.nextString() + "." + "jar");
            try {
                if (!file.createNewFile()) {
                    throw new IllegalStateException("Cannot create file " + file);
                }
                try {
                    final JarOutputStream jarOutputStream = new JarOutputStream(new FileOutputStream(file));
                    try {
                        for (final String name : names) {
                            jarOutputStream.putNextEntry(new JarEntry(name.replace('.', '/') + ".class"));
                            jarOutputStream.write(classFileLocator.locate(name).resolve());
                        }
                    }
                    finally {
                        jarOutputStream.close();
                    }
                    final JarFile jarFile = new JarFile(file, false, 1);
                    try {
                        this.target.inject(this.instrumentation, jarFile);
                    }
                    finally {
                        jarFile.close();
                    }
                    final Map<String, Class<?>> result = new HashMap<String, Class<?>>();
                    for (final String name2 : names) {
                        result.put(name2, Class.forName(name2, false, this.target.getClassLoader()));
                    }
                    return result;
                }
                finally {
                    if (!file.delete()) {
                        file.deleteOnExit();
                    }
                }
            }
            catch (final IOException exception) {
                throw new IllegalStateException("Cannot write jar file to disk", exception);
            }
            catch (final ClassNotFoundException exception2) {
                throw new IllegalStateException("Cannot load injected class", exception2);
            }
        }
        
        public static boolean isAvailable() {
            return ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5).isAtLeast(ClassFileVersion.JAVA_V6);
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
            return this == o || (o != null && this.getClass() == o.getClass() && this.target.equals(((UsingInstrumentation)o).target) && this.instrumentation.equals(((UsingInstrumentation)o).instrumentation) && this.folder.equals(((UsingInstrumentation)o).folder) && this.randomString.equals(((UsingInstrumentation)o).randomString));
        }
        
        @Override
        public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.instrumentation.hashCode()) * 31 + this.target.hashCode()) * 31 + this.folder.hashCode()) * 31 + this.randomString.hashCode();
        }
        
        public enum Target
        {
            BOOTSTRAP((ClassLoader)null) {
                @Override
                protected void inject(final Instrumentation instrumentation, final JarFile jarFile) {
                    UsingInstrumentation.DISPATCHER.appendToBootstrapClassLoaderSearch(instrumentation, jarFile);
                }
            }, 
            SYSTEM(ClassLoader.getSystemClassLoader()) {
                @Override
                protected void inject(final Instrumentation instrumentation, final JarFile jarFile) {
                    UsingInstrumentation.DISPATCHER.appendToSystemClassLoaderSearch(instrumentation, jarFile);
                }
            };
            
            @MaybeNull
            private final ClassLoader classLoader;
            
            private Target(final ClassLoader classLoader) {
                this.classLoader = classLoader;
            }
            
            @MaybeNull
            protected ClassLoader getClassLoader() {
                return this.classLoader;
            }
            
            protected abstract void inject(final Instrumentation p0, final JarFile p1);
        }
        
        @JavaDispatcher.Proxied("java.lang.instrument.Instrumentation")
        protected interface Dispatcher
        {
            @JavaDispatcher.Proxied("appendToBootstrapClassLoaderSearch")
            void appendToBootstrapClassLoaderSearch(final Instrumentation p0, final JarFile p1);
            
            @JavaDispatcher.Proxied("appendToSystemClassLoaderSearch")
            void appendToSystemClassLoaderSearch(final Instrumentation p0, final JarFile p1);
            
            @JavaDispatcher.Proxied("isModifiableModule")
            boolean isModifiableModule(final Instrumentation p0, @JavaDispatcher.Proxied("java.lang.Module") final Object p1);
            
            @JavaDispatcher.Proxied("redefineModule")
            void redefineModule(final Instrumentation p0, @JavaDispatcher.Proxied("java.lang.Module") final Object p1, final Set<?> p2, final Map<String, Set<?>> p3, final Map<String, Set<?>> p4, final Set<Class<?>> p5, final Map<Class<?>, List<Class<?>>> p6);
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class UsingJna extends AbstractBase
    {
        private static final Dispatcher DISPATCHER;
        private static final Object BOOTSTRAP_LOADER_LOCK;
        @MaybeNull
        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
        private final ClassLoader classLoader;
        @MaybeNull
        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
        private final ProtectionDomain protectionDomain;
        private static final boolean ACCESS_CONTROLLER;
        
        public UsingJna(@MaybeNull final ClassLoader classLoader) {
            this(classLoader, ClassLoadingStrategy.NO_PROTECTION_DOMAIN);
        }
        
        public UsingJna(@MaybeNull final ClassLoader classLoader, @MaybeNull final ProtectionDomain protectionDomain) {
            this.classLoader = classLoader;
            this.protectionDomain = protectionDomain;
        }
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedAction<T> action) {
            if (UsingJna.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action);
            }
            return action.run();
        }
        
        public static boolean isAvailable() {
            return UsingJna.DISPATCHER.isAvailable();
        }
        
        public static ClassInjector ofSystemLoader() {
            return new UsingJna(ClassLoader.getSystemClassLoader());
        }
        
        public static ClassInjector ofPlatformLoader() {
            return new UsingJna(ClassLoader.getSystemClassLoader().getParent());
        }
        
        public static ClassInjector ofBootLoader() {
            return new UsingJna(ClassLoadingStrategy.BOOTSTRAP_LOADER);
        }
        
        public boolean isAlive() {
            return UsingJna.DISPATCHER.isAvailable();
        }
        
        public Map<String, Class<?>> injectRaw(final Set<String> names, final ClassFileLocator classFileLocator) {
            final Map<String, Class<?>> result = new HashMap<String, Class<?>>();
            final Object o;
            synchronized (o = ((this.classLoader == null) ? UsingJna.BOOTSTRAP_LOADER_LOCK : this.classLoader)) {
                for (final String name : names) {
                    try {
                        result.put(name, Class.forName(name, false, this.classLoader));
                    }
                    catch (final ClassNotFoundException ignored) {
                        try {
                            result.put(name, UsingJna.DISPATCHER.defineClass(this.classLoader, name, classFileLocator.locate(name).resolve(), this.protectionDomain));
                        }
                        catch (final IOException exception) {
                            throw new IllegalStateException("Failed to resolve binary representation of " + name, exception);
                        }
                    }
                }
            }
            return result;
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
            DISPATCHER = doPrivileged((PrivilegedAction<Dispatcher>)Dispatcher.CreationAction.INSTANCE);
            BOOTSTRAP_LOADER_LOCK = new Object();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null) {
                return false;
            }
            if (this.getClass() != o.getClass()) {
                return false;
            }
            final ClassLoader classLoader = this.classLoader;
            final ClassLoader classLoader2 = ((UsingJna)o).classLoader;
            final ClassLoader classLoader4;
            final ClassLoader classLoader3 = classLoader4 = classLoader;
            Label_0065: {
                if (classLoader2 != null) {
                    if (classLoader4 != null) {
                        if (!classLoader3.equals(classLoader2)) {
                            return false;
                        }
                        break Label_0065;
                    }
                }
                else if (classLoader4 == null) {
                    break Label_0065;
                }
                return false;
            }
            final ProtectionDomain protectionDomain = this.protectionDomain;
            final ProtectionDomain protectionDomain2 = ((UsingJna)o).protectionDomain;
            final ProtectionDomain protectionDomain4;
            final ProtectionDomain protectionDomain3 = protectionDomain4 = protectionDomain;
            if (protectionDomain2 != null) {
                if (protectionDomain4 != null) {
                    if (!protectionDomain3.equals(protectionDomain2)) {
                        return false;
                    }
                    return true;
                }
            }
            else if (protectionDomain4 == null) {
                return true;
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            final int n = this.getClass().hashCode() * 31;
            final ClassLoader classLoader = this.classLoader;
            if (classLoader != null) {
                final int n2 = n + classLoader.hashCode();
            }
            final int n3 = n * 31;
            final ProtectionDomain protectionDomain = this.protectionDomain;
            if (protectionDomain != null) {
                final int n4 = n3 + protectionDomain.hashCode();
            }
            return n3;
        }
        
        protected interface Dispatcher
        {
            boolean isAvailable();
            
            Class<?> defineClass(@MaybeNull final ClassLoader p0, final String p1, final byte[] p2, @MaybeNull final ProtectionDomain p3);
            
            public enum CreationAction implements PrivilegedAction<Dispatcher>
            {
                INSTANCE;
                
                public Dispatcher run() {
                    if (System.getProperty("java.vm.name", "").toUpperCase(Locale.US).contains("J9")) {
                        return new Unavailable("J9 does not support JNA-based class definition");
                    }
                    try {
                        final Map<String, Object> options = new HashMap<String, Object>();
                        options.put("allow-objects", Boolean.TRUE);
                        if (Platform.isWindows() && !Platform.is64Bit()) {
                            options.put("function-mapper", Windows32BitFunctionMapper.INSTANCE);
                        }
                        return new Enabled((Jvm)Native.loadLibrary("jvm", (Class)Jvm.class, (Map)options));
                    }
                    catch (final Throwable throwable) {
                        return new Unavailable(throwable.getMessage());
                    }
                }
            }
            
            public enum Windows32BitFunctionMapper implements FunctionMapper
            {
                INSTANCE;
                
                public String getFunctionName(final NativeLibrary library, final Method method) {
                    if (method.getName().equals("JVM_DefineClass")) {
                        return "_JVM_DefineClass@24";
                    }
                    return method.getName();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Enabled implements Dispatcher
            {
                private final Jvm jvm;
                
                protected Enabled(final Jvm jvm) {
                    this.jvm = jvm;
                }
                
                public boolean isAvailable() {
                    return true;
                }
                
                public Class<?> defineClass(@MaybeNull final ClassLoader classLoader, final String name, final byte[] binaryRepresentation, @MaybeNull final ProtectionDomain protectionDomain) {
                    return this.jvm.JVM_DefineClass(JNIEnv.CURRENT, name.replace('.', '/'), classLoader, binaryRepresentation, binaryRepresentation.length, protectionDomain);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.jvm.equals(((Enabled)o).jvm));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.jvm.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Unavailable implements Dispatcher
            {
                private final String error;
                
                protected Unavailable(final String error) {
                    this.error = error;
                }
                
                public boolean isAvailable() {
                    return false;
                }
                
                public Class<?> defineClass(@MaybeNull final ClassLoader classLoader, final String name, final byte[] binaryRepresentation, @MaybeNull final ProtectionDomain protectionDomain) {
                    throw new UnsupportedOperationException("JNA is not available and JNA-based injection cannot be used: " + this.error);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.error.equals(((Unavailable)o).error));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.error.hashCode();
                }
            }
            
            public interface Jvm extends Library
            {
                Class<?> JVM_DefineClass(final JNIEnv p0, final String p1, @MaybeNull final ClassLoader p2, final byte[] p3, final int p4, @MaybeNull final ProtectionDomain p5) throws LastErrorException;
            }
        }
    }
}
