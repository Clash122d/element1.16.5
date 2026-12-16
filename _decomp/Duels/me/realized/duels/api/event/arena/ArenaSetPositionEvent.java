// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.arena;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import me.realized.duels.api.arena.Arena;
import org.jetbrains.annotations.Nullable;
import org.bukkit.command.CommandSender;
import org.bukkit.Location;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;

public class ArenaSetPositionEvent extends ArenaEvent implements Cancellable
{
    private static final HandlerList handlers;
    private int pos;
    private Location location;
    private boolean cancelled;
    
    public ArenaSetPositionEvent(@Nullable final CommandSender source, @NotNull final Arena arena, final int pos, @NotNull final Location location) {
        super(source, arena);
        Objects.requireNonNull(location, "location");
        this.pos = pos;
        this.location = location;
    }
    
    public static HandlerList getHandlerList() {
        return ArenaSetPositionEvent.handlers;
    }
    
    public int getPos() {
        return this.pos;
    }
    
    public void setPos(final int pos) {
        this.pos = pos;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public void setLocation(final Location location) {
        this.location = location;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public HandlerList getHandlers() {
        return ArenaSetPositionEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
