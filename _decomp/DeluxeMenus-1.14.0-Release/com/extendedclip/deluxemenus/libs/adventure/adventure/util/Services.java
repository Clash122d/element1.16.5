// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.util;

import com.extendedclip.deluxemenus.libs.adventure.adventure.internal.properties.AdventureProperties;
import java.util.Iterator;
import java.util.ServiceLoader;
import java.util.Optional;
import org.jetbrains.annotations.NotNull;

public final class Services
{
    private static final boolean SERVICE_LOAD_FAILURES_ARE_FATAL;
    
    private Services() {
    }
    
    @NotNull
    public static <P> Optional<P> service(@NotNull final Class<P> type) {
        final ServiceLoader<P> loader = Services0.loader(type);
        final Iterator<P> it = loader.iterator();
        while (it.hasNext()) {
            P instance;
            try {
                instance = it.next();
            }
            catch (final Throwable t) {
                if (Services.SERVICE_LOAD_FAILURES_ARE_FATAL) {
                    throw new IllegalStateException("Encountered an exception loading service " + type, t);
                }
                continue;
            }
            if (it.hasNext()) {
                throw new IllegalStateException("Expected to find one service " + type + ", found multiple");
            }
            return Optional.of(instance);
        }
        return Optional.empty();
    }
    
    @NotNull
    public static <P> Optional<P> serviceWithFallback(@NotNull final Class<P> type) {
        final ServiceLoader<P> loader = Services0.loader(type);
        final Iterator<P> it = loader.iterator();
        P firstFallback = null;
        while (it.hasNext()) {
            P instance;
            try {
                instance = it.next();
            }
            catch (final Throwable t) {
                if (Services.SERVICE_LOAD_FAILURES_ARE_FATAL) {
                    throw new IllegalStateException("Encountered an exception loading service " + type, t);
                }
                continue;
            }
            if (!(instance instanceof Fallback)) {
                return Optional.of(instance);
            }
            if (firstFallback != null) {
                continue;
            }
            firstFallback = instance;
        }
        return Optional.ofNullable(firstFallback);
    }
    
    static {
        SERVICE_LOAD_FAILURES_ARE_FATAL = Boolean.TRUE.equals(AdventureProperties.SERVICE_LOAD_FAILURES_ARE_FATAL.value());
    }
    
    public interface Fallback
    {
    }
}
