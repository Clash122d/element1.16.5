// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.guava.base.Objects;
import com.sekwah.advancedportals.shadowed.inject.Binder;
import com.sekwah.advancedportals.shadowed.inject.ConfigurationException;
import java.util.Set;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;

public final class StaticInjectionRequest implements Element
{
    private final Object source;
    private final Class<?> type;
    
    StaticInjectionRequest(final Object source, final Class<?> type) {
        this.source = Preconditions.checkNotNull(source, (Object)"source");
        this.type = Preconditions.checkNotNull(type, (Object)"type");
    }
    
    @Override
    public Object getSource() {
        return this.source;
    }
    
    public Class<?> getType() {
        return this.type;
    }
    
    public Set<InjectionPoint> getInjectionPoints() throws ConfigurationException {
        return InjectionPoint.forStaticMethodsAndFields(this.type);
    }
    
    @Override
    public void applyTo(final Binder binder) {
        binder.withSource(this.getSource()).requestStaticInjection(this.type);
    }
    
    @Override
    public <T> T acceptVisitor(final ElementVisitor<T> visitor) {
        return visitor.visit(this);
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof StaticInjectionRequest && ((StaticInjectionRequest)obj).source.equals(this.source) && ((StaticInjectionRequest)obj).type.equals(this.type);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.source, this.type);
    }
}
