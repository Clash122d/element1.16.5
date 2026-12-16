// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.handler;

import java.util.concurrent.CompletableFuture;
import io.netty.channel.ChannelHandlerContext;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;

public class RedisConnectionHandler extends BaseConnectionHandler<RedisConnection>
{
    public RedisConnectionHandler(final RedisClient redisClient) {
        super(redisClient);
    }
    
    @Override
    RedisConnection createConnection(final ChannelHandlerContext ctx) {
        return new RedisConnection(this.redisClient, ctx.channel(), (CompletableFuture<C>)this.connectionPromise);
    }
}
