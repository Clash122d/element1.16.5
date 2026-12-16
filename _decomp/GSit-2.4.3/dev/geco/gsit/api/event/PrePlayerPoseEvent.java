// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.api.event;

import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.block.Block;
import org.bukkit.event.Cancellable;
import org.bukkit.event.player.PlayerEvent;

public class PrePlayerPoseEvent extends PlayerEvent implements Cancellable
{
    private final Block block;
    private boolean cancel;
    private static final HandlerList handlers;
    
    public PrePlayerPoseEvent(@NotNull final Player player, @NotNull final Block block) {
        super(player);
        this.cancel = false;
        this.block = block;
    }
    
    @NotNull
    public Block getBlock() {
        return this.block;
    }
    
    public boolean isCancelled() {
        return this.cancel;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancel = cancelled;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PrePlayerPoseEvent.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return PrePlayerPoseEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
