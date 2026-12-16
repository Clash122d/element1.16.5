// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math;

import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import java.util.Comparator;
import com.google.common.base.Preconditions;

public abstract class BlockVector3
{
    public static final BlockVector3 ZERO;
    public static final BlockVector3 UNIT_X;
    public static final BlockVector3 UNIT_Y;
    public static final BlockVector3 UNIT_Z;
    public static final BlockVector3 UNIT_MINUS_X;
    public static final BlockVector3 UNIT_MINUS_Y;
    public static final BlockVector3 UNIT_MINUS_Z;
    public static final BlockVector3 ONE;
    private static final int WORLD_XZ_MINMAX = 30000000;
    private static final int WORLD_Y_MIN = -2048;
    private static final int WORLD_Y_MAX = 2047;
    private static final long BITS_26;
    private static final long BITS_12;
    
    public static BlockVector3 at(final double x, final double y, final double z) {
        return at((int)Math.floor(x), (int)Math.floor(y), (int)Math.floor(z));
    }
    
    public static BlockVector3 at(final int x, final int y, final int z) {
        return new BlockVector3Imp(x, y, z);
    }
    
    private static boolean isHorizontallyInBounds(final int h) {
        return -30000000 <= h && h <= 30000000;
    }
    
    public static boolean isLongPackable(final BlockVector3 location) {
        return isHorizontallyInBounds(location.getX()) && isHorizontallyInBounds(location.getZ()) && -2048 <= location.getY() && location.getY() <= 2047;
    }
    
    public static void checkLongPackable(final BlockVector3 location) {
        Preconditions.checkArgument(isLongPackable(location), "Location exceeds long packing limits: %s", (Object)location);
    }
    
    public static BlockVector3 fromLongPackedForm(final long packed) {
        return at(BitMath.unpackX(packed), BitMath.unpackY(packed), BitMath.unpackZ(packed));
    }
    
    public static Comparator<BlockVector3> sortByCoordsYzx() {
        return YzxOrderComparator.YZX_ORDER;
    }
    
    public MutableBlockVector3 setComponents(final double x, final double y, final double z) {
        return new MutableBlockVector3((int)x, (int)y, (int)z);
    }
    
    public MutableBlockVector3 setComponents(final int x, final int y, final int z) {
        return new MutableBlockVector3(x, y, z);
    }
    
    public long toLongPackedForm() {
        checkLongPackable(this);
        return ((long)this.getX() & BlockVector3.BITS_26) | ((long)this.getZ() & BlockVector3.BITS_26) << 26 | ((long)this.getY() & BlockVector3.BITS_12) << 52;
    }
    
    public MutableBlockVector3 mutX(final double x) {
        return new MutableBlockVector3((int)x, this.getY(), this.getZ());
    }
    
    public MutableBlockVector3 mutY(final double y) {
        return new MutableBlockVector3(this.getX(), (int)y, this.getZ());
    }
    
    public MutableBlockVector3 mutZ(final double z) {
        return new MutableBlockVector3(this.getX(), this.getY(), (int)z);
    }
    
    public MutableBlockVector3 mutX(final int x) {
        return new MutableBlockVector3(x, this.getY(), this.getZ());
    }
    
    public MutableBlockVector3 mutY(final int y) {
        return new MutableBlockVector3(this.getX(), y, this.getZ());
    }
    
    public MutableBlockVector3 mutZ(final int z) {
        return new MutableBlockVector3(this.getX(), this.getY(), z);
    }
    
    public BlockVector3 toImmutable() {
        return at(this.getX(), this.getY(), this.getZ());
    }
    
    public abstract int getX();
    
    public int getBlockX() {
        return this.getX();
    }
    
    public BlockVector3 withX(final int x) {
        return at(x, this.getY(), this.getZ());
    }
    
    public abstract int getY();
    
    public int getBlockY() {
        return this.getY();
    }
    
    public BlockVector3 withY(final int y) {
        return at(this.getX(), y, this.getZ());
    }
    
    public abstract int getZ();
    
    public int getBlockZ() {
        return this.getZ();
    }
    
    public BlockVector3 withZ(final int z) {
        return at(this.getX(), this.getY(), z);
    }
    
    public BlockVector3 add(final BlockVector3 other) {
        return this.add(other.getX(), other.getY(), other.getZ());
    }
    
    public BlockVector3 add(final int x, final int y, final int z) {
        return at(this.getX() + x, this.getY() + y, this.getZ() + z);
    }
    
    public BlockVector3 add(final BlockVector3... others) {
        int newX = this.getX();
        int newY = this.getY();
        int newZ = this.getZ();
        for (final BlockVector3 other : others) {
            newX += other.getX();
            newY += other.getY();
            newZ += other.getZ();
        }
        return at(newX, newY, newZ);
    }
    
    public BlockVector3 subtract(final BlockVector3 other) {
        return this.subtract(other.getX(), other.getY(), other.getZ());
    }
    
