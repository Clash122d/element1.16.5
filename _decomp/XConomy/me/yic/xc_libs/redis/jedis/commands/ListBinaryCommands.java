// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.util.KeyValue;
import me.yic.xc_libs.redis.jedis.args.ListDirection;
import me.yic.xc_libs.redis.jedis.args.ListPosition;
import me.yic.xc_libs.redis.jedis.params.LPosParams;
import java.util.List;

public interface ListBinaryCommands
{
    long rpush(final byte[] p0, final byte[]... p1);
    
    long lpush(final byte[] p0, final byte[]... p1);
    
    long llen(final byte[] p0);
    
    List<byte[]> lrange(final byte[] p0, final long p1, final long p2);
    
    String ltrim(final byte[] p0, final long p1, final long p2);
    
    byte[] lindex(final byte[] p0, final long p1);
    
    String lset(final byte[] p0, final long p1, final byte[] p2);
    
    long lrem(final byte[] p0, final long p1, final byte[] p2);
    
    byte[] lpop(final byte[] p0);
    
    List<byte[]> lpop(final byte[] p0, final int p1);
    
    Long lpos(final byte[] p0, final byte[] p1);
    
    Long lpos(final byte[] p0, final byte[] p1, final LPosParams p2);
    
    List<Long> lpos(final byte[] p0, final byte[] p1, final LPosParams p2, final long p3);
    
    byte[] rpop(final byte[] p0);
    
    List<byte[]> rpop(final byte[] p0, final int p1);
    
    long linsert(final byte[] p0, final ListPosition p1, final byte[] p2, final byte[] p3);
    
    long lpushx(final byte[] p0, final byte[]... p1);
    
    long rpushx(final byte[] p0, final byte[]... p1);
    
    List<byte[]> blpop(final int p0, final byte[]... p1);
    
    List<byte[]> blpop(final double p0, final byte[]... p1);
    
    List<byte[]> brpop(final int p0, final byte[]... p1);
    
    List<byte[]> brpop(final double p0, final byte[]... p1);
    
    byte[] rpoplpush(final byte[] p0, final byte[] p1);
    
    byte[] brpoplpush(final byte[] p0, final byte[] p1, final int p2);
    
    byte[] lmove(final byte[] p0, final byte[] p1, final ListDirection p2, final ListDirection p3);
    
    byte[] blmove(final byte[] p0, final byte[] p1, final ListDirection p2, final ListDirection p3, final double p4);
    
    KeyValue<byte[], List<byte[]>> lmpop(final ListDirection p0, final byte[]... p1);
    
    KeyValue<byte[], List<byte[]>> lmpop(final ListDirection p0, final int p1, final byte[]... p2);
    
    KeyValue<byte[], List<byte[]>> blmpop(final long p0, final ListDirection p1, final byte[]... p2);
    
    KeyValue<byte[], List<byte[]>> blmpop(final long p0, final ListDirection p1, final int p2, final byte[]... p3);
}
