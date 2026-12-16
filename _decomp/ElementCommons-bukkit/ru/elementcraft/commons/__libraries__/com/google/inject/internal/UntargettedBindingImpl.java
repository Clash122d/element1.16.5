// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.common.base.Objects;
import ru.elementcraft.commons.__libraries__.com.google.common.base.MoreObjects;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.ScopedBindingBuilder;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Elements;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.BindingTargetVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.UntargettedBinding;

final class UntargettedBindingImpl<T> extends BindingImpl<T> implements UntargettedBinding<T>
{
    UntargettedBindingImpl(final InjectorImpl injector, final Key<T> key, final Object source) {
        super(injector, key, source, (InternalFactory<? extends T>)new InternalFactory<T>() {
            @Override
            public T get(final InternalContext context, final Dependency<?> dependency, final boolean linked) {
                throw new AssertionError();
            }
        }, Scoping.UNSCOPED);
    }
    
    public UntargettedBindingImpl(final Object source, final Key<T> key, final Scoping scoping) {
        super(source, key, scoping);
    }
    
    @Override
    public <V> V acceptTargetVisitor(final BindingTargetVisitor<? super T, V> visitor) {
        return visitor.visit((UntargettedBinding<? extends T>)this);
    }
    
    public BindingImpl<T> withScoping(final Scoping scoping) {
        return new UntargettedBindingImpl(this.getSource(), this.getKey(), scoping);
    }
    
    public BindingImpl<T> withKey(final Key<T> key) {
        return new UntargettedBindingImpl(this.getSource(), (Key<Object>)key, this.getScoping());
    }
    
    @Override
    public void applyTo(final Binder binder) {
        this.getScoping().applyTo(Elements.withTrustedSource(GuiceInternal.GUICE_INTERNAL, binder, this.getSource()).bind(this.getKey()));
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper(UntargettedBinding.class).add("key", this.getKey()).add("source", this.getSource()).toString();
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof UntargettedBindingImpl) {
            final UntargettedBindingImpl<?> o = (UntargettedBindingImpl<?>)obj;
            return this.getKey().equals(o.getKey()) && this.getScoping().equals(o.getScoping());
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.getKey(), this.getScoping());
    }
}
