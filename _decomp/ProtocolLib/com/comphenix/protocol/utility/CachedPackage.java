// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.utility;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Optional;
import java.util.Map;

final class CachedPackage
{
    private final String packageName;
    private final ClassSource source;
    private final Map<String, Optional<Class<?>>> cache;
    
    CachedPackage(final String packageName, final ClassSource source) {
        this.source = source;
        this.packageName = packageName;
        this.cache = new ConcurrentHashMap<String, Optional<Class<?>>>();
    }
    
    public static String combine(final String packageName, final String className) {
        if (packageName == null || packageName.isEmpty()) {
            return className;
        }
        return packageName + "." + className;
    }
    
    public void setPackageClass(final String className, final Class<?> clazz) {
        final Optional<Class<?>> previous = this.cache.get(className);
        if (previous != null && previous.isPresent()) {
            throw new IllegalStateException("Tried to redefine class " + className);
        }
        this.cache.put(className, Optional.ofNullable(clazz));
    }
    
    public void removePackageClass(final String className) {
        this.cache.remove(className);
    }
    
    private Optional<Class<?>> resolveClass(final String className) {
        return this.source.loadClass(combine(this.packageName, className));
    }
    
    public Optional<Class<?>> getPackageClass(final String className, final String... aliases) {
        return this.cache.computeIfAbsent(className, x -> {
            final Optional<Class<?>> clazz = this.resolveClass(className);
            if (clazz.isPresent()) {
                return clazz;
            }
            else {
                final int length = aliases.length;
                int i = 0;
                while (i < length) {
                    final String alias = aliases[i];
                    final Optional<Class<?>> clazz2 = this.resolveClass(alias);
                    if (clazz2.isPresent()) {
                        return clazz2;
                    }
                    else {
                        ++i;
                    }
                }
                return Optional.empty();
            }
        });
    }
}
