// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.proxy.pojo;

import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Setter;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.lang.reflect.Modifier;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Subclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.HashSet;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;

public final class ProxyFactoryHelper
{
    private ProxyFactoryHelper() {
    }
    
    public static Set<Class<?>> extractProxyInterfaces(final PersistentClass persistentClass, final String entityName) {
        final Set<Class<?>> proxyInterfaces = new HashSet<Class<?>>();
        final Class<?> mappedClass = persistentClass.getMappedClass();
        final Class<?> proxyInterface = persistentClass.getProxyInterface();
        if (proxyInterface != null && !mappedClass.equals(proxyInterface)) {
            if (!proxyInterface.isInterface()) {
                throw new MappingException("proxy must be either an interface, or the class itself: " + entityName);
            }
            proxyInterfaces.add(proxyInterface);
        }
        if (mappedClass.isInterface()) {
            proxyInterfaces.add(mappedClass);
        }
        for (final Subclass subclass : persistentClass.getSubclasses()) {
            final Class<?> subclassProxy = subclass.getProxyInterface();
            final Class<?> subclassClass = subclass.getMappedClass();
            if (subclassProxy != null && !subclassClass.equals(subclassProxy)) {
                if (!subclassProxy.isInterface()) {
                    throw new MappingException("proxy must be either an interface, or the class itself: " + subclass.getEntityName());
                }
                proxyInterfaces.add(subclassProxy);
            }
        }
        proxyInterfaces.add(HibernateProxy.class);
        return proxyInterfaces;
    }
    
    public static void validateProxyability(final PersistentClass persistentClass) {
        final Class<?> clazz = persistentClass.getMappedClass();
        for (final Property property : persistentClass.getProperties()) {
            validateGetterSetterMethodProxyability("Getter", property.getGetter(clazz).getMethod());
            validateGetterSetterMethodProxyability("Setter", property.getSetter(clazz).getMethod());
        }
    }
    
    public static void validateGetterSetterMethodProxyability(final String getterOrSetter, final Method method) {
        if (method != null && Modifier.isFinal(method.getModifiers())) {
            throw new HibernateException(String.format("%s methods of lazy classes cannot be final: %s#%s", getterOrSetter, method.getDeclaringClass().getName(), method.getName()));
        }
    }
    
    public static Method extractProxySetIdentifierMethod(final Setter idSetter, final Class<?> proxyInterface) {
        final Method idSetterMethod = (idSetter == null) ? null : idSetter.getMethod();
        return (idSetterMethod == null || proxyInterface == null) ? null : ReflectHelper.getMethod(proxyInterface, idSetterMethod);
    }
    
    public static Method extractProxyGetIdentifierMethod(final Getter idGetter, final Class<?> proxyInterface) {
        final Method idGetterMethod = (idGetter == null) ? null : idGetter.getMethod();
        return (idGetterMethod == null || proxyInterface == null) ? null : ReflectHelper.getMethod(proxyInterface, idGetterMethod);
    }
}
