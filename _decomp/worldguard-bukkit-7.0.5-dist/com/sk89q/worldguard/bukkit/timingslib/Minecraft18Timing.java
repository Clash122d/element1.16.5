// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.timingslib;

import org.bukkit.Bukkit;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.plugin.Plugin;
import java.lang.reflect.Method;

class Minecraft18Timing extends MCTiming
{
    private final Object timing;
    private static Method startTiming;
    private static Method stopTiming;
    private static Method of;
    
    Minecraft18Timing(final Plugin plugin, final String name, final MCTiming parent) throws InvocationTargetException, IllegalAccessException {
        this.timing = Minecraft18Timing.of.invoke(null, plugin, name, (parent instanceof Minecraft18Timing) ? ((Minecraft18Timing)parent).timing : null);
    }
    
    @Override
    public MCTiming startTiming() {
        try {
            if (Minecraft18Timing.startTiming != null) {
                Minecraft18Timing.startTiming.invoke(this.timing, new Object[0]);
            }
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {}
        return this;
    }
    
    @Override
    public void stopTiming() {
        try {
            if (Minecraft18Timing.stopTiming != null) {
                Minecraft18Timing.stopTiming.invoke(this.timing, new Object[0]);
            }
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {}
    }
    
    static {
        try {
            final Class<?> timing = Class.forName("co.aikar.timings.Timing");
            final Class<?> timings = Class.forName("co.aikar.timings.Timings");
            Minecraft18Timing.startTiming = timing.getDeclaredMethod("startTimingIfSync", (Class<?>[])new Class[0]);
            Minecraft18Timing.stopTiming = timing.getDeclaredMethod("stopTimingIfSync", (Class<?>[])new Class[0]);
            Minecraft18Timing.of = timings.getDeclaredMethod("of", Plugin.class, String.class, timing);
        }
        catch (final ClassNotFoundException | NoSuchMethodException e) {
            e.printStackTrace();
            Bukkit.getLogger().severe("Timings18 failed to initialize correctly. Stuff's going to be broken.");
        }
    }
}
