// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject;

import com.sekwah.advancedportals.shadowed.inject.binder.AnnotatedElementBuilder;

public interface PrivateBinder extends Binder
{
    void expose(final Key<?> p0);
    
    AnnotatedElementBuilder expose(final Class<?> p0);
    
    AnnotatedElementBuilder expose(final TypeLiteral<?> p0);
    
    PrivateBinder withSource(final Object p0);
    
    PrivateBinder skipSources(final Class<?>... p0);
}
