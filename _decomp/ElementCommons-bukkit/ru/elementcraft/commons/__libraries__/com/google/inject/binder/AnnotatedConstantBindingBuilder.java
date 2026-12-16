// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.binder;

import java.lang.annotation.Annotation;

public interface AnnotatedConstantBindingBuilder
{
    ConstantBindingBuilder annotatedWith(final Class<? extends Annotation> annotationType);
    
    ConstantBindingBuilder annotatedWith(final Annotation annotation);
}
