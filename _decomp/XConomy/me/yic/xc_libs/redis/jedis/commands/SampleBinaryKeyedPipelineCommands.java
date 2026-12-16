// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.args.FlushMode;
import java.util.List;
import me.yic.xc_libs.redis.jedis.Response;

public interface SampleBinaryKeyedPipelineCommands
{
    Response<Long> waitReplicas(final byte[] p0, final int p1, final long p2);
    
    Response<Object> eval(final byte[] p0, final byte[] p1);
    
    Response<Object> evalsha(final byte[] p0, final byte[] p1);
    
    Response<List<Boolean>> scriptExists(final byte[] p0, final byte[]... p1);
    
    Response<byte[]> scriptLoad(final byte[] p0, final byte[] p1);
    
    Response<String> scriptFlush(final byte[] p0);
    
    Response<String> scriptFlush(final byte[] p0, final FlushMode p1);
    
    Response<String> scriptKill(final byte[] p0);
}
