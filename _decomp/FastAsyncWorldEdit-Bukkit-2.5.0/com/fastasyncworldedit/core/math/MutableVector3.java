// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math;

import com.fastasyncworldedit.core.FaweCache;
import com.sk89q.worldedit.math.Vector3;

public class MutableVector3 extends Vector3
{
    private double x;
    private double y;
    private double z;
    
    public MutableVector3() {
    }
    
    public MutableVector3(final double x, final double y, final double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public MutableVector3(final float x, final float y, final float z) {
        this(x, y, (double)z);
    }
    
    public MutableVector3(final Vector3 other) {
        this(other.getX(), other.getY(), other.getZ());
    }
    
    public static MutableVector3 get(final int x, final int y, final int z) {
        return FaweCache.INSTANCE.MUTABLE_VECTOR3.get().setComponents(x, y, z);
    }
    
    public static MutableVector3 get(final double x, final double y, final double z) {
        return FaweCache.INSTANCE.MUTABLE_VECTOR3.get().setComponents(x, y, z);
    }
    
    @Override
    public MutableVector3 setComponents(final Vector3 other) {
        this.x = other.getX();
        this.y = other.getY();
        this.z = other.getZ();
        return this;
    }
    
    @Override
    public MutableVector3 setComponents(final int x, final int y, final int z) {
        this.x = x;
        this.y = y;
        this.z = z;
        return this;
    }
    
    @Override
    public MutableVector3 setComponents(final double x, final double y, final double z) {
        this.x = x;
        this.y = y;
        this.z = z;
        return this;
    }
    
    @Override
    public MutableVector3 mutX(final int x) {
        this.x = x;
        return this;
    }
    
    @Override
    public MutableVector3 mutX(final double x) {
        this.x = x;
        return this;
    }
    
    @Override
    public MutableVector3 mutY(final int y) {
        this.y = y;
        return this;
    }
    
    @Override
    public MutableVector3 mutY(final double y) {
        this.y = y;
        return this;
    }
    
    @Override
    public MutableVector3 mutZ(final int z) {
        this.z = z;
        return this;
    }
    
    @Override
    public MutableVector3 mutZ(final double z) {
        this.z = z;
        return this;
    }
    
    @Override
    public double getX() {
        return this.x;
    }
    
    @Override
    public double getY() {
        return this.y;
    }
    
    @Override
    public double getZ() {
        return this.z;
    }
}
