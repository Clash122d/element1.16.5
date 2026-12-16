// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import java.net.InetSocketAddress;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Time;
import java.util.Map;

@Deprecated
public interface Node extends NodeAsync
{
    Map<String, String> info(final InfoSection p0);
    
    Time time();
    
    NodeType getType();
    
    InetSocketAddress getAddr();
    
    boolean ping();
    
    boolean ping(final long p0, final TimeUnit p1);
    
    public enum InfoSection
    {
        ALL, 
        DEFAULT, 
        SERVER, 
        CLIENTS, 
        MEMORY, 
        PERSISTENCE, 
        STATS, 
        REPLICATION, 
        CPU, 
        COMMANDSTATS, 
        CLUSTER, 
        KEYSPACE;
    }
}
