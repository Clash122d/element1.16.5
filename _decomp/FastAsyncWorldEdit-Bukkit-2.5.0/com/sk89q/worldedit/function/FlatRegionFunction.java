// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.BlockVector2;

public interface FlatRegionFunction
{
    boolean apply(final BlockVector2 position) throws WorldEditException;
}
