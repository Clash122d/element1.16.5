// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.graph;

public interface Statistics
{
    int nodesCreated();
    
    int nodesDeleted();
    
    int indicesCreated();
    
    int indicesDeleted();
    
    int labelsAdded();
    
    int relationshipsDeleted();
    
    int relationshipsCreated();
    
    int propertiesSet();
    
    boolean cachedExecution();
    
    String queryIntervalExecutionTime();
}
