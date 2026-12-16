// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.bukkit.util;

import com.google.common.base.Strings;
import java.util.Locale;
import java.util.Iterator;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.Bukkit;
import java.util.HashMap;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.List;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import org.bukkit.plugin.Plugin;
import java.lang.reflect.Method;

public class ClassSourceValidator
{
    private static final String SEPARATOR_LINE;
    private static final Method loadClass;
    private static Class<?> pluginClassLoaderClass;
    private final Plugin plugin;
    @Nullable
    private final ClassLoader expectedClassLoader;
    
    public ClassSourceValidator(final Plugin plugin) {
        Preconditions.checkNotNull((Object)plugin, (Object)"plugin");
        this.plugin = plugin;
        this.expectedClassLoader = plugin.getClass().getClassLoader();
        if (ClassSourceValidator.loadClass == null) {
            plugin.getLogger().info("Bukkit PluginClassLoader seems to have changed. Class source validation will be skipped.");
        }
    }
    
    public Map<Class<?>, Plugin> findMismatches(final List<Class<?>> classes) {
        Preconditions.checkNotNull((Object)classes, (Object)"classes");
        if (this.expectedClassLoader == null || ClassSourceValidator.loadClass == null) {
            return (Map<Class<?>, Plugin>)ImmutableMap.of();
        }
        final Map<Class<?>, Plugin> mismatches = new HashMap<Class<?>, Plugin>();
        for (final Plugin target : Bukkit.getPluginManager().getPlugins()) {
            if (target != this.plugin) {
                final ClassLoader targetLoader = target.getClass().getClassLoader();
                if (ClassSourceValidator.pluginClassLoaderClass.isAssignableFrom(targetLoader.getClass())) {
                    for (final Class<?> testClass : classes) {
                        Class<?> targetClass;
                        try {
                            targetClass = (Class)ClassSourceValidator.loadClass.invoke(targetLoader, testClass.getName(), false, false, false);
                        }
                        catch (final IllegalAccessException | InvocationTargetException ignored) {
                            continue;
                        }
                        if (targetClass.getClassLoader() != this.expectedClassLoader) {
                            mismatches.putIfAbsent(testClass, (targetClass.getClassLoader() == targetLoader) ? target : null);
                        }
                    }
                }
            }
        }
        return mismatches;
    }
    
    public void reportMismatches(final List<Class<?>> classes) {
        if (Boolean.getBoolean("enginehub.disable.class.source.validation")) {
            return;
        }
        final Map<Class<?>, Plugin> mismatches = this.findMismatches(classes);
        if (mismatches.isEmpty()) {
            return;
        }
        final StringBuilder builder = new StringBuilder("\n");
        builder.append(ClassSourceValidator.SEPARATOR_LINE).append("\n");
        builder.append("** /!\\    SEVERE WARNING    /!\\\n");
        builder.append("** \n");
        builder.append("** A plugin developer has included a portion of \n");
        builder.append("** ").append(this.plugin.getName()).append(" into their own plugin, so rather than using\n");
        builder.append("** the version of ").append(this.plugin.getName()).append(" that you downloaded, you\n");
        builder.append("** will be using a broken mix of old ").append(this.plugin.getName()).append(" (that came\n");
        builder.append("** with the plugin) and your downloaded version. THIS MAY\n");
        builder.append("** SEVERELY BREAK ").append(this.plugin.getName().toUpperCase(Locale.ROOT)).append(" AND ALL OF ITS FEATURES.\n");
        builder.append("**\n");
        builder.append("** This may have happened because the developer is using\n");
        builder.append("** the ").append(this.plugin.getName()).append(" API and thinks that including\n");
        builder.append("** ").append(this.plugin.getName()).append(" is necessary. However, it is not!\n");
        builder.append("**\n");
        builder.append("** Here are some files that have been overridden:\n");
        builder.append("** \n");
        for (final Map.Entry<Class<?>, Plugin> entry : mismatches.entrySet()) {
            final Plugin badPlugin = entry.getValue();
            final String url = (badPlugin == null) ? "(unknown)" : (badPlugin.getName() + " (" + badPlugin.getClass().getProtectionDomain().getCodeSource().getLocation());
            builder.append("** '").append(entry.getKey().getSimpleName()).append("' came from '").append(url).append("'\n");
        }
        builder.append("**\n");
        builder.append("** Please report this to the plugins' developers.\n");
        builder.append(ClassSourceValidator.SEPARATOR_LINE).append("\n");
        this.plugin.getLogger().severe(builder.toString());
    }
    
    static {
        SEPARATOR_LINE = Strings.repeat("*", 46);
        Method tmp;
        try {
            ClassSourceValidator.pluginClassLoaderClass = Class.forName("org.bukkit.plugin.java.PluginClassLoader", false, Bukkit.class.getClassLoader());
            tmp = ClassSourceValidator.pluginClassLoaderClass.getDeclaredMethod("loadClass0", String.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE);
            tmp.setAccessible(true);
        }
        catch (final NoSuchMethodException | ClassNotFoundException e) {
            tmp = null;
        }
        loadClass = tmp;
    }
}
