// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.base;

import org.bukkit.util.Vector;
import org.bukkit.util.NumberConversions;
import java.util.Locale;
import org.bukkit.entity.Entity;
import org.jetbrains.annotations.Nullable;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.Location;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.api.Position;

public final class ImmutablePosition implements Position
{
    @NotNull
    private final String worldName;
    private final double x;
    private final double y;
    private final double z;
    
    public ImmutablePosition(@NotNull final String worldName, final double x, final double y, final double z) {
        Preconditions.notNull(worldName, "worldName");
        this.worldName = worldName;
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public static ImmutablePosition of(@NotNull final Location location) {
        Preconditions.notNull(location, "location");
        Preconditions.notNull(location.getWorld(), "location.getWorld()");
        return new ImmutablePosition(location.getWorld().getName(), location.getX(), location.getY(), location.getZ());
    }
    
    public static ImmutablePosition of(@NotNull final Position position) {
        Preconditions.notNull(position, "position");
        if (position instanceof ImmutablePosition) {
            return (ImmutablePosition)position;
        }
        return new ImmutablePosition(position.getWorldName(), position.getX(), position.getY(), position.getZ());
    }
    
    @NotNull
    @Override
    public String getWorldName() {
        return this.worldName;
    }
    
    @Override
    public double getX() {
        return this.x;
    }
    
    @Override
    public double getY() {
        return this.y;
    }
    
    @Override
    public double getZ() {
        return this.z;
    }
    
    @Nullable
    @Override
    public World getWorldIfLoaded() {
        return Bukkit.getWorld(this.worldName);
    }
    
    @Override
    public boolean isInSameWorld(@NotNull final Position position) {
        Preconditions.notNull(position, "position");
        return this.isInWorld(position.getWorldName());
    }
    
    @Override
    public boolean isInSameWorld(@NotNull final Location location) {
        Preconditions.notNull(location, "location");
        return this.isInWorld(location.getWorld());
    }
    
    @Override
    public boolean isInSameWorld(@NotNull final Entity entity) {
        Preconditions.notNull(entity, "entity");
        return this.isInWorld(entity.getWorld());
    }
    
    @Override
    public boolean isInWorld(@Nullable final World world) {
        return world != null && this.isInWorld(world.getName());
    }
    
    @Override
    public boolean isInWorld(@Nullable final String worldName) {
        return worldName != null && worldName.toLowerCase(Locale.ENGLISH).equals(this.worldName.toLowerCase(Locale.ENGLISH));
    }
    
    @Override
    public int getBlockX() {
        return Location.locToBlock(this.x);
    }
    
    @Override
    public int getBlockY() {
        return Location.locToBlock(this.y);
    }
    
    @Override
    public int getBlockZ() {
        return Location.locToBlock(this.z);
    }
    
    @NotNull
    @Override
    public ImmutablePosition add(final double x, final double y, final double z) {
        return new ImmutablePosition(this.worldName, this.x + x, this.y + y, this.z + z);
    }
    
    @NotNull
    @Override
    public ImmutablePosition subtract(final double x, final double y, final double z) {
        return new ImmutablePosition(this.worldName, this.x - x, this.y - y, this.z - z);
    }
    
    @NotNull
    public ImmutablePosition withX(final double x) {
        return new ImmutablePosition(this.worldName, x, this.y, this.z);
    }
    
    @NotNull
    public ImmutablePosition withY(final double y) {
        return new ImmutablePosition(this.worldName, this.x, y, this.z);
    }
    
    @NotNull
    public ImmutablePosition withZ(final double z) {
        return new ImmutablePosition(this.worldName, this.x, this.y, z);
    }
    
    @Override
    public double distance(@NotNull final Position position) {
        return Math.sqrt(this.distanceSquared(position));
    }
    
    @Override
    public double distance(@NotNull final Location location) {
        return Math.sqrt(this.distanceSquared(location));
    }
    
    @Override
    public double distance(@NotNull final Entity entity) {
        return Math.sqrt(this.distanceSquared(entity));
    }
    
    @Override
    public double distanceSquared(@NotNull final Position position) {
        Preconditions.notNull(position, "position");
        this.checkSameWorld(position.getWorldName());
        return NumberConversions.square(this.x - position.getX()) + NumberConversions.square(this.y - position.getY()) + NumberConversions.square(this.z - position.getZ());
    }
    
    @Override
    public double distanceSquared(@NotNull final Location location) {
        Preconditions.notNull(location, "location");
        Preconditions.notNull(location.getWorld(), "location.getWorld()");
        this.checkSameWorld(location.getWorld().getName());
        return NumberConversions.square(this.x - location.getX()) + NumberConversions.square(this.y - location.getY()) + NumberConversions.square(this.z - location.getZ());
    }
    
    @Override
    public double distanceSquared(@NotNull final Entity entity) {
        Preconditions.notNull(entity, "entity");
        return this.distanceSquared(entity.getLocation());
    }
    
    private void checkSameWorld(final String worldName) {
        Preconditions.checkArgument(this.isInWorld(worldName), "cannot measure distance between " + this.worldName + " and " + worldName);
    }
    
    @NotNull
    @Override
    public Location toLocation() {
        return new Location(this.getWorldIfLoaded(), this.x, this.y, this.z);
    }
    
    @NotNull
    @Override
    public Vector toVector() {
        return new Vector(this.x, this.y, this.z);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final ImmutablePosition other = (ImmutablePosition)obj;
        return this.worldName.equals(other.worldName) && Double.doubleToLongBits(this.x) == Double.doubleToLongBits(other.x) && Double.doubleToLongBits(this.y) == Double.doubleToLongBits(other.y) && Double.doubleToLongBits(this.z) == Double.doubleToLongBits(other.z);
    }
    
    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + this.worldName.hashCode();
        result = 31 * result + Double.hashCode(this.x);
        result = 31 * result + Double.hashCode(this.y);
        result = 31 * result + Double.hashCode(this.z);
        return result;
    }
    
    @Override
    public String toString() {
        return "Position{worldName=" + this.worldName + ", x=" + this.x + ", y=" + this.y + ", z=" + this.z + "}";
    }
}