    public BlockVector3 subtract(final int x, final int y, final int z) {
        return at(this.getX() - x, this.getY() - y, this.getZ() - z);
    }
    
    public BlockVector3 subtract(final BlockVector3... others) {
        int newX = this.getX();
        int newY = this.getY();
        int newZ = this.getZ();
        for (final BlockVector3 other : others) {
            newX -= other.getX();
            newY -= other.getY();
            newZ -= other.getZ();
        }
        return at(newX, newY, newZ);
    }
    
    public BlockVector3 multiply(final BlockVector3 other) {
        return this.multiply(other.getX(), other.getY(), other.getZ());
    }
    
    public BlockVector3 multiply(final int x, final int y, final int z) {
        return at(this.getX() * x, this.getY() * y, this.getZ() * z);
    }
    
    public BlockVector3 multiply(final BlockVector3... others) {
        int newX = this.getX();
        int newY = this.getY();
        int newZ = this.getZ();
        for (final BlockVector3 other : others) {
            newX *= other.getX();
            newY *= other.getY();
            newZ *= other.getZ();
        }
        return at(newX, newY, newZ);
    }
    
    public BlockVector3 multiply(final int n) {
        return this.multiply(n, n, n);
    }
    
    public BlockVector3 divide(final BlockVector3 other) {
        return this.divide(other.getX(), other.getY(), other.getZ());
    }
    
    public BlockVector3 divide(final int x, final int y, final int z) {
        return at(this.getX() / x, this.getY() / y, this.getZ() / z);
    }
    
    public BlockVector3 divide(final int n) {
        return this.divide(n, n, n);
    }
    
    public BlockVector3 shr(final int x, final int y, final int z) {
        return at(this.getX() >> x, this.getY() >> y, this.getZ() >> z);
    }
    
    public BlockVector3 shr(final int n) {
        return this.shr(n, n, n);
    }
    
    public BlockVector3 shl(final int x, final int y, final int z) {
        return at(this.getX() << x, this.getY() << y, this.getZ() << z);
    }
    
    public BlockVector3 shl(final int n) {
        return this.shl(n, n, n);
    }
    
    public double length() {
        return Math.sqrt(this.lengthSq());
    }
    
    public int lengthSq() {
        return this.getX() * this.getX() + this.getY() * this.getY() + this.getZ() * this.getZ();
    }
    
    public double distance(final BlockVector3 other) {
        return Math.sqrt(this.distanceSq(other));
    }
    
    public int distanceSq(final BlockVector3 other) {
        final int dx = other.getX() - this.getX();
        final int dy = other.getY() - this.getY();
        final int dz = other.getZ() - this.getZ();
        return dx * dx + dy * dy + dz * dz;
    }
    
    public BlockVector3 normalize() {
        final double len = this.length();
        final double x = this.getX() / len;
        final double y = this.getY() / len;
        final double z = this.getZ() / len;
        return at(x, y, z);
    }
    
    public double dot(final BlockVector3 other) {
        return this.getX() * other.getX() + this.getY() * other.getY() + this.getZ() * other.getZ();
    }
    
    public BlockVector3 cross(final BlockVector3 other) {
        return new BlockVector3Imp(this.getY() * other.getZ() - this.getZ() * other.getY(), this.getZ() * other.getX() - this.getX() * other.getZ(), this.getX() * other.getY() - this.getY() * other.getX());
    }
    
    public boolean containedWithin(final BlockVector3 min, final BlockVector3 max) {
        return this.getX() >= min.getX() && this.getX() <= max.getX() && this.getY() >= min.getY() && this.getY() <= max.getY() && this.getZ() >= min.getZ() && this.getZ() <= max.getZ();
    }
    
    public BlockVector3 clampY(final int min, final int max) {
        Preconditions.checkArgument(min <= max, (Object)"minimum cannot be greater than maximum");
        if (this.getY() < min) {
            return at(this.getX(), min, this.getZ());
        }
        if (this.getY() > max) {
            return at(this.getX(), max, this.getZ());
        }
        return this;
    }
    
    public BlockVector3 floor() {
        return this;
    }
    
    public BlockVector3 ceil() {
        return this;
    }
    
    public BlockVector3 round() {
        return this;
    }
    
    public BlockVector3 abs() {
        return at(Math.abs(this.getX()), Math.abs(this.getY()), Math.abs(this.getZ()));
    }
    
    public BlockVector3 transform2D(double angle, final double aboutX, final double aboutZ, final double translateX, final double translateZ) {
        angle = Math.toRadians(angle);
        final double x = this.getX() - aboutX;
        final double z = this.getZ() - aboutZ;
        final double cos = Math.cos(angle);
        final double sin = Math.sin(angle);
        final double x2 = x * cos - z * sin;
        final double z2 = x * sin + z * cos;
        return at(x2 + aboutX + translateX, this.getY(), z2 + aboutZ + translateZ);
    }
    
