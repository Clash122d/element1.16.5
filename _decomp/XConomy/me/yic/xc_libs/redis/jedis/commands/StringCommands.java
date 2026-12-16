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

public interface StringCommands
{
    String set(final String p0, final String p1);
    
    String set(final String p0, final String p1, final SetParams p2);
    
    String get(final String p0);
    
    String setGet(final String p0, final String p1, final SetParams p2);
    
    String getDel(final String p0);
    
    String getEx(final String p0, final GetExParams p1);
    
    boolean setbit(final String p0, final long p1, final boolean p2);
    
    boolean getbit(final String p0, final long p1);
    
    long setrange(final String p0, final long p1, final String p2);
    
    String getrange(final String p0, final long p1, final long p2);
    
    String getSet(final String p0, final String p1);
    
    long setnx(final String p0, final String p1);
    
    String setex(final String p0, final long p1, final String p2);
    
    String psetex(final String p0, final long p1, final String p2);
    
    List<String> mget(final String... p0);
    
    String mset(final String... p0);
    
    long msetnx(final String... p0);
    
    long incr(final String p0);
    
    long incrBy(final String p0, final long p1);
    
    double incrByFloat(final String p0, final double p1);
    
    long decr(final String p0);
    
    long decrBy(final String p0, final long p1);
    
    long append(final String p0, final String p1);
    
    String substr(final String p0, final int p1, final int p2);
    
    long strlen(final String p0);
    
    long bitcount(final String p0);
    
    long bitcount(final String p0, final long p1, final long p2);
    
    long bitcount(final String p0, final long p1, final long p2, final BitCountOption p3);
    
    long bitpos(final String p0, final boolean p1);
    
    long bitpos(final String p0, final boolean p1, final BitPosParams p2);
    
    List<Long> bitfield(final String p0, final String... p1);
    
    List<Long> bitfieldReadonly(final String p0, final String... p1);
    
    long bitop(final BitOP p0, final String p1, final String... p2);
    
    @Deprecated
    LCSMatchResult strAlgoLCSKeys(final String p0, final String p1, final StrAlgoLCSParams p2);
    
    LCSMatchResult lcs(final String p0, final String p1, final LCSParams p2);
}
