// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions;

import com.sk89q.worldedit.math.BlockVector2;

public interface FlatRegion extends Region
{
    int getMinimumY();
    
    int getMaximumY();
    
    Iterable<BlockVector2> asFlatRegion();
}
