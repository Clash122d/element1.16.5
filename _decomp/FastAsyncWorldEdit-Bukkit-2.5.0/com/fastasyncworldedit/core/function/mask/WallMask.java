// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.function.mask.AbstractMask;

public class WallMask extends AbstractMask
{
    private final int min;
    private final int max;
    private final Mask mask;
    private final MutableBlockVector3 vector;
    
    public WallMask(final Mask mask, final int requiredMin, final int requiredMax) {
        this.mask = mask;
        this.min = requiredMin;
        this.max = requiredMax;
        this.vector = new MutableBlockVector3();
    }
    
    @Override
    public boolean test(final BlockVector3 bv) {
        this.vector.setComponents(bv);
        int count = 0;
        final double x = this.vector.getX();
        final double y = this.vector.getY();
        final double z = this.vector.getZ();
        this.vector.mutX(x + 1.0);
        if (this.mask.test(this.vector) && ++count == this.min && this.max >= 8) {
            this.vector.mutX(x);
            return true;
        }
        this.vector.mutX(x - 1.0);
        if (this.mask.test(this.vector) && ++count == this.min && this.max >= 8) {
            this.vector.mutX(x);
            return true;
        }
        this.vector.mutX(x);
        this.vector.mutZ(z + 1.0);
        if (this.mask.test(this.vector) && ++count == this.min && this.max >= 8) {
            this.vector.mutZ(z);
            return true;
        }
        this.vector.mutZ(z - 1.0);
        if (this.mask.test(this.vector) && ++count == this.min && this.max >= 8) {
            this.vector.mutZ(z);
            return true;
        }
        this.vector.mutZ(z);
        return count >= this.min && count <= this.max;
    }
    
    @Override
    public Mask copy() {
        return new WallMask(this.mask.copy(), this.min, this.max);
    }
}
