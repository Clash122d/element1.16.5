// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode;

import java.util.Collection;

public interface RedisSentinelMasterSlave extends RedisMasterSlave
{
    Collection<RedisSentinel> getSentinels();
    
    RedisSentinel getSentinel(final String p0);
}
