// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math;

import com.fastasyncworldedit.core.math.MutableBlockVector2;
import java.util.Comparator;

public class BlockVector2
{
    public static final BlockVector2 ZERO;
    public static final BlockVector2 UNIT_X;
    public static final BlockVector2 UNIT_Z;
    public static final BlockVector2 ONE;
    public static final Comparator<BlockVector2> COMPARING_GRID_ARRANGEMENT;
    protected int x;
    protected int z;
    
    public static BlockVector2 at(final double x, final double z) {
        return at((int)Math.floor(x), (int)Math.floor(z));
    }
    
    public static BlockVector2 at(final int x, final int z) {
        return new BlockVector2(x, z);
    }
    
    protected BlockVector2() {
    }
    
    protected BlockVector2(final int x, final int z) {
        this.x = x;
        this.z = z;
    }
    
    public MutableBlockVector2 setComponents(final int x, final int z) {
        return new MutableBlockVector2(x, z);
    }
    
    public MutableBlockVector2 mutX(final double x) {
        return new MutableBlockVector2((int)x, this.z);
    }
    
    public MutableBlockVector2 mutZ(final double z) {
        return new MutableBlockVector2(this.x, (int)z);
    }
    
    public MutableBlockVector2 mutX(final int x) {
        return new MutableBlockVector2(x, this.z);
    }
    
