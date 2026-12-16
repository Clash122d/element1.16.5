// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.geom;

import blib.com.mojang.datafixers.util.Function3;
import blib.com.mojang.datafixers.kinds.Applicative;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.serialization.codecs.RecordCodecBuilder;
import org.jetbrains.annotations.Contract;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.bukkit.World;
import org.bukkit.Location;
import org.bukkit.block.Block;
import blib.com.mojang.serialization.Codec;
import com.google.errorprone.annotations.Immutable;

@Immutable
public final class Vec3i
{
    public static final Codec<Vec3i> CODEC;
    public static final Vec3i ZERO;
    public final int x;
    public final int y;
    public final int z;
    
    public Vec3i(final int x, final int y, final int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public Vec3i(final Vec3d vec3i) {
        this.x = (int)vec3i.x;
        this.y = (int)vec3i.y;
        this.z = (int)vec3i.z;
    }
    
    public Vec3i(final Vec3f vec3i) {
        this.x = (int)vec3i.x;
        this.y = (int)vec3i.y;
        this.z = (int)vec3i.z;
    }
    
    public Vec3i(final Vec3l vec3l) {
        this.x = (int)vec3l.x;
        this.y = (int)vec3l.y;
        this.z = (int)vec3l.z;
    }
    
    public Vec3i(final Vec3s vec3s) {
        this.x = vec3s.x;
        this.y = vec3s.y;
        this.z = vec3s.z;
    }
    
    public Vec3i(final double x, final double y, final double z) {
        this.x = (int)x;
        this.y = (int)y;
        this.z = (int)z;
    }
    
    public Vec3i(final Block block) {
        this(block.getLocation());
    }
    
    public Vec3i(final Location location) {
        this.x = location.getBlockX();
        this.y = location.getBlockY();
        this.z = location.getBlockZ();
    }
    
    public Location toLocation(@Nullable final World world) {
        return new Location(world, (double)this.x, (double)this.y, (double)this.z);
    }
    
    public Block toBlock(@NotNull final World world) {
        return world.getBlockAt(this.x, this.y, this.z);
    }
    
    public Vec3i(final Vector v) {
        this((int)v.getX(), (int)v.getY(), (int)v.getZ());
    }
    
    public Vec3d toVec3d() {
        return new Vec3d(this.x, this.y, this.z);
    }
    
    @Deprecated
    public Vec3d blockCenter(final int scale) {
        return new Vec3d(this).add(0.5, 0.5, 0.5);
    }
    
    public Vec3d blockCenter() {
        return new Vec3d(this).add(0.5, 0.5, 0.5);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i mul(final int scale) {
        return new Vec3i(this.x * scale, this.y * scale, this.z * scale);
    }
    
    @Contract(value = " -> new", pure = true)
    public Vec3i abs() {
        return new Vec3i(Math.abs(this.x), Math.abs(this.y), Math.abs(this.z));
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    public Vec3i mul(final int x1, final int y1, final int z1) {
        return new Vec3i(this.x * x1, this.y * y1, this.z * z1);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i sub(final int val) {
        return new Vec3i(this.x - val, this.y - val, this.z - val);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    public Vec3i sub(final int x1, final int y1, final int z1) {
        return new Vec3i(this.x - x1, this.y - y1, this.z - z1);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i add(final int val) {
        return new Vec3i(this.x + val, this.y + val, this.z + val);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    public Vec3i add(final int x1, final int y1, final int z1) {
        return new Vec3i(this.x + x1, this.y + y1, this.z + z1);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i divide(final int scale) {
        return new Vec3i(this.x / scale, this.y / scale, this.z / scale);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    public Vec3i divide(final int x1, final int y1, final int z1) {
        return new Vec3i(this.x / x1, this.y / y1, this.z / z1);
    }
    
    @Contract(pure = true)
    public int dot(final int x1, final int y1, final int z1) {
        return this.x * x1 + this.y * y1 + this.z * z1;
    }
    
    @Contract(pure = true)
    public double distance(final double x1, final double y1, final double z1) {
        return Math.sqrt(this.square(this.x - x1) + this.square(this.y - y1) + this.square(this.z - z1));
    }
    
    @Contract(pure = true)
    public double distanceSquared(final double x1, final double y1, final double z1) {
        return this.square(this.x - x1) + this.square(this.y - y1) + this.square(this.z - z1);
    }
    
    @Contract(pure = true)
    public Vector toVector() {
        return new Vector(this.x, this.y, this.z);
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
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i setX(final int x1) {
        return new Vec3i(x1, this.y, this.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i setY(final int y1) {
        return new Vec3i(this.x, y1, this.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i setZ(final int z1) {
        return new Vec3i(this.x, this.y, z1);
    }
    
    public double length() {
        return Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i sub(final Vec3d t1) {
        return new Vec3i(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i mul(final Vec3d t1) {
        return new Vec3i(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i divide(final Vec3d t1) {
        return new Vec3i(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i add(final Vec3d t1) {
        return new Vec3i(this.x + t1.x, this.y + t1.y, this.z + t1.z);
    }
    
    @Contract(pure = true)
    public double dot(final Vec3d t1) {
        return this.x * t1.x + this.y * t1.y + this.z * t1.z;
    }
    
    @Contract(pure = true)
    public double distance(final Vec3d t1) {
        return Math.sqrt(this.square(this.x - t1.x) + this.square(this.y - t1.y) + this.square(this.z - t1.z));
    }
    
    @Contract(pure = true)
    public double distanceSquared(final Vec3d t1) {
        return this.square(this.x - t1.x) + this.square(this.y - t1.y) + this.square(this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i cross(final Vec3d t1) {
        return new Vec3i(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i sub(final Vec3f t1) {
        return new Vec3i(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i mul(final Vec3f t1) {
        return new Vec3i(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i divide(final Vec3f t1) {
        return new Vec3i(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i add(final Vec3f t1) {
        return new Vec3i(this.x + t1.x, this.y + t1.y, this.z + t1.z);
    }
    
    @Contract(pure = true)
    public float dot(final Vec3f t1) {
        return this.x * t1.x + this.y * t1.y + this.z * t1.z;
    }
    
    @Contract(pure = true)
    public double distance(final Vec3f t1) {
        return Math.sqrt(this.square(this.x - t1.x) + this.square(this.y - t1.y) + this.square(this.z - t1.z));
    }
    
    @Contract(pure = true)
    public double distanceSquared(final Vec3f t1) {
        return this.square(this.x - t1.x) + this.square(this.y - t1.y) + this.square(this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i cross(final Vec3f t1) {
        return new Vec3i(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i sub(final Vec3i t1) {
        return new Vec3i(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i mul(final Vec3i t1) {
        return new Vec3i(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i divide(final Vec3i t1) {
        return new Vec3i(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i add(final Vec3i t1) {
        return new Vec3i(this.x + t1.x, this.y + t1.y, this.z + t1.z);
    }
    
    @Contract(pure = true)
    public int dot(final Vec3i t1) {
        return this.x * t1.x + this.y * t1.y + this.z * t1.z;
    }
    
    @Contract(pure = true)
    public double distance(final Vec3i t1) {
        return Math.sqrt(this.square(this.x - t1.x) + this.square(this.y - t1.y) + this.square(this.z - t1.z));
    }
    
    @Contract(pure = true)
    public double distanceSquared(final Vec3i t1) {
        return this.square(this.x - t1.x) + this.square(this.y - t1.y) + this.square(this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i cross(final Vec3i t1) {
        return new Vec3i(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i sub(final Vec3l t1) {
        return new Vec3i((double)(this.x - t1.x), (double)(this.y - t1.y), (double)(this.z - t1.z));
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i mul(final Vec3l t1) {
        return new Vec3i((double)(this.x * t1.x), (double)(this.y * t1.y), (double)(this.z * t1.z));
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i divide(final Vec3l t1) {
        return new Vec3i((int)(this.x / t1.x), (int)(this.y / t1.y), (int)(this.z / t1.z));
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i add(final Vec3l t1) {
        return new Vec3i((double)(this.x + t1.x), (double)(this.y + t1.y), (double)(this.z + t1.z));
    }
    
    @Contract(pure = true)
    public double dot(final Vec3l t1) {
        return (double)(this.x * t1.x + this.y * t1.y + this.z * t1.z);
    }
    
    @Contract(pure = true)
    public double distance(final Vec3l t1) {
        return Math.sqrt(this.square((double)(this.x - t1.x)) + this.square((double)(this.y - t1.y)) + this.square((double)(this.z - t1.z)));
    }
    
    @Contract(pure = true)
    public double distanceSquared(final Vec3l t1) {
        return this.square((double)(this.x - t1.x)) + this.square((double)(this.y - t1.y)) + this.square((double)(this.z - t1.z));
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i cross(final Vec3l t1) {
        return new Vec3i((double)(this.y * t1.z - this.z * t1.y), (double)(t1.x * this.z - t1.z * this.x), (double)(this.x * t1.y - this.y * t1.x));
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i sub(final Vec3s t1) {
        return new Vec3i(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i mul(final Vec3s t1) {
        return new Vec3i(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i divide(final Vec3s t1) {
        return new Vec3i(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i add(final Vec3s t1) {
        return new Vec3i(this.x + t1.x, this.y + t1.y, this.z + t1.z);
    }
    
    @Contract(pure = true)
    public int dot(final Vec3s t1) {
        return this.x * t1.x + this.y * t1.y + this.z * t1.z;
    }
    
    @Contract(pure = true)
    public double distance(final Vec3s t1) {
        return Math.sqrt(this.square(this.x - t1.x) + this.square(this.y - t1.y) + this.square(this.z - t1.z));
    }
    
    @Contract(pure = true)
    public double distanceSquared(final Vec3s t1) {
        return this.square(this.x - t1.x) + this.square(this.y - t1.y) + this.square(this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i cross(final Vec3s t1) {
        return new Vec3i(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i sub(final Vector t1) {
        return new Vec3i(this.x - t1.getX(), this.y - t1.getY(), this.z - t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i mul(final Vector t1) {
        return new Vec3i(this.x * t1.getX(), this.y * t1.getY(), this.z * t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i divide(final Vector t1) {
        return new Vec3i(this.x / t1.getX(), this.y / t1.getY(), this.z / t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i add(final Vector t1) {
        return new Vec3i(this.x + t1.getX(), this.y + t1.getY(), this.z + t1.getZ());
    }
    
    @Contract(pure = true)
    public double dot(final Vector t1) {
        return this.x * t1.getX() + this.y * t1.getY() + this.z * t1.getZ();
    }
    
    @Contract(pure = true)
    public double distance(final Vector t1) {
        return Math.sqrt(this.square(this.x - t1.getX()) + this.square(this.y - t1.getY()) + this.square(this.z - t1.getZ()));
    }
    
    @Contract(pure = true)
    public double distanceSquared(final Vector t1) {
        return this.square(this.x - t1.getX()) + this.square(this.y - t1.getY()) + this.square(this.z - t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i cross(final Vector t1) {
        return new Vec3i(this.y * t1.getZ() - this.z * t1.getY(), t1.getX() * this.z - t1.getZ() * this.x, this.x * t1.getY() - this.y * t1.getX());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i sub(final Location t1) {
        return new Vec3i(this.x - t1.getX(), this.y - t1.getY(), this.z - t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i mul(final Location t1) {
        return new Vec3i(this.x * t1.getX(), this.y * t1.getY(), this.z * t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i divide(final Location t1) {
        return new Vec3i(this.x / t1.getX(), this.y / t1.getY(), this.z / t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i add(final Location t1) {
        return new Vec3i(this.x + t1.getX(), this.y + t1.getY(), this.z + t1.getZ());
    }
    
    @Contract(pure = true)
    public double dot(final Location t1) {
        return this.x * t1.getX() + this.y * t1.getY() + this.z * t1.getZ();
    }
    
    @Contract(pure = true)
    public double distance(final Location t1) {
        return Math.sqrt(this.square(this.x - t1.getX()) + this.square(this.y - t1.getY()) + this.square(this.z - t1.getZ()));
    }
    
    @Contract(pure = true)
    public double distanceSquared(final Location t1) {
        return this.square(this.x - t1.getX()) + this.square(this.y - t1.getY()) + this.square(this.z - t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3i cross(final Location t1) {
        return new Vec3i(this.y * t1.getZ() - this.z * t1.getY(), t1.getX() * this.z - t1.getZ() * this.x, this.x * t1.getY() - this.y * t1.getX());
    }
    
    private double square(final double d) {
        return d * d;
    }
    
    @Override
    public int hashCode() {
        long bits = 7L;
        bits = 31L * bits + this.x;
        bits = 31L * bits + this.y;
        bits = 31L * bits + this.z;
        return (int)(bits ^ bits >> 32);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof final Vec3i v) {
            return this.x == v.x && this.y == v.y && this.z == v.z;
        }
        return false;
    }
    
    @Override
    public String toString() {
        return "Vec3i[" + this.x + ", " + this.y + ", " + this.z;
    }
    
    static {
        CODEC = RecordCodecBuilder.create(instance -> instance.group(Codec.INT.fieldOf("x").forGetter(Vec3i::getX), Codec.INT.fieldOf("y").forGetter(Vec3i::getY), Codec.INT.fieldOf("z").forGetter(Vec3i::getZ)).apply(instance, Vec3i::new));
        ZERO = new Vec3i(0, 0, 0);
    }
}
