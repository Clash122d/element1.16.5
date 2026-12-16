// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection.pool;

import ru.elementcraft.commons.__libraries__.org.redisson.client.FailedNodeDetector;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NodeType;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnectionException;
import java.net.InetSocketAddress;
import java.util.Collection;
import java.util.LinkedList;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionsHolder;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ClientConnectionsEntry;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.MasterSlaveEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.config.MasterSlaveServersConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;

abstract class ConnectionPool<T extends RedisConnection>
{
    private final Logger log;
    final ConnectionManager connectionManager;
    final MasterSlaveServersConfig config;
    final MasterSlaveEntry masterSlaveEntry;
    
    ConnectionPool(final MasterSlaveServersConfig config, final ConnectionManager connectionManager, final MasterSlaveEntry masterSlaveEntry) {
        this.log = LoggerFactory.getLogger((Class)this.getClass());
        this.config = config;
        this.masterSlaveEntry = masterSlaveEntry;
        this.connectionManager = connectionManager;
    }
    
    protected abstract ConnectionsHolder<T> getConnectionHolder(final ClientConnectionsEntry p0, final boolean p1);
    
    public CompletableFuture<T> get(final RedisCommand<?> command, final boolean trackChanges) {
        final Collection<ClientConnectionsEntry> entries = this.masterSlaveEntry.getAllEntries();
        final List<ClientConnectionsEntry> entriesCopy = new LinkedList<ClientConnectionsEntry>(entries);
        entriesCopy.removeIf(n -> n.isFreezed() || !this.isHealthy(n));
        if (!entriesCopy.isEmpty()) {
            final ClientConnectionsEntry entry = this.config.getLoadBalancer().getEntry(entriesCopy, command);
            if (entry != null) {
                this.log.debug("Entry {} selected as connection source", (Object)entry);
                return this.acquireConnection(command, entry, trackChanges);
            }
        }
        final List<InetSocketAddress> failed = new LinkedList<InetSocketAddress>();
        final List<InetSocketAddress> freezed = new LinkedList<InetSocketAddress>();
        for (final ClientConnectionsEntry entry2 : entries) {
            if (entry2.getClient().getConfig().getFailedNodeDetector().isNodeFailed()) {
                failed.add(entry2.getClient().getAddr());
            }
            else {
                if (!entry2.isFreezed()) {
                    continue;
                }
                freezed.add(entry2.getClient().getAddr());
            }
        }
        final StringBuilder errorMsg = new StringBuilder(this.getClass().getSimpleName() + " no available Redis entries. Master entry host: " + this.masterSlaveEntry.getClient().getAddr() + " entries " + entries);
        if (!freezed.isEmpty()) {
            errorMsg.append(" Disconnected hosts: ").append(freezed);
        }
        if (!failed.isEmpty()) {
            errorMsg.append(" Hosts disconnected by 'failedNodeDetector:' ").append(failed);
        }
        final RedisConnectionException exception = new RedisConnectionException(errorMsg.toString());
        final CompletableFuture<T> result = new CompletableFuture<T>();
        result.completeExceptionally(exception);
        return result;
    }
    
    public CompletableFuture<T> get(final RedisCommand<?> command, final ClientConnectionsEntry entry, final boolean trackChanges) {
        return this.acquireConnection(command, entry, trackChanges);
    }
    
    protected final CompletableFuture<T> acquireConnection(final RedisCommand<?> command, final ClientConnectionsEntry entry, final boolean trackChanges) {
        final ConnectionsHolder<T> handler = this.getConnectionHolder(entry, trackChanges);
        final CompletableFuture<T> result = handler.acquireConnection(command);
        final CompletableFuture<T> cancelableFuture = new CompletableFuture<T>();
        result.whenComplete((r, e) -> {
            if (e != null) {
                if (entry.getNodeType() == NodeType.SLAVE) {
                    final FailedNodeDetector detector = entry.getClient().getConfig().getFailedNodeDetector();
                    detector.onConnectFailed(e);
                    if (detector.isNodeFailed()) {
                        this.log.error("Redis node {} has been marked as failed according to the detection logic defined in {}", (Object)entry.getClient().getAddr(), (Object)detector);
                        this.masterSlaveEntry.shutdownAndReconnectAsync(entry.getClient(), e);
                    }
                }
                cancelableFuture.completeExceptionally(e);
                return;
            }
            else {
                entry.addHandler(r, handler);
                if (entry.getNodeType() == NodeType.SLAVE) {
                    entry.getClient().getConfig().getFailedNodeDetector().onConnectSuccessful();
                }
                if (!cancelableFuture.complete(r)) {
                    entry.returnConnection(r);
                }
                return;
            }
        });
        return cancelableFuture;
    }
    
    private boolean isHealthy(final ClientConnectionsEntry entry) {
        return entry.getNodeType() != NodeType.SLAVE || !entry.getClient().getConfig().getFailedNodeDetector().isNodeFailed();
    }
}
