// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import java.lang.annotation.Annotation;
import com.sekwah.advancedportals.shadowed.inject.Scope;

public class DefaultBindingScopingVisitor<V> implements BindingScopingVisitor<V>
{
    protected V visitOther() {
        return null;
    }
    
    @Override
    public V visitEagerSingleton() {
        return this.visitOther();
    }
    
    @Override
    public V visitScope(final Scope scope) {
        return this.visitOther();
    }
    
    @Override
    public V visitScopeAnnotation(final Class<? extends Annotation> scopeAnnotation) {
        return this.visitOther();
    }
    
    @Override
    public V visitNoScoping() {
        return this.visitOther();
    }
}
