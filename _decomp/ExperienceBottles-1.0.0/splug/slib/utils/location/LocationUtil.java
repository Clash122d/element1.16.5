// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.utils.location;

import lombok.Generated;
import org.bukkit.World;
import org.bukkit.Bukkit;
import lombok.NonNull;
import org.bukkit.Location;

public final class LocationUtil
{
    public static String toString(@NonNull final Location loc) {
        if (loc == null) {
            throw new NullPointerException("loc is marked non-null but is null");
        }
        if (loc.getWorld() == null) {
            throw new RuntimeException("Location.getWorld() \u0440\u0430\u0432\u0435\u043d null");
        }
        return "%s_%d_%d_%d".formatted(loc.getWorld().getName(), loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
    }
    
    public static Location fromString(final String s) {
        final String[] comps = s.split("_");
        if (comps.length == 4) {
            return new Location(Bukkit.getWorld(comps[0]), (double)Integer.parseInt(comps[1]), (double)Integer.parseInt(comps[2]), (double)Integer.parseInt(comps[3]));
        }
        if (comps.length > 4) {
            return new Location(Bukkit.getWorld(getWorldName(comps)), (double)Integer.parseInt(comps[comps.length - 3]), (double)Integer.parseInt(comps[comps.length - 2]), (double)Integer.parseInt(comps[comps.length - 1]));
        }
        return null;
    }
    
    private static String getWorldName(final String[] strings) {
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strings.length - 3; ++i) {
            sb.append(strings[i]).append("_");
        }
        sb.setLength();
        return sb.toString();
    }
    
    @Deprecated
    public static Location getCenter(final Location loc) {
        return getBlockCenter(loc);
    }
    
    public static Location getBlockCenter(final Location loc) {
        return new Location(loc.getWorld(), loc.getX() + 0.5, loc.getY(), loc.getZ() + 0.5);
    }
    
    public static Location getCenter(final Location loc1, final Location loc2) {
        return getCenter(loc1.getWorld(), loc1.getX(), loc1.getY(), loc1.getZ(), loc2.getX(), loc2.getY(), loc2.getZ());
    }
    
    public static Location getCenter(final World world, final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        final double centerX = (x1 + x2) / 2.0;
        final double centerY = (y1 + y2) / 2.0;
        final double centerZ = (z1 + z2) / 2.0;
        return new Location(world, centerX, centerY, centerZ);
    }
    
    @Generated
    private LocationUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
