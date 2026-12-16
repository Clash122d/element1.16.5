// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.util.KeyValue;
import me.yic.xc_libs.redis.jedis.args.ListDirection;
import me.yic.xc_libs.redis.jedis.resps.KeyedListElement;
import me.yic.xc_libs.redis.jedis.args.ListPosition;
import me.yic.xc_libs.redis.jedis.params.LPosParams;
import java.util.List;
import me.yic.xc_libs.redis.jedis.Response;

public interface ListPipelineCommands
{
    Response<Long> rpush(final String p0, final String... p1);
    
    Response<Long> lpush(final String p0, final String... p1);
    
    Response<Long> llen(final String p0);
    
    Response<List<String>> lrange(final String p0, final long p1, final long p2);
    
    Response<String> ltrim(final String p0, final long p1, final long p2);
    
    Response<String> lindex(final String p0, final long p1);
    
    Response<String> lset(final String p0, final long p1, final String p2);
    
    Response<Long> lrem(final String p0, final long p1, final String p2);
    
    Response<String> lpop(final String p0);
    
    Response<List<String>> lpop(final String p0, final int p1);
    
    Response<Long> lpos(final String p0, final String p1);
    
    Response<Long> lpos(final String p0, final String p1, final LPosParams p2);
    
    Response<List<Long>> lpos(final String p0, final String p1, final LPosParams p2, final long p3);
    
    Response<String> rpop(final String p0);
    
    Response<List<String>> rpop(final String p0, final int p1);
    
    Response<Long> linsert(final String p0, final ListPosition p1, final String p2, final String p3);
    
    Response<Long> lpushx(final String p0, final String... p1);
    
    Response<Long> rpushx(final String p0, final String... p1);
    
    Response<List<String>> blpop(final int p0, final String p1);
    
    Response<KeyedListElement> blpop(final double p0, final String p1);
    
    Response<List<String>> brpop(final int p0, final String p1);
    
    Response<KeyedListElement> brpop(final double p0, final String p1);
    
    Response<List<String>> blpop(final int p0, final String... p1);
    
    Response<KeyedListElement> blpop(final double p0, final String... p1);
    
    Response<List<String>> brpop(final int p0, final String... p1);
    
    Response<KeyedListElement> brpop(final double p0, final String... p1);
    
    Response<String> rpoplpush(final String p0, final String p1);
    
    Response<String> brpoplpush(final String p0, final String p1, final int p2);
    
    Response<String> lmove(final String p0, final String p1, final ListDirection p2, final ListDirection p3);
    
    Response<String> blmove(final String p0, final String p1, final ListDirection p2, final ListDirection p3, final double p4);
    
    Response<KeyValue<String, List<String>>> lmpop(final ListDirection p0, final String... p1);
    
    Response<KeyValue<String, List<String>>> lmpop(final ListDirection p0, final int p1, final String... p2);
    
    Response<KeyValue<String, List<String>>> blmpop(final long p0, final ListDirection p1, final String... p2);
    
    Response<KeyValue<String, List<String>>> blmpop(final long p0, final ListDirection p1, final int p2, final String... p3);
}
