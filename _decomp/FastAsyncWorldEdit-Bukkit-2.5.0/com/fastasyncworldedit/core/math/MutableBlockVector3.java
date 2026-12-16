// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math;

import com.fastasyncworldedit.core.FaweCache;
import com.sk89q.worldedit.math.BlockVector3;

public class MutableBlockVector3 extends BlockVector3
{
    private int x;
    private int y;
    private int z;
    
    public static MutableBlockVector3 at(final double x, final double y, final double z) {
        return at((int)Math.floor(x), (int)Math.floor(y), (int)Math.floor(z));
    }
    
    public static MutableBlockVector3 at(final int x, final int y, final int z) {
        return new MutableBlockVector3(x, y, z);
    }
    
    public static MutableBlockVector3 get(final int x, final int y, final int z) {
        return FaweCache.INSTANCE.MUTABLE_BLOCKVECTOR3.get().setComponents(x, y, z);
    }
    
    public MutableBlockVector3() {
    }
    
    public MutableBlockVector3(final BlockVector3 other) {
        this(other.getX(), other.getY(), other.getZ());
    }
    
    public MutableBlockVector3 setComponents(final BlockVector3 other) {
        return this.setComponents(other.getBlockX(), other.getBlockY(), other.getBlockZ());
    }
    
    public MutableBlockVector3(final int x, final int y, final int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    @Override
    public MutableBlockVector3 setComponents(final int x, final int y, final int z) {
        this.x = x;
        this.y = y;
        this.z = z;
        return this;
    }
    
    @Override
    public final int getX() {
        return this.x;
    }
    
    @Override
    public final int getY() {
        return this.y;
    }
    
    @Override
    public final int getZ() {
        return this.z;
    }
    
    @Override
    public MutableBlockVector3 mutX(final double x) {
        this.x = (int)x;
        return this;
    }
    
    @Override
    public MutableBlockVector3 mutY(final double y) {
        this.y = (int)y;
        return this;
    }
    
    @Override
    public MutableBlockVector3 mutZ(final double z) {
        this.z = (int)z;
        return this;
    }
    
    @Override
    public final MutableBlockVector3 mutX(final int x) {
        this.x = x;
        return this;
    }
    
    @Override
    public final MutableBlockVector3 mutY(final int y) {
        this.y = y;
        return this;
    }
    
    @Override
    public final MutableBlockVector3 mutZ(final int z) {
        this.z = z;
        return this;
    }
}
