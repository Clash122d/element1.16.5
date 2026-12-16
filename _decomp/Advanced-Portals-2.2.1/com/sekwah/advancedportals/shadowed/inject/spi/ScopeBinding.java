// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.inject.internal.Errors;
import com.sekwah.advancedportals.shadowed.guava.base.MoreObjects;
import com.sekwah.advancedportals.shadowed.inject.Binder;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import com.sekwah.advancedportals.shadowed.inject.Scope;
import java.lang.annotation.Annotation;

public final class ScopeBinding implements Element
{
    private final Object source;
    private final Class<? extends Annotation> annotationType;
    private final Scope scope;
    
    ScopeBinding(final Object source, final Class<? extends Annotation> annotationType, final Scope scope) {
        this.source = Preconditions.checkNotNull(source, (Object)"source");
        this.annotationType = Preconditions.checkNotNull(annotationType, (Object)"annotationType");
        this.scope = Preconditions.checkNotNull(scope, (Object)"scope");
    }
    
    @Override
    public Object getSource() {
        return this.source;
    }
    
    public Class<? extends Annotation> getAnnotationType() {
        return this.annotationType;
    }
    
    public Scope getScope() {
        return this.scope;
    }
    
    @Override
    public <T> T acceptVisitor(final ElementVisitor<T> visitor) {
        return visitor.visit(this);
    }
    
    @Override
    public void applyTo(final Binder binder) {
        binder.withSource(this.getSource()).bindScope(this.annotationType, this.scope);
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper(ScopeBinding.class).add("annotationType", this.annotationType).add("scope", this.scope).add("source", Errors.convert(this.source)).toString();
    }
}
