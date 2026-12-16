// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.match;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import me.realized.duels.api.match.Match;
import org.bukkit.event.Event;

public abstract class MatchEvent extends Event
{
    private final Match match;
    
    MatchEvent(@NotNull final Match match) {
        Objects.requireNonNull(match, "match");
        this.match = match;
    }
    
    public Match getMatch() {
        return this.match;
    }
}
