// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.geom;

import blib.com.mojang.datafixers.util.Function6;
import blib.com.mojang.datafixers.kinds.Applicative;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.serialization.codecs.RecordCodecBuilder;
import org.jetbrains.annotations.NotNull;
import org.bukkit.util.Vector;
import org.by1337.blib.util.Direction;
import org.bukkit.util.BoundingBox;
import java.util.Collections;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.ArrayList;
import java.util.List;
import blib.com.mojang.serialization.Codec;

public class IntAABB
{
    public static final Codec<IntAABB> CODEC;
    private int minX;
    private int minY;
    private int minZ;
    private int maxX;
    private int maxY;
    private int maxZ;
    
    public IntAABB(final int x1, final int y1, final int z1, final int x2, final int y2, final int z2) {
        this.minX = x1;
        this.minY = y1;
        this.minZ = z1;
        this.maxX = x2;
        this.maxY = y2;
        this.maxZ = z2;
        this.resize();
    }
    
    public static IntAABB fromAABB(final AABB aabb) {
        return new IntAABB(floor(aabb.getMinX()), floor(aabb.getMinY()), floor(aabb.getMinZ()), floor(aabb.getMaxX()), floor(aabb.getMaxY()), floor(aabb.getMaxZ()));
    }
    
    private static int floor(final double num) {
        final int floor = (int)num;
        return (floor == num) ? floor : (floor - (int)(Double.doubleToRawLongBits(num) >>> 63));
    }
    
    public int getBlockCount() {
        return (this.maxX - this.minX + 1) * (this.maxY - this.minY + 1) * (this.maxZ - this.minZ + 1);
    }
    
    public IntAABB(final Vec3i v, final Vec3i v1) {
        this.resize(v.getX(), v.getY(), v.getZ(), v1.getX(), v1.getY(), v1.getZ());
    }
    
    public List<Vec3i> getAllPointsInAABB() {
        final ArrayList obj;
        final List<Vec3i> list = obj = new ArrayList((this.maxX - this.minX + 1) * (this.maxY - this.minY + 1) * (this.maxZ - this.minZ + 1));
        Objects.requireNonNull(obj);
        this.forEachPointInAABB((Consumer<Vec3i>)obj::add);
        return Collections.unmodifiableList((List<? extends Vec3i>)list);
    }
    
    private void forEachPointInAABB(final Consumer<Vec3i> consumer) {
        for (int x = this.minX; x <= this.maxX; ++x) {
            for (int y = this.minY; y <= this.maxY; ++y) {
                for (int z = this.minZ; z <= this.maxZ; ++z) {
                    consumer.accept(new Vec3i(x, y, z));
                }
            }
        }
    }
    
    public void resize() {
        final int minX = this.minX;
        final int minY = this.minY;
        final int minZ = this.minZ;
        final int maxX = this.maxX;
        final int maxY = this.maxY;
        final int maxZ = this.maxZ;
        this.minX = Math.min(minX, maxX);
        this.minY = Math.min(minY, maxY);
        this.minZ = Math.min(minZ, maxZ);
        this.maxX = Math.max(minX, maxX);
        this.maxY = Math.max(minY, maxY);
        this.maxZ = Math.max(minZ, maxZ);
    }
    
    public void resize(final int x1, final int y1, final int z1, final int x2, final int y2, final int z2) {
        this.minX = Math.min(x1, x2);
        this.minY = Math.min(y1, y2);
        this.minZ = Math.min(z1, z2);
        this.maxX = Math.max(x1, x2);
        this.maxY = Math.max(y1, y2);
        this.maxZ = Math.max(z1, z2);
    }
    
    public BoundingBox toBoundingBox() {
        return new BoundingBox((double)this.minX, (double)this.minY, (double)this.minZ, (double)this.maxX, (double)this.maxY, (double)this.maxZ);
    }
    
    public AABB toAABB() {
        return new AABB(this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ);
    }
    
    public void expand(final Direction direction, final int d) {
        switch (direction) {
            case DOWN: {
                this.minY -= d;
                break;
            }
            case UP: {
                this.maxY += d;
                break;
            }
            case WEST: {
                this.minX -= d;
                break;
            }
            case EAST: {
                this.maxX += d;
                break;
            }
            case NORTH: {
                this.minZ -= d;
                break;
            }
            case SOUTH: {
                this.maxZ += d;
                break;
            }
        }
        this.resize();
    }
    
