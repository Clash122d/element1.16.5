// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.visitor;

import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.function.mask.Mask;

public class RecursiveVisitor extends BreadthFirstSearch
{
    private final Mask mask;
    
    public RecursiveVisitor(final Mask mask, final RegionFunction function) {
        this(mask, function, Integer.MAX_VALUE, WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).versionMinY(), WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).versionMaxY(), null);
    }
    
    public RecursiveVisitor(final Mask mask, final RegionFunction function, final int maxDepth, final int minY, final int maxY) {
        this(mask, function, maxDepth, minY, maxY, null);
    }
    
    public RecursiveVisitor(final Mask mask, final RegionFunction function, final int maxDepth, final int minY, final int maxY, final Extent extent) {
        super(function, maxDepth, minY, maxY, extent);
        Preconditions.checkNotNull((Object)mask);
        this.mask = mask;
    }
    
    @Override
    protected boolean isVisitable(final BlockVector3 from, final BlockVector3 to) {
        return this.mask.test(to);
    }
}
