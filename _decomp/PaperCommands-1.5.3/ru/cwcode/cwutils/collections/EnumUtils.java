// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.collections;

import java.lang.reflect.Field;
import java.util.Optional;

public class EnumUtils
{
    public static <T extends Enum> Optional<T> getEnumInstance(final T[] values, final String value) {
        for (final T instance : values) {
            if (instance.name().equalsIgnoreCase(value)) {
                return Optional.of(instance);
            }
        }
        return Optional.empty();
    }
    
    public static <E extends Enum> E[] getEnumValues(final Class<?> enumClass) throws NoSuchFieldException, IllegalAccessException {
        final Field f = enumClass.getDeclaredField("$VALUES");
        f.setAccessible(true);
        final Object o = f.get(null);
        return (E[])o;
    }
}
