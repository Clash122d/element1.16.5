// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import java.util.Map;
import java.util.List;

public interface ControlCommands extends AccessControlLogCommands, ClientCommands
{
    List<Object> role();
    
    Long objectRefcount(final String p0);
    
    String objectEncoding(final String p0);
    
    Long objectIdletime(final String p0);
    
    List<String> objectHelp();
    
    Long objectFreq(final String p0);
    
    String memoryDoctor();
    
    Long memoryUsage(final String p0);
    
    Long memoryUsage(final String p0, final int p1);
    
    String memoryPurge();
    
    Map<String, Object> memoryStats();
}
