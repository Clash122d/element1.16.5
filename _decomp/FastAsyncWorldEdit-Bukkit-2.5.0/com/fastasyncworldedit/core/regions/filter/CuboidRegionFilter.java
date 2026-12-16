// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.regions.filter;

import com.sk89q.worldedit.math.BlockVector2;
import com.fastasyncworldedit.core.util.collection.LongHashSet;

public abstract class CuboidRegionFilter implements RegionFilter
{
    private final LongHashSet occupiedRegions;
    private final LongHashSet unoccupiedChunks;
    
    public CuboidRegionFilter() {
        this.occupiedRegions = new LongHashSet();
        this.unoccupiedChunks = new LongHashSet();
    }
    
    public abstract void calculateRegions();
    
    public void add(final BlockVector2 pos1, final BlockVector2 pos2) {
        final int ccx1 = pos1.getBlockX() >> 9;
        final int ccz1 = pos1.getBlockZ() >> 9;
        final int ccx2 = pos2.getBlockX() >> 9;
        final int ccz2 = pos2.getBlockZ() >> 9;
        for (int x = ccx1; x <= ccx2; ++x) {
            for (int z = ccz1; z <= ccz2; ++z) {
                if (!this.occupiedRegions.containsKey(x, z)) {
                    this.occupiedRegions.add(x, z);
                    final int bcx = x << 5;
                    final int bcz = z << 5;
                    final int tcx = bcx + 32;
                    for (int tcz = bcz + 32, cz = bcz; cz < tcz; ++cz) {
                        for (int cx = bcx; cx < tcx; ++cx) {
                            this.unoccupiedChunks.add(cx, cz);
                        }
                    }
                }
            }
        }
        final int cx2 = pos1.getBlockX() >> 4;
        final int cz2 = pos1.getBlockZ() >> 4;
        final int cx3 = pos2.getBlockX() >> 4;
        for (int cz3 = pos2.getBlockZ() >> 4, chunkZ = cz2; chunkZ <= cz3; ++chunkZ) {
            for (int chunkX = cx2; chunkX <= cx3; ++chunkX) {
                this.unoccupiedChunks.remove(chunkX, chunkZ);
            }
        }
    }
    
    public void clear() {
        this.occupiedRegions.popAll();
        this.unoccupiedChunks.popAll();
    }
    
    @Override
    public boolean containsRegion(final int mcaX, final int mcaZ) {
        return this.occupiedRegions.containsKey(mcaX, mcaZ);
    }
    
    @Override
    public boolean containsChunk(final int chunkX, final int chunkZ) {
        final int mcaX = chunkX >> 5;
        final int mcaZ = chunkZ >> 5;
        return this.occupiedRegions.containsKey(mcaX, mcaZ) && !this.unoccupiedChunks.containsKey(chunkX, chunkZ);
    }
}
