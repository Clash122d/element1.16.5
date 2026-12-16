// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.inject.Provider;

final class ProviderToInternalFactoryAdapter<T> implements Provider<T>
{
    private final InjectorImpl injector;
    private final InternalFactory<? extends T> internalFactory;
    
    public ProviderToInternalFactoryAdapter(final InjectorImpl injector, final InternalFactory<? extends T> internalFactory) {
        this.injector = injector;
        this.internalFactory = internalFactory;
    }
    
    @Override
    public T get() {
        final InternalContext context = this.injector.enterContext();
        try {
            final T t = (T)this.internalFactory.get(context, context.getDependency(), true);
            return t;
        }
        catch (final InternalProvisionException e) {
            throw e.toProvisionException();
        }
        finally {
            context.close();
        }
    }
    
    InjectorImpl getInjector() {
        return this.injector;
    }
    
    @Override
    public String toString() {
        return this.internalFactory.toString();
    }
}
