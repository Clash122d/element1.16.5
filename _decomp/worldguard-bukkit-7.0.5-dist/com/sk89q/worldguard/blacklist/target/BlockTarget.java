// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.target;

import com.sk89q.worldedit.world.block.BlockType;

public class BlockTarget implements Target
{
    private BlockType type;
    
    public BlockTarget(final BlockType type) {
        this.type = type;
    }
    
    @Override
    public String getTypeId() {
        return this.type.getId();
    }
    
    @Override
    public String getFriendlyName() {
        return this.type.getName();
    }
}
