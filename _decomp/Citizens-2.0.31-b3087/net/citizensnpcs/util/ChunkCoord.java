// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.util;

import org.bukkit.World;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Chunk;
import java.util.UUID;

public class ChunkCoord
{
    public final UUID worldUUID;
    public final int x;
    public final int z;
    private static boolean SUPPORTS_FORCE_LOADED;
    
    public ChunkCoord(final Chunk chunk) {
        this(chunk.getWorld().getUID(), chunk.getX(), chunk.getZ());
    }
    
    public ChunkCoord(final Location loc) {
        this(loc.getWorld().getUID(), loc.getBlockX() >> 4, loc.getBlockZ() >> 4);
    }
    
    public ChunkCoord(final UUID worldUUID, final int x, final int z) {
        this.x = x;
        this.z = z;
        this.worldUUID = worldUUID;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final ChunkCoord other = (ChunkCoord)obj;
        if (this.worldUUID == null) {
            if (other.worldUUID != null) {
                return false;
            }
        }
        else if (!this.worldUUID.equals(other.worldUUID)) {
            return false;
        }
        return this.x == other.x && this.z == other.z;
    }
    
    public Chunk getChunk() {
        final World world = Bukkit.getWorld(this.worldUUID);
        return (world != null) ? world.getChunkAt(this.x, this.z) : null;
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        return 31 * (31 * (31 + ((this.worldUUID == null) ? 0 : this.worldUUID.hashCode())) + this.x) + this.z;
    }
    
    public void setForceLoaded(final boolean b) {
        final Chunk chunk = this.getChunk();
        if (chunk != null && ChunkCoord.SUPPORTS_FORCE_LOADED) {
            try {
                chunk.setForceLoaded(b);
            }
            catch (final NoSuchMethodError e) {
                ChunkCoord.SUPPORTS_FORCE_LOADED = false;
            }
        }
    }
    
    @Override
    public String toString() {
        return "[" + this.x + "," + this.z + "]";
    }
    
    static {
        ChunkCoord.SUPPORTS_FORCE_LOADED = true;
    }
}
