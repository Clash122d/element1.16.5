// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import javax.annotation.Nullable;
import com.sk89q.worldedit.function.mask.Mask2D;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.function.mask.AbstractMask;

public class AbstractDelegateMask extends AbstractMask
{
    private final Mask mask;
    
    public AbstractDelegateMask(final Mask parent) {
        this.mask = parent;
    }
    
    public final Mask getMask() {
        return this.mask;
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        return this.mask.test(vector);
    }
    
    @Nullable
    @Override
    public Mask2D toMask2D() {
        return this.mask.toMask2D();
    }
    
    @Override
    public Mask copy() {
        return new AbstractDelegateMask(this.mask.copy());
    }
}
