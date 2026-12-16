// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.arena;

import java.util.List;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public interface ArenaManager
{
    @Nullable
    Arena get(@NotNull final String p0);
    
    @Nullable
    Arena get(@NotNull final Player p0);
    
    boolean isInMatch(@NotNull final Player p0);
    
    @NotNull
    List<Arena> getArenas();
}
