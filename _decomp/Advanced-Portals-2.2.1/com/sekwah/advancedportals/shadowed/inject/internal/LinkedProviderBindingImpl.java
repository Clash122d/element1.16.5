// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.guava.base.Objects;
import com.sekwah.advancedportals.shadowed.guava.base.MoreObjects;
import com.sekwah.advancedportals.shadowed.inject.spi.Elements;
import com.sekwah.advancedportals.shadowed.inject.Binder;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableSet;
import com.sekwah.advancedportals.shadowed.inject.spi.Dependency;
import java.util.Set;
import com.sekwah.advancedportals.shadowed.inject.spi.BindingTargetVisitor;
import com.sekwah.advancedportals.shadowed.javax.inject.Provider;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.spi.HasDependencies;
import com.sekwah.advancedportals.shadowed.inject.spi.ProviderKeyBinding;

final class LinkedProviderBindingImpl<T> extends BindingImpl<T> implements ProviderKeyBinding<T>, HasDependencies, DelayedInitialize
{
    final Key<? extends Provider<? extends T>> providerKey;
    final DelayedInitialize delayedInitializer;
    
    private LinkedProviderBindingImpl(final InjectorImpl injector, final Key<T> key, final Object source, final InternalFactory<? extends T> internalFactory, final Scoping scoping, final Key<? extends Provider<? extends T>> providerKey, final DelayedInitialize delayedInitializer) {
        super(injector, key, source, internalFactory, scoping);
        this.providerKey = providerKey;
        this.delayedInitializer = delayedInitializer;
    }
    
    public LinkedProviderBindingImpl(final InjectorImpl injector, final Key<T> key, final Object source, final InternalFactory<? extends T> internalFactory, final Scoping scoping, final Key<? extends Provider<? extends T>> providerKey) {
        this(injector, key, source, internalFactory, scoping, providerKey, null);
    }
    
    LinkedProviderBindingImpl(final Object source, final Key<T> key, final Scoping scoping, final Key<? extends Provider<? extends T>> providerKey) {
        super(source, key, scoping);
        this.providerKey = providerKey;
        this.delayedInitializer = null;
    }
    
    static <T> LinkedProviderBindingImpl<T> createWithInitializer(final InjectorImpl injector, final Key<T> key, final Object source, final InternalFactory<? extends T> internalFactory, final Scoping scoping, final Key<? extends Provider<? extends T>> providerKey, final DelayedInitialize delayedInitializer) {
        return new LinkedProviderBindingImpl<T>(injector, key, source, internalFactory, scoping, providerKey, delayedInitializer);
    }
    
    @Override
    public <V> V acceptTargetVisitor(final BindingTargetVisitor<? super T, V> visitor) {
        return visitor.visit((ProviderKeyBinding<? extends T>)this);
    }
    
    @Override
    public Key<? extends Provider<? extends T>> getProviderKey() {
        return this.providerKey;
    }
    
    @Override
    public void initialize(final InjectorImpl injector, final Errors errors) throws ErrorsException {
        if (this.delayedInitializer != null) {
            this.delayedInitializer.initialize(injector, errors);
        }
    }
    
    @Override
    public Set<Dependency<?>> getDependencies() {
        return (Set<Dependency<?>>)ImmutableSet.of(Dependency.get(this.providerKey));
    }
    
    public BindingImpl<T> withScoping(final Scoping scoping) {
        return new LinkedProviderBindingImpl(this.getSource(), this.getKey(), scoping, this.providerKey);
    }
    
    public BindingImpl<T> withKey(final Key<T> key) {
        return new LinkedProviderBindingImpl(this.getSource(), (Key<Object>)key, this.getScoping(), this.providerKey);
    }
    
    @Override
    public void applyTo(final Binder binder) {
        this.getScoping().applyTo(Elements.withTrustedSource(GuiceInternal.GUICE_INTERNAL, binder, this.getSource()).bind(this.getKey()).toProvider(this.getProviderKey()));
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper(ProviderKeyBinding.class).add("key", this.getKey()).add("source", this.getSource()).add("scope", this.getScoping()).add("provider", this.providerKey).toString();
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof LinkedProviderBindingImpl) {
            final LinkedProviderBindingImpl<?> o = (LinkedProviderBindingImpl<?>)obj;
            return this.getKey().equals(o.getKey()) && this.getScoping().equals(o.getScoping()) && Objects.equal(this.providerKey, o.providerKey);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.getKey(), this.getScoping(), this.providerKey);
    }
}
