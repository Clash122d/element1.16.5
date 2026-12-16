// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;

final class InternalFactoryToProviderAdapter<T> implements InternalFactory<T>
{
    private final Provider<? extends T> provider;
    private final Object source;
    
    public InternalFactoryToProviderAdapter(final Provider<? extends T> provider, final Object source) {
        this.provider = Preconditions.checkNotNull(provider, (Object)"provider");
        this.source = Preconditions.checkNotNull(source, (Object)"source");
    }
    
    @Override
    public T get(final InternalContext context, final Dependency<?> dependency, final boolean linked) throws InternalProvisionException {
        context.setDependency(dependency);
        try {
            final T t = (T)this.provider.get();
            if (t == null && !dependency.isNullable()) {
                InternalProvisionException.onNullInjectedIntoNonNullableDependency(this.source, dependency);
            }
            return t;
        }
        catch (final RuntimeException userException) {
            throw InternalProvisionException.errorInProvider(userException).addSource(this.source);
        }
    }
    
    @Override
    public String toString() {
        return this.provider.toString();
    }
}
