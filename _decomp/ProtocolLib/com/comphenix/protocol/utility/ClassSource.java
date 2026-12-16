// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.utility;

import java.util.Collections;
import java.util.Map;
import java.util.Optional;

@FunctionalInterface
public interface ClassSource
{
    default ClassSource fromClassLoader() {
        return fromClassLoader(ClassSource.class.getClassLoader());
    }
    
    default ClassSource fromPackage(final String packageName) {
        return fromClassLoader().usingPackage(packageName);
    }
    
    default ClassSource fromClassLoader(final ClassLoader loader) {
        return canonicalName -> {
            try {
                return Optional.of(loader.loadClass(canonicalName));
            }
            catch (final ClassNotFoundException ignored) {
                return Optional.empty();
            }
        };
    }
    
    default ClassSource fromMap(final Map<String, Class<?>> map) {
        return canonicalName -> Optional.ofNullable((Class<?>)map.get(canonicalName));
    }
    
    default ClassSource empty() {
        return fromMap(Collections.emptyMap());
    }
    
    default String append(final String a, final String b) {
        final boolean left = a.endsWith(".");
        final boolean right = b.endsWith(".");
        if (left && right) {
            return a.substring(0, a.length() - 1) + b;
        }
        if (left != right) {
            return a + b;
        }
        return a + "." + b;
    }
    
    default ClassSource retry(final ClassSource other) {
        return canonicalName -> Optionals.or(this.loadClass(canonicalName), () -> other.loadClass(canonicalName));
    }
    
    default ClassSource usingPackage(final String packageName) {
        return canonicalName -> this.loadClass(append(packageName, canonicalName));
    }
    
    Optional<Class<?>> loadClass(final String p0);
}
