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

public interface ListCommands
{
    long rpush(final String p0, final String... p1);
    
    long lpush(final String p0, final String... p1);
    
    long llen(final String p0);
    
    List<String> lrange(final String p0, final long p1, final long p2);
    
    String ltrim(final String p0, final long p1, final long p2);
    
    String lindex(final String p0, final long p1);
    
    String lset(final String p0, final long p1, final String p2);
    
    long lrem(final String p0, final long p1, final String p2);
    
    String lpop(final String p0);
    
    List<String> lpop(final String p0, final int p1);
    
    Long lpos(final String p0, final String p1);
    
    Long lpos(final String p0, final String p1, final LPosParams p2);
    
    List<Long> lpos(final String p0, final String p1, final LPosParams p2, final long p3);
    
    String rpop(final String p0);
    
    List<String> rpop(final String p0, final int p1);
    
    long linsert(final String p0, final ListPosition p1, final String p2, final String p3);
    
    long lpushx(final String p0, final String... p1);
    
    long rpushx(final String p0, final String... p1);
    
    List<String> blpop(final int p0, final String... p1);
    
    List<String> blpop(final int p0, final String p1);
    
    KeyedListElement blpop(final double p0, final String... p1);
    
    KeyedListElement blpop(final double p0, final String p1);
    
    List<String> brpop(final int p0, final String... p1);
    
    List<String> brpop(final int p0, final String p1);
    
    KeyedListElement brpop(final double p0, final String... p1);
    
    KeyedListElement brpop(final double p0, final String p1);
    
    String rpoplpush(final String p0, final String p1);
    
    String brpoplpush(final String p0, final String p1, final int p2);
    
    String lmove(final String p0, final String p1, final ListDirection p2, final ListDirection p3);
    
    String blmove(final String p0, final String p1, final ListDirection p2, final ListDirection p3, final double p4);
    
    KeyValue<String, List<String>> lmpop(final ListDirection p0, final String... p1);
    
    KeyValue<String, List<String>> lmpop(final ListDirection p0, final int p1, final String... p2);
    
    KeyValue<String, List<String>> blmpop(final long p0, final ListDirection p1, final String... p2);
    
    KeyValue<String, List<String>> blmpop(final long p0, final ListDirection p1, final int p2, final String... p3);
}
