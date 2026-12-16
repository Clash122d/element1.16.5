// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.cluster.ClusterSlotRange;
import java.util.List;
import java.util.Map;

public interface RedisClusterNode extends RedisNode, RedisClusterNodeAsync
{
    Map<String, String> clusterInfo();
    
    String clusterId();
    
    void clusterAddSlots(final int... p0);
    
    void clusterReplicate(final String p0);
    
    void clusterForget(final String p0);
    
    void clusterDeleteSlots(final int... p0);
    
    long clusterCountKeysInSlot(final int p0);
    
    List<String> clusterGetKeysInSlot(final int p0, final int p1);
    
    void clusterSetSlot(final int p0, final SetSlotCommand p1);
    
    void clusterSetSlot(final int p0, final SetSlotCommand p1, final String p2);
    
    void clusterMeet(final String p0);
    
    long clusterCountFailureReports(final String p0);
    
    void clusterFlushSlots();
    
    Map<ClusterSlotRange, Set<String>> clusterSlots();
}
