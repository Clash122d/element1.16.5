// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.kit;

import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public interface KitManager
{
    @Nullable
    Kit get(@NotNull final String p0);
    
    @Nullable
    Kit create(@NotNull final Player p0, @NotNull final String p1);
    
    @Nullable
    Kit remove(@Nullable final CommandSender p0, @NotNull final String p1);
    
    @Nullable
    Kit remove(@NotNull final String p0);
    
    @NotNull
    List<Kit> getKits();
}
