// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.transform;

import com.sk89q.worldedit.extent.AbstractDelegateExtent;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.extent.ResettableExtent;

public class LinearTransform extends SelectTransform
{
    private final ResettableExtent[] extentsArray;
    private int index;
    
    public LinearTransform(final ResettableExtent[] extents) {
        this.extentsArray = extents;
    }
    
    @Override
    public ResettableExtent setExtent(final Extent extent) {
        super.setExtent(extent);
        for (final ResettableExtent cur : this.extentsArray) {
            cur.setExtent(extent);
        }
        return this;
    }
    
    @Override
    public AbstractDelegateExtent getExtent(final int x, final int y, final int z) {
        if (this.index == this.extentsArray.length) {
            this.index = 0;
        }
        return this.extentsArray[this.index++];
    }
    
    @Override
    public AbstractDelegateExtent getExtent(final int x, final int z) {
        return this.getExtent(x, 0, z);
    }
}
