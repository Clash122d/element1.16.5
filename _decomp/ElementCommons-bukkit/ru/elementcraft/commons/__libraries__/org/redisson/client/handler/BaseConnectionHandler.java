// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.handler;

import ru.elementcraft.commons.__libraries__.org.redisson.config.Credentials;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClientConfig;
import java.util.List;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisRetryException;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Protocol;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.Objects;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import io.netty.channel.ChannelHandlerContext;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import io.netty.channel.ChannelInboundHandlerAdapter;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;

public abstract class BaseConnectionHandler<C extends RedisConnection> extends ChannelInboundHandlerAdapter
{
    final RedisClient redisClient;
    final CompletableFuture<C> connectionPromise;
    C connection;
    
    public BaseConnectionHandler(final RedisClient redisClient) {
        this.connectionPromise = new CompletableFuture<C>();
        this.redisClient = redisClient;
    }
    
    public void channelRegistered(final ChannelHandlerContext ctx) throws Exception {
        if (this.connection == null) {
            this.connection = this.createConnection(ctx);
        }
        super.channelRegistered(ctx);
    }
    
    abstract C createConnection(final ChannelHandlerContext p0);
    
    public void channelActive(final ChannelHandlerContext ctx) {
        final List<CompletableFuture<Object>> futures = new ArrayList<CompletableFuture<Object>>(5);
        final InetSocketAddress addr = this.redisClient.resolveAddr().getNow(null);
        final RedisClientConfig config = this.redisClient.getConfig();
        final CompletionStage<Object> f = config.getCredentialsResolver().resolve(addr).thenCompose(credentials -> {
            final String password = Objects.toString(config.getAddress().getPassword(), Objects.toString(credentials.getPassword(), config.getPassword()));
            if (password != null) {
                final String username = Objects.toString(config.getAddress().getUsername(), Objects.toString(credentials.getUsername(), config.getUsername()));
                CompletionStage<Object> future3;
                if (username != null) {
                    future3 = this.connection.async(RedisCommands.AUTH, username, password);
                }
                else {
                    future3 = this.connection.async(RedisCommands.AUTH, password);
                }
                return (CompletionStage<Object>)(CompletionStage<Object>)future3;
            }
            else {
                return (CompletionStage<Object>)(CompletionStage<Object>)CompletableFuture.completedFuture((Object)null);
            }
        });
        futures.add(f.toCompletableFuture());
        if (this.redisClient.getConfig().getProtocol() == Protocol.RESP3) {
            final CompletionStage<Object> f2 = this.connection.async(RedisCommands.HELLO, "3");
            futures.add(f2.toCompletableFuture());
        }
        if (config.getDatabase() != 0) {
            final CompletionStage<Object> future = this.connection.async(RedisCommands.SELECT, config.getDatabase());
            futures.add(future.toCompletableFuture());
        }
        if (config.getClientName() != null) {
            final CompletionStage<Object> future = this.connection.async(RedisCommands.CLIENT_SETNAME, config.getClientName());
            futures.add(future.toCompletableFuture());
        }
        if (config.isReadOnly()) {
            final CompletionStage<Object> future = this.connection.async(RedisCommands.READONLY, new Object[0]);
            futures.add(future.toCompletableFuture());
        }
        if (config.getPingConnectionInterval() > 0) {
            final CompletionStage<Object> future = this.connection.async(RedisCommands.PING, new Object[0]);
            futures.add(future.toCompletableFuture());
        }
        final CompletableFuture<Void> future2 = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
        future2.whenComplete((res, e) -> {
            if (e != null) {
                if (e instanceof RedisRetryException) {
                    ctx.executor().schedule(() -> this.channelActive(ctx), 1L, TimeUnit.SECONDS);
                }
                else {
                    this.connection.closeAsync();
                    this.connectionPromise.completeExceptionally(e);
                }
            }
            else {
                ctx.fireChannelActive();
                this.connectionPromise.complete(this.connection);
            }
        });
    }
}
