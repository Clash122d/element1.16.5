// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionListener;
import java.util.concurrent.CompletionStage;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.concurrent.CountDownLatch;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ClientConnectionsEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.RedisClientEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NodeType;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.MasterSlaveEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ServiceManager;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NodesGroup;
import ru.elementcraft.commons.__libraries__.org.redisson.api.Node;

@Deprecated
public class RedisNodes<N extends Node> implements NodesGroup<N>
{
    final ConnectionManager connectionManager;
    final CommandAsyncExecutor commandExecutor;
    final ServiceManager serviceManager;
    
    public RedisNodes(final ConnectionManager connectionManager, final ServiceManager serviceManager, final CommandAsyncExecutor commandExecutor) {
        this.connectionManager = connectionManager;
        this.commandExecutor = commandExecutor;
        this.serviceManager = serviceManager;
    }
    
    @Override
    public N getNode(final String address) {
        final Collection<MasterSlaveEntry> entries = this.connectionManager.getEntrySet();
        final RedisURI addr = new RedisURI(address);
        for (final MasterSlaveEntry masterSlaveEntry : entries) {
            if (masterSlaveEntry.getAllEntries().isEmpty() && addr.equals(masterSlaveEntry.getClient().getAddr())) {
                return (N)new RedisClientEntry(masterSlaveEntry.getClient(), this.commandExecutor, NodeType.MASTER);
            }
            for (final ClientConnectionsEntry entry : masterSlaveEntry.getAllEntries()) {
                if (addr.equals(entry.getClient().getAddr()) && entry.getFreezeReason() != ClientConnectionsEntry.FreezeReason.MANAGER) {
                    return (N)new RedisClientEntry(entry.getClient(), this.commandExecutor, entry.getNodeType());
                }
            }
        }
        return null;
    }
    
    @Override
    public Collection<N> getNodes(final NodeType type) {
        final Collection<MasterSlaveEntry> entries = this.connectionManager.getEntrySet();
        final List<N> result = new ArrayList<N>();
        for (final MasterSlaveEntry masterSlaveEntry : entries) {
            if (masterSlaveEntry.getAllEntries().isEmpty() && type == NodeType.MASTER) {
                final RedisClientEntry entry = new RedisClientEntry(masterSlaveEntry.getClient(), this.commandExecutor, NodeType.MASTER);
                result.add((N)entry);
            }
            for (final ClientConnectionsEntry slaveEntry : masterSlaveEntry.getAllEntries()) {
                if (slaveEntry.getFreezeReason() != ClientConnectionsEntry.FreezeReason.MANAGER && slaveEntry.getNodeType() == type) {
                    final RedisClientEntry entry2 = new RedisClientEntry(slaveEntry.getClient(), this.commandExecutor, slaveEntry.getNodeType());
                    result.add((N)entry2);
                }
            }
        }
        return result;
    }
    
    @Override
    public Collection<N> getNodes() {
        final Collection<MasterSlaveEntry> entries = this.connectionManager.getEntrySet();
        final List<N> result = new ArrayList<N>();
        for (final MasterSlaveEntry masterSlaveEntry : entries) {
            if (masterSlaveEntry.getAllEntries().isEmpty()) {
                final RedisClientEntry masterEntry = new RedisClientEntry(masterSlaveEntry.getClient(), this.commandExecutor, NodeType.MASTER);
                result.add((N)masterEntry);
            }
            for (final ClientConnectionsEntry slaveEntry : masterSlaveEntry.getAllEntries()) {
                if (slaveEntry.getFreezeReason() != ClientConnectionsEntry.FreezeReason.MANAGER) {
                    final RedisClientEntry entry = new RedisClientEntry(slaveEntry.getClient(), this.commandExecutor, slaveEntry.getNodeType());
                    result.add((N)entry);
                }
            }
        }
        return result;
    }
    
    @Override
    public boolean pingAll(final long timeout, final TimeUnit timeUnit) {
        final List<RedisClientEntry> clients = new ArrayList<RedisClientEntry>(this.getNodes());
        final Map<RedisConnection, RFuture<String>> result = new ConcurrentHashMap<RedisConnection, RFuture<String>>(clients.size());
        final CountDownLatch latch = new CountDownLatch(clients.size());
        for (final RedisClientEntry entry : clients) {
            final CompletionStage<RedisConnection> f = entry.getClient().connectAsync();
            f.whenComplete((c, e) -> {
                if (c != null) {
                    final RFuture<String> r = c.async(timeUnit.toMillis(timeout), RedisCommands.PING, new Object[0]);
                    result.put(c, r);
                }
                latch.countDown();
                return;
            });
        }
        long time = System.currentTimeMillis();
        try {
            latch.await();
        }
        catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        if (System.currentTimeMillis() - time >= this.connectionManager.getServiceManager().getConfig().getConnectTimeout()) {
            for (final Map.Entry<RedisConnection, RFuture<String>> entry2 : result.entrySet()) {
                entry2.getKey().closeAsync();
            }
            return false;
        }
        time = System.currentTimeMillis();
        boolean res = true;
        for (final Map.Entry<RedisConnection, RFuture<String>> entry3 : result.entrySet()) {
            final RFuture<String> f2 = entry3.getValue();
            String pong = null;
            try {
                pong = f2.toCompletableFuture().join();
            }
            catch (final Exception ex) {}
            entry3.getKey().closeAsync();
            if (!"PONG".equals(pong)) {
                res = false;
                break;
            }
        }
        return res && result.size() == clients.size();
    }
    
    @Override
    public boolean pingAll() {
        return this.pingAll(1L, TimeUnit.SECONDS);
    }
    
    @Override
    public int addConnectionListener(final ConnectionListener connectionListener) {
        return this.serviceManager.getConnectionEventsHub().addListener(connectionListener);
    }
    
    @Override
    public void removeConnectionListener(final int listenerId) {
        this.serviceManager.getConnectionEventsHub().removeListener(listenerId);
    }
}
