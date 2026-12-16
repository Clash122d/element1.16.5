// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.astar;

public interface AStarStorage
{
    void close(final AStarNode p0);
    
    AStarNode getBestNode();
    
    void open(final AStarNode p0);
    
    AStarNode removeBestNode();
    
    boolean shouldExamine(final AStarNode p0);
}
