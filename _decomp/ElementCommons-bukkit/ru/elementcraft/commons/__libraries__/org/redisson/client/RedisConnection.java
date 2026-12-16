// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.LogHelper;
import java.util.concurrent.CompletionStage;
import io.netty.util.Timeout;
import io.netty.util.concurrent.GenericFutureListener;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonShutdownException;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.CommandsData;
import io.netty.channel.ChannelFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.CommandsQueuePubSub;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.QueueCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.QueueCommandHolder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.CommandsQueue;
import java.util.Deque;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.CommandData;
import java.util.concurrent.atomic.AtomicInteger;
import io.netty.channel.Channel;
import java.util.concurrent.CompletableFuture;
import io.netty.util.AttributeKey;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;

public class RedisConnection implements RedisCommands
{
    private static final Logger LOG;
    private static final AttributeKey<RedisConnection> CONNECTION;
    final RedisClient redisClient;
    private volatile CompletableFuture<Void> fastReconnect;
    private volatile Status status;
    volatile Channel channel;
    private CompletableFuture<?> connectionPromise;
    private volatile long lastUsageTime;
    @Deprecated
    private Runnable connectedListener;
    @Deprecated
    private Runnable disconnectedListener;
    private final AtomicInteger usage;
    
    public <C> RedisConnection(final RedisClient redisClient, final Channel channel, final CompletableFuture<C> connectionPromise) {
        this.status = Status.OPEN;
        this.usage = new AtomicInteger();
        this.redisClient = redisClient;
        this.connectionPromise = connectionPromise;
        this.updateChannel(channel);
        this.lastUsageTime = System.nanoTime();
        RedisConnection.LOG.debug("Connection created {}", (Object)redisClient);
    }
    
    protected RedisConnection(final RedisClient redisClient) {
        this.status = Status.OPEN;
        this.usage = new AtomicInteger();
        this.redisClient = redisClient;
    }
    
    public void fireConnected() {
        if (this.connectedListener != null) {
            this.connectedListener.run();
        }
        if (this.redisClient.getConfig().getConnectedListener() != null) {
            this.redisClient.getConfig().getConnectedListener().accept(this.redisClient.getAddr());
        }
    }
    
    public int incUsage() {
        return this.usage.incrementAndGet();
    }
    
    public int getUsage() {
        return this.usage.get();
    }
    
    public int decUsage() {
        return this.usage.decrementAndGet();
    }
    
    @Deprecated
    public void setConnectedListener(final Runnable connectedListener) {
        this.connectedListener = connectedListener;
    }
    
    public void fireDisconnected() {
        if (this.disconnectedListener != null) {
            this.disconnectedListener.run();
        }
        if (this.redisClient.getConfig().getDisconnectedListener() != null) {
            this.redisClient.getConfig().getDisconnectedListener().accept(this.redisClient.getAddr());
        }
    }
    
    @Deprecated
    public void setDisconnectedListener(final Runnable disconnectedListener) {
        this.disconnectedListener = disconnectedListener;
    }
    
    public <C extends RedisConnection> CompletableFuture<C> getConnectionPromise() {
        return (CompletableFuture<C>)this.connectionPromise;
    }
    
    public static <C extends RedisConnection> C getFrom(final Channel channel) {
        return (C)channel.attr((AttributeKey)RedisConnection.CONNECTION).get();
    }
    
    public CommandData<?, ?> getLastCommand() {
        final Deque<QueueCommandHolder> queue = (Deque<QueueCommandHolder>)this.channel.attr((AttributeKey)CommandsQueue.COMMANDS_QUEUE).get();
        if (queue != null) {
            final QueueCommandHolder holder = queue.peekLast();
            if (holder != null && holder.getCommand() instanceof CommandData) {
                return (CommandData)holder.getCommand();
            }
        }
        return null;
    }
    
    public QueueCommand getCurrentCommandData() {
        final Queue<QueueCommandHolder> queue = (Queue<QueueCommandHolder>)this.channel.attr((AttributeKey)CommandsQueue.COMMANDS_QUEUE).get();
        if (queue != null) {
            final QueueCommandHolder holder = queue.peek();
            if (holder != null) {
                return holder.getCommand();
            }
        }
        final QueueCommandHolder holder = (QueueCommandHolder)this.channel.attr((AttributeKey)CommandsQueuePubSub.CURRENT_COMMAND).get();
        if (holder != null) {
            return holder.getCommand();
        }
        return null;
    }
    
