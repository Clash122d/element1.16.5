// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.common.base.MoreObjects;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import ru.elementcraft.commons.__libraries__.com.google.inject.Injector;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.BindingTargetVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.PrivateElements;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ExposedBinding;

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
