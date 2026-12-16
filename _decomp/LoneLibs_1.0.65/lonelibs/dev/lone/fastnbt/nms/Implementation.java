// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.util.zip.ZipEntry;
import java.net.URL;
import java.security.CodeSource;
import java.io.IOException;
import java.util.zip.ZipInputStream;
import java.util.ArrayList;
import javax.annotation.Nullable;
import java.util.List;
import org.bukkit.Bukkit;
import java.util.Iterator;
import java.util.Map;
import java.lang.annotation.Annotation;
import java.util.HashMap;

public abstract class Implementation
{
    private static final String basePackageNonObf;
    
    public static <IType> IType find(final Class<IType> type) {
        return find(type, Version.get());
    }
    
    public static <IType> IType find(final Class<IType> type, final Version version) {
        final Map<Class<?>, CyclicDependency> cache = new HashMap<Class<?>, CyclicDependency>();
        for (final Class<?> clazz : listAllClasses()) {
            if (!clazz.isAnnotationPresent(CyclicDependency.class)) {
                continue;
            }
            final CyclicDependency annotation = clazz.getAnnotation(CyclicDependency.class);
            cache.put(clazz, annotation);
        }
        Class<IType> implClass = findInCache(cache, type, version);
        if (implClass != null) {
            return newInstance(implClass);
        }
        final Version[] versions = Version.values();
        for (int i = version.ordinal(); i >= 0; --i) {
            implClass = findInCache(cache, type, versions[i]);
            if (implClass != null) {
                return newInstance(implClass);
            }
        }
        throw new RuntimeException("This server is not compatible with this plugin.");
    }
    
    private static <ImplType> ImplType newInstance(final Class<ImplType> implClass) {
        try {
            return implClass.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        }
        catch (final Throwable e) {
            Bukkit.getLogger().severe("FastNBT failed to instantiate nms wrapper");
            throw new RuntimeException(e);
        }
    }
    
    private static <ImplType, IType> Class<ImplType> findInCache(final Map<Class<?>, CyclicDependency> cache, final Class<IType> type, final Version version) {
        Class<ImplType> implementationClass = null;
        for (final Map.Entry<Class<?>, CyclicDependency> entry : cache.entrySet()) {
            final Class<?> clazz = entry.getKey();
            final CyclicDependency annotation = entry.getValue();
            if (type.equals(annotation.type()) && annotation.version() == version) {
                implementationClass = (Class<ImplType>)clazz;
            }
        }
        return implementationClass;
    }
    
    private static List<Class<?>> listAllClasses() {
        return findClassesInPackage(null);
    }
    
    private static List<Class<?>> findClassesInPackage(@Nullable final String packageName) {
        final List<Class<?>> classes = new ArrayList<Class<?>>();
        final ClassLoader classLoader = Implementation.class.getClassLoader();
        final CodeSource src = Implementation.class.getProtectionDomain().getCodeSource();
        if (src == null) {
            return classes;
        }
        final URL jar = src.getLocation();
        try {
            final ZipInputStream zip = new ZipInputStream(jar.openStream());
            ZipEntry entry;
            while ((entry = zip.getNextEntry()) != null) {
                String name = entry.getName();
                if (!name.endsWith(".class")) {
                    continue;
                }
                name = name.replace("\\", ".").replace("/", ".").replace(".class", "");
                if ((packageName != null && !name.startsWith(packageName)) || !name.startsWith(Implementation.basePackageNonObf)) {
                    continue;
                }
                try {
                    classes.add(classLoader.loadClass(name));
                }
                catch (final ClassNotFoundException | NoClassDefFoundError | UnsupportedClassVersionError classNotFoundException | NoClassDefFoundError | UnsupportedClassVersionError) {}
            }
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
        return classes;
    }
    
    static {
        basePackageNonObf = Implementation.class.getPackageName();
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.TYPE })
    public @interface CyclicDependency {
        Class<?> type();
        
        Version version();
    }
}
