// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.function.mask.AbstractMask;

public class AdjacentMask extends AbstractMask
{
    private final int min;
    private final int max;
    private final Mask mask;
    private final MutableBlockVector3 vector;
    
    public AdjacentMask(final Mask mask, final int requiredMin, final int requiredMax) {
        this.mask = mask;
        this.min = requiredMin;
        this.max = requiredMax;
        this.vector = new MutableBlockVector3();
    }
    
    @Override
    public boolean test(final BlockVector3 bv) {
        this.vector.setComponents(bv);
        final double x = bv.getX();
        final double y = bv.getY();
        final double z = bv.getZ();
        this.vector.mutX(x + 1.0);
        int count = 0;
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
        this.vector.mutY(y + 1.0);
        if (this.mask.test(this.vector) && ++count == this.min && this.max >= 8) {
            this.vector.mutY(y);
            return true;
        }
        this.vector.mutY(y - 1.0);
        if (this.mask.test(this.vector) && ++count == this.min && this.max >= 8) {
            this.vector.mutY(y);
            return true;
        }
        this.vector.mutY(y);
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
        return new AdjacentMask(this.mask.copy(), this.min, this.max);
    }
}
