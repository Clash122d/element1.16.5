// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.blocks;

import lombok.Generated;

public final class ChunkPosition
{
    private final int x;
    private final int z;
    
    @Generated
    public ChunkPosition(final int x, final int z) {
        this.x = x;
        this.z = z;
    }
    
    @Generated
    public int getX() {
        return this.x;
    }
    
    @Generated
    public int getZ() {
        return this.z;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ChunkPosition)) {
            return false;
        }
        final ChunkPosition other = (ChunkPosition)o;
        return this.getX() == other.getX() && this.getZ() == other.getZ();
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getX();
        result = result * 59 + this.getZ();
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "ChunkPosition(x=" + this.getX() + ", z=" + this.getZ();
    }
}
