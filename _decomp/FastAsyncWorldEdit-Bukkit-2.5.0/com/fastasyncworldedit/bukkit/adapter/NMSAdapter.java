// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.adapter;

import org.apache.logging.log4j.LogManager;
import com.fastasyncworldedit.core.queue.IChunkGet;
import java.util.function.Function;
import com.fastasyncworldedit.core.util.MathMan;
import org.apache.logging.log4j.Logger;
import com.fastasyncworldedit.core.FAWEPlatformAdapterImpl;

public class NMSAdapter implements FAWEPlatformAdapterImpl
{
    private static final Logger LOGGER;
    
    public static int createPalette(final int[] blockToPalette, final int[] paletteToBlock, final int[] blocksCopy, final char[] set, final CachedBukkitAdapter adapter, final short[] nonEmptyBlockCount) {
        short nonAir = 4096;
        int num_palette = 0;
        for (int i = 0; i < 4096; ++i) {
            char ordinal = set[i];
            switch (ordinal) {
                case '\0': {
                    ordinal = '\u0001';
                    --nonAir;
                    break;
                }
                case '\u0001':
                case '\u0002':
                case '\u0003': {
                    --nonAir;
                    break;
                }
            }
            final int palette = blockToPalette[ordinal];
            if (palette == Integer.MAX_VALUE) {
                paletteToBlock[blockToPalette[ordinal] = num_palette] = ordinal;
                ++num_palette;
            }
        }
        final int bitsPerEntry = MathMan.log2nlz(num_palette - 1);
        if (bitsPerEntry > 8 && adapter != null) {
            for (int j = 0; j < adapter.getIbdToStateOrdinal().length; ++j) {
                paletteToBlock[j] = adapter.getIbdToStateOrdinal()[j];
            }
            System.arraycopy(adapter.getOrdinalToIbdID(), 0, blockToPalette, 0, adapter.getOrdinalToIbdID().length);
        }
        for (int j = 0; j < 4096; ++j) {
            char ordinal2 = set[j];
            if (ordinal2 == '\0') {
                ordinal2 = '\u0001';
            }
            final int palette2 = blockToPalette[ordinal2];
            blocksCopy[j] = palette2;
        }
        if (nonEmptyBlockCount != null) {
            nonEmptyBlockCount[0] = nonAir;
        }
        return num_palette;
    }
    
    public static int createPalette(final int layer, final int[] blockToPalette, final int[] paletteToBlock, final int[] blocksCopy, final Function<Integer, char[]> get, final char[] set, final CachedBukkitAdapter adapter, final short[] nonEmptyBlockCount) {
        short nonAir = 4096;
        int num_palette = 0;
        char[] getArr = null;
        for (int i = 0; i < 4096; ++i) {
            char ordinal = set[i];
            switch (ordinal) {
                case '\0': {
                    if (getArr == null) {
                        getArr = get.apply(layer);
                    }
                    final int n = i;
                    set[n] = switch (ordinal = getArr[i]) {
                        case '\0' -> {
                            --nonAir;
                            yield ordinal = 1;
                        }
                        case '\u0001',  '\u0002',  '\u0003' -> {
                            --nonAir;
                            yield ordinal;
                        }
                        default -> ordinal;
                    };
                    break;
                }
                case '\u0001':
                case '\u0002':
                case '\u0003': {
                    --nonAir;
                    break;
                }
            }
            final int palette = blockToPalette[ordinal];
            if (palette == Integer.MAX_VALUE) {
                paletteToBlock[blockToPalette[ordinal] = num_palette] = ordinal;
                ++num_palette;
            }
        }
        final int bitsPerEntry = MathMan.log2nlz(num_palette - 1);
        if (bitsPerEntry > 8 && adapter != null) {
            for (int j = 0; j < adapter.getIbdToStateOrdinal().length; ++j) {
                paletteToBlock[j] = adapter.getIbdToStateOrdinal()[j];
            }
            System.arraycopy(adapter.getOrdinalToIbdID(), 0, blockToPalette, 0, adapter.getOrdinalToIbdID().length);
        }
        for (int j = 0; j < 4096; ++j) {
            char ordinal2 = set[j];
            if (ordinal2 == '\0') {
                NMSAdapter.LOGGER.error("Empty (__RESERVED__) ordinal given where not expected, default to air.");
                ordinal2 = '\u0001';
            }
            final int palette2 = blockToPalette[ordinal2];
            blocksCopy[j] = palette2;
        }
        if (nonEmptyBlockCount != null) {
            nonEmptyBlockCount[0] = nonAir;
        }
        return num_palette;
    }
    
    @Override
    public void sendChunk(final IChunkGet chunk, final int mask, final boolean lighting) {
        if (!(chunk instanceof BukkitGetBlocks)) {
            throw new IllegalArgumentException("(IChunkGet) chunk not of type BukkitGetBlocks");
        }
        ((BukkitGetBlocks)chunk).send(mask, lighting);
    }
    
    static {
        LOGGER = LogManager.getLogger();
    }
}
