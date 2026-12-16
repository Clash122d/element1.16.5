// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.inject.spi.Dependency;
import com.sekwah.advancedportals.shadowed.inject.spi.HasDependencies;
import com.sekwah.advancedportals.shadowed.inject.Binding;
import com.sekwah.advancedportals.shadowed.inject.spi.InjectionPoint;
import java.util.Set;
import com.sekwah.advancedportals.shadowed.javax.inject.Provider;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableSet;
import com.sekwah.advancedportals.shadowed.inject.Key;

final class InternalProviderInstanceBindingImpl<T> extends ProviderInstanceBindingImpl<T> implements DelayedInitialize
{
    private final Factory<T> originalFactory;
    
    InternalProviderInstanceBindingImpl(final InjectorImpl injector, final Key<T> key, final Object source, final Factory<T> originalFactory, final InternalFactory<? extends T> scopedFactory, final Scoping scoping) {
        super(injector, key, source, scopedFactory, scoping, (Provider<? extends T>)originalFactory, (Set<InjectionPoint>)ImmutableSet.of());
        this.originalFactory = originalFactory;
    }
    
    InitializationTiming getInitializationTiming() {
        return ((Factory<Object>)this.originalFactory).initializationTiming;
    }
    
    @Override
    public void initialize(final InjectorImpl injector, final Errors errors) throws ErrorsException {
        ((Factory<Object>)this.originalFactory).source = this.getSource();
        this.originalFactory.provisionCallback = (ProvisionListenerStackCallback<T>)injector.provisionListenerStore.get((Binding<T>)this);
        ((Factory<Object>)this.originalFactory).delegateProvider = (com.sekwah.advancedportals.shadowed.inject.Provider<Object>)this.getProvider();
        this.originalFactory.initialize(injector, errors);
    }
    
    enum InitializationTiming
    {
        EAGER, 
        DELAYED;
    }
    
    abstract static class Factory<T> implements InternalFactory<T>, Provider<T>, HasDependencies
    {
        private final InitializationTiming initializationTiming;
        private Object source;
        private Provider<T> delegateProvider;
        ProvisionListenerStackCallback<T> provisionCallback;
        
        Factory(final InitializationTiming initializationTiming) {
            this.initializationTiming = initializationTiming;
        }
        
        final Object getSource() {
            return this.source;
        }
        
        abstract void initialize(final InjectorImpl p0, final Errors p1) throws ErrorsException;
        
        @Override
        public final T get() {
            final Provider<T> local = this.delegateProvider;
            if (local == null) {
                throw new IllegalStateException("This Provider cannot be used until the Injector has been created.");
            }
            return local.get();
        }
        
        @Override
        public T get(final InternalContext context, final Dependency<?> dependency, final boolean linked) throws InternalProvisionException {
            if (this.provisionCallback == null) {
                return this.doProvision(context, dependency);
            }
            return this.provisionCallback.provision(context, new ProvisionListenerStackCallback.ProvisionCallback<T>() {
                @Override
                public T call() throws InternalProvisionException {
                    return Factory.this.doProvision(context, dependency);
                }
            });
        }
        
        protected abstract T doProvision(final InternalContext p0, final Dependency<?> p1) throws InternalProvisionException;
    }
    
    abstract static class CyclicFactory<T> extends Factory<T>
    {
        CyclicFactory(final InitializationTiming initializationTiming) {
            super(initializationTiming);
        }
        
        @Override
        public final T get(final InternalContext context, final Dependency<?> dependency, final boolean linked) throws InternalProvisionException {
            final ConstructionContext<T> constructionContext = context.getConstructionContext(this);
            if (constructionContext.isConstructing()) {
                final Class<?> expectedType = dependency.getKey().getTypeLiteral().getRawType();
                final T proxyType = (T)constructionContext.createProxy(context.getInjectorOptions(), expectedType);
                return proxyType;
            }
            constructionContext.startConstruction();
            try {
                if (this.provisionCallback == null) {
                    return (T)this.provision(dependency, context, (ConstructionContext<Object>)constructionContext);
                }
                return this.provisionCallback.provision(context, new ProvisionListenerStackCallback.ProvisionCallback<T>() {
                    @Override
                    public T call() throws InternalProvisionException {
                        return (T)CyclicFactory.this.provision(dependency, context, constructionContext);
                    }
                });
            }
            finally {
                constructionContext.removeCurrentReference();
                constructionContext.finishConstruction();
            }
        }
        
        private T provision(final Dependency<?> dependency, final InternalContext context, final ConstructionContext<T> constructionContext) throws InternalProvisionException {
            try {
                final T t = this.doProvision(context, dependency);
                constructionContext.setProxyDelegates(t);
                return t;
            }
            catch (final InternalProvisionException ipe) {
                throw ipe.addSource(this.getSource());
            }
            catch (final Throwable t2) {
                throw InternalProvisionException.errorInProvider(t2).addSource(this.getSource());
            }
        }
    }
}
