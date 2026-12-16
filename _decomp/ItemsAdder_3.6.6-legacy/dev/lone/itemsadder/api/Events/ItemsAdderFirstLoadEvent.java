// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.Events;

import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class ItemsAdderFirstLoadEvent extends Event
{
    private String message;
    private static final HandlerList HANDLERS_LIST;
    
    @NotNull
    public HandlerList getHandlers() {
        return ItemsAdderFirstLoadEvent.HANDLERS_LIST;
    }
    
    public static HandlerList getHandlerList() {
        return ItemsAdderFirstLoadEvent.HANDLERS_LIST;
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public void setMessage(final String message) {
        this.message = message;
    }
    
    static {
        HANDLERS_LIST = new HandlerList();
    }
}
