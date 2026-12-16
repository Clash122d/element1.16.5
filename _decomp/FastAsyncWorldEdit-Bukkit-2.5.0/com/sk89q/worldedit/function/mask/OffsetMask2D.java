// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import com.google.common.base.Preconditions;
import com.fastasyncworldedit.core.math.MutableBlockVector2;
import com.sk89q.worldedit.math.BlockVector2;

public class OffsetMask2D extends AbstractMask2D
{
    private Mask2D mask;
    private BlockVector2 offset;
    private final MutableBlockVector2 mutableBlockVector2;
    
    public OffsetMask2D(final Mask2D mask, final BlockVector2 offset) {
        Preconditions.checkNotNull((Object)mask);
        Preconditions.checkNotNull((Object)offset);
        this.mask = mask;
        this.offset = offset;
        this.mutableBlockVector2 = new MutableBlockVector2();
    }
    
    public Mask2D getMask() {
        return this.mask;
    }
    
    public void setMask(final Mask2D mask) {
        Preconditions.checkNotNull((Object)mask);
        this.mask = mask;
    }
    
    public BlockVector2 getOffset() {
        return this.offset;
    }
    
    public void setOffset(final BlockVector2 offset) {
        Preconditions.checkNotNull((Object)offset);
        this.offset = offset;
    }
    
    @Override
    public boolean test(final BlockVector2 vector) {
        this.mutableBlockVector2.setComponents(vector.getX() + this.offset.getX(), vector.getZ() + this.offset.getZ());
        return this.getMask().test(this.mutableBlockVector2);
    }
    
    @Override
    public Mask2D copy2D() {
        return new OffsetMask2D(this.mask.copy2D(), BlockVector2.at(this.offset.getX(), this.offset.getZ()));
    }
}
