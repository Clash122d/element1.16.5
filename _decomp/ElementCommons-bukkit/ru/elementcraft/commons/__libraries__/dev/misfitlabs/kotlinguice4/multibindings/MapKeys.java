// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.multibindings;

import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.multibindings.MapKey;
import java.lang.annotation.Annotation;

final class MapKeys
{
    private MapKeys() {
    }
    
    static TypeAndValue typeAndValueOfMapKey(final Annotation mapKeyAnnotation) {
        if (!mapKeyAnnotation.annotationType().getAnnotation(MapKey.class).unwrapValue()) {
            return new TypeAndValue((TypeLiteral<T>)TypeLiteral.get(mapKeyAnnotation.annotationType()), (T)mapKeyAnnotation);
        }
        try {
            final Method valueMethod = mapKeyAnnotation.annotationType().getDeclaredMethod("value", (Class<?>[])new Class[0]);
            valueMethod.setAccessible(true);
            final TypeLiteral<?> returnType = TypeLiteral.get(mapKeyAnnotation.annotationType()).getReturnType(valueMethod);
            return new TypeAndValue((TypeLiteral<T>)returnType, (T)valueMethod.invoke(mapKeyAnnotation, new Object[0]));
        }
        catch (final NoSuchMethodException | SecurityException | IllegalAccessException | InvocationTargetException e) {
            throw new IllegalStateException(e);
        }
    }
}
