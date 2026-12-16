// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.params.LolwutParams;
import me.yic.xc_libs.redis.jedis.params.ShutdownParams;
import me.yic.xc_libs.redis.jedis.args.SaveMode;
import me.yic.xc_libs.redis.jedis.exceptions.JedisException;
import me.yic.xc_libs.redis.jedis.args.FlushMode;

public interface ServerCommands
{
    String ping();
    
    String ping(final String p0);
    
    String echo(final String p0);
    
    byte[] echo(final byte[] p0);
    
    String quit();
    
    String flushDB();
    
    String flushAll();
    
    String flushAll(final FlushMode p0);
    
    String auth(final String p0);
    
    String auth(final String p0, final String p1);
    
    String save();
    
    String bgsave();
    
    String bgsaveSchedule();
    
    String bgrewriteaof();
    
    long lastsave();
    
    void shutdown() throws JedisException;
    
    @Deprecated
    void shutdown(final SaveMode p0) throws JedisException;
    
    void shutdown(final ShutdownParams p0) throws JedisException;
    
    String shutdownAbort();
    
    String info();
    
    String info(final String p0);
    
    @Deprecated
    String slaveof(final String p0, final int p1);
    
    @Deprecated
    String slaveofNoOne();
    
    String replicaof(final String p0, final int p1);
    
    String replicaofNoOne();
    
    long waitReplicas(final int p0, final long p1);
    
    String lolwut();
    
    String lolwut(final LolwutParams p0);
}
