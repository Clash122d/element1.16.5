// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.scheduler;

import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import org.bukkit.plugin.IllegalPluginAccessException;
import eu.decentsoftware.holograms.api.utils.DExecutor;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import eu.decentsoftware.holograms.api.DecentHolograms;

public class S
{
    private static final DecentHolograms DECENT_HOLOGRAMS;
    
    public static void stopTask(final int id) {
        Bukkit.getScheduler().cancelTask(id);
    }
    
    public static void sync(final Runnable runnable) {
        Bukkit.getScheduler().runTask((Plugin)S.DECENT_HOLOGRAMS.getPlugin(), runnable);
    }
    
    public static BukkitTask sync(final Runnable runnable, final long delay) {
        return Bukkit.getScheduler().runTaskLater((Plugin)S.DECENT_HOLOGRAMS.getPlugin(), runnable, delay);
    }
    
    public static BukkitTask syncTask(final Runnable runnable, final long interval) {
        return Bukkit.getScheduler().runTaskTimer((Plugin)S.DECENT_HOLOGRAMS.getPlugin(), runnable, 0L, interval);
    }
    
    public static void async(final Runnable runnable) {
        try {
            Bukkit.getScheduler().runTaskAsynchronously((Plugin)S.DECENT_HOLOGRAMS.getPlugin(), runnable);
        }
        catch (final IllegalPluginAccessException e) {
            DExecutor.execute(runnable);
        }
    }
    
    public static void async(final Runnable runnable, final long delay) {
        try {
            Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)S.DECENT_HOLOGRAMS.getPlugin(), runnable, delay);
        }
        catch (final IllegalPluginAccessException e) {
            DExecutor.execute(runnable);
        }
    }
    
    public static BukkitTask asyncTask(final Runnable runnable, final long interval) {
        return Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)S.DECENT_HOLOGRAMS.getPlugin(), runnable, 0L, interval);
    }
    
    public static BukkitTask asyncTask(final Runnable runnable, final long interval, final long delay) {
        return Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)S.DECENT_HOLOGRAMS.getPlugin(), runnable, delay, interval);
    }
    
    static {
        DECENT_HOLOGRAMS = DecentHologramsAPI.get();
    }
}
