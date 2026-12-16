// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import javax.annotation.Nullable;
import com.sk89q.worldedit.function.mask.Masks;
import com.sk89q.worldedit.function.mask.Mask2D;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.function.mask.AbstractMask;

public class InverseMask extends AbstractMask
{
    private final Mask mask;
    
    public InverseMask(final Mask other) {
        this.mask = other;
    }
    
    @Override
    public boolean test(final BlockVector3 pos) {
        return !this.mask.test(pos);
    }
    
    @Nullable
    @Override
    public Mask2D toMask2D() {
        final Mask2D mask2d = this.mask.toMask2D();
        if (mask2d != null) {
            return Masks.negate(mask2d);
        }
        return null;
    }
    
    @Override
    public Mask inverse() {
        return this.mask;
    }
    
    @Override
    public Mask copy() {
        return new InverseMask(this.mask.copy());
    }
    
    @Override
    public boolean replacesAir() {
        return this.mask.replacesAir();
    }
}
