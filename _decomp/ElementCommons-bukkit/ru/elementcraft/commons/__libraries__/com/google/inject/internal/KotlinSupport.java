// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import java.util.function.Predicate;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;

public final class KotlinSupport
{
    private KotlinSupport() {
    }
    
    public static KotlinSupportInterface getInstance() {
        return KotlinSupportHolder.INSTANCE;
    }
    
    private static KotlinSupportInterface loadKotlinSupport() {
        try {
            final Class<? extends KotlinSupportInterface> kotlinSupportClass = (Class<? extends KotlinSupportInterface>)Class.forName("ru.elementcraft.commons.__libraries__.com.google.inject.KotlinSupportImpl");
            final Field instance = kotlinSupportClass.getField("INSTANCE");
            instance.setAccessible(true);
            return (KotlinSupportInterface)instance.get(null);
        }
        catch (final ReflectiveOperationException e) {
            return new KotlinUnsupported();
        }
    }
    
    private static class KotlinSupportHolder
    {
        static final KotlinSupportInterface INSTANCE;
        
        static {
            INSTANCE = loadKotlinSupport();
        }
    }
    
    private static class KotlinUnsupported implements KotlinSupportInterface
    {
        static final Annotation[] NO_ANNOTATIONS;
        static final Predicate<Integer> FALSE_PREDICATE;
        
        @Override
        public Annotation[] getAnnotations(final Field field) {
            return KotlinUnsupported.NO_ANNOTATIONS;
        }
        
        @Override
        public boolean isNullable(final Field field) {
            return false;
        }
        
        @Override
        public Predicate<Integer> getIsParameterKotlinNullablePredicate(final Constructor<?> constructor) {
            return KotlinUnsupported.FALSE_PREDICATE;
        }
        
        @Override
        public Predicate<Integer> getIsParameterKotlinNullablePredicate(final Method method) {
            return KotlinUnsupported.FALSE_PREDICATE;
        }
        
        @Override
        public void checkConstructorParameterAnnotations(final Constructor<?> constructor, final Errors errors) {
        }
        
        @Override
        public boolean isLocalClass(final Class<?> clazz) {
            return false;
        }
        
        static {
            NO_ANNOTATIONS = new Annotation[0];
            FALSE_PREDICATE = (integer -> false);
        }
    }
}
