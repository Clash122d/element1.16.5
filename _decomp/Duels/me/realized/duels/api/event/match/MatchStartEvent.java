// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.match;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import me.realized.duels.api.match.Match;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;

public class MatchStartEvent extends MatchEvent
{
    private static final HandlerList handlers;
    private final Player[] players;
    
    public MatchStartEvent(@NotNull final Match match, @NotNull final Player... players) {
        super(match);
        Objects.requireNonNull(players, "players");
        this.players = players;
    }
    
    public static HandlerList getHandlerList() {
        return MatchStartEvent.handlers;
    }
    
    @NotNull
    public Player[] getPlayers() {
        return this.players;
    }
    
    public HandlerList getHandlers() {
        return MatchStartEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
