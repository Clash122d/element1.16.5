// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.handler;

import io.netty.util.Timeout;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.QueueCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisReconnectedException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.CommandData;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.ChannelName;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisPubSubConnection;
import java.util.concurrent.RejectedExecutionException;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.Future;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import java.net.SocketAddress;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import io.netty.channel.ChannelHandlerContext;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.AsyncSemaphore;
import io.netty.channel.group.ChannelGroup;
import io.netty.bootstrap.Bootstrap;
import io.netty.util.Timer;
import org.slf4j.Logger;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInboundHandlerAdapter;

@ChannelHandler.Sharable
public class ConnectionWatchdog extends ChannelInboundHandlerAdapter
{
    private final Logger log;
    private final Timer timer;
    private final Bootstrap bootstrap;
    private final ChannelGroup channels;
    private static final int BACKOFF_CAP = 12;
    private final AsyncSemaphore semaphore;
    
    public ConnectionWatchdog(final Bootstrap bootstrap, final ChannelGroup channels, final Timer timer) {
        this.log = LoggerFactory.getLogger((Class)this.getClass());
        this.semaphore = new AsyncSemaphore(2);
        this.bootstrap = bootstrap;
        this.channels = channels;
        this.timer = timer;
    }
    
    public void channelActive(final ChannelHandlerContext ctx) throws Exception {
        this.channels.add((Object)ctx.channel());
        ctx.fireChannelActive();
    }
    
    public void channelInactive(final ChannelHandlerContext ctx) {
        final RedisConnection connection = RedisConnection.getFrom(ctx.channel());
        if (connection != null) {
            if (!connection.isClosedIdle()) {
                connection.fireDisconnected();
            }
            if (!connection.isClosed()) {
                if (connection.isFastReconnect()) {
                    this.tryReconnect(connection, 1);
                }
                else {
                    this.semaphore.acquire().thenAccept(r -> this.reconnect(connection, 1));
                }
            }
        }
        ctx.fireChannelInactive();
    }
    
    private void reconnect(final RedisConnection connection, final int attempts) {
        if (connection.isClosed()) {
            this.semaphore.release();
            return;
        }
        if (connection.getRedisClient().isShutdown() || this.bootstrap.config().group().isShuttingDown()) {
            return;
        }
        final int timeout = 2 << attempts;
        try {
            this.timer.newTimeout(t -> this.tryReconnect(connection, Math.min(12, attempts + 1)), (long)timeout, TimeUnit.MILLISECONDS);
        }
        catch (final IllegalStateException ex) {}
    }
    
    private void tryReconnect(final RedisConnection connection, final int nextAttempt) {
        if (connection.isClosed()) {
            this.semaphore.release();
            return;
        }
        if (connection.getRedisClient().isShutdown() || this.bootstrap.config().group().isShuttingDown()) {
            return;
        }
        this.log.debug("reconnecting {} to {} ", (Object)connection, (Object)connection.getRedisClient().getAddr());
        try {
            this.bootstrap.connect((SocketAddress)connection.getRedisClient().getAddr()).addListener((GenericFutureListener)new ChannelFutureListener() {
                public void operationComplete(final ChannelFuture future) throws Exception {
                    if (connection.getRedisClient().isShutdown() || connection.isClosed() || ConnectionWatchdog.this.bootstrap.config().group().isShuttingDown()) {
                        if (future.isSuccess()) {
                            final Channel ch = future.channel();
                            final RedisConnection con = RedisConnection.getFrom(ch);
                            if (con != null) {
                                con.closeAsync();
                            }
                        }
                        if (connection.isClosed()) {
                            ConnectionWatchdog.this.semaphore.release();
                        }
                        return;
                    }
                    if (future.isSuccess()) {
                        final Channel channel = future.channel();
                        if (!channel.localAddress().equals(channel.remoteAddress())) {
                            final RedisConnection c = RedisConnection.getFrom(channel);
                            c.getConnectionPromise().whenComplete((res, e) -> {
                                final Object val$connection = connection;
                                final Object val$nextAttempt = nextAttempt;
                                if (e == null) {
                                    ConnectionWatchdog.this.semaphore.release();
                                    if (connection.getRedisClient().isShutdown() || connection.isClosed()) {
                                        channel.close();
                                    }
                                    else {
                                        ConnectionWatchdog.this.log.debug("{} connected to {}, command: {}", new Object[] { connection, connection.getRedisClient().getAddr(), connection.getCurrentCommandData() });
                                        ConnectionWatchdog.this.refresh(connection, channel);
                                    }
                                }
                                else {
                                    channel.close();
                                    ConnectionWatchdog.this.reconnect(connection, nextAttempt);
                                }
                            });
                            return;
                        }
                        channel.close();
                        ConnectionWatchdog.this.log.error("local address and remote address are the same! connected to: {}, localAddress: {} remoteAddress: {}", new Object[] { connection.getRedisClient().getAddr(), channel.localAddress(), channel.remoteAddress() });
                    }
                    ConnectionWatchdog.this.reconnect(connection, nextAttempt);
                }
            });
        }
        catch (final RejectedExecutionException ex) {}
    }
    
    private void reattachPubSub(final RedisConnection connection) {
        if (connection instanceof RedisPubSubConnection) {
            final RedisPubSubConnection conn = (RedisPubSubConnection)connection;
            for (final Map.Entry<ChannelName, Codec> entry : conn.getChannels().entrySet()) {
                conn.subscribe(entry.getValue(), entry.getKey());
            }
            for (final Map.Entry<ChannelName, Codec> entry : conn.getPatternChannels().entrySet()) {
                conn.psubscribe(entry.getValue(), entry.getKey());
            }
            for (final Map.Entry<ChannelName, Codec> entry : conn.getShardedChannels().entrySet()) {
                conn.ssubscribe(entry.getValue(), entry.getKey());
            }
        }
    }
    
    private void refresh(final RedisConnection connection, final Channel channel) {
        final QueueCommand currentCommand = connection.getCurrentCommandData();
        connection.fireConnected();
        connection.updateChannel(channel);
        if (connection.isFastReconnect()) {
            connection.clearFastReconnect();
        }
        if (currentCommand instanceof CommandData) {
            this.reattachBlockingQueue(connection, (CommandData<?, ?>)currentCommand);
        }
        this.reattachPubSub(connection);
        if (currentCommand != null && !currentCommand.isBlockingCommand() && !(connection instanceof RedisPubSubConnection)) {
            currentCommand.tryFailure(new RedisReconnectedException("Channel has been reconnected"));
        }
    }
    
    private void reattachBlockingQueue(final RedisConnection connection, final CommandData<?, ?> currentCommand) {
        if (currentCommand == null || !currentCommand.isBlockingCommand() || currentCommand.getPromise().isDone()) {
            return;
        }
        final ChannelFuture future = connection.send(currentCommand);
        future.addListener((GenericFutureListener)(f -> {
            if (!f.isSuccess()) {
                this.log.error("Can't reconnect blocking queue by command: {} using connection: {}", (Object)currentCommand, (Object)connection);
            }
        }));
    }
}
