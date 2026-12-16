// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.mask.AbstractMask;

public class PlaneMask extends AbstractMask implements ResettableMask
{
    private transient int mode;
    private transient int originX;
    private transient int originY;
    private transient int originZ;
    
    public PlaneMask() {
        this.mode = -1;
        this.originX = Integer.MAX_VALUE;
        this.originY = Integer.MAX_VALUE;
        this.originZ = Integer.MAX_VALUE;
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        switch (this.mode) {
            case -1: {
                this.originX = vector.getBlockX();
                this.originY = vector.getBlockY();
                this.originZ = vector.getBlockZ();
                this.mode = 0;
                return true;
            }
            case 0:
            case 1:
            case 2:
            case 4: {
                final int original = this.mode;
                if (this.originX != vector.getBlockX()) {
                    this.mode &= 0x1;
                }
                if (this.originY != vector.getBlockY()) {
                    this.mode &= 0x2;
                }
                if (this.originZ != vector.getBlockZ()) {
                    this.mode &= 0x4;
                }
                if (Integer.bitCount(this.mode) >= 3) {
                    this.mode = original;
                    return false;
                }
                break;
            }
        }
        return (this.originX == vector.getBlockX() || (this.mode & 0x1) != 0x0) && (this.originZ == vector.getBlockZ() || (this.mode & 0x4) != 0x0) && (this.originY == vector.getBlockY() || (this.mode & 0x2) != 0x0);
    }
    
    @Override
    public void reset() {
        this.mode = -1;
    }
    
    @Override
    public Mask copy() {
        return new PlaneMask();
    }
}
