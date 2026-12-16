// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.params.LCSParams;
import me.yic.xc_libs.redis.jedis.resps.LCSMatchResult;
import me.yic.xc_libs.redis.jedis.params.StrAlgoLCSParams;
import me.yic.xc_libs.redis.jedis.args.BitOP;
import me.yic.xc_libs.redis.jedis.params.BitPosParams;
import me.yic.xc_libs.redis.jedis.args.BitCountOption;
import java.util.List;
import me.yic.xc_libs.redis.jedis.params.GetExParams;
import me.yic.xc_libs.redis.jedis.params.SetParams;
import me.yic.xc_libs.redis.jedis.Response;

public interface StringPipelineCommands
{
    Response<String> set(final String p0, final String p1);
    
    Response<String> set(final String p0, final String p1, final SetParams p2);
    
    Response<String> get(final String p0);
    
    Response<String> setGet(final String p0, final String p1, final SetParams p2);
    
    Response<String> getDel(final String p0);
    
    Response<String> getEx(final String p0, final GetExParams p1);
    
    Response<Boolean> setbit(final String p0, final long p1, final boolean p2);
    
    Response<Boolean> getbit(final String p0, final long p1);
    
    Response<Long> setrange(final String p0, final long p1, final String p2);
    
    Response<String> getrange(final String p0, final long p1, final long p2);
    
    Response<String> getSet(final String p0, final String p1);
    
    Response<Long> setnx(final String p0, final String p1);
    
    Response<String> setex(final String p0, final long p1, final String p2);
    
    Response<String> psetex(final String p0, final long p1, final String p2);
    
    Response<List<String>> mget(final String... p0);
    
    Response<String> mset(final String... p0);
    
    Response<Long> msetnx(final String... p0);
    
    Response<Long> incr(final String p0);
    
    Response<Long> incrBy(final String p0, final long p1);
    
    Response<Double> incrByFloat(final String p0, final double p1);
    
    Response<Long> decr(final String p0);
    
    Response<Long> decrBy(final String p0, final long p1);
    
    Response<Long> append(final String p0, final String p1);
    
    Response<String> substr(final String p0, final int p1, final int p2);
    
    Response<Long> strlen(final String p0);
    
    Response<Long> bitcount(final String p0);
    
    Response<Long> bitcount(final String p0, final long p1, final long p2);
    
    Response<Long> bitcount(final String p0, final long p1, final long p2, final BitCountOption p3);
    
    Response<Long> bitpos(final String p0, final boolean p1);
    
    Response<Long> bitpos(final String p0, final boolean p1, final BitPosParams p2);
    
    Response<List<Long>> bitfield(final String p0, final String... p1);
    
    Response<List<Long>> bitfieldReadonly(final String p0, final String... p1);
    
    Response<Long> bitop(final BitOP p0, final String p1, final String... p2);
    
    @Deprecated
    Response<LCSMatchResult> strAlgoLCSKeys(final String p0, final String p1, final StrAlgoLCSParams p2);
    
    Response<LCSMatchResult> lcs(final String p0, final String p1, final LCSParams p2);
}
