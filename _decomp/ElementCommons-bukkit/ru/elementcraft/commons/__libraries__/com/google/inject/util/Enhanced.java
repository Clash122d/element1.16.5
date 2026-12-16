// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.util;

import java.util.Optional;

public final class Enhanced
{
    private Enhanced() {
    }
    
    public static boolean isEnhanced(final Class<?> clazz) {
        return clazz.getSimpleName().contains("$$EnhancerByGuice$$");
    }
    
    public static <T> Optional<Class<? super T>> unenhancedClass(final Class<T> clazz) {
        return isEnhanced(clazz) ? Optional.of(clazz.getSuperclass()) : Optional.empty();
    }
}
