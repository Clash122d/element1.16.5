// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode;

import java.time.Instant;
import java.util.concurrent.TimeUnit;
import java.net.InetSocketAddress;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Time;
import java.util.Map;

public interface RedisNode
{
    Map<String, String> getMemoryStatistics();
    
    Time time();
    
    InetSocketAddress getAddr();
    
    boolean ping();
    
    boolean ping(final long p0, final TimeUnit p1);
    
    Map<String, String> info(final InfoSection p0);
    
    Map<String, String> getConfig(final String p0);
    
    void setConfig(final String p0, final String p1);
    
    void bgSave();
    
    void scheduleBgSave();
    
    void save();
    
    Instant getLastSaveTime();
    
    void bgRewriteAOF();
    
    long size();
    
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
