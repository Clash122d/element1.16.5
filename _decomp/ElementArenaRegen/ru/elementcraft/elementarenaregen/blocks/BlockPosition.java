// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.blocks;

import lombok.Generated;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.Location;

public final class BlockPosition
{
    private final int x;
    private final int y;
    private final int z;
    
    public BlockPosition(final Location location) {
        this(location.getBlockX(), location.getBlockY(), location.getBlockZ());
    }
    
    public BlockPosition(final Block block) {
        this(block.getLocation());
    }
    
    @Override
    public String toString() {
        return this.x + ";" + this.y + ";" + this.z;
    }
    
    public static BlockPosition from(final me.lucko.helper.serialize.BlockPosition blockPosition) {
        return new BlockPosition(blockPosition.getX(), blockPosition.getY(), blockPosition.getZ());
    }
    
    public me.lucko.helper.serialize.BlockPosition toLucko(final World world) {
        return me.lucko.helper.serialize.BlockPosition.of(this.x, this.y, this.z, world);
    }
    
    @Generated
    public int getX() {
        return this.x;
    }
    
    @Generated
    public int getY() {
        return this.y;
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
        if (!(o instanceof BlockPosition)) {
            return false;
        }
        final BlockPosition other = (BlockPosition)o;
        return this.getX() == other.getX() && this.getY() == other.getY() && this.getZ() == other.getZ();
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getX();
        result = result * 59 + this.getY();
        result = result * 59 + this.getZ();
        return result;
    }
    
    @Generated
    public BlockPosition(final int x, final int y, final int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
}
