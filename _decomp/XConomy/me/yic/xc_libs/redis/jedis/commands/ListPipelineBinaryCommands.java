// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.util.KeyValue;
import me.yic.xc_libs.redis.jedis.args.ListDirection;
import me.yic.xc_libs.redis.jedis.args.ListPosition;
import me.yic.xc_libs.redis.jedis.params.LPosParams;
import java.util.List;
import me.yic.xc_libs.redis.jedis.Response;

public interface ListPipelineBinaryCommands
{
    Response<Long> rpush(final byte[] p0, final byte[]... p1);
    
    Response<Long> lpush(final byte[] p0, final byte[]... p1);
    
    Response<Long> llen(final byte[] p0);
    
    Response<List<byte[]>> lrange(final byte[] p0, final long p1, final long p2);
    
    Response<String> ltrim(final byte[] p0, final long p1, final long p2);
    
    Response<byte[]> lindex(final byte[] p0, final long p1);
    
    Response<String> lset(final byte[] p0, final long p1, final byte[] p2);
    
    Response<Long> lrem(final byte[] p0, final long p1, final byte[] p2);
    
    Response<byte[]> lpop(final byte[] p0);
    
    Response<List<byte[]>> lpop(final byte[] p0, final int p1);
    
    Response<Long> lpos(final byte[] p0, final byte[] p1);
    
    Response<Long> lpos(final byte[] p0, final byte[] p1, final LPosParams p2);
    
    Response<List<Long>> lpos(final byte[] p0, final byte[] p1, final LPosParams p2, final long p3);
    
    Response<byte[]> rpop(final byte[] p0);
    
    Response<List<byte[]>> rpop(final byte[] p0, final int p1);
    
    Response<Long> linsert(final byte[] p0, final ListPosition p1, final byte[] p2, final byte[] p3);
    
    Response<Long> lpushx(final byte[] p0, final byte[]... p1);
    
    Response<Long> rpushx(final byte[] p0, final byte[]... p1);
    
    Response<List<byte[]>> blpop(final int p0, final byte[]... p1);
    
    Response<List<byte[]>> blpop(final double p0, final byte[]... p1);
    
    Response<List<byte[]>> brpop(final int p0, final byte[]... p1);
    
    Response<List<byte[]>> brpop(final double p0, final byte[]... p1);
    
    Response<byte[]> rpoplpush(final byte[] p0, final byte[] p1);
    
    Response<byte[]> brpoplpush(final byte[] p0, final byte[] p1, final int p2);
    
    Response<byte[]> lmove(final byte[] p0, final byte[] p1, final ListDirection p2, final ListDirection p3);
    
    Response<byte[]> blmove(final byte[] p0, final byte[] p1, final ListDirection p2, final ListDirection p3, final double p4);
    
    Response<KeyValue<byte[], List<byte[]>>> lmpop(final ListDirection p0, final byte[]... p1);
    
    Response<KeyValue<byte[], List<byte[]>>> lmpop(final ListDirection p0, final int p1, final byte[]... p2);
    
    Response<KeyValue<byte[], List<byte[]>>> blmpop(final long p0, final ListDirection p1, final byte[]... p2);
    
    Response<KeyValue<byte[], List<byte[]>>> blmpop(final long p0, final ListDirection p1, final int p2, final byte[]... p3);
}
