// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.redisnode;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import java.util.concurrent.CompletionStage;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ClientConnectionsEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.MasterSlaveEntry;
import java.util.ArrayList;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisNode;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NodeType;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.BaseRedisNodes;

public class RedissonBaseNodes implements BaseRedisNodes
{
    ConnectionManager connectionManager;
    CommandAsyncExecutor commandExecutor;
    
    public RedissonBaseNodes(final ConnectionManager connectionManager, final CommandAsyncExecutor commandExecutor) {
        this.connectionManager = connectionManager;
        this.commandExecutor = commandExecutor;
    }
    
    protected <T extends RedisNode> Collection<T> getNodes(final NodeType type) {
        final Collection<MasterSlaveEntry> entries = this.connectionManager.getEntrySet();
        final List<T> result = new ArrayList<T>();
        for (final MasterSlaveEntry masterSlaveEntry : entries) {
            if (type == NodeType.MASTER) {
                final ru.elementcraft.commons.__libraries__.org.redisson.redisnode.RedisNode entry = new ru.elementcraft.commons.__libraries__.org.redisson.redisnode.RedisNode(masterSlaveEntry.getClient(), this.commandExecutor, NodeType.MASTER);
                result.add((T)entry);
            }
            else {
                for (final ClientConnectionsEntry slaveEntry : masterSlaveEntry.getAllEntries()) {
                    if (slaveEntry.getFreezeReason() != ClientConnectionsEntry.FreezeReason.MANAGER && slaveEntry.getNodeType() == type) {
                        final ru.elementcraft.commons.__libraries__.org.redisson.redisnode.RedisNode entry2 = new ru.elementcraft.commons.__libraries__.org.redisson.redisnode.RedisNode(slaveEntry.getClient(), this.commandExecutor, slaveEntry.getNodeType());
                        result.add((T)entry2);
                    }
                }
            }
        }
        return result;
    }
    
    protected ru.elementcraft.commons.__libraries__.org.redisson.redisnode.RedisNode getNode(final String address, final NodeType nodeType) {
        final Collection<MasterSlaveEntry> entries = this.connectionManager.getEntrySet();
        final RedisURI addr = new RedisURI(address);
        for (final MasterSlaveEntry masterSlaveEntry : entries) {
            if (nodeType == NodeType.MASTER && addr.equals(masterSlaveEntry.getClient().getAddr())) {
                return new ru.elementcraft.commons.__libraries__.org.redisson.redisnode.RedisNode(masterSlaveEntry.getClient(), this.commandExecutor, NodeType.MASTER);
            }
            for (final ClientConnectionsEntry entry : masterSlaveEntry.getAllEntries()) {
                if (addr.equals(entry.getClient().getAddr()) && entry.getFreezeReason() != ClientConnectionsEntry.FreezeReason.MANAGER) {
                    return new ru.elementcraft.commons.__libraries__.org.redisson.redisnode.RedisNode(entry.getClient(), this.commandExecutor, entry.getNodeType());
                }
            }
        }
        return null;
    }
    
    protected List<ru.elementcraft.commons.__libraries__.org.redisson.redisnode.RedisNode> getNodes() {
        final Collection<MasterSlaveEntry> entries = this.connectionManager.getEntrySet();
        final List<ru.elementcraft.commons.__libraries__.org.redisson.redisnode.RedisNode> result = new ArrayList<ru.elementcraft.commons.__libraries__.org.redisson.redisnode.RedisNode>();
        for (final MasterSlaveEntry masterSlaveEntry : entries) {
            if (masterSlaveEntry.getAllEntries().isEmpty()) {
                final ru.elementcraft.commons.__libraries__.org.redisson.redisnode.RedisNode masterEntry = new ru.elementcraft.commons.__libraries__.org.redisson.redisnode.RedisNode(masterSlaveEntry.getClient(), this.commandExecutor, NodeType.MASTER);
                result.add(masterEntry);
            }
            for (final ClientConnectionsEntry slaveEntry : masterSlaveEntry.getAllEntries()) {
                if (slaveEntry.getFreezeReason() != ClientConnectionsEntry.FreezeReason.MANAGER) {
                    final ru.elementcraft.commons.__libraries__.org.redisson.redisnode.RedisNode entry = new ru.elementcraft.commons.__libraries__.org.redisson.redisnode.RedisNode(slaveEntry.getClient(), this.commandExecutor, slaveEntry.getNodeType());
                    result.add(entry);
                }
            }
        }
        return result;
    }
    
    @Override
    public boolean pingAll(final long timeout, final TimeUnit timeUnit) {
        final List<ru.elementcraft.commons.__libraries__.org.redisson.redisnode.RedisNode> clients = this.getNodes();
        final List<CompletableFuture<Boolean>> futures = new ArrayList<CompletableFuture<Boolean>>();
        for (final ru.elementcraft.commons.__libraries__.org.redisson.redisnode.RedisNode entry : clients) {
            final CompletionStage<RedisConnection> f = entry.getClient().connectAsync();
            final CompletionStage<Boolean> ff = f.thenCompose(c -> {
                final RFuture<String> r = c.async(timeUnit.toMillis(timeout), RedisCommands.PING, new Object[0]);
                return r.whenComplete((rr, ex) -> c.closeAsync());
            }).thenApply((Function<? super Object, ? extends Boolean>)"PONG"::equals);
            futures.add(ff.toCompletableFuture());
        }
        final CompletableFuture<Void> f2 = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
        try {
            f2.get(timeout, timeUnit);
        }
        catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        catch (final Exception e2) {
            return false;
        }
        return futures.stream().map(r -> r.getNow(false)).filter(r -> !r).findAny().orElse(true);
    }
    
    @Override
    public boolean pingAll() {
        return this.pingAll(1L, TimeUnit.SECONDS);
    }
}
