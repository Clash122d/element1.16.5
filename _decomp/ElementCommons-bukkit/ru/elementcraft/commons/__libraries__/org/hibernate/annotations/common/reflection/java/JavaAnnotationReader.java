// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.AnnotationReader;

final class JavaAnnotationReader implements AnnotationReader
{
    protected final AnnotatedElement element;
    
    public JavaAnnotationReader(final AnnotatedElement el) {
        this.element = el;
    }
    
    @Override
    public <T extends Annotation> T getAnnotation(final Class<T> annotationType) {
        return this.element.getAnnotation(annotationType);
    }
    
    @Override
    public <T extends Annotation> boolean isAnnotationPresent(final Class<T> annotationType) {
        return this.element.isAnnotationPresent(annotationType);
    }
    
    @Override
    public Annotation[] getAnnotations() {
        return this.element.getAnnotations();
    }
}
