// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math;

import java.util.Comparator;

public class RegionOptimizedComparator
{
    public static final Comparator<BlockVector3> INSTANCE;
    
    private RegionOptimizedComparator() {
    }
    
    static {
        INSTANCE = RegionOptimizedChunkComparator.INSTANCE.thenComparing(BlockVector3.sortByCoordsYzx());
    }
}
