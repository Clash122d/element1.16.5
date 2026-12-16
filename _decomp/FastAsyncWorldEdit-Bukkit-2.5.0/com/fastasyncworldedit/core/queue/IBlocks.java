// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue;

import com.sk89q.worldedit.world.registry.BlockRegistry;
import java.io.IOException;
import com.fastasyncworldedit.core.FaweCache;
import java.io.OutputStream;
import com.fastasyncworldedit.core.internal.io.FaweOutputStream;
import com.fastasyncworldedit.core.internal.io.FastByteArrayOutputStream;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import java.util.stream.IntStream;
import com.sk89q.worldedit.world.biome.BiomeType;
import java.util.Set;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Map;
import com.sk89q.worldedit.world.block.BlockState;
import javax.annotation.Nullable;

public interface IBlocks extends Trimable
{
    boolean hasSection(final int layer);
    
    char[] load(final int layer);
    
    @Nullable
    char[] loadIfPresent(final int layer);
    
    BlockState getBlock(final int x, final int y, final int z);
    
    Map<BlockVector3, CompoundTag> getTiles();
    
    CompoundTag getTile(final int x, final int y, final int z);
    
    Set<CompoundTag> getEntities();
    
    BiomeType getBiomeType(final int x, final int y, final int z);
    
    default int getBitMask() {
        return IntStream.range(this.getMinSectionPosition(), this.getMaxSectionPosition() + 1).filter(this::hasSection).map(layer -> 1 << layer).sum();
    }
    
    void removeSectionLighting(final int layer, final boolean sky);
    
    boolean trim(final boolean aggressive, final int layer);
    
    IBlocks reset();
    
    int getSectionCount();
    
    int getMaxSectionPosition();
    
    int getMinSectionPosition();
    
    default byte[] toByteArray(final boolean full, final boolean stretched) {
        return this.toByteArray(null, this.getBitMask(), full, stretched);
    }
    
    default byte[] toByteArray(byte[] buffer, final int bitMask, final boolean full, final boolean stretched) {
        if (buffer == null) {
            buffer = new byte[1024];
        }
        final BlockRegistry registry = WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.GAME_HOOKS).getRegistries().getBlockRegistry();
        final FastByteArrayOutputStream sectionByteArray = new FastByteArrayOutputStream(buffer);
        try (final FaweOutputStream sectionWriter = new FaweOutputStream(sectionByteArray)) {
            for (int layer = 0; layer < this.getSectionCount(); ++layer) {
                if (this.hasSection(layer)) {
                    if ((bitMask & 1 << layer) != 0x0) {
                        final char[] ids = this.load(layer);
                        int nonEmpty = 0;
                        for (int i = 0; i < ids.length; ++i) {
                            final char ordinal = ids[i];
                            switch (ordinal) {
                                case '\0':
                                case '\u0002':
                                case '\u0003': {
                                    ids[i] = '\u0001';
                                }
                                case '\u0001': {
                                    break;
                                }
                                default: {
                                    ++nonEmpty;
                                    break;
                                }
                            }
                        }
                        sectionWriter.writeShort(nonEmpty);
                        FaweCache.Palette palette;
                        if (stretched) {
                            palette = FaweCache.INSTANCE.toPalette(0, ids);
                        }
                        else {
                            palette = FaweCache.INSTANCE.toPaletteUnstretched(0, ids);
                        }
                        sectionWriter.writeByte(palette.bitsPerEntry);
                        sectionWriter.writeVarInt(palette.paletteToBlockLength);
                        for (int j = 0; j < palette.paletteToBlockLength; ++j) {
                            final int ordinal2 = palette.paletteToBlock[j];
                            switch (ordinal2) {
                                case 0:
                                case 1:
                                case 2:
                                case 3: {
                                    sectionWriter.write(0);
                                    break;
                                }
                                default: {
                                    final BlockState state = BlockState.getFromOrdinal(ordinal2);
                                    final int mcId = registry.getInternalBlockStateId(state).getAsInt();
                                    sectionWriter.writeVarInt(mcId);
                                    break;
                                }
                            }
                        }
                        sectionWriter.writeVarInt(palette.blockStatesLength);
                        for (int j = 0; j < palette.blockStatesLength; ++j) {
                            sectionWriter.writeLong(palette.blockStates[j]);
                        }
                    }
                }
            }
            if (full) {
                for (int z = 0; z < 16; ++z) {
                    for (int x = 0; x < 16; ++x) {
                        final BiomeType biome = this.getBiomeType(x, 0, z);
                        if (biome != null) {
                            sectionWriter.writeInt(biome.getLegacyId());
                        }
                        else {
                            sectionWriter.writeInt(0);
                        }
                    }
                }
            }
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return sectionByteArray.toByteArray();
    }
}
