// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.pool;

public interface PoolMBean
{
    long getActiveConnections();
    
    long getTotalConnections();
    
    long getIdleConnections();
    
    long getConnectionRequests();
}
