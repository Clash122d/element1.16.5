// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.location;

import lombok.Generated;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.util.NumberConversions;
import eu.decentsoftware.holograms.api.utils.Common;
import org.bukkit.World;
import eu.decentsoftware.holograms.api.utils.exception.LocationParseException;
import eu.decentsoftware.holograms.api.utils.Log;
import org.jetbrains.annotations.Nullable;
import lombok.NonNull;
import org.bukkit.Location;

public final class LocationUtils
{
    public static String asString(@NonNull final Location l, final boolean includeYawPitch) {
        if (l == null) {
            throw new NullPointerException("l is marked non-null but is null");
        }
        String location = String.format("%s:%.3f:%.3f:%.3f", l.getWorld().getName(), l.getX(), l.getY(), l.getZ());
        if (includeYawPitch) {
            location += String.format(":%.3f:%.3f", l.getYaw(), l.getPitch());
        }
        return location;
    }
    
    @Nullable
    public static Location asLocation(final String string) {
        return asLocation(string, ":");
    }
    
    @Nullable
    public static Location asLocation(final String string, final String separator) {
        try {
            return asLocationE(string, separator);
        }
        catch (final LocationParseException e) {
            Log.warn("Error while parsing Location %s", e, string);
            return null;
        }
    }
    
    public static Location asLocationE(final String string) throws LocationParseException {
        return asLocationE(string, ":");
    }
    
    public static Location asLocationE(final String string, final String separator) throws LocationParseException {
        if (string == null || string.trim().isEmpty()) {
            return null;
        }
        final String[] spl = string.replace(",", ".").split(separator);
        if (spl.length >= 4) {
            final World world = getWorld(spl[0]);
            if (world != null) {
                try {
                    final Location location = new Location(world, Double.parseDouble(spl[1]), Double.parseDouble(spl[2]), Double.parseDouble(spl[3]));
                    if (spl.length >= 6) {
                        location.setYaw(Float.parseFloat(spl[4]));
                        location.setPitch(Float.parseFloat(spl[5]));
                    }
                    return location;
                }
                catch (final NumberFormatException e) {
                    Log.warn("Error while parsing Location %s", e, string);
                }
            }
            throw new LocationParseException(String.format("World '%s' not found.", spl[0]), LocationParseException.Reason.WORLD, spl[0]);
        }
        throw new LocationParseException(String.format("Wrong location format: %s", string));
    }
    
    public static Location randomizeLocation(@NonNull final Location location) {
        if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
        return location.add(Common.randomFloat() - 0.5, Common.randomFloat() - 0.5, Common.randomFloat() - 0.5);
    }
    
    public static double distance2D(@NonNull final Location location1, @NonNull final Location location2) {
        if (location1 == null) {
            throw new NullPointerException("location1 is marked non-null but is null");
        }
        if (location2 == null) {
            throw new NullPointerException("location2 is marked non-null but is null");
        }
        return Math.sqrt(NumberConversions.square(location1.getX() - location2.getX()) + NumberConversions.square(location1.getZ() - location2.getZ()));
    }
    
    private static World getWorld(@NonNull final String value) {
        if (value == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        World world = Bukkit.getWorld(value);
        if (world != null) {
            return world;
        }
        try {
            final UUID uuid = UUID.fromString(value);
            world = Bukkit.getWorld(uuid);
        }
        catch (final IllegalArgumentException ex) {}
        if (world == null) {
            Log.warn("Cannot retrieve World from value %s! It's neither a valid name nor UUID.", value);
        }
        return world;
    }
    
    @Generated
    private LocationUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
