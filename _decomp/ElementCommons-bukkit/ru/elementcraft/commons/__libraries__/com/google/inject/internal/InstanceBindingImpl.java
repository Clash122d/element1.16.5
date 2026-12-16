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
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.BindingTargetVisitor;
import java.util.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InstanceBinding;

final class InstanceBindingImpl<T> extends BindingImpl<T> implements InstanceBinding<T>
{
    final T instance;
    final ImmutableSet<InjectionPoint> injectionPoints;
    
    public InstanceBindingImpl(final InjectorImpl injector, final Key<T> key, final Object source, final InternalFactory<? extends T> internalFactory, final Set<InjectionPoint> injectionPoints, final T instance) {
        super(injector, key, source, internalFactory, Scoping.EAGER_SINGLETON);
        this.injectionPoints = ImmutableSet.copyOf((Collection<? extends InjectionPoint>)injectionPoints);
        this.instance = instance;
    }
    
    public InstanceBindingImpl(final Object source, final Key<T> key, final Scoping scoping, final Set<InjectionPoint> injectionPoints, final T instance) {
        super(source, key, scoping);
        this.injectionPoints = ImmutableSet.copyOf((Collection<? extends InjectionPoint>)injectionPoints);
        this.instance = instance;
    }
    
    @Override
    public <V> V acceptTargetVisitor(final BindingTargetVisitor<? super T, V> visitor) {
        return visitor.visit((InstanceBinding<? extends T>)this);
    }
    
    @Override
    public T getInstance() {
        return this.instance;
    }
    
    @Override
    public Set<InjectionPoint> getInjectionPoints() {
        return this.injectionPoints;
    }
    
    @Override
    public Set<Dependency<?>> getDependencies() {
        return (this.instance instanceof HasDependencies) ? ImmutableSet.copyOf((Collection<?>)((HasDependencies)this.instance).getDependencies()) : Dependency.forInjectionPoints(this.injectionPoints);
    }
    
    public BindingImpl<T> withScoping(final Scoping scoping) {
        return new InstanceBindingImpl(this.getSource(), this.getKey(), scoping, this.injectionPoints, this.instance);
    }
    
    public BindingImpl<T> withKey(final Key<T> key) {
        return new InstanceBindingImpl(this.getSource(), (Key<Object>)key, this.getScoping(), this.injectionPoints, this.instance);
    }
    
    @Override
    public void applyTo(final Binder binder) {
        Elements.withTrustedSource(GuiceInternal.GUICE_INTERNAL, binder, this.getSource()).bind(this.getKey()).toInstance(this.instance);
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper(InstanceBinding.class).add("key", this.getKey()).add("source", this.getSource()).add("instance", this.instance).toString();
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof InstanceBindingImpl) {
            final InstanceBindingImpl<?> o = (InstanceBindingImpl<?>)obj;
            return this.getKey().equals(o.getKey()) && this.getScoping().equals(o.getScoping()) && Objects.equal(this.instance, o.instance);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.getKey(), this.getScoping());
    }
}
