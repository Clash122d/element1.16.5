// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.concurrent.CompletionStage;
import io.netty.util.Timeout;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisPubSubConnection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnectionException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Collections;
import java.util.Collection;
import java.util.concurrent.TimeUnit;
import java.net.InetSocketAddress;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NodeType;
import ru.elementcraft.commons.__libraries__.org.redisson.config.SubscriptionMode;
import ru.elementcraft.commons.__libraries__.org.redisson.config.ReadMode;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import java.util.function.Function;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.LoggerFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.pool.SlaveConnectionPool;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.pool.PubSubConnectionPool;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.pool.MasterPubSubConnectionPool;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.pool.MasterConnectionPool;
import ru.elementcraft.commons.__libraries__.org.redisson.config.MasterSlaveServersConfig;
import org.slf4j.Logger;

public class MasterSlaveEntry
{
    final Logger log;
    volatile ClientConnectionsEntry masterEntry;
    int references;
    final MasterSlaveServersConfig config;
    final ConnectionManager connectionManager;
    final MasterConnectionPool masterConnectionPool;
    final MasterPubSubConnectionPool masterPubSubConnectionPool;
    final PubSubConnectionPool slavePubSubConnectionPool;
    final SlaveConnectionPool slaveConnectionPool;
    final Map<RedisClient, ClientConnectionsEntry> client2Entry;
    final AtomicBoolean active;
    final AtomicBoolean noPubSubSlaves;
    volatile int availableSlaves;
    
    public MasterSlaveEntry(final ConnectionManager connectionManager, final MasterSlaveServersConfig config) {
        this.log = LoggerFactory.getLogger((Class)this.getClass());
        this.client2Entry = new ConcurrentHashMap<RedisClient, ClientConnectionsEntry>();
        this.active = new AtomicBoolean(true);
        this.noPubSubSlaves = new AtomicBoolean();
        this.availableSlaves = -1;
        this.connectionManager = connectionManager;
        this.config = config;
        this.slaveConnectionPool = new SlaveConnectionPool(config, connectionManager, this);
        this.slavePubSubConnectionPool = new PubSubConnectionPool(config, connectionManager, this);
        this.masterConnectionPool = new MasterConnectionPool(config, connectionManager, this);
        this.masterPubSubConnectionPool = new MasterPubSubConnectionPool(config, connectionManager, this);
    }
    
    public MasterSlaveServersConfig getConfig() {
        return this.config;
    }
    
    public CompletableFuture<Void> initSlaveBalancer(final Function<RedisURI, String> hostnameMapper) {
        final List<CompletableFuture<Void>> result = new ArrayList<CompletableFuture<Void>>(this.config.getSlaveAddresses().size());
        for (final String address : this.config.getSlaveAddresses()) {
            final RedisURI uri = new RedisURI(address);
            final String hostname = hostnameMapper.apply(uri);
            final CompletableFuture<Void> f = this.addSlave(uri, hostname);
            result.add(f);
        }
        final CompletableFuture<Void> future = CompletableFuture.allOf((CompletableFuture<?>[])result.toArray(new CompletableFuture[0]));
        return future.thenAccept(v -> this.useMasterAsSlave());
    }
    
    private void useMasterAsSlave() {
        if (this.hasNoSlaves() || this.config.getReadMode() == ReadMode.MASTER_SLAVE) {
            this.addSlaveEntry(this.masterEntry);
        }
        else {
            this.removeSlaveEntry(this.masterEntry);
        }
    }
    
    private void removeSlaveEntry(final ClientConnectionsEntry entry) {
        this.client2Entry.remove(entry.getClient());
        if (this.config.getSubscriptionMode() == SubscriptionMode.SLAVE) {
            entry.reattachPubSub();
        }
    }
    
    private void addSlaveEntry(final ClientConnectionsEntry entry) {
        this.client2Entry.putIfAbsent(entry.getClient(), entry);
    }
    
    private boolean hasNoSlaves() {
        final int count = (int)this.client2Entry.values().stream().filter(e -> !e.isFreezed() && e.getNodeType() == NodeType.SLAVE).count();
        return count == 0;
    }
    
