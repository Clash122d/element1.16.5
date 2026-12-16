// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.event;

import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class TrainingLevelCloseEvent extends Event
{
    private static final HandlerList handlers;
    private final Player player;
    
    public static HandlerList getHandlerList() {
        return TrainingLevelCloseEvent.handlers;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return TrainingLevelCloseEvent.handlers;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public TrainingLevelCloseEvent(final Player player) {
        this.player = player;
    }
    
    static {
        handlers = new HandlerList();
    }
}
