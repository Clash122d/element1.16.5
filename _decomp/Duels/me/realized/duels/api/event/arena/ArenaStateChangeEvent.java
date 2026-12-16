// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.arena;

import org.jetbrains.annotations.NotNull;
import me.realized.duels.api.arena.Arena;
import org.jetbrains.annotations.Nullable;
import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;

public class ArenaStateChangeEvent extends ArenaEvent implements Cancellable
{
    private static final HandlerList handlers;
    private boolean disabled;
    private boolean cancelled;
    
    public ArenaStateChangeEvent(@Nullable final CommandSender source, @NotNull final Arena arena, final boolean disabled) {
        super(source, arena);
        this.disabled = disabled;
    }
    
    public static HandlerList getHandlerList() {
        return ArenaStateChangeEvent.handlers;
    }
    
    public boolean isDisabled() {
        return this.disabled;
    }
    
    public void setDisabled(final boolean disabled) {
        this.disabled = disabled;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public HandlerList getHandlers() {
        return ArenaStateChangeEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
