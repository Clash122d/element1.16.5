// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.history.changeset;

import java.util.HashMap;
import com.sk89q.worldedit.world.block.BlockState;
import java.util.Map;
import com.sk89q.worldedit.world.block.BlockTypesCache;

public class SimpleChangeSetSummary implements ChangeSetSummary
{
    public int[] blocks;
    public int minX;
    public int minZ;
    public int maxX;
    public int maxZ;
    
    public SimpleChangeSetSummary() {
        this.blocks = new int[BlockTypesCache.states.length];
        this.minX = Integer.MAX_VALUE;
        this.minZ = Integer.MAX_VALUE;
        this.maxX = Integer.MIN_VALUE;
        this.maxZ = Integer.MIN_VALUE;
    }
    
    public SimpleChangeSetSummary(final int x, final int z) {
        this.blocks = new int[BlockTypesCache.states.length];
        this.minX = x;
        this.maxX = x;
        this.minZ = z;
        this.maxZ = z;
    }
    
    public void add(final int x, final int z, final int id) {
        final int[] blocks = this.blocks;
        ++blocks[id];
        if (x < this.minX) {
            this.minX = x;
        }
        else if (x > this.maxX) {
            this.maxX = x;
        }
        if (z < this.minZ) {
            this.minZ = z;
        }
        else if (z > this.maxZ) {
            this.maxZ = z;
        }
    }
    
    @Override
    public Map<BlockState, Integer> getBlocks() {
        final HashMap<BlockState, Integer> map = new HashMap<BlockState, Integer>();
        for (int i = 0; i < this.blocks.length; ++i) {
            if (this.blocks[i] != 0) {
                final BlockState state = BlockTypesCache.states[i];
                map.put(state, this.blocks[i]);
            }
        }
        return map;
    }
    
    @Override
    public int getSize() {
        int count = 0;
        for (final int block : this.blocks) {
            count += block;
        }
        return count;
    }
}
