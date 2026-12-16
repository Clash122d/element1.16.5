// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.inject.Binder;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;

public final class RequireAtInjectOnConstructorsOption implements Element
{
    private final Object source;
    
    RequireAtInjectOnConstructorsOption(final Object source) {
        this.source = Preconditions.checkNotNull(source, (Object)"source");
    }
    
    @Override
    public Object getSource() {
        return this.source;
    }
    
    @Override
    public void applyTo(final Binder binder) {
        binder.withSource(this.getSource()).requireAtInjectOnConstructors();
    }
    
    @Override
    public <T> T acceptVisitor(final ElementVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