    public CommandData<?, ?> getCurrentCommand() {
        final Queue<QueueCommandHolder> queue = (Queue<QueueCommandHolder>)this.channel.attr((AttributeKey)CommandsQueue.COMMANDS_QUEUE).get();
        if (queue != null) {
            final QueueCommandHolder holder = queue.peek();
            if (holder != null && holder.getCommand() instanceof CommandData) {
                return (CommandData)holder.getCommand();
            }
        }
        final QueueCommandHolder holder = (QueueCommandHolder)this.channel.attr((AttributeKey)CommandsQueuePubSub.CURRENT_COMMAND).get();
        if (holder != null && holder.getCommand() instanceof CommandData) {
            return (CommandData)holder.getCommand();
        }
        return null;
    }
    
    public long getLastUsageTime() {
        return this.lastUsageTime;
    }
    
    public void setLastUsageTime(final long lastUsageTime) {
        this.lastUsageTime = lastUsageTime;
    }
    
    public boolean isOpen() {
        return this.channel.isOpen();
    }
    
    public boolean isActive() {
        return this.channel.isActive();
    }
    
    public void updateChannel(final Channel channel) {
        if (channel == null) {
            throw new NullPointerException();
        }
        this.channel = channel;
        channel.attr((AttributeKey)RedisConnection.CONNECTION).set((Object)this);
    }
    
    public RedisClient getRedisClient() {
        return this.redisClient;
    }
    
    public <R> R await(final CompletableFuture<R> future) {
        try {
            return future.get(this.redisClient.getCommandTimeout(), TimeUnit.MILLISECONDS);
        }
        catch (final ExecutionException e) {
            if (e.getCause() instanceof RedisException) {
                throw (RedisException)e.getCause();
            }
            throw new RedisException("Unexpected exception while processing command", e.getCause());
        }
        catch (final TimeoutException e2) {
            final RedisTimeoutException ex = new RedisTimeoutException("Command execution timeout for " + this.redisClient.getAddr());
            future.completeExceptionally(ex);
            throw ex;
        }
        catch (final InterruptedException e3) {
            Thread.currentThread().interrupt();
            return null;
        }
    }
    
    public <T> T sync(final RedisCommand<T> command, final Object... params) {
        return this.sync(null, command, params);
    }
    
    public <T, R> ChannelFuture send(final CommandData<T, R> data) {
        return this.channel.writeAndFlush((Object)data);
    }
    
    public ChannelFuture send(final CommandsData data) {
        return this.channel.writeAndFlush((Object)data);
    }
    
    public <T, R> R sync(final Codec encoder, final RedisCommand<T> command, final Object... params) {
        final CompletableFuture<R> promise = new CompletableFuture<R>();
        this.send(new CommandData<Object, Object>((CompletableFuture<Object>)promise, encoder, (RedisCommand<Object>)command, params));
        return this.await(promise);
    }
    
    public <T, R> RFuture<R> async(final RedisCommand<T> command, final Object... params) {
        return this.async(-1L, command, params);
    }
    
    public <T, R> RFuture<R> async(final long timeout, final RedisCommand<T> command, final Object... params) {
        return this.async(timeout, null, command, params);
    }
    
    public <T, R> RFuture<R> async(final Codec codec, final RedisCommand<T> command, final Object... params) {
        return this.async(-1L, codec, command, params);
    }
    
    public <T, R> RFuture<R> async(final int retryAttempts, final int retryInterval, final long timeout, final Codec codec, final RedisCommand<T> command, final Object... params) {
        final CompletableFuture<R> result = new CompletableFuture<R>();
        final AtomicInteger attempts = new AtomicInteger(retryAttempts);
        this.async(result, attempts, retryInterval, timeout, codec, command, params);
        return new CompletableFutureWrapper<R>(result);
    }
    
