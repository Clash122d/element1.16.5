// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.binder;

import java.lang.annotation.Annotation;

public interface AnnotatedConstantBindingBuilder
{
    ConstantBindingBuilder annotatedWith(final Class<? extends Annotation> p0);
    
    ConstantBindingBuilder annotatedWith(final Annotation p0);
}
