// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.adapter;

import com.sk89q.worldedit.world.block.BlockType;
import org.bukkit.Bukkit;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import org.bukkit.Material;
import com.sk89q.worldedit.world.block.BlockTypes;
import org.bukkit.block.data.BlockData;

public class SimpleBukkitAdapter extends CachedBukkitAdapter
{
    private BlockData[][] blockDataCache;
    
    private boolean init() {
        if (this.blockDataCache != null) {
            return false;
        }
        (this.blockDataCache = new BlockData[BlockTypes.size()][])[0] = new BlockData[] { Material.AIR.createBlockData() };
        return true;
    }
    
    @Override
    protected char[] getIbdToStateOrdinal() {
        return new char[65536];
    }
    
    @Override
    protected int[] getOrdinalToIbdID() {
        return new int[65536];
    }
    
    @Override
    public <B extends BlockStateHolder<B>> BlockData adapt(final B block) {
        try {
            Preconditions.checkNotNull((Object)block);
            final int typeId = block.getInternalBlockTypeId();
            BlockData[] dataCache = this.blockDataCache[typeId];
            if (dataCache == null) {
                final BlockType type = BlockTypes.get(typeId);
                dataCache = (this.blockDataCache[typeId] = new BlockData[type.getMaxStateId() + 1]);
            }
            final int propId = block.getInternalPropertiesId();
            BlockData blockData = dataCache[propId];
            if (blockData == null) {
                blockData = (dataCache[propId] = Bukkit.createBlockData(block.getAsString()));
            }
            return blockData;
        }
        catch (final NullPointerException e) {
            if (this.init()) {
                return this.adapt((BlockStateHolder)block);
            }
            throw e;
        }
    }
}
