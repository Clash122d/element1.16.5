// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.Events;

import org.jetbrains.annotations.Nullable;
import dev.lone.itemsadder.api.CustomFurniture;
import org.bukkit.entity.Player;
import ia.m.bA;
import org.bukkit.entity.Entity;
import org.bukkit.event.player.PlayerEvent;

abstract class FurnitureEvent extends PlayerEvent
{
    final Entity bukkitEntity;
    final bA internal;
    
    public FurnitureEvent(final Player player, final Entity bukkitEntity, final bA internal) {
        super(player);
        this.bukkitEntity = bukkitEntity;
        this.internal = internal;
    }
    
    @Nullable
    public CustomFurniture getFurniture() {
        return CustomFurniture.byAlreadySpawned(this.bukkitEntity);
    }
    
    @Nullable
    public String getNamespacedID() {
        if (this.internal == null) {
            return null;
        }
        return this.internal.nY.uz;
    }
    
    public Entity getBukkitEntity() {
        return this.bukkitEntity;
    }
}
