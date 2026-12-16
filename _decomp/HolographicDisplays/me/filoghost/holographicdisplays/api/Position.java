// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.api;

import org.bukkit.util.Vector;
import org.jetbrains.annotations.Nullable;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import me.filoghost.holographicdisplays.api.internal.HolographicDisplaysAPIProvider;
import org.jetbrains.annotations.NotNull;
import org.bukkit.World;

public interface Position
{
    @NotNull
    default Position of(@NotNull final World world, final double x, final double y, final double z) {
        return HolographicDisplaysAPIProvider.getImplementation().createPosition(world, x, y, z);
    }
    
    @NotNull
    default Position of(@NotNull final String worldName, final double x, final double y, final double z) {
        return HolographicDisplaysAPIProvider.getImplementation().createPosition(worldName, x, y, z);
    }
    
    @NotNull
    default Position of(@NotNull final Location location) {
        return HolographicDisplaysAPIProvider.getImplementation().getPosition(location);
    }
    
    @NotNull
    default Position of(@NotNull final Entity entity) {
        return HolographicDisplaysAPIProvider.getImplementation().getPosition(entity);
    }
    
    @NotNull
    default Position of(@NotNull final Block block) {
        return HolographicDisplaysAPIProvider.getImplementation().getPosition(block);
    }
    
    @NotNull
    String getWorldName();
    
    double getX();
    
    double getY();
    
    double getZ();
    
    @Nullable
    World getWorldIfLoaded();
    
    boolean isInSameWorld(@NotNull final Position p0);
    
    boolean isInSameWorld(@NotNull final Location p0);
    
    boolean isInSameWorld(@NotNull final Entity p0);
    
    boolean isInWorld(@Nullable final World p0);
    
    boolean isInWorld(@Nullable final String p0);
    
    int getBlockX();
    
    int getBlockY();
    
    int getBlockZ();
    
    @NotNull
    Position add(final double p0, final double p1, final double p2);
    
    @NotNull
    Position subtract(final double p0, final double p1, final double p2);
    
    double distance(@NotNull final Position p0);
    
    double distance(@NotNull final Location p0);
    
    double distance(@NotNull final Entity p0);
    
    double distanceSquared(@NotNull final Position p0);
    
    double distanceSquared(@NotNull final Location p0);
    
    double distanceSquared(@NotNull final Entity p0);
    
    @NotNull
    Location toLocation();
    
    @NotNull
    Vector toVector();
}
