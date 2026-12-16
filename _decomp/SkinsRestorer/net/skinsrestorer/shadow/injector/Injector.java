// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector;

import java.util.Collection;
import net.skinsrestorer.shadow.javax.annotation.Nullable;
import java.lang.annotation.Annotation;
import net.skinsrestorer.shadow.javax.inject.Provider;

public interface Injector
{
     <T> void register(final Class<? super T> p0, final T p1);
    
     <T> void registerProvider(final Class<T> p0, final Provider<? extends T> p1);
    
     <T, P extends Provider<? extends T>> void registerProvider(final Class<T> p0, final Class<P> p1);
    
    void provide(final Class<? extends Annotation> p0, @Nullable final Object p1);
    
     <T> T getSingleton(final Class<T> p0);
    
     <T> T newInstance(final Class<T> p0);
    
    @Nullable
     <T> T getIfAvailable(final Class<T> p0);
    
    @Nullable
     <T> T createIfHasDependencies(final Class<T> p0);
    
     <T> Collection<T> retrieveAllOfType(final Class<T> p0);
}
