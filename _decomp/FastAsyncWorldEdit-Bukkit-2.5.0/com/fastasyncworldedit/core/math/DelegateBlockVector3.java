// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math;

import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.extent.Extent;
import java.util.Comparator;
import com.sk89q.worldedit.math.BlockVector3;

public class DelegateBlockVector3 extends BlockVector3
{
    private BlockVector3 parent;
    
    public DelegateBlockVector3 init(final BlockVector3 parent) {
        this.parent = parent;
        return this;
    }
    
    public static BlockVector3 at(final double x, final double y, final double z) {
        return BlockVector3.at(x, y, z);
    }
    
    public static BlockVector3 at(final int x, final int y, final int z) {
        return BlockVector3.at(x, y, z);
    }
    
    public static boolean isLongPackable(final BlockVector3 location) {
        return BlockVector3.isLongPackable(location);
    }
    
    public static void checkLongPackable(final BlockVector3 location) {
        BlockVector3.checkLongPackable(location);
    }
    
    public static BlockVector3 fromLongPackedForm(final long packed) {
        return BlockVector3.fromLongPackedForm(packed);
    }
    
    public static Comparator<BlockVector3> sortByCoordsYzx() {
        return BlockVector3.sortByCoordsYzx();
    }
    
    @Override
    public MutableBlockVector3 setComponents(final double x, final double y, final double z) {
        return this.parent.setComponents(x, y, z);
    }
    
    @Override
    public MutableBlockVector3 setComponents(final int x, final int y, final int z) {
        return this.parent.setComponents(x, y, z);
    }
    
    @Override
    public MutableBlockVector3 mutX(final double x) {
        return this.parent.mutX(x);
    }
    
    @Override
    public MutableBlockVector3 mutY(final double y) {
        return this.parent.mutY(y);
    }
    
    @Override
    public MutableBlockVector3 mutZ(final double z) {
        return this.parent.mutZ(z);
    }
    
    @Override
    public MutableBlockVector3 mutX(final int x) {
        return this.parent.mutX(x);
    }
    
    @Override
    public MutableBlockVector3 mutY(final int y) {
        return this.parent.mutY(y);
    }
    
    @Override
    public MutableBlockVector3 mutZ(final int z) {
        return this.parent.mutZ(z);
    }
    
    @Override
    public BlockVector3 toImmutable() {
        return this.parent.toImmutable();
    }
    
    @Override
    public long toLongPackedForm() {
        return this.parent.toLongPackedForm();
    }
    
    @Override
    public int getX() {
        return this.parent.getX();
    }
    
    @Override
    public int getBlockX() {
        return this.parent.getBlockX();
    }
    
    @Override
    public BlockVector3 withX(final int x) {
        return this.parent.withX(x);
    }
    
    @Override
    public int getY() {
        return this.parent.getY();
    }
    
    @Override
    public int getBlockY() {
        return this.parent.getBlockY();
    }
    
    @Override
    public BlockVector3 withY(final int y) {
        return this.parent.withY(y);
    }
    
    @Override
    public int getZ() {
        return this.parent.getZ();
    }
    
    @Override
    public int getBlockZ() {
        return this.parent.getBlockZ();
    }
    
    @Override
    public BlockVector3 withZ(final int z) {
        return this.parent.withZ(z);
    }
    
    @Override
    public BlockVector3 add(final BlockVector3 other) {
        return this.parent.add(other);
    }
    
    @Override
    public BlockVector3 add(final int x, final int y, final int z) {
        return this.parent.add(x, y, z);
    }
    
    @Override
    public BlockVector3 add(final BlockVector3... others) {
        return this.parent.add(others);
    }
    
    @Override
    public BlockVector3 subtract(final BlockVector3 other) {
        return this.parent.subtract(other);
    }
    
    @Override
    public BlockVector3 subtract(final int x, final int y, final int z) {
        return this.parent.subtract(x, y, z);
    }
    
    @Override
    public BlockVector3 subtract(final BlockVector3... others) {
        return this.parent.subtract(others);
    }
    
    @Override
    public BlockVector3 multiply(final BlockVector3 other) {
        return this.parent.multiply(other);
    }
    
    @Override
    public BlockVector3 multiply(final int x, final int y, final int z) {
        return this.parent.multiply(x, y, z);
    }
    
    @Override
    public BlockVector3 multiply(final BlockVector3... others) {
        return this.parent.multiply(others);
    }
    
    @Override
    public BlockVector3 multiply(final int n) {
        return this.parent.multiply(n);
    }
    
    @Override
    public BlockVector3 divide(final BlockVector3 other) {
        return this.parent.divide(other);
    }
    
    @Override
    public BlockVector3 divide(final int x, final int y, final int z) {
        return this.parent.divide(x, y, z);
    }
    
    @Override
    public BlockVector3 divide(final int n) {
        return this.parent.divide(n);
    }
    
