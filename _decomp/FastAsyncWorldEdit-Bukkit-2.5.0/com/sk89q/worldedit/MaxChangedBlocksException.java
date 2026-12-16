// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit;

public class MaxChangedBlocksException extends WorldEditException
{
    int maxBlocks;
    
    public MaxChangedBlocksException(final int maxBlocks) {
        this.maxBlocks = maxBlocks;
    }
    
    public int getBlockLimit() {
        return this.maxBlocks;
    }
}
