// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import java.util.Map;
import java.util.List;

public interface SentinelCommands
{
    String sentinelMyId();
    
    List<Map<String, String>> sentinelMasters();
    
    Map<String, String> sentinelMaster(final String p0);
    
    List<Map<String, String>> sentinelSentinels(final String p0);
    
    List<String> sentinelGetMasterAddrByName(final String p0);
    
    Long sentinelReset(final String p0);
    
    @Deprecated
    List<Map<String, String>> sentinelSlaves(final String p0);
    
    List<Map<String, String>> sentinelReplicas(final String p0);
    
    String sentinelFailover(final String p0);
    
    String sentinelMonitor(final String p0, final String p1, final int p2, final int p3);
    
    String sentinelRemove(final String p0);
    
    String sentinelSet(final String p0, final Map<String, String> p1);
}
