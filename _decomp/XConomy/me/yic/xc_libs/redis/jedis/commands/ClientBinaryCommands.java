// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.args.ClientPauseMode;
import me.yic.xc_libs.redis.jedis.args.UnblockType;
import me.yic.xc_libs.redis.jedis.args.ClientType;
import me.yic.xc_libs.redis.jedis.params.ClientKillParams;

public interface ClientBinaryCommands
{
    String clientKill(final byte[] p0);
    
    String clientKill(final String p0, final int p1);
    
    long clientKill(final ClientKillParams p0);
    
    byte[] clientGetnameBinary();
    
    byte[] clientListBinary();
    
    byte[] clientListBinary(final ClientType p0);
    
    byte[] clientListBinary(final long... p0);
    
    byte[] clientInfoBinary();
    
    String clientSetname(final byte[] p0);
    
    long clientId();
    
    long clientUnblock(final long p0);
    
    long clientUnblock(final long p0, final UnblockType p1);
    
    String clientPause(final long p0);
    
    String clientPause(final long p0, final ClientPauseMode p1);
    
    String clientNoEvictOn();
    
    String clientNoEvictOff();
}
