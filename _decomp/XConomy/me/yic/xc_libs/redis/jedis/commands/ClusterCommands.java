// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import java.util.Map;
import me.yic.xc_libs.redis.jedis.args.ClusterResetType;
import me.yic.xc_libs.redis.jedis.args.ClusterFailoverOption;
import java.util.List;

public interface ClusterCommands
{
    String asking();
    
    String readonly();
    
    String readwrite();
    
    String clusterNodes();
    
    String clusterMeet(final String p0, final int p1);
    
    String clusterAddSlots(final int... p0);
    
    String clusterDelSlots(final int... p0);
    
    String clusterInfo();
    
    List<String> clusterGetKeysInSlot(final int p0, final int p1);
    
    List<byte[]> clusterGetKeysInSlotBinary(final int p0, final int p1);
    
    String clusterSetSlotNode(final int p0, final String p1);
    
    String clusterSetSlotMigrating(final int p0, final String p1);
    
    String clusterSetSlotImporting(final int p0, final String p1);
    
    String clusterSetSlotStable(final int p0);
    
    String clusterForget(final String p0);
    
    String clusterFlushSlots();
    
    long clusterKeySlot(final String p0);
    
    long clusterCountFailureReports(final String p0);
    
    long clusterCountKeysInSlot(final int p0);
    
    String clusterSaveConfig();
    
    String clusterSetConfigEpoch(final long p0);
    
    String clusterBumpEpoch();
    
    String clusterReplicate(final String p0);
    
    @Deprecated
    List<String> clusterSlaves(final String p0);
    
    List<String> clusterReplicas(final String p0);
    
    String clusterFailover();
    
    String clusterFailover(final ClusterFailoverOption p0);
    
    List<Object> clusterSlots();
    
    String clusterReset();
    
    String clusterReset(final ClusterResetType p0);
    
    String clusterMyId();
    
    List<Map<String, Object>> clusterLinks();
    
    String clusterAddSlotsRange(final int... p0);
    
    String clusterDelSlotsRange(final int... p0);
}