    public CompletableFuture<RedisClient> setupMasterEntry(final InetSocketAddress address, final RedisURI uri) {
        final RedisClient client = this.connectionManager.createClient(NodeType.MASTER, address, uri, null);
        return this.setupMasterEntry(client);
    }
    
    public CompletableFuture<RedisClient> setupMasterEntry(final RedisURI address) {
        return this.setupMasterEntry(address, null);
    }
    
    public CompletableFuture<RedisClient> setupMasterEntry(final RedisURI address, final String sslHostname) {
        final RedisClient client = this.connectionManager.createClient(NodeType.MASTER, address, sslHostname);
        return this.setupMasterEntry(client);
    }
    
    private CompletableFuture<RedisClient> setupMasterEntry(final RedisClient client) {
        final CompletableFuture<InetSocketAddress> addrFuture = client.resolveAddr();
        return addrFuture.thenCompose(res -> {
            final ClientConnectionsEntry entry = new ClientConnectionsEntry(client, this.config.getMasterConnectionMinimumIdleSize(), this.config.getMasterConnectionPoolSize(), this.connectionManager, NodeType.MASTER, this.config);
            final List<CompletableFuture<Void>> futures = new ArrayList<CompletableFuture<Void>>();
            final CompletableFuture<Void> writeFuture = entry.initConnections(this.config.getMasterConnectionMinimumIdleSize());
            futures.add(writeFuture);
            if (this.config.getSubscriptionMode() == SubscriptionMode.MASTER) {
                final CompletableFuture<Void> pubSubFuture = entry.initPubSubConnections(this.config.getSubscriptionConnectionMinimumIdleSize());
                futures.add(pubSubFuture);
            }
            return CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0])).thenApply(r -> {
                this.masterEntry = entry;
                if (!this.config.isSlaveNotUsed()) {
                    this.addSlaveEntry(this.masterEntry);
                }
                return client;
            });
        }).whenComplete((r, e) -> {
            if (e != null) {
                client.shutdownAsync();
            }
        });
    }
    
    public boolean slaveDown(final InetSocketAddress address) {
        final ClientConnectionsEntry connectionEntry = this.getEntry(address);
        final ClientConnectionsEntry entry = this.freeze(connectionEntry, ClientConnectionsEntry.FreezeReason.MANAGER);
        return entry != null && this.slaveDown(entry);
    }
    
    public boolean slaveDown(final RedisURI address) {
        final ClientConnectionsEntry connectionEntry = this.getEntry(address);
        final ClientConnectionsEntry entry = this.freeze(connectionEntry, ClientConnectionsEntry.FreezeReason.MANAGER);
        return entry != null && this.slaveDown(entry);
    }
    
    private boolean slaveDown(final ClientConnectionsEntry entry) {
        if (!this.config.isSlaveNotUsed() && !this.masterEntry.getClient().getAddr().equals(entry.getClient().getAddr()) && this.hasNoSlaves()) {
            this.addSlaveEntry(this.masterEntry);
            this.log.info("master {} is used as slave", (Object)this.masterEntry.getClient().getAddr());
        }
        entry.nodeDown();
        return true;
    }
    
    public void shutdownAndReconnectAsync(final RedisClient client, final Throwable cause) {
        final ClientConnectionsEntry entry = this.getEntry(client);
        if (this.slaveDown(entry, ClientConnectionsEntry.FreezeReason.RECONNECT)) {
            this.log.error("Redis node {} has been disconnected", (Object)entry.getClient().getAddr(), (Object)cause);
            this.scheduleCheck(entry);
        }
    }
    
    private void scheduleCheck(final ClientConnectionsEntry entry) {
        this.connectionManager.getServiceManager().newTimeout(timeout -> {
            final boolean res = entry.getLock().execute(() -> {
                if (entry.getFreezeReason() != ClientConnectionsEntry.FreezeReason.RECONNECT || this.connectionManager.getServiceManager().isShuttingDown()) {
                    return Boolean.valueOf(false);
                }
                else {
                    return Boolean.valueOf(true);
                }
            });
            if (!res) {
                return;
            }
            final CompletionStage<RedisConnection> connectionFuture = entry.getClient().connectAsync();
            connectionFuture.whenComplete((c, e) -> {
                final boolean res2 = entry.getLock().execute(() -> {
                    if (entry.getFreezeReason() != ClientConnectionsEntry.FreezeReason.RECONNECT) {
                        return Boolean.valueOf(false);
                    }
                    else {
                        return Boolean.valueOf(true);
                    }
                });
                if (!(!res2)) {
                    if (e != null) {
                        this.scheduleCheck(entry);
                    }
                    else if (!c.isActive()) {
                        c.closeAsync();
                        this.scheduleCheck(entry);
                    }
                    else {
                        final RFuture<String> f = c.async(RedisCommands.PING, new Object[0]);
                        f.whenComplete((t, ex) -> {
                            try {
                                final boolean res3 = entry.getLock().execute(() -> {
                                    if (entry.getFreezeReason() != ClientConnectionsEntry.FreezeReason.RECONNECT) {
                                        return Boolean.valueOf(false);
                                    }
                                    else {
                                        return Boolean.valueOf(true);
                                    }
                                });
                                if (!(!res3)) {
                                    if ("PONG".equals(t)) {
                                        final CompletableFuture<Boolean> ff = this.slaveUpAsync(entry);
                                        ff.thenAccept(r -> {
                                            if (r) {
                                                this.log.info("slave {} has been successfully reconnected", (Object)entry.getClient().getAddr());
                                            }
                                        });
                                    }
                                    else {
                                        this.scheduleCheck(entry);
                                    }
                                }
                            }
                            finally {
                                c.closeAsync();
                            }
                        });
                    }
                }
            });
        }, this.config.getFailedSlaveReconnectionInterval(), TimeUnit.MILLISECONDS);
    }
    
    private boolean slaveDown(final ClientConnectionsEntry entry, final ClientConnectionsEntry.FreezeReason freezeReason) {
        final ClientConnectionsEntry e = this.freeze(entry, freezeReason);
        return e != null && this.slaveDown(entry);
    }
    
    public void masterDown() {
        this.masterEntry.nodeDown();
    }
    
    public boolean hasSlave(final RedisClient redisClient) {
        return this.getEntry(redisClient) != null;
    }
    
    public boolean hasSlave(final InetSocketAddress addr) {
        return this.getEntry(addr) != null;
    }
    
    public boolean hasSlave(final RedisURI addr) {
        return this.getEntry(addr) != null;
    }
    
    public CompletableFuture<Void> addSlave(final RedisURI address) {
        return this.addSlave(address, null);
    }
    
    public CompletableFuture<Void> addSlave(final InetSocketAddress address, final RedisURI uri) {
        return this.addSlave(address, uri, null);
    }
    
    public CompletableFuture<Void> addSlave(final RedisClient client) {
        this.noPubSubSlaves.set(false);
        final CompletableFuture<InetSocketAddress> addrFuture = client.resolveAddr();
        return addrFuture.thenCompose(res -> {
            final ClientConnectionsEntry entry = new ClientConnectionsEntry(client, this.config.getSlaveConnectionMinimumIdleSize(), this.config.getSlaveConnectionPoolSize(), this.connectionManager, NodeType.SLAVE, this.config);
            final CompletableFuture<Void> slaveFuture = entry.initConnections(this.config.getSlaveConnectionMinimumIdleSize());
            final CompletableFuture<Void> pubSubFuture = entry.initPubSubConnections(this.config.getSubscriptionConnectionMinimumIdleSize());
            return CompletableFuture.allOf(slaveFuture, pubSubFuture).thenAccept(r -> this.addSlaveEntry(entry));
        }).whenComplete((r, ex) -> {
            if (ex != null) {
                client.shutdownAsync();
            }
        });
    }
    
    public CompletableFuture<Void> addSlave(final InetSocketAddress address, final RedisURI uri, final String sslHostname) {
        final RedisClient client = this.connectionManager.createClient(NodeType.SLAVE, address, uri, sslHostname);
        return this.addSlave(client);
    }
    
    public CompletableFuture<Void> addSlave(final RedisURI address, final String sslHostname) {
        final RedisClient client = this.connectionManager.createClient(NodeType.SLAVE, address, sslHostname);
        return this.addSlave(client);
    }
    
    public Collection<ClientConnectionsEntry> getAllEntries() {
        return Collections.unmodifiableCollection((Collection<? extends ClientConnectionsEntry>)this.client2Entry.values());
    }
    
    public ClientConnectionsEntry getEntry(final InetSocketAddress address) {
        final InetSocketAddress masterAddr = this.masterEntry.getClient().getAddr();
        if (masterAddr.getAddress().equals(address.getAddress()) && masterAddr.getPort() == address.getPort()) {
            return this.masterEntry;
        }
        for (final ClientConnectionsEntry entry : this.client2Entry.values()) {
            final InetSocketAddress addr = entry.getClient().getAddr();
            if (addr.getAddress().equals(address.getAddress()) && addr.getPort() == address.getPort()) {
                return entry;
            }
        }
        return null;
    }
    
    public ClientConnectionsEntry getEntry(final RedisClient redisClient) {
        if (this.masterEntry.getClient().equals(redisClient)) {
            return this.masterEntry;
        }
        return this.client2Entry.get(redisClient);
    }
    
    public ClientConnectionsEntry getEntry(final RedisURI addr) {
        if (addr.equals(this.masterEntry.getClient().getAddr())) {
            return this.masterEntry;
        }
        for (final ClientConnectionsEntry entry : this.client2Entry.values()) {
            final InetSocketAddress entryAddr = entry.getClient().getAddr();
            if (addr.equals(entryAddr)) {
                return entry;
            }
        }
        return null;
    }
    
    public boolean isInit() {
        return this.masterEntry != null;
    }
    
    public RedisClient getClient() {
        return this.masterEntry.getClient();
    }
    
    private CompletableFuture<Boolean> slaveUpAsync(final ClientConnectionsEntry entry) {
        this.noPubSubSlaves.set(false);
        final CompletableFuture<Boolean> f = this.unfreezeAsync(entry, ClientConnectionsEntry.FreezeReason.RECONNECT);
        return f.thenApply(r -> {
            if (r) {
                this.excludeMasterFromSlaves(entry.getClient().getAddr());
                return r;
            }
            else {
                return r;
            }
        });
    }
    
    public CompletableFuture<Boolean> slaveUpAsync(final RedisURI address) {
        this.noPubSubSlaves.set(false);
        final CompletableFuture<Boolean> f = this.unfreezeAsync(address);
        return f.thenApply(r -> {
            if (r) {
                this.excludeMasterFromSlaves(address);
                return r;
            }
            else {
                return r;
            }
        });
    }
    
    public boolean excludeMasterFromSlaves(final RedisURI address) {
        final InetSocketAddress addr = this.masterEntry.getClient().getAddr();
        if (address.equals(addr) || this.config.getReadMode() == ReadMode.MASTER_SLAVE) {
            return false;
        }
        this.removeSlaveEntry(this.masterEntry);
        this.log.info("master {} excluded from slaves", (Object)addr);
        return true;
    }
    
    public boolean excludeMasterFromSlaves(final InetSocketAddress address) {
        final InetSocketAddress addr = this.masterEntry.getClient().getAddr();
        if (this.config.isSlaveNotUsed() || addr.equals(address) || this.config.getReadMode() == ReadMode.MASTER_SLAVE) {
            return false;
        }
        this.removeSlaveEntry(this.masterEntry);
        this.log.info("master {} excluded from slaves", (Object)addr);
        return true;
    }
    
    public CompletableFuture<Boolean> slaveUpNoMasterExclusionAsync(final RedisURI address) {
        this.noPubSubSlaves.set(false);
        return this.unfreezeAsync(address);
    }
    
    public CompletableFuture<Boolean> slaveUpNoMasterExclusionAsync(final InetSocketAddress address) {
        this.noPubSubSlaves.set(false);
        return this.unfreezeAsync(address);
    }
    
    public CompletableFuture<Boolean> slaveUpAsync(final InetSocketAddress address) {
        this.noPubSubSlaves.set(false);
        final CompletableFuture<Boolean> f = this.unfreezeAsync(address);
        return f.thenApply(r -> {
            if (r) {
                this.excludeMasterFromSlaves(address);
                return r;
            }
            else {
                return r;
            }
        });
    }
    
    public CompletableFuture<RedisClient> changeMaster(final RedisURI address) {
        final ClientConnectionsEntry oldMaster = this.masterEntry;
        final CompletableFuture<RedisClient> future = this.setupMasterEntry(address);
        return this.changeMaster(address, oldMaster, future);
    }
    
    public CompletableFuture<RedisClient> changeMaster(final InetSocketAddress address, final RedisURI uri) {
        final ClientConnectionsEntry oldMaster = this.masterEntry;
        final CompletableFuture<RedisClient> future = this.setupMasterEntry(address, uri);
        return this.changeMaster(uri, oldMaster, future);
    }
    
    private CompletableFuture<RedisClient> changeMaster(final RedisURI address, final ClientConnectionsEntry oldMaster, final CompletableFuture<RedisClient> future) {
        return future.whenComplete((newMasterClient, e) -> {
            if (e != null) {
                if (oldMaster != this.masterEntry) {
                    this.removeMaster(this.masterEntry);
                    this.masterEntry = oldMaster;
                }
                this.log.error("Unable to change master from: {} to: {}", new Object[] { oldMaster.getClient().getAddr(), address, e });
            }
            else {
                final ClientConnectionsEntry entry = this.getAllEntries().stream().filter(node -> node.getNodeType() == NodeType.SLAVE && node.getClient().getAddr().equals(this.masterEntry.getClient().getAddr())).findAny().orElse(null);
                if (entry != null) {
                    this.removeSlaveEntry(entry);
                    entry.nodeDown();
                    entry.shutdownAsync();
                    this.log.info("new master {} excluded from slaves", (Object)this.masterEntry.getClient().getAddr());
                }
                this.removeMaster(oldMaster);
                if (!this.config.isSlaveNotUsed()) {
                    this.useMasterAsSlave();
                }
                this.log.info("master {} has been changed to {}", (Object)oldMaster.getClient().getAddr(), (Object)this.masterEntry.getClient().getAddr());
            }
        });
    }
    
    private void removeMaster(final ClientConnectionsEntry masterEntry) {
        this.removeSlaveEntry(masterEntry);
        masterEntry.nodeDown();
        masterEntry.shutdownAsync();
    }
    
    public CompletableFuture<Void> shutdownAsync() {
        if (!this.active.compareAndSet(true, false)) {
            return CompletableFuture.completedFuture((Void)null);
        }
        final List<CompletableFuture<Void>> futures = new ArrayList<CompletableFuture<Void>>(this.client2Entry.size() + 1);
        if (this.masterEntry != null) {
            futures.add(this.masterEntry.shutdownAsync());
        }
        for (final ClientConnectionsEntry entry : this.client2Entry.values()) {
            futures.add(entry.shutdownAsync());
        }
        return CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
    }
    
    public CompletableFuture<RedisConnection> connectionWriteOp(final RedisCommand<?> command) {
        return this.masterConnectionPool.get(command, false);
    }
    
    public CompletableFuture<RedisConnection> trackedConnectionWriteOp(final RedisCommand<?> command) {
        return this.masterConnectionPool.get(command, true);
    }
    
    public CompletableFuture<RedisConnection> redirectedConnectionWriteOp(final RedisCommand<?> command, final RedisURI addr) {
        return this.connectionReadOp(command, addr);
    }
    
    public CompletableFuture<RedisConnection> connectionReadOp(final RedisCommand<?> command, final boolean trackChanges) {
        if (this.config.getReadMode() != ReadMode.MASTER) {
            return this.slaveConnectionPool.get();
        }
        if (trackChanges) {
            return this.trackedConnectionWriteOp(command);
        }
        return this.connectionWriteOp(command);
    }
    
    public CompletableFuture<RedisConnection> connectionReadOp(final RedisCommand<?> command, final RedisURI addr) {
        final ClientConnectionsEntry entry = this.getEntry(addr);
        if (entry != null) {
            return this.slaveConnectionPool.get();
        }
        final RedisConnectionException exception = new RedisConnectionException("Can't find entry for " + addr + " command " + command);
        final CompletableFuture<RedisConnection> f = new CompletableFuture<RedisConnection>();
        f.completeExceptionally(exception);
        return f;
    }
    
    public CompletableFuture<RedisConnection> connectionReadOp(final RedisCommand<?> command, final RedisClient client, final boolean trackChanges) {
        if (this.config.getReadMode() == ReadMode.MASTER) {
            if (trackChanges) {
                return this.trackedConnectionWriteOp(command);
            }
            return this.connectionWriteOp(command);
        }
        else {
            final ClientConnectionsEntry entry = this.getEntry(client);
            if (entry != null) {
                return this.slaveConnectionPool.get();
            }
            final RedisConnectionException exception = new RedisConnectionException("Can't find entry for " + client + " command " + command);
            final CompletableFuture<RedisConnection> f = new CompletableFuture<RedisConnection>();
            f.completeExceptionally(exception);
            return f;
        }
    }
    
    public CompletableFuture<RedisPubSubConnection> nextPubSubConnection(final ClientConnectionsEntry entry) {
        if (entry != null) {
            return this.slavePubSubConnectionPool.get(entry);
        }
        if (this.config.getSubscriptionMode() == SubscriptionMode.MASTER) {
            return this.masterPubSubConnectionPool.get();
        }
        if (this.noPubSubSlaves.get()) {
            return this.masterPubSubConnectionPool.get();
        }
        final CompletableFuture<RedisPubSubConnection> future = this.slavePubSubConnectionPool.get();
        return future.handle((r, e) -> {
            if (e != null) {
                if (this.noPubSubSlaves.compareAndSet(false, true)) {
                    this.log.warn("No slaves for master: {} PubSub connections established with the master node.", (Object)this.masterEntry.getClient().getAddr(), (Object)e);
                }
                return this.masterPubSubConnectionPool.get();
            }
            else {
                return CompletableFuture.completedFuture(r);
            }
        }).thenCompose(f -> f);
    }
    
    public void returnPubSubConnection(final RedisPubSubConnection connection) {
        final ClientConnectionsEntry entry = this.getEntry(connection.getRedisClient());
        if (entry == null) {
            connection.closeAsync();
            return;
        }
        entry.returnConnection(connection);
    }
    
    public void releaseWrite(final RedisConnection connection) {
        this.masterEntry.returnConnection(connection);
    }
    
    public void releaseRead(final RedisConnection connection) {
        if (this.config.getReadMode() == ReadMode.MASTER) {
            this.releaseWrite(connection);
            return;
        }
        final ClientConnectionsEntry entry = this.getEntry(connection.getRedisClient());
        if (entry == null) {
            connection.closeAsync();
            return;
        }
        entry.returnConnection(connection);
    }
    
    public void incReference() {
        ++this.references;
    }
    
    public int decReference() {
        return --this.references;
    }
    
    public int getReferences() {
        return this.references;
    }
    
    @Override
    public String toString() {
        return "MasterSlaveEntry [masterEntry=" + this.masterEntry + "]";
    }
    
    private ClientConnectionsEntry freeze(final ClientConnectionsEntry connectionEntry, final ClientConnectionsEntry.FreezeReason freezeReason) {
        if (connectionEntry == null || (connectionEntry.getClient().getConfig().getFailedNodeDetector().isNodeFailed() && connectionEntry.getFreezeReason() == ClientConnectionsEntry.FreezeReason.RECONNECT && freezeReason == ClientConnectionsEntry.FreezeReason.RECONNECT)) {
            return null;
        }
        return connectionEntry.getLock().execute(() -> {
            if (connectionEntry.isFreezed()) {
                return null;
            }
            else if (connectionEntry.getFreezeReason() == null || connectionEntry.getFreezeReason() == ClientConnectionsEntry.FreezeReason.RECONNECT || (freezeReason == ClientConnectionsEntry.FreezeReason.MANAGER && connectionEntry.getFreezeReason() != ClientConnectionsEntry.FreezeReason.MANAGER && connectionEntry.getNodeType() == NodeType.SLAVE)) {
                connectionEntry.setFreezeReason(freezeReason);
                return connectionEntry;
            }
            else {
                return connectionEntry;
            }
        });
    }
    
    private CompletableFuture<Boolean> unfreezeAsync(final RedisURI address) {
        final ClientConnectionsEntry entry = this.getEntry(address);
        if (entry == null) {
            this.log.error("Can't find {} in slaves! Available slaves: {}", (Object)address, (Object)this.client2Entry.keySet());
            return CompletableFuture.completedFuture(false);
        }
        return this.unfreezeAsync(entry, ClientConnectionsEntry.FreezeReason.MANAGER);
    }
    
    private CompletableFuture<Boolean> unfreezeAsync(final InetSocketAddress address) {
        final ClientConnectionsEntry entry = this.getEntry(address);
        if (entry == null) {
            this.log.error("Can't find {} in slaves! Available slaves: {}", (Object)address, (Object)this.client2Entry.keySet());
            return CompletableFuture.completedFuture(false);
        }
        return this.unfreezeAsync(entry, ClientConnectionsEntry.FreezeReason.MANAGER);
    }
    
    private CompletableFuture<Boolean> unfreezeAsync(final ClientConnectionsEntry entry, final ClientConnectionsEntry.FreezeReason freezeReason) {
        return this.unfreezeAsync(entry, freezeReason, 0);
    }
    
    private CompletableFuture<Boolean> unfreezeAsync(final ClientConnectionsEntry entry, final ClientConnectionsEntry.FreezeReason freezeReason, final int retry) {
        return entry.getLock().execute(() -> {
            if (!entry.isFreezed()) {
                return CompletableFuture.completedFuture(false);
            }
            else if ((freezeReason != ClientConnectionsEntry.FreezeReason.RECONNECT || entry.getFreezeReason() == ClientConnectionsEntry.FreezeReason.RECONNECT) && !entry.isInitialized()) {
                entry.setInitialized(true);
                final ArrayList<CompletableFuture<Void>> futures = new ArrayList<CompletableFuture<Void>>(2);
                futures.add(entry.initConnections(this.config.getSlaveConnectionMinimumIdleSize()));
                futures.add(entry.initPubSubConnections(this.config.getSubscriptionConnectionMinimumIdleSize()));
                final CompletableFuture<Void> future = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
                final CompletableFuture<Boolean> f = new CompletableFuture<Boolean>();
                future.whenComplete((r, e) -> {
                    if (e != null) {
                        final int maxAttempts = this.connectionManager.getServiceManager().getConfig().getRetryAttempts();
                        final int retryInterval = this.connectionManager.getServiceManager().getConfig().getRetryInterval();
                        this.log.error("Unable to unfreeze entry: {} attempt: {} of {}", new Object[] { entry, retry, maxAttempts, e });
                        entry.setInitialized((boolean)(0 != 0));
                        if (retry < maxAttempts) {
                            this.connectionManager.getServiceManager().newTimeout(t -> {
                                final CompletableFuture<Boolean> ff = this.unfreezeAsync(entry, freezeReason, retry + 1);
                                this.connectionManager.getServiceManager().transfer(ff, f);
                            }, retryInterval, TimeUnit.MILLISECONDS);
                        }
                        else {
                            f.complete((boolean)(0 != 0));
                        }
                        return;
                    }
                    else {
                        entry.getClient().getConfig().getFailedNodeDetector().onConnectSuccessful();
                        entry.setFreezeReason(null);
                        this.log.debug("Unfreezed entry: {} after {} attempts", (Object)entry, (Object)retry);
                        f.complete((boolean)(1 != 0));
                        return;
                    }
                });
                return f;
            }
            else {
                return CompletableFuture.completedFuture(false);
            }
        });
    }
    
    public ClientConnectionsEntry getEntry() {
        return this.masterEntry;
    }
    
    public int getAvailableSlaves() {
        return this.availableSlaves;
    }
    
    public void setAvailableSlaves(final int slaves) {
        this.availableSlaves = slaves;
    }
}
