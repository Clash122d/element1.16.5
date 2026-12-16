// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector.handlers;

import net.skinsrestorer.shadow.javax.inject.Provider;
import java.lang.annotation.Annotation;
import net.skinsrestorer.shadow.javax.annotation.Nullable;
import net.skinsrestorer.shadow.injector.handlers.instantiation.Resolution;
import net.skinsrestorer.shadow.injector.context.ResolutionContext;

public interface Handler
{
    @Nullable
    default Resolution<?> resolve(final ResolutionContext context) throws Exception {
        return null;
    }
    
    @Nullable
    default <T> T postProcess(final T object, final ResolutionContext context, final Resolution<?> resolution) throws Exception {
        return null;
    }
    
    default void onAnnotation(final Class<? extends Annotation> annotationType, @Nullable final Object object) throws Exception {
    }
    
    default <T> void onProvider(final Class<T> clazz, final Provider<? extends T> provider) throws Exception {
    }
    
    default <T, P extends Provider<? extends T>> void onProviderClass(final Class<T> clazz, final Class<P> providerClass) throws Exception {
    }
}
