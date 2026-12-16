// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.pattern;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extent.Extent;

public class ExtentBufferedCompositePattern extends AbstractExtentPattern
{
    private final Pattern[] patterns;
    
    public ExtentBufferedCompositePattern(final Extent extent, final Pattern... patterns) {
        super(extent);
        Preconditions.checkArgument(patterns.length != 0, (Object)"patterns cannot be empty");
        this.patterns = patterns;
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 position) {
        BaseBlock lastBlock = null;
        for (final Pattern pattern : this.patterns) {
            lastBlock = pattern.applyBlock(position);
            try {
                this.getExtent().setBlock(position, lastBlock);
            }
            catch (final WorldEditException ex) {}
        }
        return lastBlock;
    }
}
