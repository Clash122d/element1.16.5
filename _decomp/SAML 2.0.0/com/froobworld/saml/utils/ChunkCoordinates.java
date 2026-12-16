// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.utils;

import java.util.Map;
import java.util.HashMap;
import org.bukkit.Chunk;
import org.bukkit.Bukkit;
import org.bukkit.World;
import java.util.UUID;

public class ChunkCoordinates
{
    private UUID worldUUID;
    private int x;
    private int z;
    
    public ChunkCoordinates(final UUID worldUUID, final int x, final int z) {
        this.worldUUID = worldUUID;
        this.x = x;
        this.z = z;
    }
    
    public World getWorld() {
        return Bukkit.getWorld(this.worldUUID);
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getZ() {
        return this.z;
    }
    
    public Chunk toChunk() {
        return this.getWorld().getChunkAt(this.x, this.z);
    }
    
    @Override
    public String toString() {
        final Map<String, Object> map = new HashMap<String, Object>();
        return this.worldUUID.toString() + ";" + this.x + ";" + this.z;
    }
    
    public static ChunkCoordinates fromString(final String string) {
        final String[] split = string.split(";");
        return new ChunkCoordinates(UUID.fromString(split[0]), Integer.valueOf(split[1]), Integer.valueOf(split[2]));
    }
    
    @Override
    public int hashCode() {
        return 31 * (31 + this.x) + this.z;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof ChunkCoordinates)) {
            return false;
        }
        final ChunkCoordinates other = (ChunkCoordinates)obj;
        return other.worldUUID.equals(this.worldUUID) && other.x == this.x && other.z == this.z;
    }
}
