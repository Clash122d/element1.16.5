// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.instantiation.internal;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.Compatibility;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import java.beans.PropertyDescriptor;
import java.beans.BeanInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.beans.BeanInfoHelper;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class InstantiationHelper
{
    private static final Logger log;
    
    private InstantiationHelper() {
    }
    
    public static boolean isInjectionCompatible(final Class<?> targetJavaType, final List<String> aliases, final List<Class<?>> argTypes) {
        return BeanInfoHelper.visitBeanInfo(targetJavaType, beanInfo -> {
            int i = 0;
            while (i < aliases.size()) {
                final String alias = aliases.get(i);
                final Class<?> argType = argTypes.get(i);
                if (!checkArgument(targetJavaType, beanInfo, alias, argType)) {
                    return false;
                }
                else {
                    ++i;
                }
            }
            return true;
        });
    }
    
    private static boolean checkArgument(final Class<?> targetJavaType, final BeanInfo beanInfo, final String alias, final Class<?> argType) {
        for (final PropertyDescriptor propertyDescriptor : beanInfo.getPropertyDescriptors()) {
            if (propertyMatches(alias, argType, propertyDescriptor)) {
                return true;
            }
        }
        return findField(targetJavaType, alias, argType) != null;
    }
    
    public static boolean isConstructorCompatible(final Class<?> javaClass, final List<Class<?>> argTypes, final TypeConfiguration typeConfiguration) {
        for (final Constructor<?> constructor : javaClass.getDeclaredConstructors()) {
            if (isConstructorCompatible(constructor, argTypes, typeConfiguration)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isConstructorCompatible(final Constructor<?> constructor, final List<Class<?>> argumentTypes, final TypeConfiguration typeConfiguration) {
        final Type[] genericParameterTypes = constructor.getGenericParameterTypes();
        if (genericParameterTypes.length == argumentTypes.size()) {
            for (int i = 0; i < argumentTypes.size(); ++i) {
                final Type parameterType = genericParameterTypes[i];
                final Class<?> argumentType = argumentTypes.get(i);
                final Class<?> type = (parameterType instanceof Class) ? ((Class)parameterType) : typeConfiguration.getJavaTypeRegistry().resolveDescriptor(parameterType).getJavaTypeClass();
                if (!Compatibility.areAssignmentCompatible(type, argumentType)) {
                    if (InstantiationHelper.log.isDebugEnabled()) {
                        InstantiationHelper.log.debugf("Skipping constructor for dynamic-instantiation match due to argument mismatch [%s] : %s -> %s", i, argumentType.getTypeName(), parameterType.getTypeName());
                    }
                    return false;
                }
            }
            return true;
        }
        return false;
    }
    
    static Field findField(final Class<?> declaringClass, final String name, final Class<?> javaType) {
        try {
            final Field field = declaringClass.getDeclaredField(name);
            if (Compatibility.areAssignmentCompatible(field.getType(), javaType)) {
                field.setAccessible(true);
                return field;
            }
        }
        catch (final NoSuchFieldException ignore) {
            if (declaringClass.getSuperclass() != null) {
                return findField(declaringClass.getSuperclass(), name, javaType);
            }
        }
        return null;
    }
    
    static boolean propertyMatches(final String alias, final Class<?> argType, final PropertyDescriptor propertyDescriptor) {
        return alias.equals(propertyDescriptor.getName()) && propertyDescriptor.getWriteMethod() != null && Compatibility.areAssignmentCompatible(propertyDescriptor.getWriteMethod().getParameterTypes()[0], argType);
    }
    
    static {
        log = Logger.getLogger(InstantiationHelper.class);
    }
}
