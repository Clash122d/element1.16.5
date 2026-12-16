// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.utils.spigot;

import org.bukkit.World;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.Nullable;
import org.bukkit.Location;

public class LocUtils
{
    public static String locToString(@Nullable final Location l) {
        if (l == null) {
            return null;
        }
        if (l.getWorld() == null) {
            throw new IllegalArgumentException("World cannot be null");
        }
        return l.getWorld().getName() + "," + l.getX() + "," + l.getY() + "," + l.getZ() + "," + l.getYaw() + "," + l.getPitch() + ",";
    }
    
    public static Location stringToLoc(@Nullable final String s) {
        if (s == null) {
            return null;
        }
        final String[] parts = s.split(",");
        return new Location(Bukkit.getWorld(parts[0]), dv(parts[1]), dv(parts[2]), dv(parts[3]), fv(parts[4]), fv(parts[5]));
    }
    
    public static Location center(final Location loc) {
        final Location location = loc.clone();
        location.setX(location.getBlockX() + 0.5);
        location.setY(location.getBlockY() + 0.5);
        location.setZ(location.getBlockZ() + 0.5);
        return location;
    }
    
    private static double dv(final String s) {
        return Double.valueOf(s);
    }
    
    private static float fv(final String s) {
        return Float.valueOf(s);
    }
    
    public static class NoWorld
    {
        public static String locToString(@Nullable final Location l) {
            if (l == null) {
                return null;
            }
            return l.getX() + "," + l.getY() + "," + l.getZ() + "," + l.getYaw() + "," + l.getPitch() + ",";
        }
        
        public static Location stringToLoc(final World world, @Nullable final String s) {
            if (s == null) {
                return null;
            }
            final String[] parts = s.split(",");
            return new Location(world, dv(parts[0]), dv(parts[1]), dv(parts[2]), fv(parts[3]), fv(parts[4]));
        }
    }
}
