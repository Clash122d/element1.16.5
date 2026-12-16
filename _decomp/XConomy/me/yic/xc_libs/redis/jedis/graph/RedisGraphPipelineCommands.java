// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.graph;

import java.util.List;
import java.util.Map;
import me.yic.xc_libs.redis.jedis.Response;

public interface RedisGraphPipelineCommands
{
    Response<ResultSet> graphQuery(final String p0, final String p1);
    
    Response<ResultSet> graphReadonlyQuery(final String p0, final String p1);
    
    Response<ResultSet> graphQuery(final String p0, final String p1, final long p2);
    
    Response<ResultSet> graphReadonlyQuery(final String p0, final String p1, final long p2);
    
    Response<ResultSet> graphQuery(final String p0, final String p1, final Map<String, Object> p2);
    
    Response<ResultSet> graphReadonlyQuery(final String p0, final String p1, final Map<String, Object> p2);
    
    Response<ResultSet> graphQuery(final String p0, final String p1, final Map<String, Object> p2, final long p3);
    
    Response<ResultSet> graphReadonlyQuery(final String p0, final String p1, final Map<String, Object> p2, final long p3);
    
    Response<String> graphDelete(final String p0);
    
    Response<List<String>> graphProfile(final String p0, final String p1);
}
