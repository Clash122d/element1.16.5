// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection;

import java.lang.annotation.Annotation;
import org.jetbrains.annotations.Nullable;
import java.lang.reflect.Field;

public class InvalidReflectField<T> implements ReflectField<T>
{
    private static final Object EMPTY_ARRAY;
    private final Class<T> expectedClass;
    private final Class<?> declaringClass;
    private final String fieldName;
    private final ReflectiveOperationException error;
    
    protected InvalidReflectField(final Class<T> expectedClass, final Class<?> declaringClass, final String fieldName, final Throwable error) {
        this.expectedClass = expectedClass;
        this.declaringClass = declaringClass;
        this.fieldName = fieldName;
        if (error instanceof ReflectiveOperationException) {
            this.error = (ReflectiveOperationException)error;
        }
        else {
            this.error = new ReflectiveOperationException(error);
        }
    }
    
    @Override
    public Class<T> getExpectedClass() {
        return this.expectedClass;
    }
    
    @Override
    public Field getRawField() throws ReflectiveOperationException {
        throw this.error;
    }
    
    @Nullable
    @Override
    public T get(final Object instance) throws ReflectiveOperationException {
        throw this.error;
    }
    
    @Nullable
    @Override
    public T getStatic() throws ReflectiveOperationException {
        throw this.error;
    }
    
    @Override
    public void set(final Object instance, @Nullable final T value) throws ReflectiveOperationException {
        throw this.error;
    }
    
    @Override
    public void setStatic(@Nullable final T value) throws ReflectiveOperationException {
        throw this.error;
    }
    
    @Override
    public int getModifiers() {
        return 0;
    }
    
    @Override
    public boolean isAnnotationPresent(final Class<? extends Annotation> annotationClass) {
        return false;
    }
    
    @Override
    public <A extends Annotation> A getAnnotation(final Class<A> annotationClass) {
        return null;
    }
    
    @Override
    public <A extends Annotation> A[] getAnnotationsByType(final Class<A> annotationClass) {
        return (A[])InvalidReflectField.EMPTY_ARRAY;
    }
    
    @Override
    public Annotation[] getAnnotations() {
        return (Annotation[])InvalidReflectField.EMPTY_ARRAY;
    }
    
    @Override
    public boolean isValid() {
        return false;
    }
    
    @Override
    public String getName() {
        return this.fieldName;
    }
    
    @Override
    public Class<?> getDeclaringClass() {
        return this.declaringClass;
    }
    
    static {
        EMPTY_ARRAY = new Object[0];
    }
}
