// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import org.bukkit.Material;
import org.bukkit.block.Block;

public class DummyTempBlock extends TempBlock
{
    public DummyTempBlock(final Block block, final Material newType) {
        super(block, newType, true, null, 0L);
    }
    
    @Override
    public void revertBlock() {
    }
    
    @Override
    public void setType(final Material material) {
    }
}
