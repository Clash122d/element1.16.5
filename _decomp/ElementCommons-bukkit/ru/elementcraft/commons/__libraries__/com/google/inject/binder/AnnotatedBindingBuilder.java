// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.binder;

import java.lang.annotation.Annotation;

public interface AnnotatedBindingBuilder<T> extends LinkedBindingBuilder<T>
{
    LinkedBindingBuilder<T> annotatedWith(final Class<? extends Annotation> annotationType);
    
    LinkedBindingBuilder<T> annotatedWith(final Annotation annotation);
}
