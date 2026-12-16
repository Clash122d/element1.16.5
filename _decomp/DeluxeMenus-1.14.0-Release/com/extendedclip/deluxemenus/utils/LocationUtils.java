// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.utils;

import org.jetbrains.annotations.Nullable;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Location;

public class LocationUtils
{
    @NotNull
    public static String serializeLocation(@NotNull final Location loc) {
        final World world = loc.getWorld();
        if (world == null) {
            return loc.getX() + "," + loc.getY() + "," + loc.getZ();
        }
        return loc.getWorld().getName() + "," + loc.getX() + "," + loc.getY() + "," + loc.getZ();
    }
    
    @Nullable
    public static Location deserializeLocation(@NotNull final String loc) throws NumberFormatException {
        if (!loc.contains(",")) {
            return null;
        }
        final String[] data = loc.split(",", 4);
        if (data.length < 3 || data.length > 4) {
            return null;
        }
        if (data.length == 3) {
            return new Location((World)null, Double.parseDouble(data[0]), Double.parseDouble(data[1]), Double.parseDouble(data[2]));
        }
        return new Location(Bukkit.getServer().getWorld(data[0]), Double.parseDouble(data[1]), Double.parseDouble(data[2]), Double.parseDouble(data[3]));
    }
}
