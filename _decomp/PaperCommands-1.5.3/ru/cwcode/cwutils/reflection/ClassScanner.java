// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.reflection;

import java.util.function.Consumer;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.List;
import java.io.File;

public class ClassScanner
{
    File jar;
    List<ClassApplier> classAppliers;
    List<MethodApplier> methodAppliers;
    List<FieldApplier> fieldAppliers;
    Predicate<String> filter;
    
    public ClassScanner(final File jar) {
        this.classAppliers = new ArrayList<ClassApplier>();
        this.methodAppliers = new ArrayList<MethodApplier>();
        this.fieldAppliers = new ArrayList<FieldApplier>();
        this.filter = (filter -> true);
        this.jar = jar;
    }
    
    public ClassScanner apply(final ClassApplier applier) {
        this.classAppliers.add(applier);
        return this;
    }
    
    public ClassScanner apply(final MethodApplier applier) {
        this.methodAppliers.add(applier);
        return this;
    }
    
    public ClassScanner apply(final FieldApplier applier) {
        this.fieldAppliers.add(applier);
        return this;
    }
    
    public ClassScanner classFilter(final Predicate<String> filter) {
        this.filter = filter;
        return this;
    }
    
    public void scan(final JavaPlugin plugin) {
        if (this.classAppliers.isEmpty() && this.methodAppliers.isEmpty() && this.fieldAppliers.isEmpty()) {
            return;
        }
        final String packageName = plugin.getClass().getPackage().getName();
        int i = 0;
        final long start = System.currentTimeMillis();
        try {
            for (final Class<?> clazz : ReflectionUtils.getClasses(this.jar, packageName, this.filter)) {
                ++i;
                this.handle(clazz);
            }
            plugin.getLogger().info("Scanned " + i + " classes, took " + (System.currentTimeMillis() - start) + "ms");
        }
        catch (final ClassNotFoundException e) {
            e.printStackTrace();
        }
        this.classAppliers.clear();
        this.methodAppliers.clear();
        this.fieldAppliers.clear();
    }
    
    private void handle(final Class<?> classInfo) throws ClassNotFoundException {
        for (final ClassApplier classApplier : this.classAppliers) {
            if (classApplier.predicate.test(classInfo)) {
                classApplier.consumer.accept(classInfo);
            }
        }
        for (final Method method : classInfo.getDeclaredMethods()) {
            for (final MethodApplier x : this.methodAppliers) {
                if (x.predicate.test(method)) {
                    x.consumer.accept(method);
                }
            }
        }
        for (final Field field : classInfo.getDeclaredFields()) {
            for (final FieldApplier x2 : this.fieldAppliers) {
                if (x2.predicate.test(field)) {
                    x2.consumer.accept(field);
                }
            }
        }
    }
    
    public static class ClassApplier
    {
        private final Predicate<Class<?>> predicate;
        private final Consumer<Class<?>> consumer;
        
        public ClassApplier(final Predicate<Class<?>> predicate, final Consumer<Class<?>> consumer) {
            this.predicate = predicate;
            this.consumer = consumer;
        }
    }
    
    public static class MethodApplier
    {
        private final Predicate<Method> predicate;
        private final Consumer<Method> consumer;
        
        public MethodApplier(final Predicate<Method> predicate, final Consumer<Method> consumer) {
            this.predicate = predicate;
            this.consumer = consumer;
        }
    }
    
    public static class FieldApplier
    {
        private final Predicate<Field> predicate;
        private final Consumer<Field> consumer;
        
        public FieldApplier(final Predicate<Field> predicate, final Consumer<Field> consumer) {
            this.predicate = predicate;
            this.consumer = consumer;
        }
    }
}
