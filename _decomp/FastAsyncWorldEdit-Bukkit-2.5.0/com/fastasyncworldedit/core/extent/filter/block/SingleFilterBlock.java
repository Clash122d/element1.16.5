// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.filter.block;

import com.sk89q.worldedit.world.block.BaseBlock;

public class SingleFilterBlock extends AbstractSingleFilterBlock
{
    private int x;
    private int y;
    private int z;
    
    public SingleFilterBlock init(final int x, final int y, final int z, final BaseBlock block) {
        this.x = x;
        this.y = y;
        this.z = z;
        super.init(block);
        return this;
    }
    
    @Override
    public int getX() {
        return this.x;
    }
    
    @Override
    public int getY() {
        return this.y;
    }
    
    @Override
    public int getZ() {
        return this.z;
    }
}
