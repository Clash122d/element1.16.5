// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.mask.AbstractMask;

public class YAxisMask extends AbstractMask implements ResettableMask
{
    private transient int layer;
    
    public YAxisMask() {
        this.layer = -1;
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        if (this.layer == -1) {
            this.layer = vector.getBlockY();
        }
        return vector.getBlockY() == this.layer;
    }
    
    @Override
    public void reset() {
        this.layer = -1;
    }
    
    @Override
    public Mask copy() {
        return new YAxisMask();
    }
}
