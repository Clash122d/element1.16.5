// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.Events;

import dev.lone.itemsadder.api.CustomFurniture;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import ia.m.bA;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;

public class FurnitureInteractEvent extends FurnitureEvent implements Cancellable
{
    private static final HandlerList HANDLERS_LIST;
    private boolean isCancelled;
    
    public FurnitureInteractEvent(final Player player, final Entity entity, final bA ba) {
        super(player, entity, ba);
        this.isCancelled = false;
    }
    
    public boolean isCancelled() {
        return this.isCancelled;
    }
    
    public void setCancelled(final boolean isCancelled) {
        this.isCancelled = isCancelled;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return FurnitureInteractEvent.HANDLERS_LIST;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return FurnitureInteractEvent.HANDLERS_LIST;
    }
    
    static {
        HANDLERS_LIST = new HandlerList();
    }
}
