// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import java.lang.reflect.Method;
import java.util.function.Predicate;
import java.lang.reflect.Constructor;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;

public interface KotlinSupportInterface
{
    Annotation[] getAnnotations(final Field p0);
    
    boolean isNullable(final Field p0);
    
    Predicate<Integer> getIsParameterKotlinNullablePredicate(final Constructor<?> p0);
    
    Predicate<Integer> getIsParameterKotlinNullablePredicate(final Method p0);
    
    void checkConstructorParameterAnnotations(final Constructor<?> p0, final Errors p1);
}
