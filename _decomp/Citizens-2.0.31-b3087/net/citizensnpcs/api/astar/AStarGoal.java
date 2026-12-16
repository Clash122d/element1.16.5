// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.astar;

public interface AStarGoal<T extends AStarNode>
{
    float g(final T p0, final T p1);
    
    float getInitialCost(final T p0);
    
    float h(final T p0);
    
    boolean isFinished(final T p0);
}
