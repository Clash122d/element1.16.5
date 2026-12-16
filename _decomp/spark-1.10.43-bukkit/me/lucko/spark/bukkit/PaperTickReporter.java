// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.bukkit;

import org.bukkit.event.HandlerList;
import org.bukkit.event.EventHandler;
import com.destroystokyo.paper.event.server.ServerTickEndEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import me.lucko.spark.common.tick.TickReporter;
import me.lucko.spark.common.tick.AbstractTickReporter;

public class PaperTickReporter extends AbstractTickReporter implements TickReporter, Listener
{
    private final Plugin plugin;
    
    public PaperTickReporter(final Plugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onServerTickEvent(final ServerTickEndEvent e) {
        this.onTick(e.getTickDuration());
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
