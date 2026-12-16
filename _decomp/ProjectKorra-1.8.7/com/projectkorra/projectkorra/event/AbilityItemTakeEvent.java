// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import org.bukkit.inventory.ItemStack;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class AbilityItemTakeEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final Player player;
    private final CoreAbility skill;
    private final ItemStack itemStack;
    private boolean cancelled;
    
    public static HandlerList getHandlerList() {
        return AbilityItemTakeEvent.handlers;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return AbilityItemTakeEvent.handlers;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public CoreAbility getSkill() {
        return this.skill;
    }
    
    @Generated
    public ItemStack getItemStack() {
        return this.itemStack;
    }
    
    @Generated
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    @Generated
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    @Generated
    public AbilityItemTakeEvent(final Player player, final CoreAbility skill, final ItemStack itemStack) {
        this.cancelled = false;
        this.player = player;
        this.skill = skill;
        this.itemStack = itemStack;
    }
    
    static {
        handlers = new HandlerList();
    }
}
