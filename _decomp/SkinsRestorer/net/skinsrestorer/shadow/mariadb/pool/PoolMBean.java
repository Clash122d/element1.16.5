// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.pool;

public interface PoolMBean
{
    long getActiveConnections();
    
    long getTotalConnections();
    
    long getIdleConnections();
    
    long getConnectionRequests();
}
