// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;

public final class RequireExactBindingAnnotationsOption implements Element
{
    private final Object source;
    
    RequireExactBindingAnnotationsOption(final Object source) {
        this.source = Preconditions.checkNotNull(source, (Object)"source");
    }
    
    @Override
    public Object getSource() {
        return this.source;
    }
    
    @Override
    public void applyTo(final Binder binder) {
        binder.withSource(this.getSource()).requireExactBindingAnnotations();
    }
    
    @Override
    public <T> T acceptVisitor(final ElementVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
