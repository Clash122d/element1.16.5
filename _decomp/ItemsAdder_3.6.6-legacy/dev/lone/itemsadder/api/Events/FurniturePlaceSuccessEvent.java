// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.Events;

import dev.lone.itemsadder.api.CustomFurniture;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ia.m.bA;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;

public class FurniturePlaceSuccessEvent extends FurnitureEvent
{
    private static final HandlerList HANDLERS_LIST;
    
    public FurniturePlaceSuccessEvent(final Player player, final Entity entity, final bA ba) {
        super(player, entity, ba);
    }
    
    @Nullable
    @Override
    public String getNamespacedID() {
        return this.internal.nY.uz;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return FurniturePlaceSuccessEvent.HANDLERS_LIST;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return FurniturePlaceSuccessEvent.HANDLERS_LIST;
    }
    
    static {
        HANDLERS_LIST = new HandlerList();
    }
}
