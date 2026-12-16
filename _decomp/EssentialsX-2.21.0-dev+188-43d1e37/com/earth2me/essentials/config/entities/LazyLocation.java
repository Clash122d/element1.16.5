// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.config.entities;

import org.bukkit.World;
import org.bukkit.Bukkit;
import java.util.UUID;
import org.bukkit.Location;

public class LazyLocation
{
    private String world;
    private String worldName;
    private final double x;
    private final double y;
    private final double z;
    private final float yaw;
    private final float pitch;
    
    public LazyLocation(final String worldId, final String worldName, final double x, final double y, final double z, final float yaw, final float pitch) {
        this.world = worldId;
        this.worldName = worldName;
        this.x = x;
        this.y = y;
        this.z = z;
        this.yaw = yaw;
        this.pitch = pitch;
    }
    
    public String world() {
        return this.world;
    }
    
    public String worldName() {
        return this.worldName;
    }
    
    public double x() {
        return this.x;
    }
    
    public double y() {
        return this.y;
    }
    
    public double z() {
        return this.z;
    }
    
    public float yaw() {
        return this.yaw;
    }
    
    public float pitch() {
        return this.pitch;
    }
    
    public Location location() {
        if (this.world == null || this.world.isEmpty()) {
            return null;
        }
        World world = null;
        try {
            final UUID worldId = UUID.fromString(this.world);
            world = Bukkit.getWorld(worldId);
        }
        catch (final IllegalArgumentException ex) {}
        if (world == null) {
            world = Bukkit.getWorld(this.world);
        }
        if (world == null && this.worldName != null && !this.worldName.isEmpty()) {
            world = Bukkit.getWorld(this.worldName);
        }
        if (world == null) {
            return null;
        }
        this.world = world.getUID().toString();
        this.worldName = world.getName();
        return new Location(world, this.x, this.y, this.z, this.yaw, this.pitch);
    }
    
    public static LazyLocation fromLocation(final Location location) {
        return new LazyLocation(location.getWorld().getUID().toString(), location.getWorld().getName(), location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
    }
}
