// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.util;

import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.shadowed.inject.Injector;
import com.sekwah.advancedportals.shadowed.inject.spi.ProviderWithDependencies;
import com.sekwah.advancedportals.shadowed.guava.base.Objects;
import java.util.Iterator;
import java.util.Set;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableSet;
import com.sekwah.advancedportals.shadowed.inject.spi.Dependency;
import java.util.Collection;
import com.sekwah.advancedportals.shadowed.guava.collect.Sets;
import com.sekwah.advancedportals.shadowed.inject.spi.InjectionPoint;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import com.sekwah.advancedportals.shadowed.inject.Provider;

public final class Providers
{
    private Providers() {
    }
    
    public static <T> Provider<T> of(final T instance) {
        return new ConstantProvider<T>((Object)instance);
    }
    
    public static <T> Provider<T> guicify(final com.sekwah.advancedportals.shadowed.javax.inject.Provider<T> provider) {
        if (provider instanceof Provider) {
            return (Provider)provider;
        }
        final com.sekwah.advancedportals.shadowed.javax.inject.Provider<T> delegate = Preconditions.checkNotNull(provider, (Object)"provider");
        final Set<InjectionPoint> injectionPoints = InjectionPoint.forInstanceMethodsAndFields(provider.getClass());
        if (injectionPoints.isEmpty()) {
            return new GuicifiedProvider<T>((com.sekwah.advancedportals.shadowed.javax.inject.Provider)delegate);
        }
        final Set<Dependency<?>> mutableDeps = (Set<Dependency<?>>)Sets.newHashSet();
        for (final InjectionPoint ip : injectionPoints) {
            mutableDeps.addAll(ip.getDependencies());
        }
        final Set<Dependency<?>> dependencies = (Set<Dependency<?>>)ImmutableSet.copyOf((Collection<?>)mutableDeps);
        return new GuicifiedProviderWithDependencies<T>((Set)dependencies, (com.sekwah.advancedportals.shadowed.javax.inject.Provider)delegate);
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
            final String value = String.valueOf(this.instance);
            return new StringBuilder(4 + String.valueOf(value).length()).append("of(").append(value).append(")").toString();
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
    
    private static class GuicifiedProvider<T> implements Provider<T>
    {
        protected final com.sekwah.advancedportals.shadowed.javax.inject.Provider<T> delegate;
        
        private GuicifiedProvider(final com.sekwah.advancedportals.shadowed.javax.inject.Provider<T> delegate) {
            this.delegate = delegate;
        }
        
        @Override
        public T get() {
            return this.delegate.get();
        }
        
        @Override
        public String toString() {
            final String value = String.valueOf(this.delegate);
            return new StringBuilder(11 + String.valueOf(value).length()).append("guicified(").append(value).append(")").toString();
        }
        
        @Override
        public boolean equals(final Object obj) {
            return obj instanceof GuicifiedProvider && Objects.equal(this.delegate, ((GuicifiedProvider)obj).delegate);
        }
        
        @Override
        public int hashCode() {
            return Objects.hashCode(this.delegate);
        }
    }
    
    private static final class GuicifiedProviderWithDependencies<T> extends GuicifiedProvider<T> implements ProviderWithDependencies<T>
    {
        private final Set<Dependency<?>> dependencies;
        
        private GuicifiedProviderWithDependencies(final Set<Dependency<?>> dependencies, final com.sekwah.advancedportals.shadowed.javax.inject.Provider<T> delegate) {
            super((com.sekwah.advancedportals.shadowed.javax.inject.Provider)delegate);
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
