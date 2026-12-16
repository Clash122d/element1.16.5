// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.astar.pathfinder;

import org.bukkit.block.Block;
import net.citizensnpcs.api.npc.NPC;
import java.util.List;
import org.bukkit.util.Vector;

public interface PathPoint
{
    void addCallback(final PathCallback p0);
    
    PathPoint createAtOffset(final Vector p0);
    
    Vector getGoal();
    
    PathPoint getParentPoint();
    
    List<Vector> getPathVectors();
    
    Vector getVector();
    
    void setPathVectors(final List<Vector> p0);
    
    void setVector(final Vector p0);
    
    public interface PathCallback
    {
        default void onReached(final NPC npc, final Block point) {
        }
        
        void run(final NPC p0, final Block p1, final List<Block> p2, final int p3);
    }
}
