// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe;

import net.minecraft.server.v1_16_R3.FluidType;
import net.minecraft.server.v1_16_R3.TickListPriority;
import net.minecraft.server.v1_16_R3.IWorldReader;
import net.minecraft.server.v1_16_R3.FluidTypes;
import com.fastasyncworldedit.core.registry.state.PropertyKey;
import com.sk89q.worldedit.world.block.BlockTypes;
import net.minecraft.server.v1_16_R3.WorldServer;
import com.fastasyncworldedit.core.extent.processor.ProcessorScope;
import javax.annotation.Nullable;
import com.sk89q.worldedit.extent.Extent;
import net.minecraft.server.v1_16_R3.BlockPosition;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunk;
import com.fastasyncworldedit.core.queue.IBatchProcessor;

public class PostProcessor_1_16_5 implements IBatchProcessor
{
    @Override
    public IChunkSet processSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        return set;
    }
    
    @Override
    public void postProcess(final IChunk chunk, final IChunkGet iChunkGet, final IChunkSet iChunkSet) {
        final boolean tickFluid = Settings.settings().EXPERIMENTAL.ALLOW_TICK_FLUIDS;
        if (!tickFluid) {
            return;
        }
        final BukkitGetBlocks_1_16_5_Copy getBlocks = (BukkitGetBlocks_1_16_5_Copy)iChunkGet;
        for (int layer = iChunkSet.getMinSectionPosition(); layer <= iChunkSet.getMaxSectionPosition(); ++layer) {
            final char[] set = iChunkSet.loadIfPresent(layer);
            if (set != null) {
                char[] get = null;
                for (int i = 0; i < 4096; ++i) {
                    char ordinal = set[i];
                    char replacedOrdinal = '\0';
                    boolean fromGet = false;
                    if (ordinal == '\0') {
                        if (get == null) {
                            get = getBlocks.load(layer);
                        }
                        if (get == null) {
                            break;
                        }
                        fromGet = true;
                        replacedOrdinal = (ordinal = get[i]);
                    }
                    if (ordinal != '\0') {
                        if (!fromGet) {
                            if (get == null) {
                                get = getBlocks.load(layer);
                            }
                            replacedOrdinal = get[i];
                        }
                        final boolean ticking = BlockTypesCache.ticking[ordinal];
                        final boolean replacedWasTicking = BlockTypesCache.ticking[replacedOrdinal];
                        boolean replacedWasLiquid = false;
                        BlockState replacedState = null;
                        if (!ticking) {
                            if (!replacedWasTicking) {
                                continue;
                            }
                            if (!(replacedWasLiquid = (replacedState = BlockState.getFromOrdinal(replacedOrdinal)).getMaterial().isLiquid())) {
                                continue;
                            }
                        }
                        final BlockState state = BlockState.getFromOrdinal(ordinal);
                        final boolean liquid = state.getMaterial().isLiquid();
                        final int x = i & 0xF;
                        final int y = i >> 8 & 0xF;
                        final int z = i >> 4 & 0xF;
                        final BlockPosition position = new BlockPosition((chunk.getX() << 4) + x, (layer << 4) + y, (chunk.getZ() << 4) + z);
                        if (liquid || replacedWasLiquid) {
                            if (liquid) {
                                this.addFluid(getBlocks.world, state, position);
                            }
                            else if (this.wasAdjacentToWater(get, set, i, x, y, z)) {
                                this.addFluid(getBlocks.world, replacedState, position);
                            }
                        }
                    }
                }
            }
        }
    }
    
    @Nullable
    @Override
    public Extent construct(final Extent child) {
        throw new UnsupportedOperationException("Processing only");
    }
    
    @Override
    public ProcessorScope getScope() {
        return ProcessorScope.READING_SET_BLOCKS;
    }
    
    private boolean wasAdjacentToWater(final char[] get, final char[] set, final int i, final int x, final int y, final int z) {
        if (set == null || get == null) {
            return false;
        }
        final char reserved = '\0';
        char ordinal;
        return (x > 0 && set[i - 1] != reserved && BlockTypesCache.ticking[ordinal = get[i - 1]] && this.isFluid(ordinal)) || (x < 15 && set[i + 1] != reserved && BlockTypesCache.ticking[ordinal = get[i + 1]] && this.isFluid(ordinal)) || (z > 0 && set[i - 16] != reserved && BlockTypesCache.ticking[ordinal = get[i - 16]] && this.isFluid(ordinal)) || (z < 15 && set[i + 16] != reserved && BlockTypesCache.ticking[ordinal = get[i + 16]] && this.isFluid(ordinal)) || (y > 0 && set[i - 256] != reserved && BlockTypesCache.ticking[ordinal = get[i - 256]] && this.isFluid(ordinal)) || (y < 15 && set[i + 256] != reserved && BlockTypesCache.ticking[ordinal = get[i + 256]] && this.isFluid(ordinal));
    }
    
    private boolean isFluid(final char ordinal) {
        return BlockState.getFromOrdinal(ordinal).getMaterial().isLiquid();
    }
    
    private void addFluid(final WorldServer worldServer, final BlockState replacedState, final BlockPosition position) {
        FluidType type;
        if (replacedState.getBlockType() == BlockTypes.LAVA) {
            type = (FluidType)((replacedState.getState(PropertyKey.LEVEL) == 0) ? FluidTypes.LAVA : FluidTypes.FLOWING_LAVA);
        }
        else {
            type = (FluidType)((replacedState.getState(PropertyKey.LEVEL) == 0) ? FluidTypes.WATER : FluidTypes.FLOWING_WATER);
        }
        worldServer.getFluidTickList().schedule(position, (Object)type, type.a((IWorldReader)worldServer), TickListPriority.NORMAL);
    }
}
