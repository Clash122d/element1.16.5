// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.geom;

import java.util.function.BiFunction;
import blib.com.mojang.datafixers.kinds.Applicative;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.serialization.codecs.RecordCodecBuilder;
import blib.com.mojang.serialization.Codec;
import com.google.errorprone.annotations.Immutable;

@Immutable
public final class Vec2d
{
    public static final Codec<Vec2d> CODEC;
    public final double x;
    public final double y;
    
    public Vec2d(final double x, final double y) {
        this.x = x;
        this.y = y;
    }
    
    public static double distanceSq(double x1, double y1, final double x2, final double y2) {
        x1 -= x2;
        y1 -= y2;
        return x1 * x1 + y1 * y1;
    }
    
    public static double distance(double x1, double y1, final double x2, final double y2) {
        x1 -= x2;
        y1 -= y2;
        return Math.sqrt(x1 * x1 + y1 * y1);
    }
    
    public double distanceSq(double vx, double vy) {
        vx -= this.x;
        vy -= this.y;
        return vx * vx + vy * vy;
    }
    
    public double distanceSq(final Vec2d v) {
        final double vx = v.x - this.x;
        final double vy = v.y - this.y;
        return vx * vx + vy * vy;
    }
    
    public double distance(double vx, double vy) {
        vx -= this.x;
        vy -= this.y;
        return Math.sqrt(vx * vx + vy * vy);
    }
    
    public double distance(final Vec2d v) {
        final double vx = v.x - this.x;
        final double vy = v.y - this.y;
        return Math.sqrt(vx * vx + vy * vy);
    }
    
    public double getX() {
        return this.x;
    }
    
    public double getY() {
        return this.y;
    }
    
    @Override
    public int hashCode() {
        long bits = 7L;
        bits = 31L * bits + Double.doubleToLongBits(this.x);
        bits = 31L * bits + Double.doubleToLongBits(this.y);
        return (int)(bits ^ bits >> 32);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof final Vec2d v) {
            return this.x == v.x && this.y == v.y;
        }
        return false;
    }
    
    @Override
    public String toString() {
        return "Vec2d[" + this.x + ", " + this.y;
    }
    
    static {
        CODEC = RecordCodecBuilder.create(instance -> instance.group(Codec.DOUBLE.fieldOf("x").forGetter(Vec2d::getX), Codec.DOUBLE.fieldOf("y").forGetter(Vec2d::getY)).apply(instance, Vec2d::new));
    }
}
