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

public interface StringPipelineBinaryCommands
{
    Response<String> set(final byte[] p0, final byte[] p1);
    
    Response<String> set(final byte[] p0, final byte[] p1, final SetParams p2);
    
    Response<byte[]> get(final byte[] p0);
    
    Response<byte[]> setGet(final byte[] p0, final byte[] p1, final SetParams p2);
    
    Response<byte[]> getDel(final byte[] p0);
    
    Response<byte[]> getEx(final byte[] p0, final GetExParams p1);
    
    Response<Boolean> setbit(final byte[] p0, final long p1, final boolean p2);
    
    Response<Boolean> getbit(final byte[] p0, final long p1);
    
    Response<Long> setrange(final byte[] p0, final long p1, final byte[] p2);
    
    Response<byte[]> getrange(final byte[] p0, final long p1, final long p2);
    
    Response<byte[]> getSet(final byte[] p0, final byte[] p1);
    
    Response<Long> setnx(final byte[] p0, final byte[] p1);
    
    Response<String> setex(final byte[] p0, final long p1, final byte[] p2);
    
    Response<String> psetex(final byte[] p0, final long p1, final byte[] p2);
    
    Response<List<byte[]>> mget(final byte[]... p0);
    
    Response<String> mset(final byte[]... p0);
    
    Response<Long> msetnx(final byte[]... p0);
    
    Response<Long> incr(final byte[] p0);
    
    Response<Long> incrBy(final byte[] p0, final long p1);
    
    Response<Double> incrByFloat(final byte[] p0, final double p1);
    
    Response<Long> decr(final byte[] p0);
    
    Response<Long> decrBy(final byte[] p0, final long p1);
    
    Response<Long> append(final byte[] p0, final byte[] p1);
    
    Response<byte[]> substr(final byte[] p0, final int p1, final int p2);
    
    Response<Long> strlen(final byte[] p0);
    
    Response<Long> bitcount(final byte[] p0);
    
    Response<Long> bitcount(final byte[] p0, final long p1, final long p2);
    
    Response<Long> bitcount(final byte[] p0, final long p1, final long p2, final BitCountOption p3);
    
    Response<Long> bitpos(final byte[] p0, final boolean p1);
    
    Response<Long> bitpos(final byte[] p0, final boolean p1, final BitPosParams p2);
    
    Response<List<Long>> bitfield(final byte[] p0, final byte[]... p1);
    
    Response<List<Long>> bitfieldReadonly(final byte[] p0, final byte[]... p1);
    
    Response<Long> bitop(final BitOP p0, final byte[] p1, final byte[]... p2);
    
    @Deprecated
    Response<LCSMatchResult> strAlgoLCSKeys(final byte[] p0, final byte[] p1, final StrAlgoLCSParams p2);
    
    Response<LCSMatchResult> lcs(final byte[] p0, final byte[] p1, final LCSParams p2);
}
