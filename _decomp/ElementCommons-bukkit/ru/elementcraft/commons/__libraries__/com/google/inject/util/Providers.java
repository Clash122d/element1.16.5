// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.util;

import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import ru.elementcraft.commons.__libraries__.com.google.inject.Injector;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProviderWithDependencies;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Objects;
import java.util.stream.Stream;
import java.util.Set;
import java.util.stream.Collector;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CheckReturnValue;

@CheckReturnValue
public final class Providers
{
    private Providers() {
    }
    
    public static <T> Provider<T> of(final T instance) {
        return new ConstantProvider<T>((Object)instance);
    }
    
    @Deprecated
    public static <T> Provider<T> guicify(final Provider<T> provider) {
        return provider;
    }
    
    public static <T> Provider<T> guicify(final ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<T> provider) {
        if (provider instanceof Provider) {
            return (Provider)provider;
        }
        final ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<T> delegate = Preconditions.checkNotNull(provider, (Object)"provider");
        final Set<InjectionPoint> injectionPoints = InjectionPoint.forInstanceMethodsAndFields(provider.getClass());
        if (injectionPoints.isEmpty()) {
            return new GuicifiedJakartaProvider<T>((ru.elementcraft.commons.__libraries__.jakarta.inject.Provider)delegate);
        }
        final ImmutableSet<Dependency<?>> dependencies = injectionPoints.stream().flatMap(ip -> ip.getDependencies().stream()).collect((Collector<? super Object, ?, ImmutableSet<Dependency<?>>>)ImmutableSet.toImmutableSet());
        return new GuicifiedJakartaProviderWithDependencies<T>((Set)dependencies, (ru.elementcraft.commons.__libraries__.jakarta.inject.Provider)delegate);
    }
    
    private static final class ConstantProvider<T> implements Provider<T>
    {
        private final T instance;
        
        private ConstantProvider(final T instance) {
            this.instance = instance;
        }
        
        @Override
        public T get() {
            return this.instance;
        }
        
        @Override
        public String toString() {
            return "of(" + this.instance + ")";
        }
        
        @Override
        public boolean equals(final Object obj) {
            return obj instanceof ConstantProvider && Objects.equal(this.instance, ((ConstantProvider)obj).instance);
        }
        
        @Override
        public int hashCode() {
            return Objects.hashCode(this.instance);
        }
    }
    
    private static class GuicifiedJakartaProvider<T> implements Provider<T>
    {
        protected final ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<T> delegate;
        
        private GuicifiedJakartaProvider(final ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<T> delegate) {
            this.delegate = delegate;
        }
        
        @Override
        public T get() {
            return this.delegate.get();
        }
        
        @Override
        public String toString() {
            return "guicified(" + this.delegate + ")";
        }
        
        @Override
        public boolean equals(final Object obj) {
            return obj instanceof GuicifiedJakartaProvider && Objects.equal(this.delegate, ((GuicifiedJakartaProvider)obj).delegate);
        }
        
        @Override
        public int hashCode() {
            return Objects.hashCode(this.delegate);
        }
    }
    
    private static final class GuicifiedJakartaProviderWithDependencies<T> extends GuicifiedJakartaProvider<T> implements ProviderWithDependencies<T>
    {
        private final Set<Dependency<?>> dependencies;
        
        private GuicifiedJakartaProviderWithDependencies(final Set<Dependency<?>> dependencies, final ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<T> delegate) {
            super((ru.elementcraft.commons.__libraries__.jakarta.inject.Provider)delegate);
            this.dependencies = dependencies;
        }
        
        @Inject
        void initialize(final Injector injector) {
            injector.injectMembers(this.delegate);
        }
        
        @Override
        public Set<Dependency<?>> getDependencies() {
            return this.dependencies;
        }
    }
}
