// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;

public interface ReflectField<T> extends ReflectElement
{
    default <T> ReflectField<T> lookup(final ClassToken<T> expectedClassToken, final Class<?> declaringClass, final String fieldName) {
        return lookup(expectedClassToken.asClass(), declaringClass, fieldName);
    }
    
    default <T> ReflectField<T> lookup(final Class<T> expectedClass, final Class<?> declaringClass, final String fieldName) {
        Field field;
        try {
            field = declaringClass.getDeclaredField(fieldName);
        }
        catch (final Throwable t) {
            return new InvalidReflectField<T>(expectedClass, declaringClass, fieldName, t);
        }
        return wrap(expectedClass, field);
    }
    
    default <T> ReflectField<T> lookup(final Class<T> expectedClass, final Class<?> declaringClass, final int index) {
        final Field[] fields = declaringClass.getDeclaredFields();
        final int currentIndex = 0;
        for (final Field field : fields) {
            if (expectedClass == field.getType() && currentIndex == index) {
                return wrap(expectedClass, field);
            }
        }
        final NoSuchFieldError e = new NoSuchFieldError("Could not find the field at index " + index + " of type " + expectedClass.getName());
        return new InvalidReflectField<T>(expectedClass, declaringClass, null, e);
    }
    
    default ReflectField<?> wrap(final Field field) {
        return wrap(field.getType(), field);
    }
    
    default <T> ReflectField<T> wrap(final ClassToken<T> expectedClassToken, final Field field) {
        return wrap(expectedClassToken.asClass(), field);
    }
    
    default <T> ReflectField<T> wrap(final Class<T> expectedClass, final Field field) {
        try {
            field.setAccessible(true);
        }
        catch (final Throwable t) {
            return new InvalidReflectField<T>(expectedClass, field.getDeclaringClass(), field.getName(), t);
        }
        return new ValidReflectField<T>(expectedClass, field);
    }
    
    Class<T> getExpectedClass();
    
    Field getRawField() throws ReflectiveOperationException;
    
    T get(final Object p0) throws ReflectiveOperationException;
    
    T getStatic() throws ReflectiveOperationException;
    
    void set(final Object p0, final T p1) throws ReflectiveOperationException;
    
    void setStatic(final T p0) throws ReflectiveOperationException;
    
    int getModifiers();
    
    boolean isAnnotationPresent(final Class<? extends Annotation> p0);
    
     <A extends Annotation> A getAnnotation(final Class<A> p0);
    
     <A extends Annotation> A[] getAnnotationsByType(final Class<A> p0);
    
    Annotation[] getAnnotations();
}
