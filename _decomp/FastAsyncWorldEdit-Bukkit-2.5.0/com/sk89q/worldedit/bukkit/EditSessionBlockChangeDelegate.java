// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit;

import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.MaxChangedBlocksException;
import org.bukkit.block.data.BlockData;
import com.sk89q.worldedit.EditSession;
import org.bukkit.BlockChangeDelegate;

public class EditSessionBlockChangeDelegate implements BlockChangeDelegate
{
    private final EditSession editSession;
    
    public EditSessionBlockChangeDelegate(final EditSession editSession) {
        this.editSession = editSession;
    }
    
    public boolean setBlockData(final int x, final int y, final int z, final BlockData blockData) {
        try {
            this.editSession.setBlock(x, y, z, BukkitAdapter.adapt(blockData));
        }
        catch (final MaxChangedBlocksException e) {
            return false;
        }
        return true;
    }
    
    public BlockData getBlockData(final int x, final int y, final int z) {
        return BukkitAdapter.adapt(this.editSession.getBlock(x, y, z));
    }
    
    public int getHeight() {
        return this.editSession.getWorld().getMaxY() + 1;
    }
    
    public boolean isEmpty(final int x, final int y, final int z) {
        return this.editSession.getBlock(x, y, z).getBlockType().getMaterial().isAir();
    }
}
