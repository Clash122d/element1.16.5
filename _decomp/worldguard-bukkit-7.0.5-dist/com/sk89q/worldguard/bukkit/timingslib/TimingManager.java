// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.timingslib;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.plugin.Plugin;

public class TimingManager
{
    private static TimingType timingProvider;
    private static final Object LOCK;
    private final Plugin plugin;
    private final Map<String, MCTiming> timingCache;
    
    private TimingManager(final Plugin plugin) {
        this.timingCache = new HashMap<String, MCTiming>(0);
        this.plugin = plugin;
    }
    
    public static TimingManager of(final Plugin plugin) {
        return new TimingManager(plugin);
    }
    
    public MCTiming ofStart(final String name) {
        return this.ofStart(name, null);
    }
    
    public MCTiming ofStart(final String name, final MCTiming parent) {
        return this.of(name, parent).startTiming();
    }
    
    public MCTiming of(final String name) {
        return this.of(name, null);
    }
    
    public MCTiming of(final String name, final MCTiming parent) {
        if (TimingManager.timingProvider == null) {
            synchronized (TimingManager.LOCK) {
                if (TimingManager.timingProvider == null) {
                    try {
                        final Class<?> clazz = Class.forName("co.aikar.timings.Timing");
                        final Method startTiming = clazz.getMethod("startTiming", (Class<?>[])new Class[0]);
                        if (startTiming.getReturnType() != clazz) {
                            TimingManager.timingProvider = TimingType.MINECRAFT_18;
                        }
                        else {
                            TimingManager.timingProvider = TimingType.MINECRAFT;
                        }
                    }
                    catch (final ClassNotFoundException | NoSuchMethodException ignored1) {
                        try {
                            Class.forName("org.spigotmc.CustomTimingsHandler");
                            TimingManager.timingProvider = TimingType.SPIGOT;
                        }
                        catch (final ClassNotFoundException ignored2) {
                            TimingManager.timingProvider = TimingType.EMPTY;
                        }
                    }
                }
            }
        }
        if (TimingManager.timingProvider.useCache()) {
            MCTiming timing;
            synchronized (this.timingCache) {
                final String lowerKey = name.toLowerCase();
                timing = this.timingCache.get(lowerKey);
                if (timing == null) {
                    timing = TimingManager.timingProvider.newTiming(this.plugin, name, parent);
                    this.timingCache.put(lowerKey, timing);
                }
            }
            return timing;
        }
        return TimingManager.timingProvider.newTiming(this.plugin, name, parent);
    }
    
    static {
        LOCK = new Object();
    }
}
