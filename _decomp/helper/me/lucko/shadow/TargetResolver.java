// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.shadow;

import java.lang.reflect.Method;
import java.util.Optional;

public interface TargetResolver
{
    default Optional<Class<?>> lookupClass(final Class<? extends Shadow> shadowClass) throws ClassNotFoundException {
        return Optional.empty();
    }
    
    default Optional<String> lookupMethod(final Method shadowMethod, final Class<? extends Shadow> shadowClass, final Class<?> targetClass) {
        return Optional.empty();
    }
    
    default Optional<String> lookupField(final Method shadowMethod, final Class<? extends Shadow> shadowClass, final Class<?> targetClass) {
        return Optional.empty();
    }
}
