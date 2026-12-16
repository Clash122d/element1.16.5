// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.handler;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisRetryException;
import io.netty.util.Timeout;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletionException;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.QueueCommand;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import io.netty.channel.ChannelHandlerContext;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClientConfig;
import org.slf4j.Logger;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInboundHandlerAdapter;

@ChannelHandler.Sharable
public class PingConnectionHandler extends ChannelInboundHandlerAdapter
{
    private static final Logger log;
    private final RedisClientConfig config;
    
    public PingConnectionHandler(final RedisClientConfig config) {
        this.config = config;
    }
    
    public void channelActive(final ChannelHandlerContext ctx) throws Exception {
        final RedisConnection connection = RedisConnection.getFrom(ctx.channel());
        connection.getConnectionPromise().whenComplete((res, e) -> {
            if (e == null) {
                this.sendPing(ctx);
            }
            return;
        });
        ctx.fireChannelActive();
    }
    
    private void sendPing(final ChannelHandlerContext ctx) {
        final RedisConnection connection = RedisConnection.getFrom(ctx.channel());
        if (isClosed(ctx, connection)) {
            return;
        }
        final QueueCommand currentCommand = connection.getCurrentCommandData();
        RFuture<String> future;
        if (connection.getUsage() == 0 && (currentCommand == null || !currentCommand.isBlockingCommand())) {
            final int timeout = Math.max(this.config.getCommandTimeout(), this.config.getPingConnectionInterval() / 2);
            future = connection.async(timeout, StringCodec.INSTANCE, RedisCommands.PING, new Object[0]);
        }
        else {
            future = null;
        }
        this.config.getTimer().newTimeout(timeout -> {
            if (isClosed(ctx, connection)) {
                return;
            }
            final QueueCommand cd = connection.getCurrentCommandData();
            if (cd != null && cd.isBlockingCommand()) {
                this.sendPing(ctx);
                return;
            }
            if (connection.getUsage() == 0 && future != null && (future.cancel(false) || this.cause(future) != null)) {
                final Throwable cause = this.cause(future);
                if (!(cause instanceof RedisRetryException)) {
                    if (!future.isCancelled()) {
                        PingConnectionHandler.log.error("Unable to send PING command over channel: {}", (Object)ctx.channel(), (Object)cause);
                    }
                    PingConnectionHandler.log.debug("channel: {} closed due to PING response timeout set in {} ms", (Object)ctx.channel(), (Object)this.config.getPingConnectionInterval());
                    ctx.channel().close();
                }
                else {
                    this.sendPing(ctx);
                }
                connection.getRedisClient().getConfig().getFailedNodeDetector().onPingFailed(cause);
            }
            else {
                connection.getRedisClient().getConfig().getFailedNodeDetector().onPingSuccessful();
                this.sendPing(ctx);
            }
        }, (long)this.config.getPingConnectionInterval(), TimeUnit.MILLISECONDS);
    }
    
    private static boolean isClosed(final ChannelHandlerContext ctx, final RedisConnection connection) {
        return connection.isClosed() || !ctx.channel().equals((Object)connection.getChannel()) || ctx.isRemoved() || connection.getRedisClient().isShutdown();
    }
    
    protected Throwable cause(final RFuture<?> future) {
        try {
            future.toCompletableFuture().getNow(null);
            return null;
        }
        catch (final CompletionException ex2) {
            return ex2.getCause();
        }
        catch (final CancellationException ex3) {
            return ex3;
        }
    }
    
    static {
        log = LoggerFactory.getLogger((Class)PingConnectionHandler.class);
    }
}
