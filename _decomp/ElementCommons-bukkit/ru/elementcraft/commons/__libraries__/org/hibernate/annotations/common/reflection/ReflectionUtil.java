// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics.TypeUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.Method;

public class ReflectionUtil
{
    public static boolean isProperty(final Method m, final Type boundType, final Filter filter) {
        return isPropertyType(boundType) && !m.isSynthetic() && !m.isBridge() && (filter.returnStatic() || !Modifier.isStatic(m.getModifiers())) && m.getParameterCount() == 0 && (m.getName().startsWith("get") || m.getName().startsWith("is"));
    }
    
    public static boolean isProperty(final Field f, final Type boundType, final Filter filter) {
        return (filter.returnStatic() || !Modifier.isStatic(f.getModifiers())) && (filter.returnTransient() || !Modifier.isTransient(f.getModifiers())) && !f.isSynthetic() && isPropertyType(boundType);
    }
    
    private static boolean isPropertyType(final Type type) {
        return !TypeUtils.isVoid(type);
    }
}
