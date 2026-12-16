// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.block.replacer.type.impl;

import org.bukkit.Material;
import org.by1337.blib.block.custom.CustomBlock;
import org.by1337.blib.block.replacer.type.ReplaceBlock;

public class CustomBlockReplace implements ReplaceBlock
{
    public final CustomBlock customBlock;
    public final int flag;
    
    public CustomBlockReplace(final CustomBlock customBlock) {
        this.customBlock = customBlock;
        this.flag = -1;
    }
    
    public CustomBlockReplace(final CustomBlock customBlock, final int flag) {
        this.customBlock = customBlock;
        this.flag = flag;
    }
    
    @Override
    public Material getType() {
        return this.customBlock.createBlockData().getMaterial();
    }
    
    @Override
    public ReplaceBlock withPlaceFlag(final int flag0) {
        return new CustomBlockReplace(this.customBlock, flag0);
    }
    
    @Override
    public int getFlag() {
        return this.flag;
    }
}
