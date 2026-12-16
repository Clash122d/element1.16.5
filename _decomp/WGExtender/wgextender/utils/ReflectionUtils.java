// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.utils;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

public class ReflectionUtils
{
    public static Field getField(Class<?> clazz, final String name) {
        do {
            for (final Field field : clazz.getDeclaredFields()) {
                if (field.getName().equals(name)) {
                    return setAccessible(field);
                }
            }
        } while ((clazz = clazz.getSuperclass()) != null);
        throw new RuntimeException("Can't find field " + name);
    }
    
    public static <T extends AccessibleObject> T setAccessible(final T object) {
        object.setAccessible(true);
        return object;
    }
}
