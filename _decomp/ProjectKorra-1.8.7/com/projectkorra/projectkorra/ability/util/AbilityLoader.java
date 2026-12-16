// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.ability.util;

import java.lang.reflect.Constructor;
import org.bukkit.event.Event;
import com.projectkorra.projectkorra.event.AbilityLoadEvent;
import sun.reflect.ReflectionFactory;
import com.projectkorra.projectkorra.ability.FakeAbility;
import java.lang.reflect.Modifier;
import java.util.jar.JarEntry;
import java.util.ArrayList;
import java.util.List;
import java.util.Enumeration;
import java.io.IOException;
import java.io.File;
import java.net.URLDecoder;
import java.net.URL;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.jar.JarFile;
import org.bukkit.plugin.Plugin;

public class AbilityLoader<T>
{
    private final Plugin plugin;
    private final ClassLoader loader;
    private final String path;
    private JarFile jar;
    
    public AbilityLoader(final JavaPlugin plugin, final String packageBase) {
        this.plugin = (Plugin)plugin;
        this.loader = plugin.getClass().getClassLoader();
        this.path = packageBase.replace('.', '/');
        if (plugin == null || this.loader == null) {
            ProjectKorra.log.severe("Could not find classloader! Will not load abilities from " + packageBase);
            return;
        }
        try {
            final Enumeration<URL> resources = this.loader.getResources(this.path);
            String jarloc = resources.nextElement().getPath();
            jarloc = jarloc.substring(5, jarloc.length() - this.path.length() - 2);
            final String s = URLDecoder.decode(jarloc, "UTF-8");
            this.jar = new JarFile(new File(s));
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public List<T> load(final Class<?> classType, final Class<?> parentClass) {
        final ArrayList<T> loadables = new ArrayList<T>();
        if (this.loader == null || this.jar == null) {
            return loadables;
        }
        final Enumeration<JarEntry> entries = this.jar.entries();
        while (entries.hasMoreElements()) {
            final JarEntry entry = entries.nextElement();
            if (entry.getName().endsWith(".class")) {
                if (entry.getName().contains("$")) {
                    continue;
                }
                final String className = entry.getName().replace('/', '.').substring(0, entry.getName().length() - 6);
                if (!className.startsWith(this.path.replace('/', '.'))) {
                    continue;
                }
                Class<?> clazz = null;
                try {
                    clazz = Class.forName(className, true, this.loader);
                    if (!classType.isAssignableFrom(clazz) || clazz.isInterface() || Modifier.isAbstract(clazz.getModifiers())) {
                        continue;
                    }
                    if (clazz.equals(FakeAbility.class)) {
                        continue;
                    }
                    final ReflectionFactory rf = ReflectionFactory.getReflectionFactory();
                    final Constructor<?> objDef = parentClass.getDeclaredConstructor((Class<?>[])new Class[0]);
                    final Constructor<?> intConstr = rf.newConstructorForSerialization(clazz, objDef);
                    final T loadable = (T)clazz.cast(intConstr.newInstance(new Object[0]));
                    if (loadable == null) {
                        continue;
                    }
                    loadables.add(loadable);
                    final AbilityLoadEvent<T> event = new AbilityLoadEvent<T>(this.plugin, loadable, this.jar);
                    this.plugin.getServer().getPluginManager().callEvent((Event)event);
                }
                catch (final Exception | Error e) {}
            }
        }
        return loadables;
    }
}
