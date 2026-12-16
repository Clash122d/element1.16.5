// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import java.lang.reflect.InvocationTargetException;
import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;
import com.sekwah.advancedportals.shadowed.inject.multibindings.MapKey;
import com.sekwah.advancedportals.shadowed.inject.multibindings.ProvidesIntoOptional;
import com.sekwah.advancedportals.shadowed.inject.multibindings.ProvidesIntoMap;
import com.sekwah.advancedportals.shadowed.inject.multibindings.ProvidesIntoSet;
import com.sekwah.advancedportals.shadowed.inject.Provides;
import java.lang.reflect.Method;
import com.sekwah.advancedportals.shadowed.inject.spi.InjectionPoint;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.Binder;
import java.util.Set;
import java.lang.annotation.Annotation;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableSet;
import com.sekwah.advancedportals.shadowed.inject.spi.ModuleAnnotatedMethodScanner;

final class ProvidesMethodScanner extends ModuleAnnotatedMethodScanner
{
    static final ProvidesMethodScanner INSTANCE;
    private static final ImmutableSet<Class<? extends Annotation>> ANNOTATIONS;
    
    private ProvidesMethodScanner() {
    }
    
    @Override
    public Set<? extends Class<? extends Annotation>> annotationClasses() {
        return ProvidesMethodScanner.ANNOTATIONS;
    }
    
    @Override
    public <T> Key<T> prepareMethod(final Binder binder, final Annotation annotation, final Key<T> key, final InjectionPoint injectionPoint) {
        final Method method = (Method)injectionPoint.getMember();
        final AnnotationOrError mapKey = findMapKeyAnnotation(binder, method);
        if (annotation instanceof Provides) {
            if (mapKey.annotation != null) {
                binder.addError("Found a MapKey annotation on non map binding at %s.", method);
            }
            return key;
        }
        if (annotation instanceof ProvidesIntoSet) {
            if (mapKey.annotation != null) {
                binder.addError("Found a MapKey annotation on non map binding at %s.", method);
            }
            return RealMultibinder.newRealSetBinder(binder, key).getKeyForNewItem();
        }
        if (!(annotation instanceof ProvidesIntoMap)) {
            if (annotation instanceof ProvidesIntoOptional) {
                if (mapKey.annotation != null) {
                    binder.addError("Found a MapKey annotation on non map binding at %s.", method);
                }
                switch (((ProvidesIntoOptional)annotation).value()) {
                    case DEFAULT: {
                        return RealOptionalBinder.newRealOptionalBinder(binder, key).getKeyForDefaultBinding();
                    }
                    case ACTUAL: {
                        return RealOptionalBinder.newRealOptionalBinder(binder, key).getKeyForActualBinding();
                    }
                }
            }
            final String value = String.valueOf(annotation);
            throw new IllegalStateException(new StringBuilder(20 + String.valueOf(value).length()).append("Invalid annotation: ").append(value).toString());
        }
        if (mapKey.error) {
            return key;
        }
        if (mapKey.annotation == null) {
            binder.addError("No MapKey found for map binding at %s.", method);
            return key;
        }
        final TypeAndValue typeAndValue = typeAndValueOfMapKey(mapKey.annotation);
        return RealMapBinder.newRealMapBinder(binder, typeAndValue.type, key).getKeyForNewValue(typeAndValue.value);
    }
    
    private static AnnotationOrError findMapKeyAnnotation(final Binder binder, final Method method) {
        Annotation foundAnnotation = null;
        for (final Annotation annotation : method.getAnnotations()) {
            final MapKey mapKey = annotation.annotationType().getAnnotation(MapKey.class);
            if (mapKey != null) {
                if (foundAnnotation != null) {
                    binder.addError("Found more than one MapKey annotations on %s.", method);
                    return AnnotationOrError.forError();
                }
                if (mapKey.unwrapValue()) {
                    try {
                        final Method valueMethod = annotation.annotationType().getDeclaredMethod("value", (Class<?>[])new Class[0]);
                        if (valueMethod.getReturnType().isArray()) {
                            binder.addError("Array types are not allowed in a MapKey with unwrapValue=true: %s", annotation.annotationType());
                            return AnnotationOrError.forError();
                        }
                    }
                    catch (final NoSuchMethodException invalid) {
                        binder.addError("No 'value' method in MapKey with unwrapValue=true: %s", annotation.annotationType());
                        return AnnotationOrError.forError();
                    }
                }
                foundAnnotation = annotation;
            }
        }
        return AnnotationOrError.forPossiblyNullAnnotation(foundAnnotation);
    }
    
    static TypeAndValue<?> typeAndValueOfMapKey(final Annotation mapKeyAnnotation) {
        if (!mapKeyAnnotation.annotationType().getAnnotation(MapKey.class).unwrapValue()) {
            return new TypeAndValue<Object>(TypeLiteral.get(mapKeyAnnotation.annotationType()), mapKeyAnnotation);
        }
        try {
            final Method valueMethod = mapKeyAnnotation.annotationType().getDeclaredMethod("value", (Class<?>[])new Class[0]);
            valueMethod.setAccessible(true);
            final TypeLiteral<?> returnType = TypeLiteral.get(mapKeyAnnotation.annotationType()).getReturnType(valueMethod);
            return new TypeAndValue<Object>(returnType, valueMethod.invoke(mapKeyAnnotation, new Object[0]));
        }
        catch (final NoSuchMethodException e) {
            throw new IllegalStateException(e);
        }
        catch (final SecurityException e2) {
            throw new IllegalStateException(e2);
        }
        catch (final IllegalAccessException e3) {
            throw new IllegalStateException(e3);
        }
        catch (final InvocationTargetException e4) {
            throw new IllegalStateException(e4);
        }
    }
    
    static {
        INSTANCE = new ProvidesMethodScanner();
        ANNOTATIONS = ImmutableSet.of(Provides.class, (Class<Provides>)ProvidesIntoSet.class, (Class<Provides>)ProvidesIntoMap.class, (Class<Provides>)ProvidesIntoOptional.class);
    }
    
    private static class AnnotationOrError
    {
        final Annotation annotation;
        final boolean error;
        
        AnnotationOrError(final Annotation annotation, final boolean error) {
            this.annotation = annotation;
            this.error = error;
        }
        
        static AnnotationOrError forPossiblyNullAnnotation(final Annotation annotation) {
            return new AnnotationOrError(annotation, false);
        }
        
        static AnnotationOrError forError() {
            return new AnnotationOrError(null, true);
        }
    }
    
    private static class TypeAndValue<T>
    {
        final TypeLiteral<T> type;
        final T value;
        
        TypeAndValue(final TypeLiteral<T> type, final T value) {
            this.type = type;
            this.value = value;
        }
    }
}