    @Override
    public BlockVector3 shr(final int x, final int y, final int z) {
        return this.parent.shr(x, y, z);
    }
    
    @Override
    public BlockVector3 shr(final int n) {
        return this.parent.shr(n);
    }
    
    @Override
    public BlockVector3 shl(final int x, final int y, final int z) {
        return this.parent.shl(x, y, z);
    }
    
    @Override
    public BlockVector3 shl(final int n) {
        return this.parent.shl(n);
    }
    
    @Override
    public double length() {
        return this.parent.length();
    }
    
    @Override
    public int lengthSq() {
        return this.parent.lengthSq();
    }
    
    @Override
    public double distance(final BlockVector3 other) {
        return this.parent.distance(other);
    }
    
    @Override
    public int distanceSq(final BlockVector3 other) {
        return this.parent.distanceSq(other);
    }
    
    @Override
    public BlockVector3 normalize() {
        return this.parent.normalize();
    }
    
    @Override
    public double dot(final BlockVector3 other) {
        return this.parent.dot(other);
    }
    
    @Override
    public BlockVector3 cross(final BlockVector3 other) {
        return this.parent.cross(other);
    }
    
    @Override
    public boolean containedWithin(final BlockVector3 min, final BlockVector3 max) {
        return this.parent.containedWithin(min, max);
    }
    
    @Override
    public BlockVector3 clampY(final int min, final int max) {
        return this.parent.clampY(min, max);
    }
    
    @Override
    public BlockVector3 floor() {
        return this.parent.floor();
    }
    
    @Override
    public BlockVector3 ceil() {
        return this.parent.ceil();
    }
    
    @Override
    public BlockVector3 round() {
        return this.parent.round();
    }
    
    @Override
    public BlockVector3 abs() {
        return this.parent.abs();
    }
    
    @Override
    public BlockVector3 transform2D(final double angle, final double aboutX, final double aboutZ, final double translateX, final double translateZ) {
        return this.parent.transform2D(angle, aboutX, aboutZ, translateX, translateZ);
    }
    
    @Override
    public double toPitch() {
        return this.parent.toPitch();
    }
    
    @Override
    public double toYaw() {
        return this.parent.toYaw();
    }
    
    @Override
    public BlockVector3 getMinimum(final BlockVector3 v2) {
        return this.parent.getMinimum(v2);
    }
    
    @Override
    public BlockVector3 getMaximum(final BlockVector3 v2) {
        return this.parent.getMaximum(v2);
    }
    
    @Override
    public boolean setOrdinal(final Extent orDefault, final int ordinal) {
        return this.parent.setOrdinal(orDefault, ordinal);
    }
    
    @Override
    public boolean setBlock(final Extent orDefault, final BlockState state) {
        return this.parent.setBlock(orDefault, state);
    }
    
    @Override
    public boolean setFullBlock(final Extent orDefault, final BaseBlock block) {
        return this.parent.setFullBlock(orDefault, block);
    }
    
    @Override
    public int getOrdinal(final Extent orDefault) {
        return this.parent.getOrdinal(orDefault);
    }
    
    @Override
    public char getOrdinalChar(final Extent orDefault) {
        return this.parent.getOrdinalChar(orDefault);
    }
    
    @Override
    public BlockState getBlock(final Extent orDefault) {
        return this.parent.getBlock(orDefault);
    }
    
    @Override
    public BaseBlock getFullBlock(final Extent orDefault) {
        return this.parent.getFullBlock(orDefault);
    }
    
    @Override
    public boolean setBiome(final Extent orDefault, final BiomeType type) {
        return this.parent.setBiome(orDefault, type);
    }
    
    @Override
    public BiomeType getBiome(final Extent orDefault) {
        return this.parent.getBiome(orDefault);
    }
    
    @Override
    public CompoundTag getNbtData(final Extent orDefault) {
        return this.parent.getNbtData(orDefault);
    }
    
    @Override
    public BlockState getOrdinalBelow(final Extent orDefault) {
        return this.parent.getOrdinalBelow(orDefault);
    }
    
    @Override
    public BlockState getStateAbove(final Extent orDefault) {
        return this.parent.getStateAbove(orDefault);
    }
    
    @Override
    public BlockState getStateRelativeY(final Extent orDefault, final int y) {
        return this.parent.getStateRelativeY(orDefault, y);
    }
    
    @Override
    public BlockVector2 toBlockVector2() {
        return this.parent.toBlockVector2();
    }
    
    @Override
    public Vector3 toVector3() {
        return this.parent.toVector3();
    }
    
    @Override
    public boolean equals(final Object obj) {
        return this.parent.equals(obj);
    }
    
    @Override
    public int hashCode() {
        return this.parent.hashCode();
    }
    
    @Override
    public String toString() {
        return this.parent.toString();
    }
    
    @Override
    public BlockVector3 plus(final BlockVector3 other) {
        return this.parent.plus(other);
    }
}
