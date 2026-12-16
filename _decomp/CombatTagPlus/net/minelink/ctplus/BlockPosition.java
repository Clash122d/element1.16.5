// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus;

import org.bukkit.Location;

public final class BlockPosition
{
    private final String world;
    private final int x;
    private final int y;
    private final int z;
    
    public BlockPosition(final String world, final int x, final int y, final int z) {
        this.world = world;
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public BlockPosition(final Location loc) {
        this(loc.getWorld().getName(), loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
    }
    
    public String getWorld() {
        return this.world;
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getY() {
        return this.y;
    }
    
    public int getZ() {
        return this.z;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final BlockPosition that = (BlockPosition)o;
        return this.x == that.x && this.y == that.y && this.z == that.z && this.world.equals(that.world);
    }
    
    @Override
    public int hashCode() {
        int result = this.world.hashCode();
        result = 31 * result + this.x;
        result = 31 * result + this.y;
        result = 31 * result + this.z;
        return result;
    }
}
