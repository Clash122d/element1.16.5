// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.cluster.ClusterSlotRange;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;

public interface RedisClusterNodeAsync extends RedisNodeAsync
{
    RFuture<Map<String, String>> clusterInfoAsync();
    
    RFuture<String> clusterIdAsync();
    
    RFuture<Void> clusterAddSlotsAsync(final int... p0);
    
    RFuture<Void> clusterReplicateAsync(final String p0);
    
    RFuture<Void> clusterForgetAsync(final String p0);
    
    RFuture<Void> clusterDeleteSlotsAsync(final int... p0);
    
    RFuture<Long> clusterCountKeysInSlotAsync(final int p0);
    
    RFuture<List<String>> clusterGetKeysInSlotAsync(final int p0, final int p1);
    
    RFuture<Void> clusterSetSlotAsync(final int p0, final SetSlotCommand p1);
    
    RFuture<Void> clusterSetSlotAsync(final int p0, final SetSlotCommand p1, final String p2);
    
    RFuture<Void> clusterMeetAsync(final String p0);
    
    RFuture<Long> clusterCountFailureReportsAsync(final String p0);
    
    RFuture<Void> clusterFlushSlotsAsync();
    
    RFuture<Map<ClusterSlotRange, Set<String>>> clusterSlotsAsync();
}
