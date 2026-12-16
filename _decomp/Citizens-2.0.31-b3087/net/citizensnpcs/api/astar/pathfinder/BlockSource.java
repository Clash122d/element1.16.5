// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.astar.pathfinder;

import org.bukkit.World;
import org.bukkit.Material;
import net.citizensnpcs.api.util.BoundingBox;
import org.bukkit.util.Vector;
import org.bukkit.block.Block;

public abstract class BlockSource
{
    public Block getBlockAt(final int x, final int y, final int z) {
        return this.getWorld().getBlockAt(x, y, z);
    }
    
    public Block getBlockAt(final Vector position) {
        return this.getWorld().getBlockAt(position.getBlockX(), position.getBlockY(), position.getBlockZ());
    }
    
    public abstract BoundingBox getCollisionBox(final int p0, final int p1, final int p2);
    
    public BoundingBox getCollisionBox(final Vector pos) {
        return this.getCollisionBox(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ());
    }
    
    public abstract Material getMaterialAt(final int p0, final int p1, final int p2);
    
    public Material getMaterialAt(final Vector pos) {
        return this.getMaterialAt(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ());
    }
    
    public abstract World getWorld();
}
