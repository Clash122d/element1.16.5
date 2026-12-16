// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener.debounce;

import org.bukkit.event.block.BlockPistonExtendEvent;
import java.util.List;
import org.bukkit.block.Block;

public class BlockPistonExtendKey
{
    private final Block piston;
    private final List<Block> blocks;
    private final int blocksHashCode;
    
    public BlockPistonExtendKey(final BlockPistonExtendEvent event) {
        this.piston = event.getBlock();
        this.blocks = event.getBlocks();
        this.blocksHashCode = this.blocks.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final BlockPistonExtendKey that = (BlockPistonExtendKey)o;
        return this.blocks.equals(that.blocks) && this.piston.equals(that.piston);
    }
    
    @Override
    public int hashCode() {
        int result = this.piston.hashCode();
        result = 31 * result + this.blocksHashCode;
        return result;
    }
}
