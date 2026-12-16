// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue.implementation.blocks;

import com.fastasyncworldedit.core.queue.IBlocks;
import com.fastasyncworldedit.core.queue.IChunkSet;
import java.util.Arrays;
import com.sk89q.worldedit.world.block.BlockState;
import com.fastasyncworldedit.core.queue.ITileInput;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.fastasyncworldedit.core.queue.IChunkGet;

public abstract class CharGetBlocks extends CharBlocks implements IChunkGet
{
    public CharGetBlocks(final int minSectionPosition, final int maxSectionPosition) {
        super(minSectionPosition, maxSectionPosition);
    }
    
    @Override
    public BaseBlock getFullBlock(final int x, final int y, final int z) {
        final BlockState state = BlockTypesCache.states[this.get(x, y, z)];
        return state.toBaseBlock(this, x, y, z);
    }
    
    @Override
    public synchronized boolean trim(final boolean aggressive) {
        for (int i = 0; i < this.sectionCount; ++i) {
            this.sections[i] = CharGetBlocks.EMPTY;
            this.blocks[i] = null;
        }
        return true;
    }
    
    @Override
    public char[] update(final int layer, char[] data, final boolean aggressive) {
        if (data == null) {
            data = new char[4096];
        }
        Arrays.fill(data, '\u0001');
        return data;
    }
    
    @Override
    protected char defaultOrdinal() {
        return '\u0001';
    }
    
    @Override
    public synchronized boolean trim(final boolean aggressive, int layer) {
        layer -= this.minSectionPosition;
        this.sections[layer] = CharGetBlocks.EMPTY;
        this.blocks[layer] = null;
        return true;
    }
    
    @Override
    public IChunkSet reset() {
        super.reset();
        return null;
    }
}
