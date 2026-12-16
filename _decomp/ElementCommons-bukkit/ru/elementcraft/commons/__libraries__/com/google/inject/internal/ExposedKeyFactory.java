// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.PrivateElements;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;

final class ExposedKeyFactory<T> implements InternalFactory<T>, CreationListener
{
    private final Key<T> key;
    private final PrivateElements privateElements;
    private BindingImpl<T> delegate;
    
    ExposedKeyFactory(final Key<T> key, final PrivateElements privateElements) {
        this.key = key;
        this.privateElements = privateElements;
    }
    
    @Override
    public void notify(final Errors errors) {
        final InjectorImpl privateInjector = (InjectorImpl)this.privateElements.getInjector();
        final BindingImpl<T> explicitBinding = privateInjector.getBindingData().getExplicitBinding(this.key);
        if (explicitBinding.getInternalFactory() == this) {
            errors.withSource(explicitBinding.getSource()).exposedButNotBound(this.key);
            return;
        }
        this.delegate = explicitBinding;
    }
    
    @Override
    public T get(final InternalContext context, final Dependency<?> dependency, final boolean linked) throws InternalProvisionException {
        return (T)this.delegate.getInternalFactory().get(context, dependency, linked);
    }
}
