// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class HudSlotBuildEvent extends Event
{
    private static final HandlerList handlers;
    private final Player player;
    private final int slot;
    @Nullable
    private final CoreAbility ability;
    private final boolean isActive;
    private final StringBuilder slotBuilder;
    
    public static HandlerList getHandlerList() {
        return HudSlotBuildEvent.handlers;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return HudSlotBuildEvent.handlers;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public int getSlot() {
        return this.slot;
    }
    
    @Nullable
    @Generated
    public CoreAbility getAbility() {
        return this.ability;
    }
    
    @Generated
    public boolean isActive() {
        return this.isActive;
    }
    
    @Generated
    public StringBuilder getSlotBuilder() {
        return this.slotBuilder;
    }
    
    @Generated
    public HudSlotBuildEvent(final Player player, final int slot, @Nullable final CoreAbility ability, final boolean isActive, final StringBuilder slotBuilder) {
        this.player = player;
        this.slot = slot;
        this.ability = ability;
        this.isActive = isActive;
        this.slotBuilder = slotBuilder;
    }
    
    static {
        handlers = new HandlerList();
    }
}
