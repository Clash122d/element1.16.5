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
import org.jetbrains.annotations.Nullable;
import org.bukkit.World;
import org.bukkit.Location;
import blib.com.mojang.serialization.Codec;
import com.google.errorprone.annotations.Immutable;

@Immutable
public final class Vec3d
{
    public static final Codec<Vec3d> CODEC;
    public static final Vec3d ZERO;
    public final double x;
    public final double y;
    public final double z;
    
    public Vec3d(final Location location) {
        this.x = location.getX();
        this.y = location.getY();
        this.z = location.getZ();
    }
    
    public Vec3d(final Vec3i vec3i) {
        this.x = vec3i.x;
        this.y = vec3i.y;
        this.z = vec3i.z;
    }
    
    public Vec3d(final Vec3f vec3i) {
        this.x = vec3i.x;
        this.y = vec3i.y;
        this.z = vec3i.z;
    }
    
    public Vec3d(final Vec3l vec3l) {
        this.x = (double)vec3l.x;
        this.y = (double)vec3l.y;
        this.z = (double)vec3l.z;
    }
    
    public Vec3d(final Vec3s vec3s) {
        this.x = vec3s.x;
        this.y = vec3s.y;
        this.z = vec3s.z;
    }
    
    public Vec3d(final double x, final double y, final double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public Location toLocation(@Nullable final World world) {
        return new Location(world, this.x, this.y, this.z);
    }
    
    public Vec3d(final Vec3d v) {
        this(v.getX(), v.getY(), v.getZ());
    }
    
    public Vec3d(final Vector v) {
        this(v.getX(), v.getY(), v.getZ());
    }
    
    public static Vec3d sub(final Vec3d t1, final Vec3d t2) {
        return new Vec3d(t1.x - t2.x, t1.y - t2.y, t1.z - t2.z);
    }
    
    public static Vec3d add(final Vec3d t1, final Vec3d t2) {
        return new Vec3d(t1.x + t2.x, t1.y + t2.y, t1.z + t2.z);
    }
    
    public double lengthSquared() {
        return this.square(this.x) + this.square(this.y) + this.square(this.z);
    }
    
    @Contract(value = " -> new", pure = true)
    public Vec3d normalize() {
        final double norm = 1.0 / this.length();
        return new Vec3d(this.x * norm, this.y * norm, this.z * norm);
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    public static Vec3d cross(final Vec3d v1, final Vec3d v2) {
        return new Vec3d(v1.y * v2.z - v1.z * v2.y, v2.x * v1.z - v2.z * v1.x, v1.x * v2.y - v1.y * v2.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d multiply(final double m) {
        return new Vec3d(this.x * m, this.y * m, this.z * m);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d rotateAroundX(final double angle) {
        final double angleCos = Math.cos(angle);
        final double angleSin = Math.sin(angle);
        final double y = angleCos * this.y - angleSin * this.z;
        final double z = angleSin * this.y + angleCos * this.z;
        return new Vec3d(this.x, y, z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d rotateAroundY(final double angle) {
        final double angleCos = Math.cos(angle);
        final double angleSin = Math.sin(angle);
        final double x = angleCos * this.x + angleSin * this.z;
        final double z = -angleSin * this.x + angleCos * this.z;
        return new Vec3d(x, this.y, z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d rotateAroundZ(final double angle) {
        final double angleCos = Math.cos(angle);
        final double angleSin = Math.sin(angle);
        final double x = angleCos * this.x - angleSin * this.y;
        final double y = angleSin * this.x + angleCos * this.y;
        return new Vec3d(x, y, this.z);
    }
    
    public Vec3i toBlockPos() {
        return new Vec3i(NumberUtil.floor(this.x), NumberUtil.floor(this.y), NumberUtil.floor(this.z));
    }
    
    private double square(final double d) {
        return d * d;
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d mul(final double scale) {
        return new Vec3d(this.x * scale, this.y * scale, this.z * scale);
    }
    
    @Contract(value = " -> new", pure = true)
    public Vec3d abs() {
        return new Vec3d(Math.abs(this.x), Math.abs(this.y), Math.abs(this.z));
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    public Vec3d mul(final double x1, final double y1, final double z1) {
        return new Vec3d(this.x * x1, this.y * y1, this.z * z1);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d sub(final double val) {
        return new Vec3d(this.x - val, this.y - val, this.z - val);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    public Vec3d sub(final double x1, final double y1, final double z1) {
        return new Vec3d(this.x - x1, this.y - y1, this.z - z1);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d add(final double val) {
        return new Vec3d(this.x + val, this.y + val, this.z + val);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    public Vec3d add(final double x1, final double y1, final double z1) {
        return new Vec3d(this.x + x1, this.y + y1, this.z + z1);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d divide(final double scale) {
        return new Vec3d(this.x / scale, this.y / scale, this.z / scale);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    public Vec3d divide(final double x1, final double y1, final double z1) {
        return new Vec3d(this.x / x1, this.y / y1, this.z / z1);
    }
    
    @Contract(pure = true)
    public double dot(final double x1, final double y1, final double z1) {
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
    
    public double getX() {
        return this.x;
    }
    
    public double getY() {
        return this.y;
    }
    
    public double getZ() {
        return this.z;
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d setX(final double x1) {
        return new Vec3d(x1, this.y, this.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d setY(final double y1) {
        return new Vec3d(this.x, y1, this.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d setZ(final double z1) {
        return new Vec3d(this.x, this.y, z1);
    }
    
    public double length() {
        return Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d sub(final Vec3d t1) {
        return new Vec3d(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d mul(final Vec3d t1) {
        return new Vec3d(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d divide(final Vec3d t1) {
        return new Vec3d(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d add(final Vec3d t1) {
        return new Vec3d(this.x + t1.x, this.y + t1.y, this.z + t1.z);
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
    public Vec3d cross(final Vec3d t1) {
        return new Vec3d(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d sub(final Vec3f t1) {
        return new Vec3d(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d mul(final Vec3f t1) {
        return new Vec3d(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d divide(final Vec3f t1) {
        return new Vec3d(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d add(final Vec3f t1) {
        return new Vec3d(this.x + t1.x, this.y + t1.y, this.z + t1.z);
    }
    
    @Contract(pure = true)
    public double dot(final Vec3f t1) {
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
    public Vec3d cross(final Vec3f t1) {
        return new Vec3d(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d sub(final Vec3i t1) {
        return new Vec3d(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d mul(final Vec3i t1) {
        return new Vec3d(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d divide(final Vec3i t1) {
        return new Vec3d(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d add(final Vec3i t1) {
        return new Vec3d(this.x + t1.x, this.y + t1.y, this.z + t1.z);
    }
    
    @Contract(pure = true)
    public double dot(final Vec3i t1) {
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
    public Vec3d cross(final Vec3i t1) {
        return new Vec3d(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d sub(final Vec3l t1) {
        return new Vec3d(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d mul(final Vec3l t1) {
        return new Vec3d(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d divide(final Vec3l t1) {
        return new Vec3d(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d add(final Vec3l t1) {
        return new Vec3d(this.x + t1.x, this.y + t1.y, this.z + t1.z);
    }
    
    @Contract(pure = true)
    public double dot(final Vec3l t1) {
        return this.x * t1.x + this.y * t1.y + this.z * t1.z;
    }
    
    @Contract(pure = true)
    public double distance(final Vec3l t1) {
        return Math.sqrt(this.square(this.x - t1.x) + this.square(this.y - t1.y) + this.square(this.z - t1.z));
    }
    
    @Contract(pure = true)
    public double distanceSquared(final Vec3l t1) {
        return this.square(this.x - t1.x) + this.square(this.y - t1.y) + this.square(this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d cross(final Vec3l t1) {
        return new Vec3d(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d sub(final Vec3s t1) {
        return new Vec3d(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d mul(final Vec3s t1) {
        return new Vec3d(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d divide(final Vec3s t1) {
        return new Vec3d(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d add(final Vec3s t1) {
        return new Vec3d(this.x + t1.x, this.y + t1.y, this.z + t1.z);
    }
    
    @Contract(pure = true)
    public double dot(final Vec3s t1) {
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
    public Vec3d cross(final Vec3s t1) {
        return new Vec3d(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d sub(final Vector t1) {
        return new Vec3d(this.x - t1.getX(), this.y - t1.getY(), this.z - t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d mul(final Vector t1) {
        return new Vec3d(this.x * t1.getX(), this.y * t1.getY(), this.z * t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d divide(final Vector t1) {
        return new Vec3d(this.x / t1.getX(), this.y / t1.getY(), this.z / t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d add(final Vector t1) {
        return new Vec3d(this.x + t1.getX(), this.y + t1.getY(), this.z + t1.getZ());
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
    public Vec3d cross(final Vector t1) {
        return new Vec3d(this.y * t1.getZ() - this.z * t1.getY(), t1.getX() * this.z - t1.getZ() * this.x, this.x * t1.getY() - this.y * t1.getX());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d sub(final Location t1) {
        return new Vec3d(this.x - t1.getX(), this.y - t1.getY(), this.z - t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d mul(final Location t1) {
        return new Vec3d(this.x * t1.getX(), this.y * t1.getY(), this.z * t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d divide(final Location t1) {
        return new Vec3d(this.x / t1.getX(), this.y / t1.getY(), this.z / t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3d add(final Location t1) {
        return new Vec3d(this.x + t1.getX(), this.y + t1.getY(), this.z + t1.getZ());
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
    public Vec3d cross(final Location t1) {
        return new Vec3d(this.y * t1.getZ() - this.z * t1.getY(), t1.getX() * this.z - t1.getZ() * this.x, this.x * t1.getY() - this.y * t1.getX());
    }
    
    @Override
    public int hashCode() {
        long bits = 7L;
        bits = 31L * bits + Double.doubleToLongBits(this.x);
        bits = 31L * bits + Double.doubleToLongBits(this.y);
        bits = 31L * bits + Double.doubleToLongBits(this.z);
        return (int)(bits ^ bits >> 32);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof final Vec3d v) {
            return this.x == v.x && this.y == v.y && this.z == v.z;
        }
        return false;
    }
    
    @Override
    public String toString() {
        return "Vec3d[" + this.x + ", " + this.y + ", " + this.z;
    }
    
    static {
        CODEC = RecordCodecBuilder.create(instance -> instance.group(Codec.DOUBLE.fieldOf("x").forGetter(Vec3d::getX), Codec.DOUBLE.fieldOf("y").forGetter(Vec3d::getY), Codec.DOUBLE.fieldOf("z").forGetter(Vec3d::getZ)).apply(instance, Vec3d::new));
        ZERO = new Vec3d(0.0, 0.0, 0.0);
    }
}
