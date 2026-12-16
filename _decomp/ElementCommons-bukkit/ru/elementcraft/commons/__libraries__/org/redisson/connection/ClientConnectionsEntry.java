// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import java.util.concurrent.CompletionStage;
import io.netty.util.Timeout;
import io.netty.util.concurrent.Future;
import java.nio.charset.StandardCharsets;
import io.netty.channel.ChannelFuture;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.CommandData;
import java.util.Iterator;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.config.MasterSlaveServersConfig;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.WrappedLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NodeType;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisPubSubConnection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import org.slf4j.Logger;

public class ClientConnectionsEntry
{
    final Logger log;
    private final ConnectionsHolder<RedisConnection> connectionsHolder;
    private final ConnectionsHolder<RedisPubSubConnection> pubSubConnectionsHolder;
    private final TrackedConnectionsHolder trackedConnectionsHolder;
    private volatile FreezeReason freezeReason;
    final RedisClient client;
    private final NodeType nodeType;
    private final IdleConnectionWatcher idleConnectionWatcher;
    private final ConnectionManager connectionManager;
    private volatile boolean initialized;
    private final WrappedLock lock;
    private final Map<RedisConnection, ConnectionsHolder<?>> connection2holder;
    
    public ClientConnectionsEntry(final RedisClient client, final int poolMinSize, final int poolMaxSize, final ConnectionManager connectionManager, final NodeType nodeType, final MasterSlaveServersConfig config) {
        this.log = LoggerFactory.getLogger((Class)this.getClass());
        this.initialized = false;
        this.lock = new WrappedLock();
        this.connection2holder = new ConcurrentHashMap<RedisConnection, ConnectionsHolder<?>>();
        this.client = client;
        this.connectionsHolder = new ConnectionsHolder<RedisConnection>(client, poolMaxSize, r -> r.connectAsync(), connectionManager.getServiceManager(), true);
        this.idleConnectionWatcher = connectionManager.getServiceManager().getConnectionWatcher();
        this.connectionManager = connectionManager;
        this.nodeType = nodeType;
        this.pubSubConnectionsHolder = new ConnectionsHolder<RedisPubSubConnection>(client, config.getSubscriptionConnectionPoolSize(), r -> r.connectPubSubAsync(), connectionManager.getServiceManager(), false);
        if (config.getSubscriptionConnectionPoolSize() > 0) {
            this.idleConnectionWatcher.add(this, config.getSubscriptionConnectionMinimumIdleSize(), config.getSubscriptionConnectionPoolSize(), this.pubSubConnectionsHolder);
        }
        this.idleConnectionWatcher.add(this, poolMinSize, poolMaxSize, this.connectionsHolder);
        this.trackedConnectionsHolder = new TrackedConnectionsHolder(this.connectionsHolder);
    }
    
    public CompletableFuture<Void> initConnections(final int minimumIdleSize) {
        return this.connectionsHolder.initConnections(minimumIdleSize);
    }
    
    public CompletableFuture<Void> initPubSubConnections(final int minimumIdleSize) {
        return this.pubSubConnectionsHolder.initConnections(minimumIdleSize);
    }
    
    public boolean isInitialized() {
        return this.initialized;
    }
    
    public void setInitialized(final boolean isInited) {
        this.initialized = isInited;
    }
    
    public NodeType getNodeType() {
        return this.nodeType;
    }
    
    public CompletableFuture<Void> shutdownAsync() {
        this.idleConnectionWatcher.remove(this);
        return this.client.shutdownAsync().toCompletableFuture();
    }
    
    public RedisClient getClient() {
        return this.client;
    }
    
    public boolean isFreezed() {
        return this.freezeReason != null;
    }
    
    public void setFreezeReason(final FreezeReason freezeReason) {
        this.freezeReason = freezeReason;
        if (freezeReason != null) {
            this.initialized = false;
        }
    }
    
    public FreezeReason getFreezeReason() {
        return this.freezeReason;
    }
    
    public WrappedLock getLock() {
        return this.lock;
    }
    
    public void reattachPubSub() {
        this.pubSubConnectionsHolder.getFreeConnectionsCounter().removeListeners();
        for (final RedisPubSubConnection connection : this.pubSubConnectionsHolder.getAllConnections()) {
            connection.closeAsync();
            this.connectionManager.getSubscribeService().reattachPubSub(connection);
        }
        this.log.debug("{} PubSub connections to {} have been closed", (Object)this.pubSubConnectionsHolder.getAllConnections().size(), (Object)this.client.getAddr());
        this.pubSubConnectionsHolder.getFreeConnections().clear();
        this.pubSubConnectionsHolder.getAllConnections().clear();
    }
    
