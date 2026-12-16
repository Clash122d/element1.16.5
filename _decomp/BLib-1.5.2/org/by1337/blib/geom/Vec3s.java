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
public class Vec3s
{
    public static final Codec<Vec3s> CODEC;
    public static Vec3s ZERO;
    public final short x;
    public final short y;
    public final short z;
    
    public Vec3s(final short x, final short y, final short z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public Vec3s(final Vec3f vec3i) {
        this.x = (short)vec3i.x;
        this.y = (short)vec3i.y;
        this.z = (short)vec3i.z;
    }
    
    public Vec3s(final int x, final int y, final int z) {
        this.x = (short)x;
        this.y = (short)y;
        this.z = (short)z;
    }
    
    public Vec3s(final double x, final double y, final double z) {
        this.x = (short)x;
        this.y = (short)y;
        this.z = (short)z;
    }
    
    public Vec3s(final Vec3i vec3i) {
        this.x = (short)vec3i.x;
        this.y = (short)vec3i.y;
        this.z = (short)vec3i.z;
    }
    
    public Vec3s(final Vec3l vec3i) {
        this.x = (short)vec3i.x;
        this.y = (short)vec3i.y;
        this.z = (short)vec3i.z;
    }
    
    public Vec3s(final Vec3d vec3d) {
        this.x = (short)vec3d.x;
        this.y = (short)vec3d.y;
        this.z = (short)vec3d.z;
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s mul(final short scale) {
        return new Vec3s(this.x * scale, this.y * scale, this.z * scale);
    }
    
    @Contract(value = " -> new", pure = true)
    public Vec3s abs() {
        return new Vec3s(Math.abs(this.x), Math.abs(this.y), Math.abs(this.z));
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    public Vec3s mul(final short x1, final short y1, final short z1) {
        return new Vec3s(this.x * x1, this.y * y1, this.z * z1);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s sub(final short val) {
        return new Vec3s(this.x - val, this.y - val, this.z - val);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    public Vec3s sub(final short x1, final short y1, final short z1) {
        return new Vec3s(this.x - x1, this.y - y1, this.z - z1);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s add(final short val) {
        return new Vec3s(this.x + val, this.y + val, this.z + val);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    public Vec3s add(final short x1, final short y1, final short z1) {
        return new Vec3s(this.x + x1, this.y + y1, this.z + z1);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s divide(final short scale) {
        return new Vec3s(this.x / scale, this.y / scale, this.z / scale);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    public Vec3s divide(final short x1, final short y1, final short z1) {
        return new Vec3s(this.x / x1, this.y / y1, this.z / z1);
    }
    
    @Contract(pure = true)
    public short dot(final short x1, final short y1, final short z1) {
        return (short)(this.x * x1 + this.y * y1 + this.z * z1);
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
        return new Vector((int)this.x, (int)this.y, (int)this.z);
    }
    
    public short getX() {
        return this.x;
    }
    
    public short getY() {
        return this.y;
    }
    
    public short getZ() {
        return this.z;
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s setX(final short x1) {
        return new Vec3s(x1, this.y, this.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s setY(final short y1) {
        return new Vec3s(this.x, y1, this.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s setZ(final short z1) {
        return new Vec3s(this.x, this.y, z1);
    }
    
    public double length() {
        return Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s sub(final Vec3d t1) {
        return new Vec3s(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s mul(final Vec3d t1) {
        return new Vec3s(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s divide(final Vec3d t1) {
        return new Vec3s(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s add(final Vec3d t1) {
        return new Vec3s(this.x + t1.x, this.y + t1.y, this.z + t1.z);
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
    public Vec3s cross(final Vec3d t1) {
        return new Vec3s(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s sub(final Vec3f t1) {
        return new Vec3s(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s mul(final Vec3f t1) {
        return new Vec3s(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s divide(final Vec3f t1) {
        return new Vec3s(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s add(final Vec3f t1) {
        return new Vec3s(this.x + t1.x, this.y + t1.y, this.z + t1.z);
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
    public Vec3s cross(final Vec3f t1) {
        return new Vec3s(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s sub(final Vec3i t1) {
        return new Vec3s(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s mul(final Vec3i t1) {
        return new Vec3s(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s divide(final Vec3i t1) {
        return new Vec3s(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s add(final Vec3i t1) {
        return new Vec3s(this.x + t1.x, this.y + t1.y, this.z + t1.z);
    }
    
    @Contract(pure = true)
    public short dot(final Vec3i t1) {
        return (short)(this.x * t1.x + this.y * t1.y + this.z * t1.z);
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
    public Vec3s cross(final Vec3i t1) {
        return new Vec3s(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s sub(final Vec3l t1) {
        return new Vec3s((double)(this.x - t1.x), (double)(this.y - t1.y), (double)(this.z - t1.z));
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s mul(final Vec3l t1) {
        return new Vec3s((double)(this.x * t1.x), (double)(this.y * t1.y), (double)(this.z * t1.z));
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s divide(final Vec3l t1) {
        return new Vec3s((double)(this.x / t1.x), (double)(this.y / t1.y), (double)(this.z / t1.z));
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s add(final Vec3l t1) {
        return new Vec3s((double)(this.x + t1.x), (double)(this.y + t1.y), (double)(this.z + t1.z));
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
    public Vec3s cross(final Vec3l t1) {
        return new Vec3s((double)(this.y * t1.z - this.z * t1.y), (double)(t1.x * this.z - t1.z * this.x), (double)(this.x * t1.y - this.y * t1.x));
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s sub(final Vec3s t1) {
        return new Vec3s(this.x - t1.x, this.y - t1.y, this.z - t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s mul(final Vec3s t1) {
        return new Vec3s(this.x * t1.x, this.y * t1.y, this.z * t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s divide(final Vec3s t1) {
        return new Vec3s(this.x / t1.x, this.y / t1.y, this.z / t1.z);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s add(final Vec3s t1) {
        return new Vec3s(this.x + t1.x, this.y + t1.y, this.z + t1.z);
    }
    
    @Contract(pure = true)
    public short dot(final Vec3s t1) {
        return (short)(this.x * t1.x + this.y * t1.y + this.z * t1.z);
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
    public Vec3s cross(final Vec3s t1) {
        return new Vec3s(this.y * t1.z - this.z * t1.y, t1.x * this.z - t1.z * this.x, this.x * t1.y - this.y * t1.x);
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s sub(final Vector t1) {
        return new Vec3s(this.x - t1.getX(), this.y - t1.getY(), this.z - t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s mul(final Vector t1) {
        return new Vec3s(this.x * t1.getX(), this.y * t1.getY(), this.z * t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s divide(final Vector t1) {
        return new Vec3s(this.x / t1.getX(), this.y / t1.getY(), this.z / t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s add(final Vector t1) {
        return new Vec3s(this.x + t1.getX(), this.y + t1.getY(), this.z + t1.getZ());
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
    public Vec3s cross(final Vector t1) {
        return new Vec3s(this.y * t1.getZ() - this.z * t1.getY(), t1.getX() * this.z - t1.getZ() * this.x, this.x * t1.getY() - this.y * t1.getX());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s sub(final Location t1) {
        return new Vec3s(this.x - t1.getX(), this.y - t1.getY(), this.z - t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s mul(final Location t1) {
        return new Vec3s(this.x * t1.getX(), this.y * t1.getY(), this.z * t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s divide(final Location t1) {
        return new Vec3s(this.x / t1.getX(), this.y / t1.getY(), this.z / t1.getZ());
    }
    
    @Contract(value = "_ -> new", pure = true)
    public Vec3s add(final Location t1) {
        return new Vec3s(this.x + t1.getX(), this.y + t1.getY(), this.z + t1.getZ());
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
    public Vec3s cross(final Location t1) {
        return new Vec3s(this.y * t1.getZ() - this.z * t1.getY(), t1.getX() * this.z - t1.getZ() * this.x, this.x * t1.getY() - this.y * t1.getX());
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
        final Vec3s vec3s = (Vec3s)o;
        return this.x == vec3s.x && this.y == vec3s.y && this.z == vec3s.z;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.x, this.y, this.z);
    }
    
    @Override
    public String toString() {
        return "Vec3s[" + this.x + ", " + this.y + ", " + this.z;
    }
    
    static {
        CODEC = RecordCodecBuilder.create(instance -> instance.group(Codec.SHORT.fieldOf("x").forGetter(Vec3s::getX), Codec.SHORT.fieldOf("y").forGetter(Vec3s::getY), Codec.SHORT.fieldOf("z").forGetter(Vec3s::getZ)).apply(instance, Vec3s::new));
        Vec3s.ZERO = new Vec3s((short)0, (short)0, (short)0);
    }
}
