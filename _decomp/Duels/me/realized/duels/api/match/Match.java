// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.match;

import java.util.Set;
import org.bukkit.inventory.ItemStack;
import java.util.List;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import me.realized.duels.api.kit.Kit;
import org.jetbrains.annotations.NotNull;
import me.realized.duels.api.arena.Arena;

public interface Match
{
    @NotNull
    Arena getArena();
    
    long getStart();
    
    @Nullable
    Kit getKit();
    
    @NotNull
    List<ItemStack> getItems(@NotNull final Player p0);
    
    int getBet();
    
    boolean isFinished();
    
    @NotNull
    Set<Player> getPlayers();
    
    @NotNull
    Set<Player> getStartingPlayers();
}