    public double toPitch() {
        final double x = this.getX();
        final double z = this.getZ();
        if (x == 0.0 && z == 0.0) {
            return (this.getY() > 0) ? -90.0 : 90.0;
        }
        final double x2 = x * x;
        final double z2 = z * z;
        final double xz = Math.sqrt(x2 + z2);
        return Math.toDegrees(Math.atan(-this.getY() / xz));
    }
    
    public double toYaw() {
        final double x = this.getX();
        final double z = this.getZ();
        final double t = Math.atan2(-x, z);
        final double tau = 6.283185307179586;
        return Math.toDegrees((t + tau) % tau);
    }
    
    public BlockVector3 getMinimum(final BlockVector3 v2) {
        return new BlockVector3Imp(Math.min(this.getX(), v2.getX()), Math.min(this.getY(), v2.getY()), Math.min(this.getZ(), v2.getZ()));
    }
    
    public BlockVector3 getMaximum(final BlockVector3 v2) {
        return new BlockVector3Imp(Math.max(this.getX(), v2.getX()), Math.max(this.getY(), v2.getY()), Math.max(this.getZ(), v2.getZ()));
    }
    
    public boolean setOrdinal(final Extent orDefault, final int ordinal) {
        return orDefault.setBlock(this, BlockState.getFromOrdinal(ordinal));
    }
    
    public boolean setBlock(final Extent orDefault, final BlockState state) {
        return orDefault.setBlock(this, state);
    }
    
    public boolean setFullBlock(final Extent orDefault, final BaseBlock block) {
        return orDefault.setBlock(this, block);
    }
    
    public int getOrdinal(final Extent orDefault) {
        return this.getBlock(orDefault).getOrdinal();
    }
    
    public char getOrdinalChar(final Extent orDefault) {
        return (char)this.getOrdinal(orDefault);
    }
    
    public BlockState getBlock(final Extent orDefault) {
        return orDefault.getBlock(this);
    }
    
    public BaseBlock getFullBlock(final Extent orDefault) {
        return orDefault.getFullBlock(this);
    }
    
    public boolean setBiome(final Extent orDefault, final BiomeType type) {
        return orDefault.setBiome(this, type);
    }
    
    public BiomeType getBiome(final Extent orDefault) {
        return orDefault.getBiome(this);
    }
    
    public CompoundTag getNbtData(final Extent orDefault) {
        return orDefault.getFullBlock(this.getX(), this.getY(), this.getZ()).getNbtData();
    }
    
    public BlockState getOrdinalBelow(final Extent orDefault) {
        return orDefault.getBlock(this.getX(), this.getY() - 1, this.getZ());
    }
    
    public BlockState getStateAbove(final Extent orDefault) {
        return orDefault.getBlock(this.getX(), this.getY() + 1, this.getZ());
    }
    
    public BlockState getStateRelativeY(final Extent orDefault, final int y) {
        return orDefault.getBlock(this.getX(), this.getY() + y, this.getZ());
    }
    
    public BlockVector2 toBlockVector2() {
        return BlockVector2.at(this.getX(), this.getZ());
    }
    
    public Vector3 toVector3() {
        return Vector3.at(this.getX(), this.getY(), this.getZ());
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof BlockVector3)) {
            return false;
        }
        final BlockVector3 other = (BlockVector3)obj;
        return other.getX() == this.getX() && other.getY() == this.getY() && other.getZ() == this.getZ();
    }
    
    public final boolean equals(final BlockVector3 other) {
        return other != null && other.getX() == this.getX() && other.getY() == this.getY() && other.getZ() == this.getZ();
    }
    
    @Override
    public int hashCode() {
        return this.getX() ^ this.getZ() << 12 ^ this.getY() << 24;
    }
    
    @Override
    public String toString() {
        return "(" + this.getX() + ", " + this.getY() + ", " + this.getZ();
    }
    
    public String toParserString() {
        return this.getX() + "," + this.getY() + "," + this.getZ();
    }
    
    public BlockVector3 plus(final BlockVector3 other) {
        return this.add(other);
    }
    
    static {
        ZERO = at(0, 0, 0);
        UNIT_X = at(1, 0, 0);
        UNIT_Y = at(0, 1, 0);
        UNIT_Z = at(0, 0, 1);
        UNIT_MINUS_X = at(-1, 0, 0);
        UNIT_MINUS_Y = at(0, -1, 0);
        UNIT_MINUS_Z = at(0, 0, -1);
        ONE = at(1, 1, 1);
        BITS_26 = BitMath.mask(26);
        BITS_12 = BitMath.mask(12);
    }
    
    private static final class YzxOrderComparator
    {
        private static final Comparator<BlockVector3> YZX_ORDER;
        
        static {
            YZX_ORDER = Comparator.comparingInt(BlockVector3::getY).thenComparingInt(BlockVector3::getZ).thenComparingInt(BlockVector3::getX);
        }
    }
}
