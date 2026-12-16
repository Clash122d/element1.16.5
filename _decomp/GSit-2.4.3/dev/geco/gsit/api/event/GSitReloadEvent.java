// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.api.event;

import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import dev.geco.gsit.GSitMain;
import org.bukkit.event.Cancellable;
import org.bukkit.event.server.PluginEvent;

public class GSitReloadEvent extends PluginEvent implements Cancellable
{
    private final GSitMain gSitMain;
    private boolean cancel;
    private static final HandlerList handlers;
    
    public GSitReloadEvent(@NotNull final GSitMain gSitMain) {
        super((Plugin)gSitMain);
        this.cancel = false;
        this.gSitMain = gSitMain;
    }
    
    @NotNull
    public GSitMain getPlugin() {
        return this.gSitMain;
    }
    
    public boolean isCancelled() {
        return this.cancel;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancel = cancelled;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return GSitReloadEvent.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return GSitReloadEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