    private <T, R> void async(final CompletableFuture<R> promise, final AtomicInteger attempts, final int retryInterval, final long timeout, final Codec codec, final RedisCommand<T> command, final Object... params) {
        final RFuture<R> f = this.async(timeout, codec, command, params);
        f.whenComplete((r, e) -> {
            if (e != null) {
                if (attempts.decrementAndGet() >= 0) {
                    this.redisClient.getTimer().newTimeout(t -> this.async((CompletableFuture<Object>)promise, attempts, retryInterval, timeout, codec, (RedisCommand<Object>)command, params), (long)retryInterval, TimeUnit.MILLISECONDS);
                }
                else {
                    promise.completeExceptionally(e);
                }
            }
            else {
                promise.complete(r);
            }
        });
    }
    
    public <T, R> RFuture<R> async(long timeout, final Codec codec, final RedisCommand<T> command, final Object... params) {
        final CompletableFuture<R> promise = new CompletableFuture<R>();
        if (timeout == -1L) {
            timeout = this.redisClient.getCommandTimeout();
        }
        if (this.redisClient.isShutdown()) {
            final RedissonShutdownException cause = new RedissonShutdownException("Redis client " + this.redisClient.getAddr() + " is shutdown");
            return new CompletableFutureWrapper<R>(cause);
        }
        final Timeout scheduledFuture = this.redisClient.getTimer().newTimeout(t -> {
            final RedisTimeoutException ex = new RedisTimeoutException("Command execution timeout for " + LogHelper.toString(command, params) + ", Redis client: " + this.redisClient);
            promise.completeExceptionally(ex);
        }, timeout, TimeUnit.MILLISECONDS);
        promise.whenComplete((res, e) -> scheduledFuture.cancel());
        final ChannelFuture writeFuture = this.send(new CommandData<Object, Object>((CompletableFuture<Object>)promise, codec, (RedisCommand<Object>)command, params));
        writeFuture.addListener((GenericFutureListener)(future -> {
            if (!future.isSuccess()) {
                promise.completeExceptionally(future.cause());
            }
        }));
        return new CompletableFutureWrapper<R>(promise);
    }
    
    public <T, R> CommandData<T, R> create(final Codec encoder, final RedisCommand<T> command, final Object... params) {
        final CompletableFuture<R> promise = new CompletableFuture<R>();
        return new CommandData<T, R>(promise, encoder, command, params);
    }
    
    public boolean isClosed() {
        return this.status != Status.OPEN;
    }
    
    public boolean isFastReconnect() {
        return this.fastReconnect != null;
    }
    
    public void clearFastReconnect() {
        this.fastReconnect.complete(null);
        this.fastReconnect = null;
    }
    
    public void close() {
        try {
            this.closeAsync().sync();
        }
        catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        catch (final Exception e2) {
            throw e2;
        }
    }
    
    private void closeInternal() {
        final QueueCommand command = this.getCurrentCommandData();
        if ((command != null && command.isBlockingCommand()) || !this.connectionPromise.isDone()) {
            this.channel.close();
        }
        else {
            final RFuture<Void> f = this.async(RedisCommands.QUIT, new Object[0]);
            f.whenComplete((res, e) -> {
                if (!this.redisClient.isShutdown()) {
                    this.channel.close();
                }
            });
        }
    }
    
    public CompletionStage<Void> forceFastReconnectAsync() {
        final CompletableFuture<Void> promise = new CompletableFuture<Void>();
        this.fastReconnect = promise;
        this.closeInternal();
        return promise;
    }
    
    public Channel getChannel() {
        return this.channel;
    }
    
    public ChannelFuture closeIdleAsync() {
        this.status = Status.CLOSED_IDLE;
        this.closeInternal();
        return this.channel.closeFuture();
    }
    
    public boolean isClosedIdle() {
        return this.status == Status.CLOSED_IDLE;
    }
    
    public ChannelFuture closeAsync() {
        if (this.status == Status.CLOSED) {
            return this.channel.closeFuture();
        }
        this.status = Status.CLOSED;
        this.closeInternal();
        return this.channel.closeFuture();
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "@" + System.identityHashCode(this) + " [redisClient=" + this.redisClient + ", channel=" + this.channel + ", currentCommand=" + this.getCurrentCommandData() + ", usage=" + this.usage + "]";
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)RedisConnection.class);
        CONNECTION = AttributeKey.valueOf("connection");
    }
    
    public enum Status
    {
        OPEN, 
        CLOSED, 
        CLOSED_IDLE;
    }
}
