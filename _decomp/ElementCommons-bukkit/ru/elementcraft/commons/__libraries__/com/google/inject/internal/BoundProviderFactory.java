// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;

final class BoundProviderFactory<T> extends ProviderInternalFactory<T> implements CreationListener
{
    private final ProvisionListenerStackCallback<T> provisionCallback;
    private final InjectorImpl injector;
    final Key<? extends Provider<? extends T>> providerKey;
    private InternalFactory<? extends Provider<? extends T>> providerFactory;
    
    BoundProviderFactory(final InjectorImpl injector, final Key<? extends Provider<? extends T>> providerKey, final Object source, final ProvisionListenerStackCallback<T> provisionCallback) {
        super(source);
        this.provisionCallback = provisionCallback;
        this.injector = injector;
        this.providerKey = providerKey;
    }
    
    @Override
    public void notify(final Errors errors) {
        try {
            this.providerFactory = this.injector.getInternalFactory(this.providerKey, errors.withSource(this.source), InjectorImpl.JitLimitation.NEW_OR_EXISTING_JIT);
        }
        catch (final ErrorsException e) {
            errors.merge(e.getErrors());
        }
    }
    
    @Override
    public T get(final InternalContext context, final Dependency<?> dependency, final boolean linked) throws InternalProvisionException {
        try {
            final Provider<? extends T> provider = (Provider<? extends T>)this.providerFactory.get(context, dependency, true);
            return this.circularGet(provider, context, dependency, this.provisionCallback);
        }
        catch (final InternalProvisionException ipe) {
            throw ipe.addSource(this.providerKey);
        }
    }
    
    @Override
    protected T provision(final Provider<? extends T> provider, final Dependency<?> dependency, final ConstructionContext<T> constructionContext) throws InternalProvisionException {
        try {
            return super.provision(provider, dependency, constructionContext);
        }
        catch (final RuntimeException userException) {
            throw InternalProvisionException.errorInProvider(userException);
        }
    }
    
    @Override
    public String toString() {
        return this.providerKey.toString();
    }
}
