// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Provider;

class ProvidedByInternalFactory<T> extends ProviderInternalFactory<T> implements DelayedInitialize
{
    private final Class<?> rawType;
    private final Class<? extends Provider<?>> providerType;
    private final Key<? extends Provider<T>> providerKey;
    private BindingImpl<? extends Provider<T>> providerBinding;
    private ProvisionListenerStackCallback<T> provisionCallback;
    
    ProvidedByInternalFactory(final Class<?> rawType, final Class<? extends Provider<?>> providerType, final Key<? extends Provider<T>> providerKey) {
        super(providerKey);
        this.rawType = rawType;
        this.providerType = providerType;
        this.providerKey = providerKey;
    }
    
    void setProvisionListenerCallback(final ProvisionListenerStackCallback<T> listener) {
        this.provisionCallback = listener;
    }
    
    @Override
    public void initialize(final InjectorImpl injector, final Errors errors) throws ErrorsException {
        this.providerBinding = injector.getBindingOrThrow(this.providerKey, errors, InjectorImpl.JitLimitation.NEW_OR_EXISTING_JIT);
    }
    
    @Override
    public T get(final InternalContext context, final Dependency<?> dependency, final boolean linked) throws InternalProvisionException {
        final BindingImpl<? extends Provider<T>> localProviderBinding = this.providerBinding;
        if (localProviderBinding == null) {
            throw new IllegalStateException("not initialized");
        }
        final Key<? extends Provider<T>> localProviderKey = this.providerKey;
        try {
            final Provider<? extends T> provider = (Provider<? extends T>)localProviderBinding.getInternalFactory().get(context, dependency, true);
            return this.circularGet(provider, context, dependency, this.provisionCallback);
        }
        catch (final InternalProvisionException ipe) {
            throw ipe.addSource(localProviderKey);
        }
    }
    
    @Override
    protected T provision(final Provider<? extends T> provider, final Dependency<?> dependency, final ConstructionContext<T> constructionContext) throws InternalProvisionException {
        try {
            final Object o = super.provision(provider, dependency, constructionContext);
            if (o != null && !this.rawType.isInstance(o)) {
                throw InternalProvisionException.subtypeNotProvided(this.providerType, this.rawType);
            }
            final T t = (T)o;
            return t;
        }
        catch (final RuntimeException e) {
            throw InternalProvisionException.errorInProvider(e).addSource(this.source);
        }
    }
}
