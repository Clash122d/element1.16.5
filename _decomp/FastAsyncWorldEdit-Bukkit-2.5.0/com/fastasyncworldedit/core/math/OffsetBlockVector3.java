// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math;

import com.sk89q.worldedit.math.BlockVector3;

public class OffsetBlockVector3 extends DelegateBlockVector3
{
    private final BlockVector3 offset;
    
    public OffsetBlockVector3(final BlockVector3 offset) {
        this.offset = offset;
    }
    
    @Override
    public int getX() {
        return super.getX() + this.offset.getX();
    }
    
    @Override
    public int getY() {
        return super.getY() + this.offset.getY();
    }
    
    @Override
    public int getZ() {
        return super.getZ() + this.offset.getZ();
    }
}
