// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.queue;

import java.util.List;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import me.realized.duels.api.kit.Kit;

public interface DQueueManager
{
    @Nullable
    DQueue get(@Nullable final Kit p0, final int p1);
    
    @Nullable
    DQueue get(@NotNull final Player p0);
    
    @Nullable
    DQueue create(@Nullable final CommandSender p0, @Nullable final Kit p1, final int p2);
    
    @Nullable
    DQueue create(@Nullable final Kit p0, final int p1);
    
    @Nullable
    DQueue remove(@Nullable final CommandSender p0, @Nullable final Kit p1, final int p2);
    
    @Nullable
    DQueue remove(@Nullable final Kit p0, final int p1);
    
    boolean isInQueue(@NotNull final Player p0);
    
    boolean addToQueue(@NotNull final Player p0, @NotNull final DQueue p1);
    
    @Nullable
    DQueue removeFromQueue(@NotNull final Player p0);
    
    @NotNull
    List<DQueue> getQueues();
}
