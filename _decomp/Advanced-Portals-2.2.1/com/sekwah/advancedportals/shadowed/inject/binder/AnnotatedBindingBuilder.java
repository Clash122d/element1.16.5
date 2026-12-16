// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.binder;

import java.lang.annotation.Annotation;

public interface AnnotatedBindingBuilder<T> extends LinkedBindingBuilder<T>
{
    LinkedBindingBuilder<T> annotatedWith(final Class<? extends Annotation> p0);
    
    LinkedBindingBuilder<T> annotatedWith(final Annotation p0);
}
