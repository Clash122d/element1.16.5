// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.queue;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import me.realized.duels.api.kit.Kit;

public interface DQueue
{
    @Nullable
    Kit getKit();
    
    int getBet();
    
    boolean isInQueue(@NotNull final Player p0);
    
    @NotNull
    List<Player> getQueuedPlayers();
    
    boolean isRemoved();
}