    public void nodeDown() {
        this.nodeDown(this.connectionsHolder);
        this.reattachPubSub();
    }
    
    protected final void nodeDown(final ConnectionsHolder<RedisConnection> connectionsHolder) {
        connectionsHolder.getFreeConnectionsCounter().removeListeners();
        for (final RedisConnection connection : connectionsHolder.getAllConnections()) {
            connection.closeAsync();
            this.reattachBlockingQueue(connection.getCurrentCommand());
        }
        this.log.debug("{} connections to {} have been closed", (Object)connectionsHolder.getAllConnections().size(), (Object)this.client.getAddr());
        connectionsHolder.getFreeConnections().clear();
        connectionsHolder.getAllConnections().clear();
    }
    
    void reattachBlockingQueue(final CommandData<?, ?> commandData) {
        if (commandData == null || !commandData.isBlockingCommand() || commandData.getPromise().isDone()) {
            return;
        }
        final String key = this.getKey(commandData);
        final MasterSlaveEntry entry = this.connectionManager.getEntry(key);
        if (entry == null) {
            this.log.debug("Unable to get entry for {} during blocking command reattach {}", (Object)key, (Object)commandData);
            this.connectionManager.getServiceManager().newTimeout(timeout -> this.reattachBlockingQueue(commandData), 1L, TimeUnit.SECONDS);
            return;
        }
        final CompletableFuture<RedisConnection> newConnectionFuture = entry.connectionWriteOp(commandData.getCommand());
        newConnectionFuture.whenComplete((newConnection, e) -> {
            if (e != null) {
                this.log.debug("Unable to acquire connection during blocking command reattach {}", (Object)commandData, (Object)e);
                this.connectionManager.getServiceManager().newTimeout(timeout -> this.reattachBlockingQueue(commandData), 1L, TimeUnit.SECONDS);
            }
            else {
                commandData.getPromise().whenComplete((r, ex) -> entry.releaseWrite(newConnection));
                final ChannelFuture channelFuture = newConnection.send((CommandData<Object, Object>)commandData);
                channelFuture.addListener(future -> {
                    if (!future.isSuccess()) {
                        this.log.debug("Unable to send a command during blocking command reattach {}", (Object)commandData, (Object)future.cause());
                        this.connectionManager.getServiceManager().newTimeout(timeout -> this.reattachBlockingQueue(commandData), 1L, TimeUnit.SECONDS);
                        return;
                    }
                    this.log.info("command '{}' has been resent to '{}'", (Object)commandData, (Object)newConnection.getRedisClient());
                });
            }
        });
    }
    
    private String getKey(final CommandData<?, ?> commandData) {
        String key = null;
        int i = 0;
        while (i < commandData.getParams().length) {
            final Object param = commandData.getParams()[i];
            if ("STREAMS".equals(param)) {
                final Object k = commandData.getParams()[i + 1];
                if (k instanceof byte[]) {
                    key = new String((byte[])k, StandardCharsets.UTF_8);
                    break;
                }
                key = (String)k;
                break;
            }
            else {
                ++i;
            }
        }
        if (key == null) {
            final Object j = commandData.getParams()[0];
            if (j instanceof byte[]) {
                key = new String((byte[])j, StandardCharsets.UTF_8);
            }
            else {
                key = (String)j;
            }
        }
        return key;
    }
    
    public ConnectionsHolder<RedisConnection> getConnectionsHolder() {
        return this.connectionsHolder;
    }
    
    public TrackedConnectionsHolder getTrackedConnectionsHolder() {
        return this.trackedConnectionsHolder;
    }
    
    public ConnectionsHolder<RedisPubSubConnection> getPubSubConnectionsHolder() {
        return this.pubSubConnectionsHolder;
    }
    
    public void addHandler(final RedisConnection connection, final ConnectionsHolder<?> handler) {
        this.connection2holder.put(connection, handler);
    }
    
    public <T extends RedisConnection> void returnConnection(final T connection) {
        ConnectionsHolder<T> handler;
        if (connection.getUsage() > 1) {
            handler = (ConnectionsHolder)this.connection2holder.get(connection);
        }
        else {
            handler = (ConnectionsHolder)this.connection2holder.remove(connection);
        }
        if (handler != null) {
            handler.releaseConnection(this, connection);
        }
    }
    
    @Override
    public String toString() {
        return "ClientConnectionsEntry{connectionsHolder=" + this.connectionsHolder + ", pubSubConnectionsHolder=" + this.pubSubConnectionsHolder + ", freezeReason=" + this.freezeReason + ", client=" + this.client + ", nodeType=" + this.nodeType + ", initialized=" + this.initialized + '}';
    }
    
    public enum FreezeReason
    {
        MANAGER, 
        RECONNECT;
    }
}
