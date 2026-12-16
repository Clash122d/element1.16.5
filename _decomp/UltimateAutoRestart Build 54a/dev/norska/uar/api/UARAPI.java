// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.api;

import org.bukkit.plugin.Plugin;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;
import dev.norska.uar.UltimateAutoRestart;

public class UARAPI
{
    public static int getInterval(final UltimateAutoRestart instance) {
        return instance.getRestartInSeconds();
    }
    
    public static void setInterval(final UltimateAutoRestart instance, final int seconds) {
        new BukkitRunnable() {
            public void run() {
                try {
                    final UARIntervalChangeEvent event1 = new UARIntervalChangeEvent(seconds);
                    Bukkit.getPluginManager().callEvent((Event)event1);
                    instance.setRestartInSeconds(event1.getInterval());
                }
                catch (final Exception ex) {
                    ex.printStackTrace();
                }
            }
        }.runTaskLater((Plugin)instance, 1L);
    }
}
