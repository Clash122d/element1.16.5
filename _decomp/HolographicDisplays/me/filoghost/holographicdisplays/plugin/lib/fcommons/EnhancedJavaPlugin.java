// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class EnhancedJavaPlugin extends JavaPlugin
{
    public final void registerListener(final Listener listener) {
        Bukkit.getPluginManager().registerEvents(listener, (Plugin)this);
    }
}
