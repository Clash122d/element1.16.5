// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math;

public final class BlockVector3Imp extends BlockVector3
{
    public static final BlockVector3Imp ZERO;
    public static final BlockVector3Imp UNIT_X;
    public static final BlockVector3Imp UNIT_Y;
    public static final BlockVector3Imp UNIT_Z;
    public static final BlockVector3Imp ONE;
    private final int x;
    private final int y;
    private final int z;
    
    public static BlockVector3Imp at(final double x, final double y, final double z) {
        return at((int)Math.floor(x), (int)Math.floor(y), (int)Math.floor(z));
    }
    
    public static BlockVector3Imp at(final int x, final int y, final int z) {
        return new BlockVector3Imp(x, y, z);
    }
    
    protected BlockVector3Imp(final int x, final int y, final int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    @Override
    public final int getX() {
        return this.x;
    }
    
    @Override
    public final int getY() {
        return this.y;
    }
    
    @Override
    public final int getZ() {
        return this.z;
    }
    
    @Override
    public int hashCode() {
        return this.getX() ^ this.getZ() << 12 ^ this.getY() << 24;
    }
    
    @Override
    public final BlockVector3 toImmutable() {
        return this;
    }
    
    @Override
    public String toString() {
        return "(" + this.getX() + ", " + this.getY() + ", " + this.getZ();
    }
    
    static {
        ZERO = new BlockVector3Imp(0, 0, 0);
        UNIT_X = new BlockVector3Imp(1, 0, 0);
        UNIT_Y = new BlockVector3Imp(0, 1, 0);
        UNIT_Z = new BlockVector3Imp(0, 0, 1);
        ONE = new BlockVector3Imp(1, 1, 1);
    }
}
