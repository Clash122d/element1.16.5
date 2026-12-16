// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.region;

import org.bukkit.World;
import ru.elementcraft.elementarenaregen.blocks.BlockPosition;
import org.bukkit.Location;

public interface Cuboid
{
    boolean isInside(final Location loc);
    
    BlockPosition getMin();
    
    BlockPosition getMax();
    
    World getWorld();
}
