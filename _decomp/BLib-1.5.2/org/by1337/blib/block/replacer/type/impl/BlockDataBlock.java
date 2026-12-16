// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.block.replacer.type.impl;

import org.bukkit.Material;
import org.bukkit.block.data.BlockData;
import org.by1337.blib.block.replacer.type.ReplaceBlock;

public class BlockDataBlock implements ReplaceBlock
{
    public final BlockData blockData;
    public final int flag;
    
    public BlockDataBlock(final BlockData blockData) {
        this.blockData = blockData;
        this.flag = -1;
    }
    
    public BlockDataBlock(final BlockData blockData, final int flag) {
        this.blockData = blockData;
        this.flag = flag;
    }
    
    @Override
    public Material getType() {
        return this.blockData.getMaterial();
    }
    
    @Override
    public ReplaceBlock withPlaceFlag(final int flag0) {
        return new BlockDataBlock(this.blockData, flag0);
    }
    
    @Override
    public int getFlag() {
        return this.flag;
    }
}
