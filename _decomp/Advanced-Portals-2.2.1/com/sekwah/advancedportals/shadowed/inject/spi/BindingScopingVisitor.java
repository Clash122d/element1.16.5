// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import java.lang.annotation.Annotation;
import com.sekwah.advancedportals.shadowed.inject.Scope;

public interface BindingScopingVisitor<V>
{
    V visitEagerSingleton();
    
    V visitScope(final Scope p0);
    
    V visitScopeAnnotation(final Class<? extends Annotation> p0);
    
    V visitNoScoping();
}
