// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.inventory;

import com.sk89q.worldedit.world.block.BlockState;
import com.fastasyncworldedit.core.FaweCache;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Arrays;
import java.util.HashMap;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.Map;
import com.sk89q.worldedit.world.block.BlockTypes;
import javax.annotation.Nullable;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;

public class BlockBagExtent extends AbstractDelegateExtent
{
    private final boolean mine;
    private final int[] missingBlocks;
    private BlockBag blockBag;
    
    public BlockBagExtent(final Extent extent, @Nullable final BlockBag blockBag) {
        this(extent, blockBag, false);
    }
    
    public BlockBagExtent(final Extent extent, @Nullable final BlockBag blockBag, final boolean mine) {
        super(extent);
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
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 position, final B block) throws WorldEditException {
        return this.setBlock(position.getX(), position.getY(), position.getZ(), block);
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final int x, final int y, final int z, final B block) throws WorldEditException {
        final BlockState existing = this.getBlock(x, y, z);
        if (!block.getBlockType().equals(existing.getBlockType())) {
            if (!block.getBlockType().getMaterial().isAir()) {
                try {
                    this.blockBag.fetchPlacedBlock(block.toImmutableState());
                }
                catch (final UnplaceableBlockException e) {
                    throw FaweCache.BLOCK_BAG;
                }
                catch (final BlockBagException e2) {
                    final int[] missingBlocks = this.missingBlocks;
                    final int internalId = block.getBlockType().getInternalId();
                    ++missingBlocks[internalId];
                    throw FaweCache.BLOCK_BAG;
                }
            }
            if (this.mine && !existing.getBlockType().getMaterial().isAir()) {
                try {
                    this.blockBag.storeDroppedBlock(existing);
                }
                catch (final BlockBagException ex) {}
            }
        }
        return super.setBlock(x, y, z, block);
    }
}
