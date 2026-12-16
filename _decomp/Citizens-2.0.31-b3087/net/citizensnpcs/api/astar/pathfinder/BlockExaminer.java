// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.astar.pathfinder;

public interface BlockExaminer
{
    float getCost(final BlockSource p0, final PathPoint p1);
    
    PassableState isPassable(final BlockSource p0, final PathPoint p1);
    
    public enum PassableState
    {
        IGNORE, 
        PASSABLE, 
        UNPASSABLE;
        
        public static PassableState fromBoolean(final boolean b) {
            return b ? PassableState.PASSABLE : PassableState.UNPASSABLE;
        }
    }
}
