// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.handler;

import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import java.util.concurrent.CompletableFuture;
import io.netty.channel.ChannelHandlerContext;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisPubSubConnection;

public class RedisPubSubConnectionHandler extends BaseConnectionHandler<RedisPubSubConnection>
{
    public RedisPubSubConnectionHandler(final RedisClient redisClient) {
        super(redisClient);
    }
    
    @Override
    RedisPubSubConnection createConnection(final ChannelHandlerContext ctx) {
        return new RedisPubSubConnection(this.redisClient, ctx.channel(), (CompletableFuture<RedisPubSubConnection>)this.connectionPromise);
    }
}