    public MutableBlockVector2 mutZ(final int z) {
        return new MutableBlockVector2(this.x, z);
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getBlockX() {
        return this.x;
    }
    
    public BlockVector2 withX(final int x) {
        return at(x, this.z);
    }
    
    public int getZ() {
        return this.z;
    }
    
    public int getBlockZ() {
        return this.z;
    }
    
    public BlockVector2 withZ(final int z) {
        return at(this.x, z);
    }
    
    public MutableBlockVector2 nextPosition() {
        final int absX = Math.abs(this.x);
        final int absY = Math.abs(this.z);
        if (absX > absY) {
            if (this.x > 0) {
                return this.setComponents(this.x, this.z + 1);
            }
            return this.setComponents(this.x, this.z - 1);
        }
        else if (absY > absX) {
            if (this.z > 0) {
                return this.setComponents(this.x - 1, this.z);
            }
            return this.setComponents(this.x + 1, this.z);
        }
        else {
            if (this.x == this.z && this.x > 0) {
                return this.setComponents(this.x, this.z + 1);
            }
            if (this.x == absX) {
                return this.setComponents(this.x, this.z + 1);
            }
            if (this.z == absY) {
                return this.setComponents(this.x, this.z - 1);
            }
            return this.setComponents(this.x + 1, this.z);
        }
    }
    
    public BlockVector2 add(final BlockVector2 other) {
        return this.add(other.x, other.z);
    }
    
    public BlockVector2 add(final int x, final int z) {
        return at(this.x + x, this.z + z);
    }
    
    public BlockVector2 add(final BlockVector2... others) {
        int newX = this.x;
        int newZ = this.z;
        for (final BlockVector2 other : others) {
            newX += other.x;
            newZ += other.z;
        }
        return at(newX, newZ);
    }
    
    public BlockVector2 subtract(final BlockVector2 other) {
        return this.subtract(other.x, other.z);
    }
    
    public BlockVector2 subtract(final int x, final int z) {
        return at(this.x - x, this.z - z);
    }
    
    public BlockVector2 subtract(final BlockVector2... others) {
        int newX = this.x;
        int newZ = this.z;
        for (final BlockVector2 other : others) {
            newX -= other.x;
            newZ -= other.z;
        }
        return at(newX, newZ);
    }
    
    public BlockVector2 multiply(final BlockVector2 other) {
        return this.multiply(other.x, other.z);
    }
    
    public BlockVector2 multiply(final int x, final int z) {
        return at(this.x * x, this.z * z);
    }
    
    public BlockVector2 multiply(final BlockVector2... others) {
        int newX = this.x;
        int newZ = this.z;
        for (final BlockVector2 other : others) {
            newX *= other.x;
            newZ *= other.z;
        }
        return at(newX, newZ);
    }
    
    public BlockVector2 multiply(final int n) {
        return this.multiply(n, n);
    }
    
    public BlockVector2 divide(final BlockVector2 other) {
        return this.divide(other.x, other.z);
    }
    
    public BlockVector2 divide(final int x, final int z) {
        return at(this.x / x, this.z / z);
    }
    
    public BlockVector2 divide(final int n) {
        return this.divide(n, n);
    }
    
    public BlockVector2 shr(final int x, final int z) {
        return at(this.x >> x, this.z >> z);
    }
    
    public BlockVector2 shr(final int n) {
        return this.shr(n, n);
    }
    
    public double length() {
        return Math.sqrt(this.lengthSq());
    }
    
    public int lengthSq() {
        return this.x * this.x + this.z * this.z;
    }
    
    public double distance(final BlockVector2 other) {
        return Math.sqrt(this.distanceSq(other));
    }
    
    public int distanceSq(final BlockVector2 other) {
        final int dx = other.x - this.x;
        final int dz = other.z - this.z;
        return dx * dx + dz * dz;
    }
    
    public BlockVector2 normalize() {
        final double len = this.length();
        final double x = this.x / len;
        final double z = this.z / len;
        return at(x, z);
    }
    
    public int dot(final BlockVector2 other) {
        return this.x * other.x + this.z * other.z;
    }
    
    public boolean containedWithin(final BlockVector2 min, final BlockVector2 max) {
        return this.x >= min.x && this.x <= max.x && this.z >= min.z && this.z <= max.z;
    }
    
    public BlockVector2 floor() {
        return this;
    }
    
    public BlockVector2 ceil() {
        return this;
    }
    
    public BlockVector2 round() {
        return this;
    }
    
    public BlockVector2 abs() {
        return at(Math.abs(this.x), Math.abs(this.z));
    }
    
    public BlockVector2 transform2D(double angle, final double aboutX, final double aboutZ, final double translateX, final double translateZ) {
        angle = Math.toRadians(angle);
        final double x = this.x - aboutX;
        final double z = this.z - aboutZ;
        final double cos = Math.cos(angle);
        final double sin = Math.sin(angle);
        final double x2 = x * cos - z * sin;
        final double z2 = x * sin + z * cos;
        return at(x2 + aboutX + translateX, z2 + aboutZ + translateZ);
    }
    
    public BlockVector2 getMinimum(final BlockVector2 v2) {
        return new BlockVector2(Math.min(this.x, v2.x), Math.min(this.z, v2.z));
    }
    
    public BlockVector2 getMaximum(final BlockVector2 v2) {
        return new BlockVector2(Math.max(this.x, v2.x), Math.max(this.z, v2.z));
    }
    
    public Vector2 toVector2() {
        return Vector2.at(this.x, this.z);
    }
    
    public Vector3 toVector3() {
        return this.toVector3(0.0);
    }
    
    public Vector3 toVector3(final double y) {
        return Vector3.at(this.x, y, this.z);
    }
    
    public BlockVector3 toBlockVector3() {
        return this.toBlockVector3(0);
    }
    
    public BlockVector3 toBlockVector3(final int y) {
        return BlockVector3.at(this.x, y, this.z);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof BlockVector2)) {
            return false;
        }
        final BlockVector2 other = (BlockVector2)obj;
        return other.x == this.x && other.z == this.z;
    }
    
    @Override
    public int hashCode() {
        return this.x << 16 ^ this.z;
    }
    
    @Override
    public String toString() {
        return "(" + this.x + ", " + this.z;
    }
    
    public String toParserString() {
        return this.x + "," + this.z;
    }
    
    static {
        ZERO = new BlockVector2(0, 0);
        UNIT_X = new BlockVector2(1, 0);
        UNIT_Z = new BlockVector2(0, 1);
        ONE = new BlockVector2(1, 1);
        COMPARING_GRID_ARRANGEMENT = Comparator.comparingInt(BlockVector2::getZ).thenComparingInt(BlockVector2::getX);
    }
}
