// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.astar.pathfinder;

import net.citizensnpcs.api.astar.AStarNode;
import org.bukkit.Material;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import net.citizensnpcs.api.astar.AStarGoal;

public class VectorGoal implements AStarGoal<VectorNode>
{
    private final Vector goal;
    private final float leeway;
    
    public VectorGoal(Location dest, final float range) {
        if (!MinecraftBlockExaminer.canStandIn(dest.getBlock().getType())) {
            dest = MinecraftBlockExaminer.findValidLocationAbove(dest, 2);
        }
        this.leeway = range;
        this.goal = dest.toVector();
        this.goal.setX(this.goal.getBlockX()).setY(this.goal.getBlockY()).setZ(this.goal.getBlockZ());
    }
    
    @Override
    public float g(final VectorNode from, final VectorNode to) {
        return from.distance(to);
    }
    
    public Vector getGoalVector() {
        return this.goal.clone();
    }
    
    @Override
    public float getInitialCost(final VectorNode node) {
        return (float)node.getVector().distance(this.goal);
    }
    
    @Override
    public float h(final VectorNode from) {
        return from.heuristicDistance(this.goal);
    }
    
    @Override
    public boolean isFinished(final VectorNode node) {
        final double distance = node.location.distance(this.goal);
        return this.goal.equals((Object)node.location) || distance <= this.leeway;
    }
}
