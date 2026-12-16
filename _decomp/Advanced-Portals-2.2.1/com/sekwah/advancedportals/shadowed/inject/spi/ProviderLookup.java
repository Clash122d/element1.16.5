// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.guava.base.Objects;
import com.sekwah.advancedportals.shadowed.inject.internal.Errors;
import com.sekwah.advancedportals.shadowed.guava.base.MoreObjects;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableSet;
import java.lang.reflect.Type;
import com.sekwah.advancedportals.shadowed.inject.util.Types;
import java.util.Set;
import com.sekwah.advancedportals.shadowed.inject.Binder;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.Provider;

public final class ProviderLookup<T> implements Element
{
    private final Object source;
    private final Dependency<T> dependency;
    private Provider<T> delegate;
    
    public ProviderLookup(final Object source, final Key<T> key) {
        this(source, Dependency.get((Key<Object>)Preconditions.checkNotNull((Key<T>)key, (Object)"key")));
    }
    
    public ProviderLookup(final Object source, final Dependency<T> dependency) {
        this.source = Preconditions.checkNotNull(source, (Object)"source");
        this.dependency = Preconditions.checkNotNull(dependency, (Object)"dependency");
    }
    
    @Override
    public Object getSource() {
        return this.source;
    }
    
    public Key<T> getKey() {
        return this.dependency.getKey();
    }
    
    public Dependency<T> getDependency() {
        return this.dependency;
    }
    
    @Override
    public <T> T acceptVisitor(final ElementVisitor<T> visitor) {
        return visitor.visit((ProviderLookup<Object>)this);
    }
    
    public void initializeDelegate(final Provider<T> delegate) {
        Preconditions.checkState(this.delegate == null, (Object)"delegate already initialized");
        this.delegate = Preconditions.checkNotNull(delegate, (Object)"delegate");
    }
    
    @Override
    public void applyTo(final Binder binder) {
        this.initializeDelegate(binder.withSource(this.getSource()).getProvider(this.dependency));
    }
    
    public Provider<T> getDelegate() {
        return this.delegate;
    }
    
    public Provider<T> getProvider() {
        return new ProviderWithDependencies<T>() {
            @Override
            public T get() {
                final Provider<T> local = ProviderLookup.this.delegate;
                if (local == null) {
                    throw new IllegalStateException("This Provider cannot be used until the Injector has been created.");
                }
                return local.get();
            }
            
            @Override
            public Set<Dependency<?>> getDependencies() {
                final Key<?> providerKey = ProviderLookup.this.getKey().ofType(Types.providerOf(ProviderLookup.this.getKey().getTypeLiteral().getType()));
                return ImmutableSet.of(Dependency.get(providerKey));
            }
            
            @Override
            public String toString() {
                final String value = String.valueOf(ProviderLookup.this.getKey().getTypeLiteral());
                return new StringBuilder(10 + String.valueOf(value).length()).append("Provider<").append(value).append(">").toString();
            }
        };
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper(ProviderLookup.class).add("dependency", this.dependency).add("source", Errors.convert(this.source)).toString();
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof ProviderLookup && ((ProviderLookup)obj).dependency.equals(this.dependency) && ((ProviderLookup)obj).source.equals(this.source);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.dependency, this.source);
    }
}
