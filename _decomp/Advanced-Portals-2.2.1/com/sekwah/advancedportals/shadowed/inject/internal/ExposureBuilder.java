// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import java.lang.annotation.Annotation;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.Binder;
import com.sekwah.advancedportals.shadowed.inject.binder.AnnotatedElementBuilder;

public class ExposureBuilder<T> implements AnnotatedElementBuilder
{
    private final Binder binder;
    private final Object source;
    private Key<T> key;
    
    public ExposureBuilder(final Binder binder, final Object source, final Key<T> key) {
        this.binder = binder;
        this.source = source;
        this.key = key;
    }
    
    protected void checkNotAnnotated() {
        if (this.key.getAnnotationType() != null) {
            this.binder.addError("More than one annotation is specified for this binding.", new Object[0]);
        }
    }
    
    @Override
    public void annotatedWith(final Class<? extends Annotation> annotationType) {
        Preconditions.checkNotNull(annotationType, (Object)"annotationType");
        this.checkNotAnnotated();
        this.key = this.key.withAnnotation(annotationType);
    }
    
    @Override
    public void annotatedWith(final Annotation annotation) {
        Preconditions.checkNotNull(annotation, (Object)"annotation");
        this.checkNotAnnotated();
        this.key = this.key.withAnnotation(annotation);
    }
    
    public Key<?> getKey() {
        return this.key;
    }
    
    public Object getSource() {
        return this.source;
    }
    
    @Override
    public String toString() {
        return "AnnotatedElementBuilder";
    }
}
