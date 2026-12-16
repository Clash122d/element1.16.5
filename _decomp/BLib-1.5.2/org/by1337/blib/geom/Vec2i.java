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
public final class Vec2i
{
    public static final Codec<Vec2i> CODEC;
    public final int x;
    public final int y;
    
    public Vec2i(final int x, final int y) {
        this.x = x;
        this.y = y;
    }
    
    public static double distanceSq(int x1, int y1, final int x2, final int y2) {
        x1 -= x2;
        y1 -= y2;
        return x1 * x1 + y1 * y1;
    }
    
    public static double distance(int x1, int y1, final int x2, final int y2) {
        x1 -= x2;
        y1 -= y2;
        return Math.sqrt(x1 * x1 + y1 * y1);
    }
    
    public double distanceSq(int vx, int vy) {
        vx -= this.x;
        vy -= this.y;
        return vx * vx + vy * vy;
    }
    
    public double distanceSq(final Vec2i v) {
        final int vx = v.x - this.x;
        final int vy = v.y - this.y;
        return vx * vx + vy * vy;
    }
    
    public double distance(int vx, int vy) {
        vx -= this.x;
        vy -= this.y;
        return Math.sqrt(vx * vx + vy * vy);
    }
    
    public double distance(final Vec2i v) {
        final int vx = v.x - this.x;
        final int vy = v.y - this.y;
        return Math.sqrt(vx * vx + vy * vy);
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getY() {
        return this.y;
    }
    
    @Override
    public int hashCode() {
        long bits = 7L;
        bits = 31L * bits + this.x;
        bits = 31L * bits + this.y;
        return (int)(bits ^ bits >> 32);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof final Vec2i v) {
            return this.x == v.x && this.y == v.y;
        }
        return false;
    }
    
    @Override
    public String toString() {
        return "Vec2i[" + this.x + ", " + this.y;
    }
    
    static {
        CODEC = RecordCodecBuilder.create(instance -> instance.group(Codec.INT.fieldOf("x").forGetter(Vec2i::getX), Codec.INT.fieldOf("y").forGetter(Vec2i::getY)).apply(instance, Vec2i::new));
    }
}
