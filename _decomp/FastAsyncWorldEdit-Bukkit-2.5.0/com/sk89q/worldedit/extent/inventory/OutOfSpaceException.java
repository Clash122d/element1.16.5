// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.inventory;

import com.sk89q.worldedit.world.block.BlockType;

public class OutOfSpaceException extends BlockBagException
{
    private final BlockType type;
    
    public OutOfSpaceException(final BlockType type) {
        this.type = type;
    }
    
    public BlockType getType() {
        return this.type;
    }
}
