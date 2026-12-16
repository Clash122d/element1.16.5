// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.common.base.Objects;
import ru.elementcraft.commons.__libraries__.com.google.common.base.MoreObjects;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Elements;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.HasDependencies;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import ru.elementcraft.commons.__libraries__.com.google.inject.util.Providers;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProviderWithExtensionVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.BindingTargetVisitor;
import java.util.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProviderInstanceBinding;

class ProviderInstanceBindingImpl<T> extends BindingImpl<T> implements ProviderInstanceBinding<T>
{
    final Provider<? extends T> providerInstance;
    final ImmutableSet<InjectionPoint> injectionPoints;
    
    public ProviderInstanceBindingImpl(final InjectorImpl injector, final Key<T> key, final Object source, final InternalFactory<? extends T> internalFactory, final Scoping scoping, final Provider<? extends T> providerInstance, final Set<InjectionPoint> injectionPoints) {
        super(injector, key, source, internalFactory, scoping);
        this.providerInstance = providerInstance;
        this.injectionPoints = ImmutableSet.copyOf((Collection<? extends InjectionPoint>)injectionPoints);
    }
    
    public ProviderInstanceBindingImpl(final Object source, final Key<T> key, final Scoping scoping, final Set<InjectionPoint> injectionPoints, final Provider<? extends T> providerInstance) {
        super(source, key, scoping);
        this.injectionPoints = ImmutableSet.copyOf((Collection<? extends InjectionPoint>)injectionPoints);
        this.providerInstance = providerInstance;
    }
    
    @Override
    public <V> V acceptTargetVisitor(final BindingTargetVisitor<? super T, V> visitor) {
        if (this.providerInstance instanceof ProviderWithExtensionVisitor) {
            return ((ProviderWithExtensionVisitor)this.providerInstance).acceptExtensionVisitor(visitor, this);
        }
        return visitor.visit((ProviderInstanceBinding<? extends T>)this);
    }
    
    @Override
    public ru.elementcraft.commons.__libraries__.com.google.inject.Provider<? extends T> getProviderInstance() {
        return Providers.guicify(this.providerInstance);
    }
    
    @Override
    public Provider<? extends T> getUserSuppliedProvider() {
        return this.providerInstance;
    }
    
    @Override
    public Set<InjectionPoint> getInjectionPoints() {
        return this.injectionPoints;
    }
    
    @Override
    public Set<Dependency<?>> getDependencies() {
        return (this.providerInstance instanceof HasDependencies) ? ImmutableSet.copyOf((Collection<?>)((HasDependencies)this.providerInstance).getDependencies()) : Dependency.forInjectionPoints(this.injectionPoints);
    }
    
    public BindingImpl<T> withScoping(final Scoping scoping) {
        return new ProviderInstanceBindingImpl(this.getSource(), this.getKey(), scoping, this.injectionPoints, this.providerInstance);
    }
    
    public BindingImpl<T> withKey(final Key<T> key) {
        return new ProviderInstanceBindingImpl(this.getSource(), (Key<Object>)key, this.getScoping(), this.injectionPoints, this.providerInstance);
    }
    
    @Override
    public void applyTo(final Binder binder) {
        this.getScoping().applyTo(Elements.withTrustedSource(GuiceInternal.GUICE_INTERNAL, binder, this.getSource()).bind(this.getKey()).toProvider(this.getUserSuppliedProvider()));
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper(ProviderInstanceBinding.class).add("key", this.getKey()).add("source", this.getSource()).add("scope", this.getScoping()).add("provider", this.providerInstance).toString();
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof ProviderInstanceBindingImpl) {
            final ProviderInstanceBindingImpl<?> o = (ProviderInstanceBindingImpl<?>)obj;
            return this.getKey().equals(o.getKey()) && this.getScoping().equals(o.getScoping()) && Objects.equal(this.providerInstance, o.providerInstance);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.getKey(), this.getScoping());
    }
}
