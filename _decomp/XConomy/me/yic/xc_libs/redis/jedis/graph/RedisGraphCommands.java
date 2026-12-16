// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.graph;

import java.util.List;
import java.util.Map;

public interface RedisGraphCommands
{
    ResultSet graphQuery(final String p0, final String p1);
    
    ResultSet graphReadonlyQuery(final String p0, final String p1);
    
    ResultSet graphQuery(final String p0, final String p1, final long p2);
    
    ResultSet graphReadonlyQuery(final String p0, final String p1, final long p2);
    
    ResultSet graphQuery(final String p0, final String p1, final Map<String, Object> p2);
    
    ResultSet graphReadonlyQuery(final String p0, final String p1, final Map<String, Object> p2);
    
    ResultSet graphQuery(final String p0, final String p1, final Map<String, Object> p2, final long p3);
    
    ResultSet graphReadonlyQuery(final String p0, final String p1, final Map<String, Object> p2, final long p3);
    
    String graphDelete(final String p0);
    
    List<String> graphList();
    
    List<String> graphProfile(final String p0, final String p1);
    
    List<String> graphExplain(final String p0, final String p1);
    
    List<List<String>> graphSlowlog(final String p0);
    
    String graphConfigSet(final String p0, final Object p1);
    
    Map<String, Object> graphConfigGet(final String p0);
}
