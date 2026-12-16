// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.utils;

import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.ArrayList;
import java.util.List;
import java.lang.reflect.Method;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.io.File;
import java.util.jar.JarFile;
import org.bukkit.plugin.java.JavaPlugin;

public final class ClassUtils
{
    private static JarFile getJar(final JavaPlugin instance) {
        try {
            final Method method = JavaPlugin.class.getDeclaredMethod("getFile", (Class<?>[])new Class[0]);
            method.setAccessible(true);
            final File file = (File)method.invoke(instance, new Object[0]);
            return new JarFile(file);
        }
        catch (final NoSuchMethodException | IllegalAccessException | InvocationTargetException | IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static <T> List<Class<T>> getClassesOf(final JavaPlugin instance, String basePackage, final Class<T> type) {
        final JarFile jar = getJar(instance);
        if (jar == null) {
            return new ArrayList<Class<T>>();
        }
        basePackage = basePackage.replace('.', '/') + "/";
        final List<Class<T>> classes = new ArrayList<Class<T>>();
        try {
            final Enumeration<JarEntry> jarEntry = jar.entries();
            while (jarEntry.hasMoreElements()) {
                final String name = jarEntry.nextElement().getName();
                if (name.startsWith(basePackage) && name.endsWith(".class")) {
                    final String className = name.replace("/", ".").substring(0, name.length() - 6);
                    Class<?> clazz = null;
                    try {
                        clazz = Class.forName(className, true, instance.getClass().getClassLoader());
                    }
                    catch (final ExceptionInInitializerError | ClassNotFoundException e) {
                        e.printStackTrace();
                    }
                    if (clazz == null) {
                        continue;
                    }
                    if (!type.isAssignableFrom(clazz)) {
                        continue;
                    }
                    classes.add((Class<T>)clazz);
                }
            }
        }
        finally {
            try {
                jar.close();
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
        }
        return classes;
    }
    
    public static boolean checkClass(final String clazz) {
        try {
            Class.forName(clazz);
            return true;
        }
        catch (final ClassNotFoundException e) {
            return false;
        }
    }
}
