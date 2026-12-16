// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.arena;

import me.realized.duels.api.match.Match;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.jetbrains.annotations.Nullable;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public interface Arena
{
    @NotNull
    String getName();
    
    @Deprecated
    boolean isDisabled();
    
    boolean setDisabled(@Nullable final CommandSender p0, final boolean p1);
    
    boolean setDisabled(final boolean p0);
    
    @Nullable
    Location getPosition(final int p0);
    
    boolean setPosition(@Nullable final Player p0, final int p1, @NotNull final Location p2);
    
    boolean setPosition(final int p0, @NotNull final Location p1);
    
    boolean isUsed();
    
    @Nullable
    Match getMatch();
    
    boolean has(@NotNull final Player p0);
    
    boolean isRemoved();
}
