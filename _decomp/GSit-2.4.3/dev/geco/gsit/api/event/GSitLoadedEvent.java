// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.api.event;

import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import dev.geco.gsit.GSitMain;
import org.bukkit.event.server.PluginEvent;

public class GSitLoadedEvent extends PluginEvent
{
    private final GSitMain gSitMain;
    private static final HandlerList handlers;
    
    public GSitLoadedEvent(@NotNull final GSitMain gSitMain) {
        super((Plugin)gSitMain);
        this.gSitMain = gSitMain;
    }
    
    @NotNull
    public GSitMain getPlugin() {
        return this.gSitMain;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return GSitLoadedEvent.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return GSitLoadedEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
