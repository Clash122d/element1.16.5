// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extent.Extent;

public abstract class AbstractExtentMask extends AbstractMask
{
    private Extent extent;
    
    protected AbstractExtentMask(final Extent extent) {
        this.setExtent(extent);
    }
    
    public Extent getExtent() {
        return this.extent;
    }
    
    public void setExtent(final Extent extent) {
        Preconditions.checkNotNull((Object)extent);
        this.extent = extent;
    }
    
    public abstract boolean test(final Extent extent, final BlockVector3 position);
}
