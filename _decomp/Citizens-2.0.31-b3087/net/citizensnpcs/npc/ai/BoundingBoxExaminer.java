// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc.ai;

import net.citizensnpcs.api.util.BoundingBox;
import org.bukkit.Material;
import org.bukkit.util.Vector;
import net.citizensnpcs.api.astar.pathfinder.MinecraftBlockExaminer;
import org.bukkit.block.Block;
import net.citizensnpcs.api.astar.pathfinder.PathPoint;
import net.citizensnpcs.api.astar.pathfinder.BlockSource;
import net.citizensnpcs.util.NMS;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.astar.pathfinder.BlockExaminer;

public class BoundingBoxExaminer implements BlockExaminer
{
    private double height;
    private double width;
    
    public BoundingBoxExaminer(final Entity entity) {
        if (entity != null) {
            this.height = NMS.getHeight(entity);
            this.width = NMS.getWidth(entity);
        }
    }
    
    @Override
    public float getCost(final BlockSource source, final PathPoint point) {
        return 0.0f;
    }
    
    @Override
    public PassableState isPassable(final BlockSource source, final PathPoint point) {
        final Vector pos = point.getVector();
        final Block up = source.getBlockAt(pos.getBlockX(), pos.getBlockY() + 2, pos.getBlockZ());
        final Material down = source.getMaterialAt(pos.getBlockX(), pos.getBlockY() - 1, pos.getBlockZ());
        if (!MinecraftBlockExaminer.canStandIn(up) && MinecraftBlockExaminer.canStandOn(down)) {
            final BoundingBox above = source.getCollisionBox(pos.getBlockX(), pos.getBlockY() + 2, pos.getBlockZ());
            final BoundingBox below = source.getCollisionBox(pos.getBlockX(), pos.getBlockY() - 1, pos.getBlockZ());
            if (above == null || below == null) {
                return PassableState.IGNORE;
            }
            final float height = (float)(above.minY - below.maxY);
            if (height < this.height) {
                return PassableState.UNPASSABLE;
            }
        }
        return PassableState.IGNORE;
    }
}
