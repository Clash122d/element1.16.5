// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math;

import java.util.Comparator;

public class RegionOptimizedChunkComparator
{
    private static final Comparator<BlockVector2> CHUNK_COMPARATOR;
    public static final Comparator<BlockVector3> INSTANCE;
    
    private RegionOptimizedChunkComparator() {
    }
    
    static {
        CHUNK_COMPARATOR = Comparator.comparing(chunkPos -> chunkPos.shr(5), (Comparator<? super Object>)BlockVector2.COMPARING_GRID_ARRANGEMENT).thenComparing(BlockVector2.COMPARING_GRID_ARRANGEMENT);
        INSTANCE = Comparator.comparing(blockPos -> blockPos.toBlockVector2().shr(4), (Comparator<? super Object>)RegionOptimizedChunkComparator.CHUNK_COMPARATOR);
    }
}
