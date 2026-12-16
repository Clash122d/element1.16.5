// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal.aop;

import java.security.ProtectionDomain;
import com.sekwah.advancedportals.shadowed.guava.base.Function;
import com.sekwah.advancedportals.shadowed.guava.cache.CacheLoader;
import com.sekwah.advancedportals.shadowed.guava.cache.CacheBuilder;
import com.sekwah.advancedportals.shadowed.guava.cache.LoadingCache;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.logging.Logger;

final class ChildClassDefiner implements ClassDefiner
{
    private static final Logger logger;
    
    @Override
    public Class<?> define(final Class<?> hostClass, final byte[] bytecode) throws Exception {
        final ClassLoader hostLoader = hostClass.getClassLoader();
        final ChildLoader childLoader = (hostLoader != null) ? ChildLoaderCacheHolder.CHILD_LOADER_CACHE.get(hostLoader) : SystemChildLoaderHolder.SYSTEM_CHILD_LOADER;
        return childLoader.defineInChild(bytecode);
    }
    
    static <T> T doPrivileged(final PrivilegedAction<T> action) {
        return AccessController.doPrivileged(action);
    }
    
    static ChildLoader childLoader(final ClassLoader hostLoader) {
        final Logger logger = ChildClassDefiner.logger;
        final String value = String.valueOf(hostLoader);
        logger.fine(new StringBuilder(28 + String.valueOf(value).length()).append("Creating a child loader for ").append(value).toString());
        return doPrivileged(() -> new ChildLoader(hostLoader));
    }
    
    static {
        logger = Logger.getLogger(ChildClassDefiner.class.getName());
    }
    
    private static class SystemChildLoaderHolder
    {
        static final ChildLoader SYSTEM_CHILD_LOADER;
        
        static {
            SYSTEM_CHILD_LOADER = ChildClassDefiner.doPrivileged(ChildLoader::new);
        }
    }
    
    private static class ChildLoaderCacheHolder
    {
        static final LoadingCache<ClassLoader, ChildLoader> CHILD_LOADER_CACHE;
        
        static {
            CHILD_LOADER_CACHE = CacheBuilder.newBuilder().weakKeys().weakValues().build((CacheLoader<? super ClassLoader, ChildLoader>)CacheLoader.from((Function<? super K1, V1>)ChildClassDefiner::childLoader));
        }
    }
    
    private static final class ChildLoader extends ClassLoader
    {
        ChildLoader(final ClassLoader parent) {
            super(parent);
        }
        
        ChildLoader() {
        }
        
        Class<?> defineInChild(final byte[] bytecode) {
            final Class<?> type = this.defineClass(null, bytecode, 0, bytecode.length, null);
            this.resolveClass(type);
            return type;
        }
    }
}
