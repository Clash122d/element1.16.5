// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import javax.annotation.Nullable;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;

public class BoundedHeightMask extends AbstractMask
{
    private final int minY;
    private final int maxY;
    
    public BoundedHeightMask(final int minY, final int maxY) {
        Preconditions.checkArgument(minY <= maxY, (Object)"minY <= maxY required");
        this.minY = minY;
        this.maxY = maxY;
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        return vector.getY() >= this.minY && vector.getY() <= this.maxY;
    }
    
    @Nullable
    @Override
    public Mask2D toMask2D() {
        return null;
    }
    
    @Override
    public Mask copy() {
        return this;
    }
}
