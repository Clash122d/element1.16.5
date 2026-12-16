// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.common.base.Objects;
import ru.elementcraft.commons.__libraries__.com.google.common.base.MoreObjects;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Elements;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.BindingTargetVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.HasDependencies;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.LinkedKeyBinding;

final class LinkedBindingImpl<T> extends BindingImpl<T> implements LinkedKeyBinding<T>, HasDependencies
{
    final Key<? extends T> targetKey;
    
    LinkedBindingImpl(final InjectorImpl injector, final Key<T> key, final Object source, final InternalFactory<? extends T> internalFactory, final Scoping scoping, final Key<? extends T> targetKey) {
        super(injector, key, source, internalFactory, scoping);
        this.targetKey = targetKey;
    }
    
    LinkedBindingImpl(final Object source, final Key<T> key, final Scoping scoping, final Key<? extends T> targetKey) {
        super(source, key, scoping);
        this.targetKey = targetKey;
    }
    
    @Override
    public <V> V acceptTargetVisitor(final BindingTargetVisitor<? super T, V> visitor) {
        return visitor.visit((LinkedKeyBinding<? extends T>)this);
    }
    
    @Override
    public Key<? extends T> getLinkedKey() {
        return this.targetKey;
    }
    
    @Override
    public Set<Dependency<?>> getDependencies() {
        return (Set<Dependency<?>>)ImmutableSet.of(Dependency.get(this.targetKey));
    }
    
    public BindingImpl<T> withScoping(final Scoping scoping) {
        return new LinkedBindingImpl(this.getSource(), this.getKey(), scoping, this.targetKey);
    }
    
    public BindingImpl<T> withKey(final Key<T> key) {
        return new LinkedBindingImpl(this.getSource(), (Key<Object>)key, this.getScoping(), this.targetKey);
    }
    
    @Override
    public void applyTo(final Binder binder) {
        this.getScoping().applyTo(Elements.withTrustedSource(GuiceInternal.GUICE_INTERNAL, binder, this.getSource()).bind(this.getKey()).to(this.getLinkedKey()));
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper(LinkedKeyBinding.class).add("key", this.getKey()).add("source", this.getSource()).add("scope", this.getScoping()).add("target", this.targetKey).toString();
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof LinkedBindingImpl) {
            final LinkedBindingImpl<?> o = (LinkedBindingImpl<?>)obj;
            return this.getKey().equals(o.getKey()) && this.getScoping().equals(o.getScoping()) && Objects.equal(this.targetKey, o.targetKey);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.getKey(), this.getScoping(), this.targetKey);
    }
}
