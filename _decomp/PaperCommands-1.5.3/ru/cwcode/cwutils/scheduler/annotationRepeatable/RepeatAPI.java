// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.scheduler.annotationRepeatable;

import java.lang.reflect.Modifier;
import ru.cwcode.cwutils.scheduler.Tasks;
import java.lang.reflect.Method;
import java.util.Iterator;
import ru.cwcode.cwutils.reflection.ReflectionUtils;
import java.util.ArrayList;
import java.io.File;
import java.util.List;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.HashMap;

@Deprecated
public class RepeatAPI
{
    static HashMap<JavaPlugin, List<Integer>> tasks;
    
    public static void init(final JavaPlugin plugin, final File file) {
        RepeatAPI.tasks.put(plugin, new ArrayList<Integer>());
        final String packageName = plugin.getClass().getPackage().getName();
        int i = 0;
        int registered = 0;
        final long start = System.currentTimeMillis();
        try {
            for (final Class<?> clazz : ReflectionUtils.getClasses(file, packageName)) {
                ++i;
                registered += handle(clazz, plugin);
            }
            plugin.getLogger().info("Scanned " + i + " classes, took " + (System.currentTimeMillis() - start) + "ms, registered " + registered + " tasks");
        }
        catch (final ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
    
    public static void registerRepeatable(final JavaPlugin plugin, final Method method, final Repeat annotation) {
        RepeatAPI.tasks.computeIfAbsent(plugin, x -> new ArrayList());
        final int id = new RepeatEntry(method, annotation).schedule(plugin);
        RepeatAPI.tasks.get(plugin).add(id);
    }
    
    public static void unregisterAll(final JavaPlugin plugin) {
        if (!RepeatAPI.tasks.containsKey(plugin)) {
            return;
        }
        for (final Integer id : RepeatAPI.tasks.get(plugin)) {
            Tasks.cancelTask(id);
        }
    }
    
    private static int handle(final Class<?> classInfo, final JavaPlugin plugin) throws ClassNotFoundException {
        int registered = 0;
        final Method[] declaredMethods = classInfo.getDeclaredMethods();
        for (int length = declaredMethods.length, i = 0; i < length; ++i) {
            final Method method = declaredMethods[i];
            if (Modifier.isStatic(method.getModifiers()) && method.getParameterCount() == 0) {
                final Repeat annotation = method.getAnnotation(Repeat.class);
                if (annotation != null) {
                    plugin.getLogger().info("Registered task " + classInfo.getName() + "." + method.getName() + "()");
                    registerRepeatable(plugin, method, annotation);
                    ++registered;
                }
            }
        }
        return registered;
    }
    
    static {
        RepeatAPI.tasks = new HashMap<JavaPlugin, List<Integer>>();
    }
}
