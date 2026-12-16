// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.history.changeset;

import com.sk89q.jnbt.Tag;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.extent.inventory.BlockBagException;
import com.sk89q.worldedit.extent.inventory.UnplaceableBlockException;
import com.fastasyncworldedit.core.FaweCache;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Arrays;
import java.util.HashMap;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.Map;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.extent.inventory.BlockBag;

public class BlockBagChangeSet extends AbstractDelegateChangeSet
{
    private final boolean mine;
    private final int[] missingBlocks;
    private BlockBag blockBag;
    
    public BlockBagChangeSet(final AbstractChangeSet parent, final BlockBag blockBag, final boolean mine) {
        super(parent);
        this.missingBlocks = new int[BlockTypes.size()];
        this.blockBag = blockBag;
        this.mine = mine;
    }
    
    @Nullable
    public BlockBag getBlockBag() {
        return this.blockBag;
    }
    
    public void setBlockBag(@Nullable final BlockBag blockBag) {
        this.blockBag = blockBag;
    }
    
    public Map<BlockType, Integer> popMissing() {
        final HashMap<BlockType, Integer> map = new HashMap<BlockType, Integer>();
        for (int i = 0; i < this.missingBlocks.length; ++i) {
            final int count = this.missingBlocks[i];
            if (count > 0) {
                map.put(BlockTypes.get(i), count);
            }
        }
        Arrays.fill(this.missingBlocks, 0);
        return map;
    }
    
    @Override
    public void add(final BlockVector3 loc, final BaseBlock from, final BaseBlock to) {
        final int x = loc.getBlockX();
        final int y = loc.getBlockY();
        final int z = loc.getBlockZ();
        this.add(x, y, z, from, to);
    }
    
    @Override
    public void add(final int x, final int y, final int z, final BaseBlock from, final BaseBlock to) {
        this.check(from.getBlockType(), to.getBlockType());
        super.add(x, y, z, from, to);
    }
    
    public void check(final BlockType typeFrom, final BlockType typeTo) {
        if (!typeTo.getMaterial().isAir()) {
            try {
                this.blockBag.fetchPlacedBlock(typeTo.getDefaultState());
            }
            catch (final UnplaceableBlockException e) {
                throw FaweCache.BLOCK_BAG;
            }
            catch (final BlockBagException e2) {
                final int[] missingBlocks = this.missingBlocks;
                final int internalId = typeTo.getInternalId();
                ++missingBlocks[internalId];
                throw FaweCache.BLOCK_BAG;
            }
        }
        if (this.mine && !typeFrom.getMaterial().isAir()) {
            try {
                this.blockBag.storeDroppedBlock(typeFrom.getDefaultState());
            }
            catch (final BlockBagException ex) {}
        }
    }
    
    @Override
    public void add(final int x, final int y, final int z, final int combinedFrom, final int combinedTo) {
        final BlockType typeFrom = BlockTypes.getFromStateId(combinedFrom);
        final BlockType typeTo = BlockTypes.getFromStateId(combinedTo);
        this.check(typeFrom, typeTo);
        super.add(x, y, z, combinedFrom, combinedTo);
    }
    
    @Override
    public void addTileCreate(final CompoundTag nbt) {
        if (nbt.containsKey("items")) {
            final Map<String, Tag> map = new HashMap<String, Tag>(nbt.getValue());
            map.remove("items");
        }
        super.addTileCreate(nbt);
    }
}
