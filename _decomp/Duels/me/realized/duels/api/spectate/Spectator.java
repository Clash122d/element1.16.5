// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.spectate;

import me.realized.duels.api.arena.Arena;
import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import java.util.UUID;

public interface Spectator
{
    @NotNull
    UUID getUuid();
    
    @Nullable
    Player getPlayer();
    
    @NotNull
    UUID getTargetUuid();
    
    @Nullable
    Player getTarget();
    
    @NotNull
    Arena getArena();
}
