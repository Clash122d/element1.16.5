// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;

final class SingleParameterInjector<T>
{
    private static final Object[] NO_ARGUMENTS;
    private final Dependency<T> dependency;
    private final Object source;
    private final InternalFactory<? extends T> factory;
    
    SingleParameterInjector(final Dependency<T> dependency, final BindingImpl<? extends T> binding) {
        this.dependency = dependency;
        this.source = binding.getSource();
        this.factory = binding.getInternalFactory();
    }
    
    T inject(final InternalContext context) throws InternalProvisionException {
        final Dependency<T> localDependency = this.dependency;
        try {
            return (T)this.factory.get(context, localDependency, false);
        }
        catch (final InternalProvisionException ipe) {
            throw ipe.addSource(localDependency);
        }
    }
    
    static Object[] getAll(final InternalContext context, final SingleParameterInjector<?>[] parameterInjectors) throws InternalProvisionException {
        if (parameterInjectors == null) {
            return SingleParameterInjector.NO_ARGUMENTS;
        }
        final int size = parameterInjectors.length;
        final Object[] parameters = new Object[size];
        for (int i = 0; i < size; ++i) {
            parameters[i] = parameterInjectors[i].inject(context);
        }
        return parameters;
    }
    
    static {
        NO_ARGUMENTS = new Object[0];
    }
}
