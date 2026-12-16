// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.pattern;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.function.pattern.AbstractPattern;

public class MaskedPattern extends AbstractPattern
{
    private final Pattern primary;
    private final Pattern secondary;
    private final Mask mask;
    
    public MaskedPattern(final Mask mask, final Pattern primary, final Pattern secondary) {
        this.mask = mask;
        this.primary = primary;
        this.secondary = secondary;
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 position) {
        if (this.mask.test(position)) {
            return this.primary.applyBlock(position);
        }
        return this.secondary.applyBlock(position);
    }
    
    @Override
    public boolean apply(final Extent extent, final BlockVector3 get, final BlockVector3 set) throws WorldEditException {
        if (this.mask.test(get)) {
            return this.primary.apply(extent, get, set);
        }
        return this.secondary.apply(extent, get, set);
    }
}
