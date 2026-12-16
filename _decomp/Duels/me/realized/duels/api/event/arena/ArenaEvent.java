// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.arena;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.bukkit.command.CommandSender;
import me.realized.duels.api.arena.Arena;
import me.realized.duels.api.event.SourcedEvent;

public abstract class ArenaEvent extends SourcedEvent
{
    private final Arena arena;
    
    ArenaEvent(@Nullable final CommandSender source, @NotNull final Arena arena) {
        super(source);
        Objects.requireNonNull(arena, "arena");
        this.arena = arena;
    }
    
    @NotNull
    public Arena getArena() {
        return this.arena;
    }
}
