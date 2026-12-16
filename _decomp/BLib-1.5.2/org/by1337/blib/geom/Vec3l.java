// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.geom;

import blib.com.mojang.datafixers.util.Function3;
import blib.com.mojang.datafixers.kinds.Applicative;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Objects;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.Contract;
import blib.com.mojang.serialization.Codec;
import com.google.errorprone.annotations.Immutable;

@Immutable
public class Vec3l
{
    public static final Codec<Vec3l> CODEC;
    public static Vec3l ZERO;
    public final long x;
    public final long y;
    public final long z;
    
    public Vec3l(final long x, final long y, final long z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public Vec3l(final Vec3i vec3i) {
        this.x = vec3i.x;
        this.y = vec3i.y;
        this.z = vec3i.z;
    }
    
    public Vec3l(final Vec3d vec3i) {
        this.x = (long)vec3i.x;
        this.y = (long)vec3i.y;
        this.z = (long)vec3i.z;
    }
    
    public Vec3l(final Vec3f vec3i) {
        this.x = (long)vec3i.x;
        this.y = (long)vec3i.y;
        this.z = (long)vec3i.z;
    }
    
    public Vec3l(final Vec3s vec3s) {
        this.x = vec3s.x;
        this.y = vec3s.y;
        this.z = vec3s.z;
    }
    
    public Vec3l(final int x, final int y, final int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public Vec3l(final double x, final double y, final double z) {
        this.x = (long)x;
        this.y = (long)y;
        this.z = (long)z;
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l mul(final long scale) {
        return new Vec3l(this.x * scale, this.y * scale, this.z * scale);
    }
    
    @Contract(value = " -> new", pure = true)
    public Vec3l abs() {
        return new Vec3l(Math.abs(this.x), Math.abs(this.y), Math.abs(this.z));
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    public Vec3l mul(final long x1, final long y1, final long z1) {
        return new Vec3l(this.x * x1, this.y * y1, this.z * z1);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l sub(final long val) {
        return new Vec3l(this.x - val, this.y - val, this.z - val);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    public Vec3l sub(final long x1, final long y1, final long z1) {
        return new Vec3l(this.x - x1, this.y - y1, this.z - z1);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l add(final long val) {
        return new Vec3l(this.x + val, this.y + val, this.z + val);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    public Vec3l add(final long x1, final long y1, final long z1) {
        return new Vec3l(this.x + x1, this.y + y1, this.z + z1);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l divide(final long scale) {
        return new Vec3l(this.x / scale, this.y / scale, this.z / scale);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    public Vec3l divide(final long x1, final long y1, final long z1) {
        return new Vec3l(this.x / x1, this.y / y1, this.z / z1);
    }
    
    @Contract(pure = true)
    public long dot(final long x1, final long y1, final long z1) {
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
        return new Vector((float)this.x, (float)this.y, (float)this.z);
    }
    
    public long getX() {
        return this.x;
    }
    
    public long getY() {
        return this.y;
    }
    
    public long getZ() {
        return this.z;
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l setX(final long x1) {
        return new Vec3l(x1, this.y, this.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l setY(final long y1) {
        return new Vec3l(this.x, y1, this.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l setZ(final long z1) {
        return new Vec3l(this.x, this.y, z1);
    }
    
    public double length() {
        return Math.sqrt((double)(this.x * this.x + this.y * this.y + this.z * this.z));
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l sub(final Vec3d t1) {
        return new Vec3l(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l mul(final Vec3d t1) {
        return new Vec3l(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l divide(final Vec3d t1) {
        return new Vec3l(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l add(final Vec3d t1) {
        return new Vec3l(this.x + t1.x, this.y + t1.y, this.z + t1.z);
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
    public Vec3l cross(final Vec3d t1) {
        return new Vec3l(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l sub(final Vec3f t1) {
        return new Vec3l(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l mul(final Vec3f t1) {
        return new Vec3l(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l divide(final Vec3f t1) {
        return new Vec3l(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l add(final Vec3f t1) {
        return new Vec3l(this.x + t1.x, this.y + t1.y, this.z + t1.z);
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
    public Vec3l cross(final Vec3f t1) {
        return new Vec3l(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l sub(final Vec3i t1) {
        return new Vec3l(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l mul(final Vec3i t1) {
        return new Vec3l(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l divide(final Vec3i t1) {
        return new Vec3l(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l add(final Vec3i t1) {
        return new Vec3l(this.x + t1.x, this.y + t1.y, this.z + t1.z);
    }
    
    @Contract(pure = true)
    public long dot(final Vec3i t1) {
        return this.x * t1.x + this.y * t1.y + this.z * t1.z;
    }
    
    @Contract(pure = true)
    public double distance(final Vec3i t1) {
        return Math.sqrt(this.square((double)(this.x - t1.x)) + this.square((double)(this.y - t1.y)) + this.square((double)(this.z - t1.z)));
    }
    
    @Contract(pure = true)
    public double distanceSquared(final Vec3i t1) {
        return this.square((double)(this.x - t1.x)) + this.square((double)(this.y - t1.y)) + this.square((double)(this.z - t1.z));
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l cross(final Vec3i t1) {
        return new Vec3l(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l sub(final Vec3l t1) {
        return new Vec3l(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l mul(final Vec3l t1) {
        return new Vec3l(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l divide(final Vec3l t1) {
        return new Vec3l(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l add(final Vec3l t1) {
        return new Vec3l(this.x + t1.x, this.y + t1.y, this.z + t1.z);
    }
    
    @Contract(pure = true)
    public long dot(final Vec3l t1) {
        return this.x * t1.x + this.y * t1.y + this.z * t1.z;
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
    public Vec3l cross(final Vec3l t1) {
        return new Vec3l(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l sub(final Vec3s t1) {
        return new Vec3l(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l mul(final Vec3s t1) {
        return new Vec3l(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l divide(final Vec3s t1) {
        return new Vec3l(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l add(final Vec3s t1) {
        return new Vec3l(this.x + t1.x, this.y + t1.y, this.z + t1.z);
    }
    
    @Contract(pure = true)
    public long dot(final Vec3s t1) {
        return this.x * t1.x + this.y * t1.y + this.z * t1.z;
    }
    
    @Contract(pure = true)
    public double distance(final Vec3s t1) {
        return Math.sqrt(this.square((double)(this.x - t1.x)) + this.square((double)(this.y - t1.y)) + this.square((double)(this.z - t1.z)));
    }
    
    @Contract(pure = true)
    public double distanceSquared(final Vec3s t1) {
        return this.square((double)(this.x - t1.x)) + this.square((double)(this.y - t1.y)) + this.square((double)(this.z - t1.z));
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l cross(final Vec3s t1) {
        return new Vec3l(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l sub(final Vector t1) {
        return new Vec3l(this.x - t1.getX(), this.y - t1.getY(), this.z - t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l mul(final Vector t1) {
        return new Vec3l(this.x * t1.getX(), this.y * t1.getY(), this.z * t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l divide(final Vector t1) {
        return new Vec3l(this.x / t1.getX(), this.y / t1.getY(), this.z / t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l add(final Vector t1) {
        return new Vec3l(this.x + t1.getX(), this.y + t1.getY(), this.z + t1.getZ());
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
    public Vec3l cross(final Vector t1) {
        return new Vec3l(this.y * t1.getZ() - this.z * t1.getY(), t1.getX() * this.z - t1.getZ() * this.x, this.x * t1.getY() - this.y * t1.getX());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l sub(final Location t1) {
        return new Vec3l(this.x - t1.getX(), this.y - t1.getY(), this.z - t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l mul(final Location t1) {
        return new Vec3l(this.x * t1.getX(), this.y * t1.getY(), this.z * t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l divide(final Location t1) {
        return new Vec3l(this.x / t1.getX(), this.y / t1.getY(), this.z / t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3l add(final Location t1) {
        return new Vec3l(this.x + t1.getX(), this.y + t1.getY(), this.z + t1.getZ());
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
    public Vec3l cross(final Location t1) {
        return new Vec3l(this.y * t1.getZ() - this.z * t1.getY(), t1.getX() * this.z - t1.getZ() * this.x, this.x * t1.getY() - this.y * t1.getX());
    }
    
    private double square(final double d) {
        return d * d;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Vec3l vec3l = (Vec3l)o;
        return this.x == vec3l.x && this.y == vec3l.y && this.z == vec3l.z;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.x, this.y, this.z);
    }
    
    @Override
    public String toString() {
        return "Vec3l[" + this.x + ", " + this.y + ", " + this.z;
    }
    
    static {
        CODEC = RecordCodecBuilder.create(instance -> instance.group(Codec.LONG.fieldOf("x").forGetter(Vec3l::getX), Codec.LONG.fieldOf("y").forGetter(Vec3l::getY), Codec.LONG.fieldOf("z").forGetter(Vec3l::getZ)).apply(instance, Vec3l::new));
        Vec3l.ZERO = new Vec3l(0, 0, 0);
    }
}
