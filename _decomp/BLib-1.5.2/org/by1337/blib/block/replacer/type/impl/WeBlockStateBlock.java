// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.block.replacer.type.impl;

import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.Material;
import com.sk89q.worldedit.world.block.BlockState;
import org.by1337.blib.block.replacer.type.ReplaceBlock;

public class WeBlockStateBlock implements ReplaceBlock
{
    public final BlockState blockState;
    public final int flag;
    
    public WeBlockStateBlock(final BlockState blockState) {
        this.blockState = blockState;
        this.flag = -1;
    }
    
    public WeBlockStateBlock(final BlockState blockState, final int flag) {
        this.blockState = blockState;
        this.flag = flag;
    }
    
    @Override
    public Material getType() {
        return BukkitAdapter.adapt(this.blockState.getBlockType());
    }
    
    @Override
    public ReplaceBlock withPlaceFlag(final int flag0) {
        return new WeBlockStateBlock(this.blockState, flag0);
    }
    
    @Override
    public int getFlag() {
        return this.flag;
    }
}
