// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.spectate;

import java.util.List;
import me.realized.duels.api.arena.Arena;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;

public interface SpectateManager
{
    @Nullable
    Spectator get(@NotNull final Player p0);
    
    boolean isSpectating(@NotNull final Player p0);
    
    @NotNull
    Result startSpectating(@NotNull final Player p0, @NotNull final Player p1);
    
    @NotNull
    Result startSpectatingTeleport(@NotNull final Player p0, @NotNull final Player p1);
    
    void stopSpectating(@NotNull final Player p0);
    
    @NotNull
    List<Spectator> getSpectators(@NotNull final Arena p0);
    
    public enum Result
    {
        ALREADY_SPECTATING, 
        IN_QUEUE, 
        IN_MATCH, 
        TARGET_NOT_IN_MATCH, 
        EVENT_CANCELLED, 
        SUCCESS;
    }
}
