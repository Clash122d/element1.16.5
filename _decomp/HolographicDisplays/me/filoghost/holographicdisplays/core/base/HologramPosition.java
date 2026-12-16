// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.base;

import org.bukkit.Chunk;
import org.bukkit.Location;
import me.filoghost.holographicdisplays.api.Position;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.Nullable;
import org.bukkit.World;
import org.jetbrains.annotations.NotNull;

class HologramPosition
{
    @NotNull
    private ImmutablePosition position;
    @Nullable
    private World world;
    private int chunkX;
    private int chunkZ;
    @NotNull
    private ChunkLoadState chunkLoadState;
    
    HologramPosition(@NotNull final ImmutablePosition position) {
        this.position = position;
        this.world = Bukkit.getWorld(position.getWorldName());
        this.chunkX = this.getChunkCoordinate(position.getX());
        this.chunkZ = this.getChunkCoordinate(position.getZ());
        this.chunkLoadState = ChunkLoadState.UNKNOWN;
    }
    
    final void set(@NotNull final ImmutablePosition position) {
        final boolean worldChanged = !this.position.isInSameWorld(position);
        final int chunkX = this.getChunkCoordinate(position.getX());
        final int chunkZ = this.getChunkCoordinate(position.getZ());
        this.position = position;
        if (worldChanged || this.chunkX != chunkX || this.chunkZ != chunkZ) {
            if (worldChanged) {
                this.world = position.getWorldIfLoaded();
            }
            this.chunkX = chunkX;
            this.chunkZ = chunkZ;
            this.chunkLoadState = ChunkLoadState.UNKNOWN;
        }
    }
    
    private int getChunkCoordinate(final double positionCoordinate) {
        return Location.locToBlock(positionCoordinate) >> 4;
    }
    
    void onWorldLoad(final World world) {
        if (this.position.isInWorld(world)) {
            this.world = world;
            this.chunkLoadState = ChunkLoadState.UNKNOWN;
        }
    }
    
    void onWorldUnload(final World world) {
        if (this.position.isInWorld(world)) {
            this.world = null;
            this.chunkLoadState = ChunkLoadState.NOT_LOADED;
        }
    }
    
    void onChunkLoad(final Chunk chunk) {
        if (this.isInChunk(chunk)) {
            this.chunkLoadState = ChunkLoadState.LOADED;
        }
    }
    
    void onChunkUnload(final Chunk chunk) {
        if (this.isInChunk(chunk)) {
            this.chunkLoadState = ChunkLoadState.NOT_LOADED;
        }
    }
    
    private boolean isInChunk(final Chunk chunk) {
        return this.world != null && this.world == chunk.getWorld() && this.chunkX == chunk.getX() && this.chunkZ == chunk.getZ();
    }
    
    boolean isChunkLoaded() {
        if (this.chunkLoadState == ChunkLoadState.UNKNOWN) {
            if (this.world != null && this.world.isChunkLoaded(this.chunkX, this.chunkZ)) {
                this.chunkLoadState = ChunkLoadState.LOADED;
            }
            else {
                this.chunkLoadState = ChunkLoadState.NOT_LOADED;
            }
        }
        return this.chunkLoadState == ChunkLoadState.LOADED;
    }
    
    @Nullable
    World getWorldIfLoaded() {
        return this.world;
    }
    
    @NotNull
    ImmutablePosition getPosition() {
        return this.position;
    }
    
    @Override
    public String toString() {
        return this.position.toString();
    }
    
    private enum ChunkLoadState
    {
        LOADED, 
        NOT_LOADED, 
        UNKNOWN;
    }
}
