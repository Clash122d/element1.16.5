// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.utils;

import java.util.stream.Stream;
import java.lang.annotation.Inherited;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.Collections;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Predicate;
import java.io.File;

public class ReflectionUtils
{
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
    
    public static List<Field> getFields(Class<?> clazz) {
        if (clazz == null) {
            return Collections.emptyList();
        }
        final List<Field> fields = new ArrayList<Field>();
        while (clazz != Object.class && clazz != null) {
            fields.addAll(Arrays.asList(clazz.getDeclaredFields()));
            clazz = clazz.getSuperclass();
        }
        return fields;
    }
    
    public static Set<Annotation> getAnnotations(final Class<?> clazz) {
        final Set<Annotation> annotations = new HashSet<Annotation>(Arrays.asList(clazz.getAnnotations()));
        int size;
        do {
            size = annotations.size();
            final List<Annotation> inherited = annotations.stream().flatMap(x -> Arrays.stream(x.annotationType().getAnnotations())).filter(x -> x.annotationType().isAnnotationPresent(Inherited.class)).filter(x -> !x.annotationType().getName().startsWith("java.")).toList();
            annotations.addAll(inherited);
        } while (size != annotations.size());
        return annotations;
    }
}
