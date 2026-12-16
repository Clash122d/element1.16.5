// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.mask.AbstractExtentMask;

public class DataMask extends AbstractExtentMask implements ResettableMask
{
    private transient int data;
    
    public DataMask(final Extent extent) {
        super(extent);
        this.data = -1;
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        if (this.data != -1) {
            return this.getExtent().getBlock(vector).getInternalPropertiesId() == this.data;
        }
        this.data = this.getExtent().getBlock(vector).getInternalPropertiesId();
        return true;
    }
    
    @Override
    public boolean test(final Extent extent, final BlockVector3 vector) {
        if (this.data != -1) {
            return extent.getBlock(vector).getInternalPropertiesId() == this.data;
        }
        this.data = extent.getBlock(vector).getInternalPropertiesId();
        return true;
    }
    
    @Override
    public void reset() {
        this.data = -1;
    }
    
    @Override
    public Mask copy() {
        return new DataMask(this.getExtent());
    }
}
