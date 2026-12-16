// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.utility;

import java.lang.reflect.Field;

public final class ReflectionUtils
{
    public static Field findFieldForClass(final Object instance, final Class<?> type) {
        for (final Field field : instance.getClass().getDeclaredFields()) {
            if (field.getType() == type) {
                field.setAccessible(true);
                return field;
            }
        }
        return null;
    }
    
    public static Field findFieldForClassAndSet(final Object instance, final Class<?> type, final Object value) throws ReflectiveOperationException {
        final Field field = findFieldForClass(instance, type);
        if (field == null) {
            return null;
        }
        field.set(instance, value);
        return field;
    }
}
