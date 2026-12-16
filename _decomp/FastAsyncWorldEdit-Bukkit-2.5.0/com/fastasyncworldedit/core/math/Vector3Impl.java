// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math;

import com.sk89q.worldedit.math.Vector3;

public class Vector3Impl extends Vector3
{
    private final double x;
    private final double y;
    private final double z;
    
    public Vector3Impl(final double x, final double y, final double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public Vector3Impl(final Vector3 other) {
        this(other.getX(), other.getY(), other.getZ());
    }
    
    @Override
    public final double getX() {
        return this.x;
    }
    
    @Override
    public final double getY() {
        return this.y;
    }
    
    @Override
    public final double getZ() {
        return this.z;
    }
}
