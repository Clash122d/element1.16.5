// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode;

public final class RedisNodes<T extends BaseRedisNodes>
{
    public static final RedisNodes<RedisCluster> CLUSTER;
    public static final RedisNodes<RedisMasterSlave> MASTER_SLAVE;
    public static final RedisNodes<RedisSentinelMasterSlave> SENTINEL_MASTER_SLAVE;
    public static final RedisNodes<RedisSingle> SINGLE;
    private final Class<T> clazz;
    
    RedisNodes(final Class<T> clazz) {
        this.clazz = clazz;
    }
    
    public Class<T> getClazz() {
        return this.clazz;
    }
    
    static {
        CLUSTER = new RedisNodes<RedisCluster>(RedisCluster.class);
        MASTER_SLAVE = new RedisNodes<RedisMasterSlave>(RedisMasterSlave.class);
        SENTINEL_MASTER_SLAVE = new RedisNodes<RedisSentinelMasterSlave>(RedisSentinelMasterSlave.class);
        SINGLE = new RedisNodes<RedisSingle>(RedisSingle.class);
    }
}
