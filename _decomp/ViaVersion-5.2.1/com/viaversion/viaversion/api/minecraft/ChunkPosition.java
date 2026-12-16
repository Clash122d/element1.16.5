// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft;

import java.util.Objects;

public final class ChunkPosition
{
    private final int chunkX;
    private final int chunkZ;
    
    public ChunkPosition(final int chunkX, final int chunkZ) {
        this.chunkX = chunkX;
        this.chunkZ = chunkZ;
    }
    
    public ChunkPosition(final long chunkKey) {
        this.chunkX = (int)chunkKey;
        this.chunkZ = (int)(chunkKey >> 32);
    }
    
    public int chunkX() {
        return this.chunkX;
    }
    
    public int chunkZ() {
        return this.chunkZ;
    }
    
    public long chunkKey() {
        return chunkKey(this.chunkX, this.chunkZ);
    }
    
    public static long chunkKey(final int chunkX, final int chunkZ) {
        return ((long)chunkX & 0xFFFFFFFFL) | ((long)chunkZ & 0xFFFFFFFFL) << 32;
    }
    
    public static long chunkKeyForBlock(final int x, final int z) {
        return chunkKey(x >> 4, z >> 4);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChunkPosition that = (ChunkPosition)o;
        return this.chunkX == that.chunkX && this.chunkZ == that.chunkZ;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.chunkX, this.chunkZ);
    }
    
    @Override
    public String toString() {
        return "ChunkPosition{chunkX=" + this.chunkX + ", chunkZ=" + this.chunkZ;
    }
}
