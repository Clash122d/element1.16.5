// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.guava.base.MoreObjects;
import com.sekwah.advancedportals.shadowed.inject.spi.Dependency;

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
