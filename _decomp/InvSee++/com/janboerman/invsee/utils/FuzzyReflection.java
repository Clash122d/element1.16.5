// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.utils;

import java.util.Arrays;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.lang.reflect.Field;

public class FuzzyReflection
{
    private FuzzyReflection() {
    }
    
    public static Field[] getFieldOfType(final Class<?> owningClass, final Class<?> fieldType) {
        final Field[] fields = owningClass.getDeclaredFields();
        final ArrayList<Field> result = new ArrayList<Field>(1);
        for (final Field field : fields) {
            if (field.getType() == fieldType) {
                field.setAccessible(true);
                result.add(field);
            }
        }
        return result.toArray(new Field[result.size()]);
    }
    
    public static Method[] getMethodOfType(final Class<?> owningClass, final Class<?> returnType, final Class<?>... parameterTypes) {
        final Method[] methods = owningClass.getDeclaredMethods();
        final ArrayList<Method> result = new ArrayList<Method>();
        for (final Method method : methods) {
            if (method.getReturnType() == returnType && Arrays.equals(method.getParameterTypes(), parameterTypes)) {
                method.setAccessible(true);
                result.add(method);
            }
        }
        return result.toArray(new Method[result.size()]);
    }
}
