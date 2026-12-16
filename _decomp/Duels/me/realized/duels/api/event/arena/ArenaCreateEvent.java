// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.arena;

import org.jetbrains.annotations.NotNull;
import me.realized.duels.api.arena.Arena;
import org.jetbrains.annotations.Nullable;
import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;

public class ArenaCreateEvent extends ArenaEvent
{
    private static final HandlerList handlers;
    
    public ArenaCreateEvent(@Nullable final CommandSender source, @NotNull final Arena arena) {
        super(source, arena);
    }
    
    public static HandlerList getHandlerList() {
        return ArenaCreateEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return ArenaCreateEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
