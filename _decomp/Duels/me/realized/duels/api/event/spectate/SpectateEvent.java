// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.spectate;

import java.util.Objects;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import me.realized.duels.api.spectate.Spectator;
import org.bukkit.entity.Player;
import me.realized.duels.api.event.SourcedEvent;

public abstract class SpectateEvent extends SourcedEvent
{
    private final Player source;
    private final Spectator spectator;
    
    SpectateEvent(@NotNull final Player source, @NotNull final Spectator spectator) {
        super((CommandSender)source);
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(spectator, "spectator");
        this.source = source;
        this.spectator = spectator;
    }
    
    @NotNull
    public Player getSource() {
        return this.source;
    }
    
    @NotNull
    public Spectator getSpectator() {
        return this.spectator;
    }
}
