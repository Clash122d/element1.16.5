// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.common.base.MoreObjects;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;

final class ConstantFactory<T> implements InternalFactory<T>
{
    private final Initializable<T> initializable;
    
    public ConstantFactory(final Initializable<T> initializable) {
        this.initializable = initializable;
    }
    
    @Override
    public T get(final InternalContext context, final Dependency<?> dependency, final boolean linked) throws InternalProvisionException {
        return this.initializable.get();
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper(ConstantFactory.class).add("value", this.initializable).toString();
    }
}
