// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection;

import java.lang.annotation.Annotation;
import java.lang.reflect.Modifier;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import java.lang.reflect.Field;

public class ValidReflectField<T> implements ReflectField<T>
{
    private final Class<T> expectedClass;
    private final Class<T> boxedExpectedClass;
    private final Field field;
    
    protected ValidReflectField(final Class<T> expectedClass, final Field field) {
        Preconditions.notNull(expectedClass, "expectedClass");
        Preconditions.notNull(field, "field");
        this.expectedClass = expectedClass;
        this.boxedExpectedClass = ReflectUtils.boxPrimitiveClass(expectedClass);
        this.field = field;
    }
    
    @Override
    public Class<T> getExpectedClass() {
        return this.expectedClass;
    }
    
    @Override
    public Field getRawField() {
        return this.field;
    }
    
    @Nullable
    @Override
    public T getStatic() throws ReflectiveOperationException {
        return this.get(null);
    }
    
    @Nullable
    @Override
    public T get(final Object instance) throws ReflectiveOperationException {
        this.checkInstance(instance);
        try {
            return this.boxedExpectedClass.cast(this.field.get(instance));
        }
        catch (final ReflectiveOperationException e) {
            throw e;
        }
        catch (final Throwable t) {
            throw new ReflectiveOperationException(t);
        }
    }
    
    @Override
    public void setStatic(@Nullable final T value) throws ReflectiveOperationException {
        this.set(null, value);
    }
    
    @Override
    public void set(final Object instance, @Nullable final T value) throws ReflectiveOperationException {
        this.checkInstance(instance);
        try {
            this.field.set(instance, this.boxedExpectedClass.cast(value));
        }
        catch (final ReflectiveOperationException e) {
            throw e;
        }
        catch (final Throwable t) {
            throw new ReflectiveOperationException(t);
        }
    }
    
    private void checkInstance(final Object instance) throws InvalidInstanceException {
        if (!Modifier.isStatic(this.getModifiers()) && instance == null) {
            throw new InvalidInstanceException("instance cannot be null when field is not static");
        }
    }
    
    @Override
    public int getModifiers() {
        return this.field.getModifiers();
    }
    
    @Override
    public boolean isAnnotationPresent(final Class<? extends Annotation> annotationClass) {
        return this.field.isAnnotationPresent(annotationClass);
    }
    
    @Override
    public <A extends Annotation> A getAnnotation(final Class<A> annotationClass) {
        return this.field.getAnnotation(annotationClass);
    }
    
    @Override
    public <A extends Annotation> A[] getAnnotationsByType(final Class<A> annotationClass) {
        return this.field.getAnnotationsByType(annotationClass);
    }
    
    @Override
    public Annotation[] getAnnotations() {
        return this.field.getAnnotations();
    }
    
    @Override
    public boolean isValid() {
        return true;
    }
    
    @Override
    public String getName() {
        return this.field.getName();
    }
    
    @Override
    public Class<?> getDeclaringClass() {
        return this.field.getDeclaringClass();
    }
}
