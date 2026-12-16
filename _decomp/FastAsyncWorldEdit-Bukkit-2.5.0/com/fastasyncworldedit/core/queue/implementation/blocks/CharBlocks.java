// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue.implementation.blocks;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.fastasyncworldedit.core.Fawe;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import com.sk89q.worldedit.world.block.BlockState;
import javax.annotation.Nullable;
import com.fastasyncworldedit.core.queue.IChunkSet;
import org.apache.logging.log4j.Logger;
import com.fastasyncworldedit.core.queue.IBlocks;

public abstract class CharBlocks implements IBlocks
{
    private static final Logger LOGGER;
    protected static final Section FULL;
    protected static final Section EMPTY;
    public char[][] blocks;
    public Section[] sections;
    public Object[] sectionLocks;
    protected int minSectionPosition;
    protected int maxSectionPosition;
    protected int sectionCount;
    
    public CharBlocks(final int minSectionPosition, final int maxSectionPosition) {
        this.minSectionPosition = minSectionPosition;
        this.maxSectionPosition = maxSectionPosition;
        this.sectionCount = maxSectionPosition - minSectionPosition + 1;
        this.blocks = new char[this.sectionCount][];
        this.sections = new Section[this.sectionCount];
        this.sectionLocks = new Object[this.sectionCount];
        for (int i = 0; i < this.sectionCount; ++i) {
            this.sections[i] = CharBlocks.EMPTY;
            this.sectionLocks[i] = new Object();
        }
    }
    
    @Override
    public synchronized boolean trim(final boolean aggressive) {
        boolean result = true;
        for (int i = 0; i < this.sectionCount; ++i) {
            if (!this.sections[i].isFull() && this.blocks[i] != null) {
                this.blocks[i] = null;
            }
            else {
                result = false;
            }
        }
        return result;
    }
    
    @Override
    public boolean trim(final boolean aggressive, final int layer) {
        boolean result = true;
        synchronized (this.sectionLocks[layer]) {
            if (!this.sections[layer].isFull() && this.blocks[layer] != null) {
                this.blocks[layer] = null;
            }
            else {
                result = false;
            }
        }
        return result;
    }
    
    @Override
    public synchronized IChunkSet reset() {
        for (int i = 0; i < this.sectionCount; ++i) {
            this.sections[i] = CharBlocks.EMPTY;
        }
        return null;
    }
    
    public void reset(int layer) {
        layer -= this.minSectionPosition;
        synchronized (this.sectionLocks[layer]) {
            this.sections[layer] = CharBlocks.EMPTY;
        }
    }
    
    public char[] update(final int layer, final char[] data, final boolean aggressive) {
        if (data == null) {
            return new char[4096];
        }
        for (int i = 0; i < 4096; ++i) {
            data[i] = this.defaultOrdinal();
        }
        return data;
    }
    
    @Override
    public boolean hasSection(int layer) {
        layer -= this.minSectionPosition;
        return layer >= 0 && layer < this.sections.length && this.sections[layer].isFull();
    }
    
    @Override
    public char[] load(int layer) {
        layer -= this.minSectionPosition;
        synchronized (this.sectionLocks[layer]) {
            return this.sections[layer].get(this, layer);
        }
    }
    
    @Nullable
    @Override
    public char[] loadIfPresent(int layer) {
        if (layer < this.minSectionPosition || layer > this.maxSectionPosition) {
            return null;
        }
        layer -= this.minSectionPosition;
        return (char[])(this.sections[layer].isFull() ? this.blocks[layer] : null);
    }
    
    @Override
    public int getSectionCount() {
        return this.sectionCount;
    }
    
    @Override
    public int getMaxSectionPosition() {
        return this.maxSectionPosition;
    }
    
    @Override
    public int getMinSectionPosition() {
        return this.minSectionPosition;
    }
    
    @Override
    public BlockState getBlock(final int x, final int y, final int z) {
        return BlockTypesCache.states[this.get(x, y, z)];
    }
    
    public char get(final int x, final int y, final int z) {
        final int layer = y >> 4;
        final int index = (y & 0xF) << 8 | z << 4 | x;
        if (layer > this.maxSectionPosition || layer < this.minSectionPosition) {
            return this.defaultOrdinal();
        }
        return this.get(layer, index);
    }
    
    protected abstract char defaultOrdinal();
    
    public void set(final int x, final int y, final int z, final char value) {
        final int layer = y >> 4;
        final int index = (y & 0xF) << 8 | z << 4 | x;
        try {
            this.set(layer, index, value);
        }
        catch (final ArrayIndexOutOfBoundsException exception) {
            CharBlocks.LOGGER.error("Tried setting block at coordinates (" + x + "," + y + "," + z);
            assert Fawe.platform() != null;
            CharBlocks.LOGGER.error("Layer variable was = {}", (Object)layer, (Object)exception);
        }
    }
    
    public final char get(final int layer, final int index) {
        return this.sections[layer - this.minSectionPosition].get(this, layer, index);
    }
    
    public final void set(final int layer, final int index, final char value) throws ArrayIndexOutOfBoundsException {
        this.sections[layer - this.minSectionPosition].set(this, layer, index, value);
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
        FULL = new Section() {
            public char[] get(final CharBlocks blocks, final int layer) {
                return blocks.blocks[layer];
            }
            
            public char[] get(final CharBlocks blocks, final int layer, final boolean aggressive) {
                return blocks.blocks[layer];
            }
            
            @Override
            public boolean isFull() {
                return true;
            }
        };
        EMPTY = new Section() {
            public char[] get(final CharBlocks blocks, final int layer) {
                return this.get(blocks, layer, true);
            }
            
            public char[] get(final CharBlocks blocks, final int layer, final boolean aggressive) {
                synchronized (blocks.sectionLocks[layer]) {
                    if (blocks.sections[layer] == CharBlocks.FULL) {
                        return CharBlocks.FULL.get(blocks, layer);
                    }
                    char[] arr = blocks.blocks[layer];
                    if (arr == null) {
                        final char[][] blocks2 = blocks.blocks;
                        final char[] update = blocks.update(layer, null, aggressive);
                        blocks2[layer] = update;
                        arr = update;
                        if (arr == null) {
                            throw new IllegalStateException("Array cannot be null: " + blocks.getClass());
                        }
                    }
                    else {
                        blocks.blocks[layer] = blocks.update(layer, arr, aggressive);
                        if (blocks.blocks[layer] == null) {
                            throw new IllegalStateException("Array cannot be null (update): " + blocks.getClass());
                        }
                    }
                    if (blocks.blocks[layer] != null) {
                        blocks.sections[layer] = CharBlocks.FULL;
                    }
                    return arr;
                }
            }
            
            @Override
            public boolean isFull() {
                return false;
            }
        };
    }
    
    public abstract static class Section
    {
        abstract char[] get(final CharBlocks blocks, final int layer);
        
        abstract char[] get(final CharBlocks blocks, final int layer, final boolean aggressive);
        
        public abstract boolean isFull();
        
        public final char get(final CharBlocks blocks, final int layer, final int index) {
            final int normalized = layer - blocks.minSectionPosition;
            char[] section = this.get(blocks, normalized);
            if (section == null) {
                synchronized (blocks.sectionLocks[normalized]) {
                    blocks.reset(layer);
                    section = CharBlocks.EMPTY.get(blocks, normalized, false);
                }
            }
            return section[index];
        }
        
        public final synchronized void set(final CharBlocks blocks, int layer, final int index, final char value) {
            layer -= blocks.minSectionPosition;
            this.get(blocks, layer)[index] = value;
        }
    }
}
