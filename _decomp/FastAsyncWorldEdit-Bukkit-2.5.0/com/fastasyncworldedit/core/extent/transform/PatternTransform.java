// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.transform;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.fastasyncworldedit.core.extent.ResettableExtent;

public class PatternTransform extends ResettableExtent
{
    private final Pattern pattern;
    
    public PatternTransform(final Extent parent, final Pattern pattern) {
        super(parent);
        this.pattern = pattern;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 location, final B block) throws WorldEditException {
        return this.pattern.apply(this.getExtent(), location, location);
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final int x, final int y, final int z, final B block) throws WorldEditException {
        final BlockVector3 vector3 = BlockVector3.at(x, y, z);
        return this.pattern.apply(this.extent, vector3, vector3);
    }
}
