// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.redisnode;

import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.SentinelConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisSentinel;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisSentinelMasterSlave;

public class RedissonSentinelMasterSlaveNodes extends RedissonMasterSlaveNodes implements RedisSentinelMasterSlave
{
    public RedissonSentinelMasterSlaveNodes(final ConnectionManager connectionManager, final CommandAsyncExecutor commandExecutor) {
        super(connectionManager, commandExecutor);
    }
    
    @Override
    public Collection<RedisSentinel> getSentinels() {
        return ((SentinelConnectionManager)this.connectionManager).getSentinels().stream().map(c -> new SentinelRedisNode(c, this.commandExecutor)).collect((Collector<? super Object, ?, Collection<RedisSentinel>>)Collectors.toList());
    }
    
    @Override
    public RedisSentinel getSentinel(final String address) {
        final RedisURI addr = new RedisURI(address);
        return ((SentinelConnectionManager)this.connectionManager).getSentinels().stream().filter(c -> addr.equals(c.getAddr())).map(c -> new SentinelRedisNode(c, this.commandExecutor)).findFirst().orElse(null);
    }
}
