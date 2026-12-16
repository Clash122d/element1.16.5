// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.Events;

import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class ItemsAdderLoadDataEvent extends Event
{
    private static final HandlerList HANDLERS_LIST;
    private ItemsAdderLoadDataEvent$Cause cause;
    
    public ItemsAdderLoadDataEvent(final boolean b) {
        this.cause = (b ? ItemsAdderLoadDataEvent$Cause.RELOAD : ItemsAdderLoadDataEvent$Cause.FIRST_LOAD);
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return ItemsAdderLoadDataEvent.HANDLERS_LIST;
    }
    
    public static HandlerList getHandlerList() {
        return ItemsAdderLoadDataEvent.HANDLERS_LIST;
    }
    
    public ItemsAdderLoadDataEvent$Cause getCause() {
        return this.cause;
    }
    
    static {
        HANDLERS_LIST = new HandlerList();
    }
}
