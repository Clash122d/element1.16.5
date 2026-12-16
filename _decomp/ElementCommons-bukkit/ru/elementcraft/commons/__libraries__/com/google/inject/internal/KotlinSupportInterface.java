// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.lang.reflect.Method;
import java.util.function.Predicate;
import java.lang.reflect.Constructor;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;

public interface KotlinSupportInterface
{
    Annotation[] getAnnotations(final Field field);
    
    boolean isNullable(final Field field);
    
    Predicate<Integer> getIsParameterKotlinNullablePredicate(final Constructor<?> constructor);
    
    Predicate<Integer> getIsParameterKotlinNullablePredicate(final Method method);
    
    void checkConstructorParameterAnnotations(final Constructor<?> constructor, final Errors errors);
    
    boolean isLocalClass(final Class<?> clazz);
}
