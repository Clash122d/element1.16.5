// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.mask.AbstractExtentMask;

public class IdMask extends AbstractExtentMask implements ResettableMask
{
    private transient int id;
    
    public IdMask(final Extent extent) {
        super(extent);
        this.id = -1;
    }
    
    @Override
    public boolean test(final Extent extent, final BlockVector3 vector) {
        if (this.id != -1) {
            return extent.getBlock(vector).getInternalBlockTypeId() == this.id;
        }
        this.id = extent.getBlock(vector).getInternalBlockTypeId();
        return true;
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        return this.test(this.getExtent(), vector);
    }
    
    @Override
    public void reset() {
        this.id = -1;
    }
    
    @Override
    public Mask copy() {
        return new IdMask(this.getExtent());
    }
    
    @Override
    public boolean replacesAir() {
        return true;
    }
}
