// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.reflection.injector;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

public class Injector
{
    public static void inject(final Class<?> classInfo, final InjectFields toInject) {
        for (final Field field : classInfo.getDeclaredFields()) {
            if (Modifier.isStatic(field.getModifiers())) {
                if (field.getAnnotation(Inject.class) != null) {
                    final Object fieldValue = toInject.getFieldValue(field.getType());
                    if (fieldValue != null) {
                        try {
                            field.setAccessible(true);
                            field.set(null, fieldValue);
                        }
                        catch (final IllegalAccessException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
    }
}
