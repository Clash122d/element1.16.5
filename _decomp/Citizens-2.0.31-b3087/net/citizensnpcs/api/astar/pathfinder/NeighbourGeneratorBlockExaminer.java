// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.astar.pathfinder;

import java.util.List;

public interface NeighbourGeneratorBlockExaminer extends BlockExaminer
{
    List<PathPoint> getNeighbours(final BlockSource p0, final PathPoint p1);
}
