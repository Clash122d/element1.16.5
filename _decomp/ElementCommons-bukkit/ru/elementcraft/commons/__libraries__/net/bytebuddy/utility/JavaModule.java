// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.dispatcher.JavaDispatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.PackageDescription;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.lang.reflect.AnnotatedElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationSource;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.NamedElement;

public class JavaModule implements NamedElement.WithOptionalName, AnnotationSource
{
    @AlwaysNull
    public static final JavaModule UNSUPPORTED;
    protected static final Resolver RESOLVER;
    protected static final Module MODULE;
    private final AnnotatedElement module;
    private static final boolean ACCESS_CONTROLLER;
    
    protected JavaModule(final AnnotatedElement module) {
        this.module = module;
    }
    
    @AccessControllerPlugin.Enhance
    private static <T> T doPrivileged(final PrivilegedAction<T> action) {
        if (JavaModule.ACCESS_CONTROLLER) {
            return AccessController.doPrivileged(action);
        }
        return action.run();
    }
    
    @MaybeNull
    public static JavaModule ofType(final Class<?> type) {
        final Object module = JavaModule.RESOLVER.getModule(type);
        return (module == null) ? JavaModule.UNSUPPORTED : new JavaModule((AnnotatedElement)module);
    }
    
    public static JavaModule of(final Object module) {
        if (!JavaModule.MODULE.isInstance(module)) {
            throw new IllegalArgumentException("Not a Java module: " + module);
        }
        return new JavaModule((AnnotatedElement)module);
    }
    
    public static boolean isSupported() {
        return ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5).isAtLeast(ClassFileVersion.JAVA_V9);
    }
    
    public boolean isNamed() {
        return JavaModule.MODULE.isNamed(this.module);
    }
    
    public String getActualName() {
        return JavaModule.MODULE.getName(this.module);
    }
    
    public Set<String> getPackages() {
        return JavaModule.MODULE.getPackages(this.module);
    }
    
    @MaybeNull
    public InputStream getResourceAsStream(final String name) throws IOException {
        return JavaModule.MODULE.getResourceAsStream(this.module, name);
    }
    
    @MaybeNull
    public ClassLoader getClassLoader() {
        return JavaModule.MODULE.getClassLoader(this.module);
    }
    
    public Object unwrap() {
        return this.module;
    }
    
    public boolean canRead(final JavaModule module) {
        return JavaModule.MODULE.canRead(this.module, module.unwrap());
    }
    
    public boolean isExported(@MaybeNull final PackageDescription packageDescription, final JavaModule module) {
        return packageDescription == null || packageDescription.isDefault() || JavaModule.MODULE.isExported(this.module, packageDescription.getName(), module.unwrap());
    }
    
    public boolean isOpened(@MaybeNull final PackageDescription packageDescription, final JavaModule module) {
        return packageDescription == null || packageDescription.isDefault() || JavaModule.MODULE.isOpen(this.module, packageDescription.getName(), module.unwrap());
    }
    
    public AnnotationList getDeclaredAnnotations() {
        return new AnnotationList.ForLoadedAnnotations(this.module.getDeclaredAnnotations());
    }
    
    @Override
    public int hashCode() {
        return this.module.hashCode();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JavaModule)) {
            return false;
        }
        final JavaModule javaModule = (JavaModule)other;
        return this.module.equals(javaModule.module);
    }
    
    @Override
    public String toString() {
        return this.module.toString();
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
        UNSUPPORTED = null;
        RESOLVER = doPrivileged((PrivilegedAction<Resolver>)JavaDispatcher.of((Class<T>)Resolver.class));
        MODULE = doPrivileged((PrivilegedAction<Module>)JavaDispatcher.of((Class<T>)Module.class));
    }
    
    @JavaDispatcher.Proxied("java.lang.Module")
    protected interface Module
    {
        @JavaDispatcher.Instance
        @JavaDispatcher.Proxied("isInstance")
        boolean isInstance(final Object p0);
        
        @JavaDispatcher.Proxied("isNamed")
        boolean isNamed(final Object p0);
        
        @JavaDispatcher.Proxied("getName")
        String getName(final Object p0);
        
        @JavaDispatcher.Proxied("getPackages")
        Set<String> getPackages(final Object p0);
        
        @MaybeNull
        @JavaDispatcher.Proxied("getClassLoader")
        ClassLoader getClassLoader(final Object p0);
        
        @MaybeNull
        @JavaDispatcher.Proxied("getResourceAsStream")
        InputStream getResourceAsStream(final Object p0, final String p1) throws IOException;
        
        @JavaDispatcher.Proxied("isExported")
        boolean isExported(final Object p0, final String p1, @JavaDispatcher.Proxied("java.lang.Module") final Object p2);
        
        @JavaDispatcher.Proxied("isOpen")
        boolean isOpen(final Object p0, final String p1, @JavaDispatcher.Proxied("java.lang.Module") final Object p2);
        
        @JavaDispatcher.Proxied("canRead")
        boolean canRead(final Object p0, @JavaDispatcher.Proxied("java.lang.Module") final Object p1);
    }
    
    @JavaDispatcher.Proxied("java.lang.Class")
    protected interface Resolver
    {
        @MaybeNull
        @JavaDispatcher.Defaults
        @JavaDispatcher.Proxied("getModule")
        Object getModule(final Class<?> p0);
    }
}
