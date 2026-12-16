// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.event;

import net.william278.husksync.libraries.annotations.NotNull;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public abstract class BukkitEvent extends org.bukkit.event.Event implements Event
{
    private static final HandlerList HANDLER_LIST;
    
    protected BukkitEvent() {
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return BukkitEvent.HANDLER_LIST;
    }
    
    public static HandlerList getHandlerList() {
        return BukkitEvent.HANDLER_LIST;
    }
    
    static {
        HANDLER_LIST = new HandlerList();
    }
}
