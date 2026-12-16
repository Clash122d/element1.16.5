// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.session;

import com.fastasyncworldedit.core.util.MaskTraverser;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.function.mask.MaskIntersection;
import com.sk89q.worldedit.function.mask.ExistingBlockMask;
import com.sk89q.worldedit.function.operation.ForwardExtentCopy;
import com.sk89q.worldedit.extent.transform.BlockTransformExtent;
import com.sk89q.worldedit.function.operation.Operation;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.function.mask.Masks;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.math.transform.Transform;
import com.sk89q.worldedit.extent.clipboard.Clipboard;

public class PasteBuilder
{
    private final Clipboard clipboard;
    private final Transform transform;
    private final Extent targetExtent;
    private Mask sourceMask;
    private BlockVector3 to;
    private boolean ignoreAirBlocks;
    private boolean copyEntities;
    private boolean copyBiomes;
    private RegionFunction canApply;
    
    PasteBuilder(final ClipboardHolder holder, final Extent targetExtent) {
        this.sourceMask = Masks.alwaysTrue();
        this.to = BlockVector3.ZERO;
        this.copyEntities = true;
        Preconditions.checkNotNull((Object)holder);
        Preconditions.checkNotNull((Object)targetExtent);
        this.clipboard = holder.getClipboard();
        this.transform = holder.getTransform();
        this.targetExtent = targetExtent;
    }
    
    public PasteBuilder to(final BlockVector3 to) {
        this.to = to;
        return this;
    }
    
    public PasteBuilder maskSource(final Mask sourceMask) {
        if (sourceMask == null) {
            this.sourceMask = Masks.alwaysTrue();
            return this;
        }
        this.sourceMask = sourceMask;
        return this;
    }
    
    public PasteBuilder ignoreAirBlocks(final boolean ignoreAirBlocks) {
        this.ignoreAirBlocks = ignoreAirBlocks;
        return this;
    }
    
    public PasteBuilder copyEntities(final boolean copyEntities) {
        this.copyEntities = copyEntities;
        return this;
    }
    
    public PasteBuilder copyBiomes(final boolean copyBiomes) {
        this.copyBiomes = copyBiomes;
        return this;
    }
    
    public PasteBuilder filter(final RegionFunction function) {
        this.canApply = function;
        return this;
    }
    
    public Operation build() {
        Extent extent = this.clipboard;
        if (!this.transform.isIdentity()) {
            extent = new BlockTransformExtent(extent, this.transform);
        }
        final ForwardExtentCopy copy = new ForwardExtentCopy(extent, this.clipboard.getRegion(), this.clipboard.getOrigin(), this.targetExtent, this.to);
        copy.setTransform(this.transform);
        copy.setCopyingEntities(this.copyEntities);
        copy.setCopyingBiomes(this.copyBiomes && this.clipboard.hasBiomes());
        if (this.canApply != null) {
            copy.setFilterFunction(this.canApply);
        }
        if (this.ignoreAirBlocks) {
            this.sourceMask = MaskIntersection.of(this.sourceMask, new ExistingBlockMask(this.clipboard));
        }
        if (this.targetExtent instanceof final EditSession editSession) {
            final Mask esSourceMask = editSession.getSourceMask();
            if (esSourceMask == Masks.alwaysFalse()) {
                return null;
            }
            if (esSourceMask != null) {
                new MaskTraverser(esSourceMask).reset(extent);
                ((EditSession)this.targetExtent).setSourceMask(null);
                this.sourceMask = MaskIntersection.of(this.sourceMask, esSourceMask);
            }
        }
        if (this.sourceMask != null && this.sourceMask != Masks.alwaysTrue()) {
            copy.setSourceMask(this.sourceMask);
        }
        copy.setCopyingEntities(this.copyEntities);
        copy.setCopyingBiomes(this.copyBiomes && this.clipboard.hasBiomes());
        return copy;
    }
}
