// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.utils;

import org.bukkit.Location;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import ru.elementcraft.elementarenaregen.region.Cuboid;

public final class PlayerUtils
{
    public static void releasePlayers(final Cuboid cuboid) {
        for (final Player pl : Bukkit.getOnlinePlayers()) {
            releasePlayer(cuboid, pl);
        }
    }
    
    public static void releasePlayer(final Cuboid cuboid, final Player pl) {
        if (!cuboid.isInside(pl.getLocation())) {
            return;
        }
        final Location eyeLocation = pl.getEyeLocation();
        if (eyeLocation.getBlock().getType().isTransparent()) {
            return;
        }
        final Location newLocation = findSafeLocation(eyeLocation);
        pl.teleport(newLocation);
    }
    
    private static Location findSafeLocation(final Location loc) {
        Location current;
        for (current = loc; !isSafeLocation(current); current = current.clone().add(0.0, 1.0, 0.0)) {}
        return current;
    }
    
    private static boolean isSafeLocation(final Location loc) {
        return loc.getBlock().getType().isTransparent() && loc.clone().add(0.0, 1.0, 0.0).getBlock().getType().isTransparent();
    }
}
