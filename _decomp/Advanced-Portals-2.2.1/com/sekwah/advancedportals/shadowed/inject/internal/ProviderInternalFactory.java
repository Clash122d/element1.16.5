// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.javax.annotation.Nullable;
import com.sekwah.advancedportals.shadowed.inject.spi.Dependency;
import com.sekwah.advancedportals.shadowed.javax.inject.Provider;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;

abstract class ProviderInternalFactory<T> implements InternalFactory<T>
{
    protected final Object source;
    
    ProviderInternalFactory(final Object source) {
        this.source = Preconditions.checkNotNull(source, (Object)"source");
    }
    
    protected T circularGet(final Provider<? extends T> provider, final InternalContext context, final Dependency<?> dependency, @Nullable final ProvisionListenerStackCallback<T> provisionCallback) throws InternalProvisionException {
        final ConstructionContext<T> constructionContext = context.getConstructionContext(this);
        if (constructionContext.isConstructing()) {
            final Class<?> expectedType = dependency.getKey().getTypeLiteral().getRawType();
            final T proxyType = (T)constructionContext.createProxy(context.getInjectorOptions(), expectedType);
            return proxyType;
        }
        constructionContext.startConstruction();
        try {
            if (provisionCallback == null) {
                return (T)this.provision(provider, dependency, (ConstructionContext<Object>)constructionContext);
            }
            return provisionCallback.provision(context, new ProvisionListenerStackCallback.ProvisionCallback<T>() {
                @Override
                public T call() throws InternalProvisionException {
                    return ProviderInternalFactory.this.provision(provider, dependency, constructionContext);
                }
            });
        }
        finally {
            constructionContext.removeCurrentReference();
            constructionContext.finishConstruction();
        }
    }
    
    protected T provision(final Provider<? extends T> provider, final Dependency<?> dependency, final ConstructionContext<T> constructionContext) throws InternalProvisionException {
        final T t = (T)provider.get();
        if (t == null && !dependency.isNullable()) {
            InternalProvisionException.onNullInjectedIntoNonNullableDependency(this.source, dependency);
        }
        constructionContext.setProxyDelegates(t);
        return t;
    }
}
