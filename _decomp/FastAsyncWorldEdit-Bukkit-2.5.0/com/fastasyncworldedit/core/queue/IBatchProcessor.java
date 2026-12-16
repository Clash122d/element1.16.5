// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue;

import com.fastasyncworldedit.core.extent.processor.ProcessorScope;
import com.fastasyncworldedit.core.extent.processor.EmptyBatchProcessor;
import com.fastasyncworldedit.core.extent.processor.MultiBatchProcessor;
import java.util.Map;
import com.sk89q.jnbt.CompoundTag;
import java.util.Set;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.function.Function;
import com.sk89q.worldedit.WorldEdit;
import javax.annotation.Nullable;
import com.sk89q.worldedit.extent.Extent;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;

public interface IBatchProcessor
{
    IChunkSet processSet(final IChunk chunk, final IChunkGet get, final IChunkSet set);
    
    default Future<?> postProcessSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        return CompletableFuture.completedFuture((Object)null);
    }
    
    default void postProcess(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        this.postProcessSet(chunk, get, set);
    }
    
    default boolean processGet(final int chunkX, final int chunkZ) {
        return true;
    }
    
    @Nullable
    Extent construct(final Extent child);
    
    default boolean trimY(final IChunkSet set, final int minY, final int maxY, final boolean keepInsideRange) {
        final int minLayer = minY - 1 >> 4;
        final int maxLayer = maxY + 1 >> 4;
        if (keepInsideRange) {
            for (int layer = set.getMinSectionPosition(); layer <= minLayer; ++layer) {
                if (set.hasSection(layer)) {
                    if (layer == minLayer) {
                        char[] arr = set.loadIfPresent(layer);
                        if (arr != null) {
                            for (int index = (minY & 0xF) << 8, i = 0; i < index; ++i) {
                                arr[i] = '\0';
                            }
                        }
                        else {
                            arr = new char[4096];
                        }
                        set.setBlocks(layer, arr);
                    }
                    else {
                        set.setBlocks(layer, null);
                    }
                }
            }
            for (int layer = maxLayer; layer < set.getMaxSectionPosition(); ++layer) {
                if (set.hasSection(layer)) {
                    if (layer == minLayer) {
                        char[] arr = set.loadIfPresent(layer);
                        if (arr != null) {
                            int i;
                            for (int index = i = (maxY + 1 & 0xF) << 8; i < arr.length; ++i) {
                                arr[i] = '\0';
                            }
                        }
                        else {
                            arr = new char[4096];
                        }
                        set.setBlocks(layer, arr);
                    }
                    else {
                        set.setBlocks(layer, null);
                    }
                }
            }
            try {
                for (int layer = minY - 15 >> 4; layer < maxY + 15 >> 4; ++layer) {
                    if (set.hasSection(layer)) {
                        return true;
                    }
                }
            }
            catch (final ArrayIndexOutOfBoundsException exception) {
                WorldEdit.logger.error("IBatchProcessor: minY = {} , layer = {}", (Object)minY, (Object)(minY - 15 >> 4), (Object)exception);
            }
            return false;
        }
        final int chunkMaxY = (set.getMaxSectionPosition() << 4) + 15;
        final int chunkMinY = set.getMinSectionPosition() << 4;
        if (maxY >= chunkMaxY && minY <= chunkMinY) {
            set.reset();
            return false;
        }
        boolean hasBlocks = false;
        for (int layer2 = set.getMinSectionPosition(); layer2 <= set.getMaxSectionPosition(); ++layer2) {
            if (layer2 < minLayer || layer2 > maxLayer) {
                hasBlocks |= set.hasSection(layer2);
            }
            else if (layer2 == minLayer) {
                final char[] arr2 = set.loadIfPresent(layer2);
                if (arr2 != null) {
                    int j;
                    for (int index2 = j = (minY & 0xF) << 8; j < 4096; ++j) {
                        arr2[j] = '\0';
                    }
                }
                set.setBlocks(layer2, arr2);
            }
            else if (layer2 == maxLayer) {
                final char[] arr2 = set.loadIfPresent(layer2);
                if (arr2 != null) {
                    for (int index2 = (maxY + 1 & 0xF) << 8, j = 0; j < index2; ++j) {
                        arr2[j] = '\0';
                    }
                }
                set.setBlocks(layer2, arr2);
            }
            else {
                set.setBlocks(layer2, null);
            }
        }
        return hasBlocks;
    }
    
    default boolean trimNBT(final IChunkSet set, final Function<BlockVector3, Boolean> contains) {
        final Set<CompoundTag> ents = set.getEntities();
        if (!ents.isEmpty()) {
            ents.removeIf(ent -> !contains.apply(ent.getEntityPosition().toBlockPoint()));
        }
        final Map<BlockVector3, CompoundTag> tiles = set.getTiles();
        if (!tiles.isEmpty()) {
            tiles.entrySet().removeIf(blockVector3CompoundTagEntry -> !contains.apply(blockVector3CompoundTagEntry.getKey()));
        }
        return !tiles.isEmpty() || !ents.isEmpty();
    }
    
    default IBatchProcessor join(final IBatchProcessor other) {
        return MultiBatchProcessor.of(this, other);
    }
    
    default IBatchProcessor joinPost(final IBatchProcessor other) {
        return MultiBatchProcessor.of(this, other);
    }
    
    default void flush() {
    }
    
    default <T extends IBatchProcessor> IBatchProcessor remove(final Class<T> clazz) {
        if (clazz.isInstance(this)) {
            return EmptyBatchProcessor.getInstance();
        }
        return this;
    }
    
    default ProcessorScope getScope() {
        return ProcessorScope.CUSTOM;
    }
}
