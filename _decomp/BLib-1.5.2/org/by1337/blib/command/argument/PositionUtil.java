// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import org.bukkit.Location;
import org.bukkit.Bukkit;
import org.bukkit.World;
import java.lang.constant.Constable;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;

public class PositionUtil
{
    public static Number getXIfPlayer(@NotNull final CommandSender sender) {
        Constable constable;
        if (sender instanceof final Player player) {
            constable = player.getLocation().getX();
        }
        else {
            constable = 0;
        }
        return (Number)constable;
    }
    
    public static Number getYIfPlayer(@NotNull final CommandSender sender) {
        Constable constable;
        if (sender instanceof final Player player) {
            constable = player.getLocation().getY();
        }
        else {
            constable = 0;
        }
        return (Number)constable;
    }
    
    public static Number getZIfPlayer(@NotNull final CommandSender sender) {
        Constable constable;
        if (sender instanceof final Player player) {
            constable = player.getLocation().getZ();
        }
        else {
            constable = 0;
        }
        return (Number)constable;
    }
    
    public static World getWorldIfPlayer(@NotNull final CommandSender sender) {
        if (sender instanceof final Player player) {
            return player.getLocation().getWorld();
        }
        final World defaultWorld = Bukkit.getWorld("world");
        return (defaultWorld != null) ? defaultWorld : Bukkit.getWorlds().get(0);
    }
    
    public static Location getLocationIfPlayer(final CommandSender sender) {
        return new Location(getWorldIfPlayer(sender), getXIfPlayer(sender).doubleValue(), getYIfPlayer(sender).doubleValue(), getZIfPlayer(sender).doubleValue());
    }
}
