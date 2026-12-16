// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.guava.base.MoreObjects;
import com.sekwah.advancedportals.shadowed.inject.spi.Dependency;
import com.sekwah.advancedportals.shadowed.inject.Key;

final class FactoryProxy<T> implements InternalFactory<T>, CreationListener
{
    private final InjectorImpl injector;
    private final Key<T> key;
    private final Key<? extends T> targetKey;
    private final Object source;
    private InternalFactory<? extends T> targetFactory;
    
    FactoryProxy(final InjectorImpl injector, final Key<T> key, final Key<? extends T> targetKey, final Object source) {
        this.injector = injector;
        this.key = key;
        this.targetKey = targetKey;
        this.source = source;
    }
    
    @Override
    public void notify(final Errors errors) {
        try {
            this.targetFactory = this.injector.getInternalFactory(this.targetKey, errors.withSource(this.source), InjectorImpl.JitLimitation.NEW_OR_EXISTING_JIT);
        }
        catch (final ErrorsException e) {
            errors.merge(e.getErrors());
        }
    }
    
    @Override
    public T get(final InternalContext context, final Dependency<?> dependency, final boolean linked) throws InternalProvisionException {
        final Key<? extends T> localTargetKey = this.targetKey;
        try {
            return (T)this.targetFactory.get(context, dependency, true);
        }
        catch (final InternalProvisionException ipe) {
            throw ipe.addSource(localTargetKey);
        }
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper(FactoryProxy.class).add("key", this.key).add("provider", this.targetFactory).toString();
    }
}
