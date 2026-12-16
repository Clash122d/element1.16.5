// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.inject.Binder;
import com.sekwah.advancedportals.shadowed.guava.base.MoreObjects;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableSet;
import com.sekwah.advancedportals.shadowed.inject.Injector;
import com.sekwah.advancedportals.shadowed.inject.spi.Dependency;
import java.util.Set;
import com.sekwah.advancedportals.shadowed.inject.spi.BindingTargetVisitor;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.spi.PrivateElements;
import com.sekwah.advancedportals.shadowed.inject.spi.ExposedBinding;

final class ExposedBindingImpl<T> extends BindingImpl<T> implements ExposedBinding<T>
{
    private final PrivateElements privateElements;
    
    ExposedBindingImpl(final InjectorImpl injector, final Object source, final Key<T> key, final InternalFactory<T> factory, final PrivateElements privateElements) {
        super(injector, key, source, (InternalFactory<? extends T>)factory, Scoping.UNSCOPED);
        this.privateElements = privateElements;
    }
    
    @Override
    public <V> V acceptTargetVisitor(final BindingTargetVisitor<? super T, V> visitor) {
        return visitor.visit((ExposedBinding<? extends T>)this);
    }
    
    @Override
    public Set<Dependency<?>> getDependencies() {
        return (Set<Dependency<?>>)ImmutableSet.of(Dependency.get((Key<Object>)Key.get((Class<T>)Injector.class)));
    }
    
    @Override
    public PrivateElements getPrivateElements() {
        return this.privateElements;
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper(ExposedBinding.class).add("key", this.getKey()).add("source", this.getSource()).add("privateElements", this.privateElements).toString();
    }
    
    @Override
    public void applyTo(final Binder binder) {
        throw new UnsupportedOperationException("This element represents a synthetic binding.");
    }
}
