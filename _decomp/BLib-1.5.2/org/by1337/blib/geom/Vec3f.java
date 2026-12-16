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
import org.jetbrains.annotations.Contract;
import org.bukkit.util.Vector;
import blib.com.mojang.serialization.Codec;
import com.google.errorprone.annotations.Immutable;

@Immutable
public class Vec3f
{
    public static final Codec<Vec3f> CODEC;
    public static Vec3f ZERO;
    public final float x;
    public final float y;
    public final float z;
    
    public Vec3f(final float x, final float y, final float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public Vec3f(final double x, final double y, final double z) {
        this.x = (float)x;
        this.y = (float)y;
        this.z = (float)z;
    }
    
    public Vec3f(final Vec3i vec3i) {
        this.x = (float)vec3i.getX();
        this.y = (float)vec3i.getY();
        this.z = (float)vec3i.getZ();
    }
    
    public Vec3f(final Vec3d vec3i) {
        this.x = (float)vec3i.getX();
        this.y = (float)vec3i.getY();
        this.z = (float)vec3i.getZ();
    }
    
    public Vec3f(final Vec3l vec3l) {
        this.x = (float)vec3l.getX();
        this.y = (float)vec3l.getY();
        this.z = (float)vec3l.getZ();
    }
    
    public Vec3f(final Vec3s vec3s) {
        this.x = vec3s.getX();
        this.y = vec3s.getY();
        this.z = vec3s.getZ();
    }
    
    public Vec3f(final Vector v) {
        this(v.getX(), v.getY(), v.getZ());
    }
    
    public Vec3d toVec3d() {
        return new Vec3d(this);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f mul(final double scale) {
        return new Vec3f(this.x * scale, this.y * scale, this.z * scale);
    }
    
    public double lengthSquared() {
        return this.square(this.x) + this.square(this.y) + this.square(this.z);
    }
    
    @Contract(value = " -> new", pure = true)
    public Vec3f normalize() {
        final double norm = 1.0 / this.length();
        return new Vec3f(this.x * norm, this.y * norm, this.z * norm);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f multiply(final double m) {
        return new Vec3f(this.x * m, this.y * m, this.z * m);
    }
    
    public Vec3i toBlockPos() {
        return new Vec3i(NumberUtil.floor(this.x), NumberUtil.floor(this.y), NumberUtil.floor(this.z));
    }
    
    private double square(final double d) {
        return d * d;
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f mul(final float scale) {
        return new Vec3f(this.x * scale, this.y * scale, this.z * scale);
    }
    
    @Contract(value = " -> new", pure = true)
    public Vec3f abs() {
        return new Vec3f(Math.abs(this.x), Math.abs(this.y), Math.abs(this.z));
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    public Vec3f mul(final float x1, final float y1, final float z1) {
        return new Vec3f(this.x * x1, this.y * y1, this.z * z1);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f sub(final float val) {
        return new Vec3f(this.x - val, this.y - val, this.z - val);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    public Vec3f sub(final float x1, final float y1, final float z1) {
        return new Vec3f(this.x - x1, this.y - y1, this.z - z1);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f add(final float val) {
        return new Vec3f(this.x + val, this.y + val, this.z + val);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    public Vec3f add(final float x1, final float y1, final float z1) {
        return new Vec3f(this.x + x1, this.y + y1, this.z + z1);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f divide(final float scale) {
        return new Vec3f(this.x / scale, this.y / scale, this.z / scale);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    public Vec3f divide(final float x1, final float y1, final float z1) {
        return new Vec3f(this.x / x1, this.y / y1, this.z / z1);
    }
    
    @Contract(pure = true)
    public float dot(final float x1, final float y1, final float z1) {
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
    
    public float getX() {
        return this.x;
    }
    
    public float getY() {
        return this.y;
    }
    
    public float getZ() {
        return this.z;
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f setX(final float x1) {
        return new Vec3f(x1, this.y, this.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f setY(final float y1) {
        return new Vec3f(this.x, y1, this.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f setZ(final float z1) {
        return new Vec3f(this.x, this.y, z1);
    }
    
    public double length() {
        return Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f sub(final Vec3d t1) {
        return new Vec3f(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f mul(final Vec3d t1) {
        return new Vec3f(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f divide(final Vec3d t1) {
        return new Vec3f(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f add(final Vec3d t1) {
        return new Vec3f(this.x + t1.x, this.y + t1.y, this.z + t1.z);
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
    public Vec3f cross(final Vec3d t1) {
        return new Vec3f(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f sub(final Vec3f t1) {
        return new Vec3f(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f mul(final Vec3f t1) {
        return new Vec3f(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f divide(final Vec3f t1) {
        return new Vec3f(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f add(final Vec3f t1) {
        return new Vec3f(this.x + t1.x, this.y + t1.y, this.z + t1.z);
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
    public Vec3f cross(final Vec3f t1) {
        return new Vec3f(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f sub(final Vec3i t1) {
        return new Vec3f(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f mul(final Vec3i t1) {
        return new Vec3f(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f divide(final Vec3i t1) {
        return new Vec3f(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f add(final Vec3i t1) {
        return new Vec3f(this.x + t1.x, this.y + t1.y, this.z + t1.z);
    }
    
    @Contract(pure = true)
    public float dot(final Vec3i t1) {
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
    public Vec3f cross(final Vec3i t1) {
        return new Vec3f(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f sub(final Vec3l t1) {
        return new Vec3f(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f mul(final Vec3l t1) {
        return new Vec3f(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f divide(final Vec3l t1) {
        return new Vec3f(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f add(final Vec3l t1) {
        return new Vec3f(this.x + t1.x, this.y + t1.y, this.z + t1.z);
    }
    
    @Contract(pure = true)
    public float dot(final Vec3l t1) {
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
    public Vec3f cross(final Vec3l t1) {
        return new Vec3f(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f sub(final Vec3s t1) {
        return new Vec3f(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f mul(final Vec3s t1) {
        return new Vec3f(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f divide(final Vec3s t1) {
        return new Vec3f(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f add(final Vec3s t1) {
        return new Vec3f(this.x + t1.x, this.y + t1.y, this.z + t1.z);
    }
    
    @Contract(pure = true)
    public float dot(final Vec3s t1) {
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
    public Vec3f cross(final Vec3s t1) {
        return new Vec3f(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f sub(final Vector t1) {
        return new Vec3f(this.x - t1.getX(), this.y - t1.getY(), this.z - t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f mul(final Vector t1) {
        return new Vec3f(this.x * t1.getX(), this.y * t1.getY(), this.z * t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f divide(final Vector t1) {
        return new Vec3f(this.x / t1.getX(), this.y / t1.getY(), this.z / t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f add(final Vector t1) {
        return new Vec3f(this.x + t1.getX(), this.y + t1.getY(), this.z + t1.getZ());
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
    public Vec3f cross(final Vector t1) {
        return new Vec3f(this.y * t1.getZ() - this.z * t1.getY(), t1.getX() * this.z - t1.getZ() * this.x, this.x * t1.getY() - this.y * t1.getX());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f sub(final Location t1) {
        return new Vec3f(this.x - t1.getX(), this.y - t1.getY(), this.z - t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f mul(final Location t1) {
        return new Vec3f(this.x * t1.getX(), this.y * t1.getY(), this.z * t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f divide(final Location t1) {
        return new Vec3f(this.x / t1.getX(), this.y / t1.getY(), this.z / t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3f add(final Location t1) {
        return new Vec3f(this.x + t1.getX(), this.y + t1.getY(), this.z + t1.getZ());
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
    public Vec3f cross(final Location t1) {
        return new Vec3f(this.y * t1.getZ() - this.z * t1.getY(), t1.getX() * this.z - t1.getZ() * this.x, this.x * t1.getY() - this.y * t1.getX());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Vec3f vec3f = (Vec3f)o;
        return Float.compare(this.x, vec3f.x) == 0 && Float.compare(this.y, vec3f.y) == 0 && Float.compare(this.z, vec3f.z) == 0;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.x, this.y, this.z);
    }
    
    @Override
    public String toString() {
        return "Vec3f[" + this.x + ", " + this.y + ", " + this.z;
    }
    
    static {
        CODEC = RecordCodecBuilder.create(instance -> instance.group(Codec.FLOAT.fieldOf("x").forGetter(Vec3f::getX), Codec.FLOAT.fieldOf("y").forGetter(Vec3f::getY), Codec.FLOAT.fieldOf("z").forGetter(Vec3f::getZ)).apply(instance, Vec3f::new));
        Vec3f.ZERO = new Vec3f(0.0f, 0.0f, 0.0f);
    }
}
