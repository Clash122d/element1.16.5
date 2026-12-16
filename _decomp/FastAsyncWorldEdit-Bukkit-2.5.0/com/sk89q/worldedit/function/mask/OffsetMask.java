// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import javax.annotation.Nullable;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.math.BlockVector3;

public class OffsetMask extends AbstractMask
{
    private final int minY;
    private final int maxY;
    private Mask mask;
    private BlockVector3 offset;
    
    @Deprecated
    public OffsetMask(final Mask mask, final BlockVector3 offset) {
        this(mask, offset, WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).versionMinY(), WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).versionMaxY());
    }
    
    public OffsetMask(final Mask mask, final BlockVector3 offset, final int minY, final int maxY) {
        Preconditions.checkNotNull((Object)mask);
        Preconditions.checkNotNull((Object)offset);
        this.mask = mask;
        this.offset = offset;
        this.minY = minY;
        this.maxY = maxY;
    }
    
    public Mask getMask() {
        return this.mask;
    }
    
    public void setMask(final Mask mask) {
        Preconditions.checkNotNull((Object)mask);
        this.mask = mask;
    }
    
    public BlockVector3 getOffset() {
        return this.offset;
    }
    
    public void setOffset(final BlockVector3 offset) {
        Preconditions.checkNotNull((Object)offset);
        this.offset = offset;
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        final BlockVector3 testPos = vector.add(this.offset);
        return testPos.getBlockY() >= this.minY && testPos.getBlockY() <= this.maxY && this.getMask().test(testPos);
    }
    
    @Nullable
    @Override
    public Mask2D toMask2D() {
        final Mask2D childMask = this.getMask().toMask2D();
        if (childMask != null) {
            return new OffsetMask2D(childMask, this.getOffset().toBlockVector2());
        }
        return null;
    }
    
    @Override
    public Mask copy() {
        return new OffsetMask(this.mask.copy(), this.offset.toImmutable(), this.minY, this.maxY);
    }
}
