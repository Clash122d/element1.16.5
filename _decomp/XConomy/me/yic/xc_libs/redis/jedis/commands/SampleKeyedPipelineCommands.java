// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.args.FlushMode;
import java.util.List;
import me.yic.xc_libs.redis.jedis.Response;

public interface SampleKeyedPipelineCommands
{
    Response<Long> waitReplicas(final String p0, final int p1, final long p2);
    
    Response<Object> eval(final String p0, final String p1);
    
    Response<Object> evalsha(final String p0, final String p1);
    
    Response<List<Boolean>> scriptExists(final String p0, final String... p1);
    
    Response<String> scriptLoad(final String p0, final String p1);
    
    Response<String> scriptFlush(final String p0);
    
    Response<String> scriptFlush(final String p0, final FlushMode p1);
    
    Response<String> scriptKill(final String p0);
}
