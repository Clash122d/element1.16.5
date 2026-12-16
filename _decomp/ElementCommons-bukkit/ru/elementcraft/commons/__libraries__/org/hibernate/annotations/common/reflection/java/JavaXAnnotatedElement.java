// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.AnnotationReader;
import java.lang.reflect.AnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;

abstract class JavaXAnnotatedElement implements XAnnotatedElement
{
    private final JavaReflectionManager factory;
    private final AnnotatedElement annotatedElement;
    
    public JavaXAnnotatedElement(final AnnotatedElement annotatedElement, final JavaReflectionManager factory) {
        this.factory = factory;
        this.annotatedElement = annotatedElement;
    }
    
    protected JavaReflectionManager getFactory() {
        return this.factory;
    }
    
    private AnnotationReader getAnnotationReader() {
        return this.factory.buildAnnotationReader(this.annotatedElement);
    }
    
    @Override
    public <T extends Annotation> T getAnnotation(final Class<T> annotationType) {
        return this.getAnnotationReader().getAnnotation(annotationType);
    }
    
    @Override
    public <T extends Annotation> boolean isAnnotationPresent(final Class<T> annotationType) {
        return this.getAnnotationReader().isAnnotationPresent(annotationType);
    }
    
    @Override
    public Annotation[] getAnnotations() {
        return this.getAnnotationReader().getAnnotations();
    }
    
    AnnotatedElement toAnnotatedElement() {
        return this.annotatedElement;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof JavaXAnnotatedElement)) {
            return false;
        }
        final JavaXAnnotatedElement other = (JavaXAnnotatedElement)obj;
        return this.annotatedElement.equals(other.toAnnotatedElement());
    }
    
    @Override
    public int hashCode() {
        return this.annotatedElement.hashCode();
    }
    
    @Override
    public String toString() {
        return this.annotatedElement.toString();
    }
}
