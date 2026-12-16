// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.Events;

import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class ItemsAdderPackCompressedEvent extends Event
{
    private static final HandlerList HANDLERS_LIST;
    
    public ItemsAdderPackCompressedEvent() {
        super(true);
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return ItemsAdderPackCompressedEvent.HANDLERS_LIST;
    }
    
    public static HandlerList getHandlerList() {
        return ItemsAdderPackCompressedEvent.HANDLERS_LIST;
    }
    
    static {
        HANDLERS_LIST = new HandlerList();
    }
}
