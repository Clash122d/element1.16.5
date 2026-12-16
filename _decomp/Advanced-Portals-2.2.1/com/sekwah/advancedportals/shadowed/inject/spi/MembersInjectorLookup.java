// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.guava.base.Objects;
import com.sekwah.advancedportals.shadowed.inject.ConfigurationException;
import java.util.Set;
import com.sekwah.advancedportals.shadowed.inject.Binder;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import com.sekwah.advancedportals.shadowed.inject.MembersInjector;
import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;

public final class MembersInjectorLookup<T> implements Element
{
    private final Object source;
    private final TypeLiteral<T> type;
    private MembersInjector<T> delegate;
    
    public MembersInjectorLookup(final Object source, final TypeLiteral<T> type) {
        this.source = Preconditions.checkNotNull(source, (Object)"source");
        this.type = Preconditions.checkNotNull(type, (Object)"type");
    }
    
    @Override
    public Object getSource() {
        return this.source;
    }
    
    public TypeLiteral<T> getType() {
        return this.type;
    }
    
    @Override
    public <T> T acceptVisitor(final ElementVisitor<T> visitor) {
        return visitor.visit((MembersInjectorLookup<Object>)this);
    }
    
    public void initializeDelegate(final MembersInjector<T> delegate) {
        Preconditions.checkState(this.delegate == null, (Object)"delegate already initialized");
        this.delegate = Preconditions.checkNotNull(delegate, (Object)"delegate");
    }
    
    @Override
    public void applyTo(final Binder binder) {
        this.initializeDelegate(binder.withSource(this.getSource()).getMembersInjector(this.type));
    }
    
    public MembersInjector<T> getDelegate() {
        return this.delegate;
    }
    
    public Set<InjectionPoint> getInjectionPoints() throws ConfigurationException {
        return InjectionPoint.forInstanceMethodsAndFields(this.type);
    }
    
    public MembersInjector<T> getMembersInjector() {
        return new MembersInjector<T>() {
            @Override
            public void injectMembers(final T instance) {
                final MembersInjector<T> local = MembersInjectorLookup.this.delegate;
                if (local == null) {
                    throw new IllegalStateException("This MembersInjector cannot be used until the Injector has been created.");
                }
                local.injectMembers(instance);
            }
            
            @Override
            public String toString() {
                final String value = String.valueOf(MembersInjectorLookup.this.type);
                return new StringBuilder(17 + String.valueOf(value).length()).append("MembersInjector<").append(value).append(">").toString();
            }
        };
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof MembersInjectorLookup && ((MembersInjectorLookup)obj).type.equals(this.type) && ((MembersInjectorLookup)obj).source.equals(this.source);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.type, this.source);
    }
}