    public boolean isPointInsideAABB(final Vec3i vec3i) {
        return vec3i.getX() >= this.minX && vec3i.getX() <= this.maxX && vec3i.getY() >= this.minY && vec3i.getY() <= this.maxY && vec3i.getZ() >= this.minZ && vec3i.getZ() <= this.maxZ;
    }
    
    public boolean intersect(final IntAABB IntAABB) {
        return this.minX <= IntAABB.maxX && this.maxX >= IntAABB.minX && this.minY <= IntAABB.maxY && this.maxY >= IntAABB.minY && this.minZ <= IntAABB.maxZ && this.maxZ >= IntAABB.minZ;
    }
    
    public int getMinX() {
        return this.minX;
    }
    
    public int getMinY() {
        return this.minY;
    }
    
    public int getMinZ() {
        return this.minZ;
    }
    
    public int getMaxX() {
        return this.maxX;
    }
    
    public int getMaxY() {
        return this.maxY;
    }
    
    public int getMaxZ() {
        return this.maxZ;
    }
    
    public void setMinX(final int minX) {
        this.minX = minX;
    }
    
    public void setMinY(final int minY) {
        this.minY = minY;
    }
    
    public void setMinZ(final int minZ) {
        this.minZ = minZ;
    }
    
    public void setMaxX(final int maxX) {
        this.maxX = maxX;
    }
    
    public void setMaxY(final int maxY) {
        this.maxY = maxY;
    }
    
    public void setMaxZ(final int maxZ) {
        this.maxZ = maxZ;
    }
    
    public int getWidthX() {
        return this.maxX - this.minX;
    }
    
    public int getWidthZ() {
        return this.maxZ - this.minZ;
    }
    
    public int getHeight() {
        return this.maxY - this.minY;
    }
    
    public int getCenterX() {
        return this.minX + this.getWidthX() >> 1;
    }
    
    public int getCenterY() {
        return this.minY + this.getHeight() >> 1;
    }
    
    public int getCenterZ() {
        return this.minZ + this.getWidthZ() >> 1;
    }
    
    @NotNull
    public Vector getCenterAsVector() {
        return new Vector(this.getCenterX(), this.getCenterY(), this.getCenterZ());
    }
    
    @NotNull
    public Vec3d getCenter() {
        return new Vec3d(this.getCenterX(), this.getCenterY(), this.getCenterZ());
    }
    
    @Override
    public int hashCode() {
        int result = 1;
        long temp = this.maxX;
        result = 31 * result + (int)(temp ^ temp >>> 32);
        temp = this.maxY;
        result = 31 * result + (int)(temp ^ temp >>> 32);
        temp = this.maxZ;
        result = 31 * result + (int)(temp ^ temp >>> 32);
        temp = this.minX;
        result = 31 * result + (int)(temp ^ temp >>> 32);
        temp = this.minY;
        result = 31 * result + (int)(temp ^ temp >>> 32);
        temp = this.minZ;
        result = 31 * result + (int)(temp ^ temp >>> 32);
        return result;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final IntAABB IntAABB = (IntAABB)o;
        return Double.compare(this.minX, IntAABB.minX) == 0 && Double.compare(this.minY, IntAABB.minY) == 0 && Double.compare(this.minZ, IntAABB.minZ) == 0 && Double.compare(this.maxX, IntAABB.maxX) == 0 && Double.compare(this.maxY, IntAABB.maxY) == 0 && Double.compare(this.maxZ, IntAABB.maxZ) == 0;
    }
    
    @Override
    public String toString() {
        return "IntAABB{minX=" + this.minX + ", minY=" + this.minY + ", minZ=" + this.minZ + ", maxX=" + this.maxX + ", maxY=" + this.maxY + ", maxZ=" + this.maxZ;
    }
    
    static {
        CODEC = RecordCodecBuilder.create(instance -> instance.group(Codec.INT.fieldOf("minX").forGetter(IntAABB::getMinX), Codec.INT.fieldOf("minY").forGetter(IntAABB::getMinY), Codec.INT.fieldOf("minZ").forGetter(IntAABB::getMinZ), Codec.INT.fieldOf("maxX").forGetter(IntAABB::getMaxX), Codec.INT.fieldOf("maxY").forGetter(IntAABB::getMaxY), Codec.INT.fieldOf("maxZ").forGetter(IntAABB::getMaxZ)).apply(instance, IntAABB::new));
    }
}
