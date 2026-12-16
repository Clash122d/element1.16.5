// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class BindChangeEvent extends Event
{
    private static final HandlerList handlers;
    private final Player player;
    private final String ability;
    private final int slot;
    private final boolean isBinding;
    private final boolean isMultiAbility;
    private boolean cancelled;
    
    public BindChangeEvent(final Player player, final String ability, final int slot, final boolean isBinding) {
        this.player = player;
        this.ability = ability;
        this.slot = slot;
        this.isBinding = isBinding;
        this.cancelled = false;
        this.isMultiAbility = false;
    }
    
    public BindChangeEvent(final Player player, final String ability, final boolean isBinding) {
        this.player = player;
        this.ability = ability;
        this.slot = -1;
        this.isBinding = isBinding;
        this.cancelled = false;
        this.isMultiAbility = true;
    }
    
    public static HandlerList getHandlerList() {
        return BindChangeEvent.handlers;
    }
    
    public String getAbility() {
        return this.ability;
    }
    
    public HandlerList getHandlers() {
        return BindChangeEvent.handlers;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public int getSlot() {
        return this.slot;
    }
    
    public boolean isBinding() {
        return this.isBinding;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public boolean isMultiAbility() {
        return this.isMultiAbility;
    }
    
    static {
        handlers = new HandlerList();
    }
}
