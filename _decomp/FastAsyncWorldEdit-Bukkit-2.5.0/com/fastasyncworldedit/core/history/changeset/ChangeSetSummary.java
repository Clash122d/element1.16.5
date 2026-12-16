// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.history.changeset;

import java.util.HashMap;
import java.util.Iterator;
import java.util.ArrayList;
import com.sk89q.worldedit.util.Countable;
import java.util.List;
import com.sk89q.worldedit.world.block.BlockState;
import java.util.Map;

public interface ChangeSetSummary
{
    Map<BlockState, Integer> getBlocks();
    
    int getSize();
    
    default List<Countable<BlockState>> getBlockDistributionWithData() {
        final ArrayList<Countable<BlockState>> list = new ArrayList<Countable<BlockState>>();
        for (final Map.Entry<BlockState, Integer> entry : this.getBlocks().entrySet()) {
            list.add(new Countable<BlockState>(entry.getKey(), entry.getValue()));
        }
        return list;
    }
    
    default Map<BlockState, Double> getPercents() {
        final Map<BlockState, Integer> map = this.getBlocks();
        final int count = this.getSize();
        final Map<BlockState, Double> newMap = new HashMap<BlockState, Double>();
        for (final Map.Entry<BlockState, Integer> entry : map.entrySet()) {
            final BlockState id = entry.getKey();
            final int changes = entry.getValue();
            final double percent = changes * 1000L / count / 10.0;
            newMap.put(id, percent);
        }
        return newMap;
    }
}
