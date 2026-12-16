// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.misc;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import java.util.Iterator;
import java.util.List;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RInject;
import java.util.Collection;
import java.util.Arrays;
import java.lang.reflect.Field;
import java.util.ArrayList;

public class Injector
{
    public static <T> void inject(final Object task, final Class<T> valueClass, final T value) {
        final List<Field> allFields = new ArrayList<Field>();
        Class<?> clazz = task.getClass();
        while (clazz != null) {
            final Field[] fields = clazz.getDeclaredFields();
            allFields.addAll(Arrays.asList(fields));
            if (clazz.getSuperclass() != Object.class) {
                clazz = clazz.getSuperclass();
            }
            else {
                clazz = null;
            }
        }
        for (final Field field : allFields) {
            if (valueClass.isAssignableFrom(field.getType()) && field.isAnnotationPresent(RInject.class)) {
                field.setAccessible(true);
                try {
                    field.set(task, value);
                }
                catch (final IllegalAccessException e) {
                    throw new IllegalStateException(e);
                }
            }
        }
    }
    
    public static void inject(final Object task, final RedissonClient redisson) {
        inject(task, RedissonClient.class, redisson);
    }
}
