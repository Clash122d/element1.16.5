// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.configuration;

import java.util.HashMap;
import java.util.Map;
import org.bukkit.block.Block;
import org.bukkit.Chunk;
import java.lang.ref.WeakReference;
import org.bukkit.World;
import java.lang.ref.Reference;
import org.bukkit.configuration.serialization.SerializableAs;
import org.bukkit.configuration.serialization.ConfigurationSerializable;
import org.bukkit.Location;

@SerializableAs("MVSpawnLocation")
public class SpawnLocation extends Location implements ConfigurationSerializable
{
    private Reference<World> worldRef;
    
    public SpawnLocation(final double x, final double y, final double z) {
        super((World)null, x, y, z);
    }
    
    public SpawnLocation(final double x, final double y, final double z, final float yaw, final float pitch) {
        super((World)null, x, y, z, yaw, pitch);
    }
    
    public SpawnLocation(final Location loc) {
        this(loc.getX(), loc.getY(), loc.getZ(), loc.getYaw(), loc.getPitch());
    }
    
    public World getWorld() {
        return (this.worldRef != null) ? this.worldRef.get() : null;
    }
    
    public void setWorld(final World world) {
        this.worldRef = new WeakReference<World>(world);
    }
    
    public Chunk getChunk() {
        if (this.worldRef != null && this.worldRef.get() != null) {
            return this.worldRef.get().getChunkAt((Location)this);
        }
        return null;
    }
    
    public Block getBlock() {
        if (this.worldRef != null && this.worldRef.get() != null) {
            return this.worldRef.get().getBlockAt((Location)this);
        }
        return null;
    }
    
    public Map<String, Object> serialize() {
        final Map<String, Object> serialized = new HashMap<String, Object>(5);
        serialized.put("x", this.getX());
        serialized.put("y", this.getY());
        serialized.put("z", this.getZ());
        serialized.put("pitch", this.getPitch());
        serialized.put("yaw", this.getYaw());
        return serialized;
    }
    
    public static SpawnLocation deserialize(final Map<String, Object> args) {
        final double x = args.get("x").doubleValue();
        final double y = args.get("y").doubleValue();
        final double z = args.get("z").doubleValue();
        final float pitch = args.get("pitch").floatValue();
        final float yaw = args.get("yaw").floatValue();
        return new SpawnLocation(x, y, z, yaw, pitch);
    }
}
