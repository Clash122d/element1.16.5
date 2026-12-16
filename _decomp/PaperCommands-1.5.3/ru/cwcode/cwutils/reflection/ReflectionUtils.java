// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.reflection;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.HashSet;
import java.util.function.Predicate;
import java.util.Set;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class ReflectionUtils
{
    public static <T> T getNewInstance(final Class<T> type, final Object... parameters) {
        try {
            final Class<?>[] classes = new Class[parameters.length];
            for (int i = 0; i < parameters.length; ++i) {
                classes[i] = parameters[i].getClass();
            }
            final Constructor<T> constructor = type.getDeclaredConstructor(classes);
            constructor.setAccessible(true);
            return constructor.newInstance(parameters);
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static <T> T getFieldValue(final Object object, final String fieldName, final Class<T> fieldType) {
        try {
            final Field field = object.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            return fieldType.cast(field.get(object));
        }
        catch (final NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static Set<Class<?>> getClasses(final File jarFile, final String packageName) {
        return getClasses(jarFile, packageName, name -> true);
    }
    
    public static Set<Class<?>> getClasses(final File jarFile, final String packageName, final Predicate<String> filter) {
        final Set<Class<?>> classes = new HashSet<Class<?>>();
        try {
            final JarFile file = new JarFile(jarFile);
            final Enumeration<JarEntry> entry = file.entries();
            while (entry.hasMoreElements()) {
                final JarEntry jarEntry = entry.nextElement();
                final String name = jarEntry.getName().replace("/", ".");
                if (name.startsWith(packageName) && name.endsWith(".class") && filter.test(name)) {
                    classes.add(Class.forName(name.substring(0, name.length() - 6)));
                }
            }
            file.close();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return classes;
    }
    
    public static Set<String> findMatchingResources(final File jarFile, final Predicate<String> filter) {
        final Set<String> resources = new HashSet<String>();
        try {
            final JarFile file = new JarFile(jarFile);
            final Enumeration<JarEntry> entry = file.entries();
            while (entry.hasMoreElements()) {
                final JarEntry jarEntry = entry.nextElement();
                final String name = jarEntry.getName();
                if (!name.endsWith(".class") && filter.test(name)) {
                    resources.add(name);
                }
            }
            file.close();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return resources;
    }
    
    public static boolean tryToInvokeStaticMethod(final Class<?> classInfo, final String methodName) {
        try {
            final Method load = classInfo.getDeclaredMethod(methodName, (Class<?>[])new Class[0]);
            if (!Modifier.isStatic(load.getModifiers()) || load.getParameterCount() != 0) {
                return false;
            }
            load.invoke(null, new Object[0]);
        }
        catch (final NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
            return false;
        }
        return true;
    }
}
