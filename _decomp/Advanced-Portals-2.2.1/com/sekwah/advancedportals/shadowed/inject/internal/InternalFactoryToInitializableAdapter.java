// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.inject.spi.Dependency;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import com.sekwah.advancedportals.shadowed.javax.inject.Provider;

final class InternalFactoryToInitializableAdapter<T> extends ProviderInternalFactory<T>
{
    private final ProvisionListenerStackCallback<T> provisionCallback;
    private final Initializable<? extends Provider<? extends T>> initializable;
    
    public InternalFactoryToInitializableAdapter(final Initializable<? extends Provider<? extends T>> initializable, final Object source, final ProvisionListenerStackCallback<T> provisionCallback) {
        super(source);
        this.provisionCallback = provisionCallback;
        this.initializable = Preconditions.checkNotNull(initializable, (Object)"provider");
    }
    
    @Override
    public T get(final InternalContext context, final Dependency<?> dependency, final boolean linked) throws InternalProvisionException {
        return this.circularGet((Provider<? extends T>)this.initializable.get(), context, dependency, this.provisionCallback);
    }
    
    @Override
    protected T provision(final Provider<? extends T> provider, final Dependency<?> dependency, final ConstructionContext<T> constructionContext) throws InternalProvisionException {
        try {
            return super.provision(provider, dependency, constructionContext);
        }
        catch (final RuntimeException userException) {
            throw InternalProvisionException.errorInProvider(userException).addSource(this.source);
        }
    }
    
    @Override
    public String toString() {
        return this.initializable.toString();
    }
}
