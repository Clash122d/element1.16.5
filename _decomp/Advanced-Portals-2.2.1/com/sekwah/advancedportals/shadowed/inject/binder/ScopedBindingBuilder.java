// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.binder;

import com.sekwah.advancedportals.shadowed.inject.Scope;
import java.lang.annotation.Annotation;

public interface ScopedBindingBuilder
{
    void in(final Class<? extends Annotation> p0);
    
    void in(final Scope p0);
    
    void asEagerSingleton();
}
