// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.block;

import java.util.Collections;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.util.Countable;
import java.util.List;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.RegionFunction;

public class BlockDistributionCounter implements RegionFunction
{
    private final Extent extent;
    private final boolean separateStates;
    private final List<Countable<BlockState>> distribution;
    private final Map<BlockState, Countable<BlockState>> map;
    
    public BlockDistributionCounter(final Extent extent, final boolean separateStates) {
        this.distribution = new ArrayList<Countable<BlockState>>();
        this.map = new HashMap<BlockState, Countable<BlockState>>();
        this.extent = extent;
        this.separateStates = separateStates;
    }
    
    @Override
    public boolean apply(final BlockVector3 position) throws WorldEditException {
        BlockState blk = this.extent.getBlock(position);
        if (!this.separateStates) {
            blk = blk.getBlockType().getDefaultState();
        }
        if (this.map.containsKey(blk)) {
            this.map.get(blk).increment();
        }
        else {
            final Countable<BlockState> c = new Countable<BlockState>(blk, 1);
            this.map.put(blk, c);
            this.distribution.add(c);
        }
        return true;
    }
    
    public List<Countable<BlockState>> getDistribution() {
        Collections.sort(this.distribution);
        Collections.reverse(this.distribution);
        return this.distribution;
    }
}
