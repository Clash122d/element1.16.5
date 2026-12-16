// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import java.lang.reflect.Field;
import java.lang.invoke.MethodHandles;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.HashMap;
import org.bukkit.Bukkit;
import java.util.logging.Level;
import net.ess3.provider.providers.BaseLoggerProvider;
import net.ess3.provider.providers.PaperLoggerProvider;
import net.ess3.nms.refl.ReflUtil;
import java.util.logging.Logger;
import org.bukkit.plugin.Plugin;
import java.lang.invoke.MethodHandle;
import net.ess3.provider.LoggerProvider;
import java.util.Map;

public final class EssentialsLogger
{
    private static final Map<String, LoggerProvider> loggerProviders;
    private static final MethodHandle loggerFieldHandle;
    
    private EssentialsLogger() {
    }
    
    public static LoggerProvider getLoggerProvider(final Plugin plugin) {
        if (EssentialsLogger.loggerProviders.containsKey(plugin.getName())) {
            return EssentialsLogger.loggerProviders.get(plugin.getName());
        }
        final Logger parentLogger = Logger.getLogger(plugin.getName());
        LoggerProvider provider;
        if (ReflUtil.getClassCached("io.papermc.paper.adventure.providers.ComponentLoggerProviderImpl") != null) {
            provider = new PaperLoggerProvider(plugin);
            provider.setParent(parentLogger);
        }
        else {
            provider = new BaseLoggerProvider(plugin, parentLogger);
            provider.setParent(parentLogger);
        }
        EssentialsLogger.loggerProviders.put(plugin.getName(), provider);
        return provider;
    }
    
    public static void updatePluginLogger(final Plugin plugin) {
        final LoggerProvider provider = getLoggerProvider(plugin);
        try {
            EssentialsLogger.loggerFieldHandle.invoke(plugin, provider);
        }
        catch (final Throwable e) {
            provider.log(Level.SEVERE, "Failed to update " + plugin.getName() + " logger", e);
        }
    }
    
    public static LoggerProvider getLoggerProvider(final String pluginName) {
        if (EssentialsLogger.loggerProviders.containsKey(pluginName)) {
            return EssentialsLogger.loggerProviders.get(pluginName);
        }
        final Plugin plugin = Bukkit.getPluginManager().getPlugin(pluginName);
        if (plugin == null) {
            throw new IllegalArgumentException("Plugin not found: " + pluginName);
        }
        return getLoggerProvider(plugin);
    }
    
    static {
        loggerProviders = new HashMap<String, LoggerProvider>();
        try {
            final Field loggerField = ReflUtil.getFieldCached(JavaPlugin.class, "logger");
            loggerFieldHandle = MethodHandles.lookup().unreflectSetter(loggerField);
        }
        catch (final Throwable t) {
            throw new RuntimeException("Failed to get logger field handle", t);
        }
    }
}
