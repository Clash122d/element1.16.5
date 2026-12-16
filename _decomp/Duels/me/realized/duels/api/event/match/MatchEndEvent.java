// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.match;

import java.util.UUID;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import me.realized.duels.api.match.Match;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;

public class MatchEndEvent extends MatchEvent
{
    private static final HandlerList handlers;
    private final Player winner;
    private final Player loser;
    private final Reason reason;
    
    public MatchEndEvent(@NotNull final Match match, @Nullable final Player winner, @Nullable final Player loser, @NotNull final Reason reason) {
        super(match);
        Objects.requireNonNull(reason, "reason");
        this.winner = winner;
        this.loser = loser;
        this.reason = reason;
    }
    
    public static HandlerList getHandlerList() {
        return MatchEndEvent.handlers;
    }
    
    @Deprecated
    @Nullable
    public UUID getWinner() {
        if (this.winner == null) {
            return null;
        }
        return this.winner.getUniqueId();
    }
    
    @Deprecated
    @Nullable
    public UUID getLoser() {
        if (this.loser == null) {
            return null;
        }
        return this.loser.getUniqueId();
    }
    
    public Player getWinnerPlayer() {
        return this.winner;
    }
    
    public Player getLoserPlayer() {
        return this.loser;
    }
    
    @NotNull
    public Reason getReason() {
        return this.reason;
    }
    
    public HandlerList getHandlers() {
        return MatchEndEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
    
    public enum Reason
    {
        OPPONENT_DEFEAT, 
        TIE, 
        MAX_TIME_REACHED, 
        PLUGIN_DISABLE, 
        OTHER;
    }
}
