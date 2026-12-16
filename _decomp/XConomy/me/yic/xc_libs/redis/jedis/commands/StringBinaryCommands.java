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

public interface StringBinaryCommands
{
    String set(final byte[] p0, final byte[] p1);
    
    String set(final byte[] p0, final byte[] p1, final SetParams p2);
    
    byte[] get(final byte[] p0);
    
    byte[] setGet(final byte[] p0, final byte[] p1, final SetParams p2);
    
    byte[] getDel(final byte[] p0);
    
    byte[] getEx(final byte[] p0, final GetExParams p1);
    
    boolean setbit(final byte[] p0, final long p1, final boolean p2);
    
    boolean getbit(final byte[] p0, final long p1);
    
    long setrange(final byte[] p0, final long p1, final byte[] p2);
    
    byte[] getrange(final byte[] p0, final long p1, final long p2);
    
    byte[] getSet(final byte[] p0, final byte[] p1);
    
    long setnx(final byte[] p0, final byte[] p1);
    
    String setex(final byte[] p0, final long p1, final byte[] p2);
    
    String psetex(final byte[] p0, final long p1, final byte[] p2);
    
    List<byte[]> mget(final byte[]... p0);
    
    String mset(final byte[]... p0);
    
    long msetnx(final byte[]... p0);
    
    long incr(final byte[] p0);
    
    long incrBy(final byte[] p0, final long p1);
    
    double incrByFloat(final byte[] p0, final double p1);
    
    long decr(final byte[] p0);
    
    long decrBy(final byte[] p0, final long p1);
    
    long append(final byte[] p0, final byte[] p1);
    
    byte[] substr(final byte[] p0, final int p1, final int p2);
    
    long strlen(final byte[] p0);
    
    long bitcount(final byte[] p0);
    
    long bitcount(final byte[] p0, final long p1, final long p2);
    
    long bitcount(final byte[] p0, final long p1, final long p2, final BitCountOption p3);
    
    long bitpos(final byte[] p0, final boolean p1);
    
    long bitpos(final byte[] p0, final boolean p1, final BitPosParams p2);
    
    List<Long> bitfield(final byte[] p0, final byte[]... p1);
    
    List<Long> bitfieldReadonly(final byte[] p0, final byte[]... p1);
    
    long bitop(final BitOP p0, final byte[] p1, final byte[]... p2);
    
    @Deprecated
    LCSMatchResult strAlgoLCSKeys(final byte[] p0, final byte[] p1, final StrAlgoLCSParams p2);
    
    LCSMatchResult lcs(final byte[] p0, final byte[] p1, final LCSParams p2);
}
