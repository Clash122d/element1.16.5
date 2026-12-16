// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Ordering;
import java.lang.reflect.Method;
import java.util.function.Function;
import java.util.Comparator;
import java.util.Arrays;
import java.lang.reflect.Field;

public final class DeclaredMembers
{
    private DeclaredMembers() {
    }
    
    public static Field[] getDeclaredFields(final Class<?> type) {
        return Arrays.stream(type.getDeclaredFields()).sorted(Comparator.comparing((Function<? super Object, ? extends Comparable>)Field::getName).thenComparing((Function<? super Object, ?>)Field::getType, Comparator.comparing((Function<? super Object, ? extends Comparable>)Class::getName))).toArray(Field[]::new);
    }
    
    public static Method[] getDeclaredMethods(final Class<?> type) {
        return Arrays.stream(type.getDeclaredMethods()).sorted(Comparator.comparing((Function<? super Object, ? extends Comparable>)Method::getName).thenComparing((Function<? super Object, ?>)Method::getReturnType, Comparator.comparing((Function<? super Object, ? extends Comparable>)Class::getName)).thenComparing(method -> Arrays.asList(method.getParameterTypes()), (Comparator<? super Object>)Ordering.from(Comparator.comparing((Function<? super Object, ? extends Comparable>)Class::getName)).lexicographical())).toArray(Method[]::new);
    }
}
