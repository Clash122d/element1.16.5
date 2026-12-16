// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.bukkit;

import org.bukkit.event.HandlerList;
import org.bukkit.event.EventHandler;
import com.destroystokyo.paper.event.server.ServerTickStartEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import me.lucko.spark.common.tick.TickHook;
import me.lucko.spark.common.tick.AbstractTickHook;

public class PaperTickHook extends AbstractTickHook implements TickHook, Listener
{
    private final Plugin plugin;
    
    public PaperTickHook(final Plugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onServerTickEvent(final ServerTickStartEvent e) {
        this.onTick();
    }
    
    @Override
    public void start() {
        this.plugin.getServer().getPluginManager().registerEvents((Listener)this, this.plugin);
    }
    
    @Override
    public void close() {
        HandlerList.unregisterAll((Listener)this);
    }
}
