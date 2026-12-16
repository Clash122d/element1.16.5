// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.common.base.MoreObjects;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.BindingScopingVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ElementVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InstanceBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;

public abstract class BindingImpl<T> implements Binding<T>
{
    private final InjectorImpl injector;
    private final Key<T> key;
    private final Object source;
    private final Scoping scoping;
    private final InternalFactory<? extends T> internalFactory;
    private volatile Provider<T> provider;
    
    BindingImpl(final InjectorImpl injector, final Key<T> key, final Object source, final InternalFactory<? extends T> internalFactory, final Scoping scoping) {
        this.injector = injector;
        this.key = key;
        this.source = source;
        this.internalFactory = internalFactory;
        this.scoping = scoping;
    }
    
    BindingImpl(final Object source, final Key<T> key, final Scoping scoping) {
        this.internalFactory = null;
        this.injector = null;
        this.source = source;
        this.key = key;
        this.scoping = scoping;
    }
    
    @Override
    public Key<T> getKey() {
        return this.key;
    }
    
    @Override
    public Object getSource() {
        return this.source;
    }
    
    @Override
    public Provider<T> getProvider() {
        if (this.provider == null) {
            if (this.injector == null) {
                throw new UnsupportedOperationException("getProvider() not supported for module bindings");
            }
            this.provider = this.injector.getProvider(this.key);
        }
        return this.provider;
    }
    
    public InternalFactory<? extends T> getInternalFactory() {
        return this.internalFactory;
    }
    
    public Scoping getScoping() {
        return this.scoping;
    }
    
    public boolean isConstant() {
        return this instanceof InstanceBinding;
    }
    
    @Override
    public <V> V acceptVisitor(final ElementVisitor<V> visitor) {
        return visitor.visit((Binding<Object>)this);
    }
    
    @Override
    public <V> V acceptScopingVisitor(final BindingScopingVisitor<V> visitor) {
        return this.scoping.acceptVisitor(visitor);
    }
    
    protected BindingImpl<T> withScoping(final Scoping scoping) {
        throw new AssertionError();
    }
    
    protected BindingImpl<T> withKey(final Key<T> key) {
        throw new AssertionError();
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper(Binding.class).add("key", this.key).add("scope", this.scoping).add("source", this.source).toString();
    }
    
    public InjectorImpl getInjector() {
        return this.injector;
    }
}
