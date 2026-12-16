// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector.handlers.instantiation;

import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedList;
import net.skinsrestorer.shadow.injector.utils.ReflectionUtils;
import java.lang.reflect.Modifier;
import net.skinsrestorer.shadow.javax.annotation.Nullable;
import net.skinsrestorer.shadow.injector.exceptions.InjectorException;
import java.lang.annotation.Annotation;
import net.skinsrestorer.shadow.javax.inject.Inject;
import java.lang.reflect.Field;
import java.util.List;
import java.lang.reflect.Constructor;

public class StandardInjectionProvider extends DirectInstantiationProvider
{
    public <T> Resolution<T> safeGet(final Class<T> clazz) {
        final Constructor<T> constructor = this.getInjectionConstructor(clazz);
        if (constructor == null) {
            return null;
        }
        final List<Field> fields = this.getFieldsToInject(clazz);
        this.validateInjection(clazz, constructor, fields);
        return new StandardInjection<T>(constructor, fields);
    }
    
    @Nullable
    protected <T> Constructor<T> getInjectionConstructor(final Class<T> clazz) {
        final Constructor<?>[] constructors = clazz.getDeclaredConstructors();
        if (constructors.length == 1 && isSuitableNoArgsConstructor(constructors[0])) {
            return (Constructor<T>)constructors[0];
        }
        Constructor<?> matchingConstructor = null;
        for (final Constructor<?> constructor : constructors) {
            if (constructor.isAnnotationPresent(Inject.class)) {
                if (matchingConstructor != null) {
                    throw new InjectorException("Class '" + clazz + "' may not have multiple @Inject constructors");
                }
                matchingConstructor = constructor;
            }
        }
        if (matchingConstructor == null) {
            return (Constructor<T>)getNoArgsConstructorIfHasInjectField((Class<Object>)clazz);
        }
        return (Constructor<T>)matchingConstructor;
    }
    
    private static boolean isSuitableNoArgsConstructor(final Constructor<?> c) {
        return c.getParameterTypes().length <= 0 && (!Modifier.isPrivate(c.getModifiers()) || Modifier.isPrivate(c.getDeclaringClass().getModifiers()));
    }
    
    @Nullable
    private static <T> Constructor<T> getNoArgsConstructorIfHasInjectField(final Class<T> clazz) {
        try {
            final Constructor<?> constructor = clazz.getDeclaredConstructor((Class<?>[])new Class[0]);
            for (final Field field : ReflectionUtils.safeGetDeclaredFields(clazz)) {
                if (field.isAnnotationPresent(Inject.class)) {
                    return (Constructor<T>)constructor;
                }
            }
        }
        catch (final NoSuchMethodException ex) {}
        return null;
    }
    
    protected List<Field> getFieldsToInject(final Class<?> clazz) {
        final List<Field> fields = new LinkedList<Field>();
        for (Class<?> currentClass = clazz; currentClass != null; currentClass = currentClass.getSuperclass()) {
            for (final Field f : ReflectionUtils.safeGetDeclaredFields(currentClass)) {
                if (f.isAnnotationPresent(Inject.class)) {
                    fields.add(f);
                }
            }
        }
        return fields;
    }
    
    protected void validateInjection(final Class<?> clazz, final Constructor<?> constructor, final List<Field> fields) {
        this.validateHasNoFinalFields(fields);
        this.validateHasNoInjectMethods(clazz);
    }
    
    private void validateHasNoFinalFields(final List<Field> fields) {
        for (final Field field : fields) {
            if (Modifier.isFinal(field.getModifiers())) {
                throw new InjectorException("Field '" + field + "' may not be final and have @Inject");
            }
        }
    }
    
    private void validateHasNoInjectMethods(final Class<?> clazz) {
        for (Class<?> currentClass = clazz; currentClass != null; currentClass = currentClass.getSuperclass()) {
            for (final Method m : ReflectionUtils.safeGetDeclaredMethods(currentClass)) {
                if (m.isAnnotationPresent(Inject.class)) {
                    throw new InjectorException("@Inject on methods is not supported, but found it on '" + m + "' while trying to instantiate '" + currentClass + "'");
                }
            }
        }
    }
}
