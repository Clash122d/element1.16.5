// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool.Default;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;

public class ModelTypePool extends TypePool.Default implements EnhancerClassLocator
{
    private final ConcurrentHashMap<String, TypePool.Resolution> resolutions;
    private final OverridingClassFileLocator locator;
    private final SafeCacheProvider poolCache;
    
    private ModelTypePool(final SafeCacheProvider cacheProvider, final OverridingClassFileLocator classFileLocator, final CoreTypePool parent) {
        super(cacheProvider, classFileLocator, ReaderMode.FAST, parent);
        this.resolutions = new ConcurrentHashMap<String, TypePool.Resolution>();
        this.poolCache = cacheProvider;
        this.locator = classFileLocator;
    }
    
    public static EnhancerClassLocator buildModelTypePool(final ClassLoader classLoader) {
        return buildModelTypePool(ClassFileLocator.ForClassLoader.of(classLoader));
    }
    
    public static EnhancerClassLocator buildModelTypePool(final ClassFileLocator classFileLocator) {
        return buildModelTypePool(classFileLocator, new CoreTypePool());
    }
    
    public static EnhancerClassLocator buildModelTypePool(final ClassFileLocator classFileLocator, final CoreTypePool coreTypePool) {
        return buildModelTypePool(classFileLocator, coreTypePool, new SafeCacheProvider());
    }
    
    public static EnhancerClassLocator buildModelTypePool(final ClassFileLocator classFileLocator, final CoreTypePool coreTypePool, final SafeCacheProvider cacheProvider) {
        Objects.requireNonNull(classFileLocator);
        Objects.requireNonNull(coreTypePool);
        Objects.requireNonNull(cacheProvider);
        return new ModelTypePool(cacheProvider, new OverridingClassFileLocator(classFileLocator), coreTypePool);
    }
    
    @Override
    protected TypePool.Resolution doDescribe(final String name) {
        final TypePool.Resolution resolution = this.resolutions.get(name);
        if (resolution != null) {
            return resolution;
        }
        return this.resolutions.computeIfAbsent(name, x$0 -> super.doDescribe(x$0));
    }
    
    @Override
    public void registerClassNameAndBytes(final String className, final byte[] bytes) {
        this.resolutions.remove(className);
        this.poolCache.remove(className);
        this.locator.put(className, new ClassFileLocator.Resolution.Explicit(Objects.requireNonNull(bytes)));
    }
    
    @Override
    public void deregisterClassNameAndBytes(final String className) {
        this.locator.remove(className);
    }
    
    @Override
    public ClassFileLocator asClassFileLocator() {
        return this.locator;
    }
}
