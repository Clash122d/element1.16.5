// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import java.util.Collections;
import java.util.function.BinaryOperator;
import java.util.Comparator;
import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.pubsub.PublishSubscribeService;
import java.util.BitSet;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.HashMap;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.redisson.cluster.ClusterSlotRange;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.concurrent.atomic.AtomicReference;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisException;
import ru.elementcraft.commons.__libraries__.org.redisson.config.ReadMode;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClientConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NodeType;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.net.InetSocketAddress;
import java.util.concurrent.CompletionStage;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnectionException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ClusterNodesDecoder;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import ru.elementcraft.commons.__libraries__.org.redisson.config.BaseConfig;
import java.util.ArrayList;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.redisson.config.MasterSlaveServersConfig;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.config.BaseMasterSlaveServersConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import ru.elementcraft.commons.__libraries__.org.redisson.config.ClusterServersConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import java.util.concurrent.atomic.AtomicReferenceArray;
import ru.elementcraft.commons.__libraries__.org.redisson.cluster.ClusterNodeInfo;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisStrictCommand;
import io.netty.util.Timeout;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import ru.elementcraft.commons.__libraries__.org.redisson.cluster.ClusterPartition;
import java.util.Map;
import org.slf4j.Logger;

public class ClusterConnectionManager extends MasterSlaveConnectionManager
{
    private final Logger log;
    private final Map<Integer, ClusterPartition> lastPartitions;
    private final Map<RedisURI, ClusterPartition> lastUri2Partition;
    private volatile Timeout monitorFuture;
    private volatile RedisURI lastClusterNode;
    private RedisStrictCommand<List<ClusterNodeInfo>> clusterNodesCommand;
    private String configEndpointHostName;
    private final AtomicReferenceArray<MasterSlaveEntry> slot2entry;
    private final Map<RedisClient, MasterSlaveEntry> client2entry;
    private ClusterServersConfig cfg;
    
    ClusterConnectionManager(final ClusterServersConfig cfg, final Config configCopy) {
        super(cfg, configCopy);
        this.log = LoggerFactory.getLogger((Class)this.getClass());
        this.lastPartitions = new ConcurrentHashMap<Integer, ClusterPartition>();
        this.lastUri2Partition = new ConcurrentHashMap<RedisURI, ClusterPartition>();
        this.slot2entry = new AtomicReferenceArray<MasterSlaveEntry>(16384);
        this.client2entry = new ConcurrentHashMap<RedisClient, MasterSlaveEntry>();
        this.serviceManager.setNatMapper(cfg.getNatMapper());
    }
    
    @Override
    protected MasterSlaveServersConfig create(final BaseMasterSlaveServersConfig<?> cfg) {
        this.cfg = (ClusterServersConfig)cfg;
        return super.create(cfg);
    }
    
    public void doConnect(final Function<RedisURI, String> hostnameMapper) {
        if (this.cfg.getScanInterval() <= 0) {
            throw new IllegalArgumentException("scanInterval setting can't be 0 or less");
        }
        if (this.cfg.getNodeAddresses().isEmpty()) {
            throw new IllegalArgumentException("At least one cluster node should be defined!");
        }
        Throwable lastException = null;
        final List<String> failedMasters = new ArrayList<String>();
        boolean skipCommandsDetection = false;
        for (final String address : this.cfg.getNodeAddresses()) {
            final RedisURI addr = new RedisURI(address);
            final CompletionStage<RedisConnection> connectionFuture = this.connectToNode(this.cfg, addr, addr.getHost());
            try {
                final RedisConnection connection = connectionFuture.toCompletableFuture().get(this.config.getConnectTimeout(), TimeUnit.MILLISECONDS);
                if (this.cfg.getNodeAddresses().size() == 1 && !addr.isIP()) {
                    this.configEndpointHostName = addr.getHost();
                }
                this.clusterNodesCommand = new RedisStrictCommand<List<ClusterNodeInfo>>("CLUSTER", "NODES", (MultiDecoder<List<ClusterNodeInfo>>)new ObjectDecoder((Decoder<Object>)new ClusterNodesDecoder(addr.getScheme())));
                if (!skipCommandsDetection) {
                    this.subscribeService.checkShardingSupport(this.cfg.getShardedSubscriptionMode(), connection);
                    this.subscribeService.checkPatternSupport(connection);
                    skipCommandsDetection = true;
                }
                final List<ClusterNodeInfo> nodes = connection.sync(this.clusterNodesCommand, new Object[0]);
                final StringBuilder nodesValue = new StringBuilder();
                for (final ClusterNodeInfo clusterNodeInfo : nodes) {
                    nodesValue.append(clusterNodeInfo.getNodeInfo()).append("\n");
                }
                this.log.info("Redis cluster nodes configuration got from {}:\n{}", (Object)connection.getRedisClient().getAddr(), (Object)nodesValue);
                this.lastClusterNode = addr;
                final CompletableFuture<Collection<ClusterPartition>> partitionsFuture = this.parsePartitions(nodes);
                Collection<ClusterPartition> partitions;
                try {
                    partitions = partitionsFuture.join();
                }
                catch (final CompletionException e) {
                    lastException = e.getCause();
                    break;
                }
                final List<CompletableFuture<Void>> masterFutures = new ArrayList<CompletableFuture<Void>>();
                for (final ClusterPartition partition : partitions) {
                    if (partition.isMasterFail()) {
                        failedMasters.add(partition.getMasterAddress().toString());
                    }
                    else {
                        if (partition.getMasterAddress() == null) {
                            throw new IllegalStateException("Master node: " + partition.getNodeId() + " doesn't have an address.");
                        }
                        final CompletionStage<Void> masterFuture = this.addMasterEntry(partition, this.cfg);
                        masterFutures.add(masterFuture.toCompletableFuture());
                    }
                }
                final CompletableFuture<Void> masterFuture2 = CompletableFuture.allOf((CompletableFuture<?>[])masterFutures.toArray(new CompletableFuture[0]));
                try {
                    masterFuture2.join();
                }
                catch (final CompletionException e2) {
                    lastException = e2.getCause();
                }
            }
            catch (final Exception e3) {
                if (e3 instanceof CompletionException) {
                    e3 = (Exception)e3.getCause();
                }
                lastException = e3;
                this.log.warn(e3.getMessage());
                continue;
            }
            break;
        }
        if (this.lastPartitions.isEmpty()) {
            this.internalShutdown();
            if (failedMasters.isEmpty()) {
                throw new RedisConnectionException("Can't connect to servers!", lastException);
            }
            throw new RedisConnectionException("Can't connect to servers! Failed masters according to cluster status: " + failedMasters, lastException);
        }
        else {
            if (!this.cfg.isCheckSlotsCoverage() || this.lastPartitions.size() == 16384) {
                this.scheduleClusterChangeCheck(this.cfg);
                return;
            }
            this.internalShutdown();
            if (failedMasters.isEmpty()) {
                throw new RedisConnectionException("Not all slots covered! Only " + this.lastPartitions.size() + " slots are available. Set checkSlotsCoverage = false to avoid this check.", lastException);
            }
            throw new RedisConnectionException("Not all slots covered! Only " + this.lastPartitions.size() + " slots are available. Set checkSlotsCoverage = false to avoid this check. Failed masters according to cluster status: " + failedMasters, lastException);
        }
    }
    
    @Override
    public Collection<MasterSlaveEntry> getEntrySet() {
        this.lazyConnect();
        return this.client2entry.values();
    }
    
    @Override
    public MasterSlaveEntry getEntry(final RedisURI addr) {
        this.lazyConnect();
        for (final MasterSlaveEntry entry : this.client2entry.values()) {
            if (addr.equals(entry.getClient().getAddr())) {
                return entry;
            }
            if (entry.hasSlave(addr)) {
                return entry;
            }
        }
        return null;
    }
    
    @Override
    public MasterSlaveEntry getEntry(final RedisClient redisClient) {
        this.lazyConnect();
        final MasterSlaveEntry entry = this.client2entry.get(redisClient);
        if (entry != null) {
            return entry;
        }
        for (final MasterSlaveEntry mentry : this.client2entry.values()) {
            if (mentry.hasSlave(redisClient)) {
                return mentry;
            }
        }
        return null;
    }
    
    @Override
    public MasterSlaveEntry getEntry(final InetSocketAddress address) {
        this.lazyConnect();
        for (final MasterSlaveEntry entry : this.client2entry.values()) {
            final InetSocketAddress addr = entry.getClient().getAddr();
            if (addr.getAddress().equals(address.getAddress()) && addr.getPort() == address.getPort()) {
                return entry;
            }
            if (entry.hasSlave(address)) {
                return entry;
            }
        }
        return null;
    }
    
    @Override
    protected CompletableFuture<RedisClient> changeMaster(final int slot, final RedisURI address) {
        final MasterSlaveEntry entry = this.getEntry(slot);
        final RedisClient oldClient = entry.getClient();
        final CompletableFuture<RedisClient> future = super.changeMaster(slot, address);
        return future.thenApply(res -> {
            this.client2entry.remove(oldClient);
            this.client2entry.put(entry.getClient(), entry);
            return res;
        });
    }
    
    @Override
    public MasterSlaveEntry getEntry(final int slot) {
        this.lazyConnect();
        return this.slot2entry.get(slot);
    }
    
    private void addEntry(final Integer slot, final MasterSlaveEntry entry) {
        final MasterSlaveEntry oldEntry = this.slot2entry.getAndSet(slot, entry);
        if (oldEntry != entry) {
            entry.incReference();
            this.shutdownEntry(oldEntry);
        }
        this.client2entry.put(entry.getClient(), entry);
    }
    
    private void removeEntry(final Integer slot) {
        final MasterSlaveEntry entry = this.slot2entry.getAndSet(slot, null);
        this.shutdownEntry(entry);
    }
    
    private void removeEntry(final Integer slot, final MasterSlaveEntry entry) {
        if (this.slot2entry.compareAndSet(slot, entry, null)) {
            this.shutdownEntry(entry);
        }
    }
    
    private void shutdownEntry(final MasterSlaveEntry entry) {
        if (entry != null && entry.decReference() == 0) {
            entry.getAllEntries().forEach(e -> {
                final RedisURI uri2 = new RedisURI(e.getClient().getConfig().getAddress().getScheme(), e.getClient().getAddr().getAddress().getHostAddress(), e.getClient().getAddr().getPort());
                this.disconnectNode(uri2);
                e.nodeDown();
                return;
            });
            entry.masterDown();
            entry.shutdownAsync();
            this.subscribeService.remove(entry);
            final RedisURI uri = new RedisURI(entry.getClient().getConfig().getAddress().getScheme(), entry.getClient().getAddr().getAddress().getHostAddress(), entry.getClient().getAddr().getPort());
            this.disconnectNode(uri);
            this.client2entry.remove(entry.getClient());
            final String slaves = entry.getAllEntries().stream().filter(e -> !e.getClient().getAddr().equals(entry.getClient().getAddr())).map(e -> e.getClient().toString()).collect((Collector<? super Object, ?, String>)Collectors.joining(","));
            this.log.info("{} master and related slaves: {} removed", (Object)entry.getClient().getAddr(), (Object)slaves);
        }
    }
    
    @Override
    protected RedisClientConfig createRedisConfig(final NodeType type, final RedisURI address, final int timeout, final int commandTimeout, final String sslHostname) {
        final RedisClientConfig result = super.createRedisConfig(type, address, timeout, commandTimeout, sslHostname);
        result.setReadOnly(type == NodeType.SLAVE && this.config.getReadMode() != ReadMode.MASTER);
        return result;
    }
    
    private CompletionStage<Void> addMasterEntry(final ClusterPartition partition, final ClusterServersConfig cfg) {
        if (partition.isMasterFail()) {
            RedisException e = new RedisException("Failed to add master: " + partition.getMasterAddress() + " for slot ranges: " + partition.getSlotRanges() + ". Reason - server has FAIL flag");
            if (partition.getSlotsAmount() == 0) {
                e = new RedisException("Failed to add master: " + partition.getMasterAddress() + ". Reason - server has FAIL flag");
            }
            final CompletableFuture<Void> result = new CompletableFuture<Void>();
            result.completeExceptionally(e);
            return result;
        }
        final CompletionStage<RedisConnection> connectionFuture = this.connectToNode(cfg, partition.getMasterAddress(), this.configEndpointHostName);
        return connectionFuture.thenCompose(connection -> {
            final MasterSlaveServersConfig config = this.create(cfg);
            config.setMasterAddress(partition.getMasterAddress().toString());
            MasterSlaveEntry entry;
            if (config.isSlaveNotUsed()) {
                entry = new SingleEntry(this, config);
            }
            else {
                final Set<String> slaveAddresses = partition.getSlaveAddresses().stream().filter(r -> !partition.getFailedSlaveAddresses().contains(r)).map(r -> r.toString()).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
                config.setSlaveAddresses(slaveAddresses);
                entry = new MasterSlaveEntry(this, config);
            }
            final CompletableFuture<RedisClient> f = entry.setupMasterEntry(new RedisURI(config.getMasterAddress()), this.configEndpointHostName);
            return f.thenCompose(masterClient -> {
                partition.getSlots().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Integer slot = iterator.next();
                    this.addEntry(slot, entry);
                    this.addPartition(slot, partition);
                }
                if (partition.getSlotsAmount() > 0) {
                    this.lastUri2Partition.put(partition.getMasterAddress(), partition);
                }
                if (!config.isSlaveNotUsed()) {
                    final CompletableFuture<Void> fs = entry.initSlaveBalancer(r -> this.configEndpointHostName);
                    return fs.thenAccept(r -> {
                        if (!partition.getSlaveAddresses().isEmpty()) {
                            this.log.info("slaves: {} added for master: {} slot ranges: {}", new Object[] { partition.getSlaveAddresses(), partition.getMasterAddress(), partition.getSlotRanges() });
                            if (!partition.getFailedSlaveAddresses().isEmpty()) {
                                this.log.warn("slaves: {} down for master: {} slot ranges: {}", new Object[] { partition.getFailedSlaveAddresses(), partition.getMasterAddress(), partition.getSlotRanges() });
                            }
                        }
                        this.log.info("master: {} added for slot ranges: {}", (Object)partition.getMasterAddress(), (Object)partition.getSlotRanges());
                    });
                }
                else {
                    this.log.info("master: {} added for slot ranges: {}", (Object)partition.getMasterAddress(), (Object)partition.getSlotRanges());
                    return CompletableFuture.completedFuture((Void)null);
                }
            });
        });
    }
    
    private void addPartition(final Integer slot, final ClusterPartition partition) {
        partition.incReference();
        final ClusterPartition prevPartiton = this.lastPartitions.put(slot, partition);
        if (prevPartiton != null && prevPartiton.decReference() == 0) {
            this.lastUri2Partition.remove(prevPartiton.getMasterAddress());
        }
    }
    
    private void scheduleClusterChangeCheck(final ClusterServersConfig cfg) {
        this.monitorFuture = this.serviceManager.newTimeout(t -> {
            if (this.configEndpointHostName != null) {
                final String address = cfg.getNodeAddresses().iterator().next();
                final RedisURI uri = new RedisURI(address);
                final CompletableFuture<List<RedisURI>> allNodes = this.serviceManager.resolveAll(uri);
                final List<RedisURI> nodes;
                allNodes.whenComplete((nodes, ex) -> {
                    this.log.debug("{} resolved to {}", (Object)uri, (Object)nodes);
                    final AtomicReference<Throwable> lastException2 = new AtomicReference<Throwable>(ex);
                    if (ex != null) {
                        this.checkClusterState(cfg, Collections.emptyIterator(), lastException2, nodes);
                    }
                    else {
                        final Iterator<RedisURI> nodesIterator2 = nodes.iterator();
                        this.checkClusterState(cfg, nodesIterator2, lastException2, nodes);
                    }
                });
            }
            else {
                final AtomicReference<Throwable> lastException = new AtomicReference<Throwable>();
                final List<RedisURI> nodes = new ArrayList<RedisURI>();
                final List<RedisURI> slaves = new ArrayList<RedisURI>();
                for (final ClusterPartition partition : this.getLastPartitions()) {
                    if (!partition.isMasterFail()) {
                        nodes.add(partition.getMasterAddress());
                    }
                    final Set<RedisURI> partitionSlaves = new HashSet<RedisURI>(partition.getSlaveAddresses());
                    partitionSlaves.removeAll(partition.getFailedSlaveAddresses());
                    slaves.addAll(partitionSlaves);
                }
                Collections.shuffle(nodes);
                Collections.shuffle(slaves);
                nodes.addAll(slaves);
                final Iterator<RedisURI> nodesIterator = nodes.iterator();
                this.checkClusterState(cfg, nodesIterator, lastException, nodes);
            }
        }, cfg.getScanInterval(), TimeUnit.MILLISECONDS);
    }
    
    private void checkClusterState(final ClusterServersConfig cfg, final Iterator<RedisURI> iterator, final AtomicReference<Throwable> lastException, final List<RedisURI> allNodes) {
        if (!iterator.hasNext()) {
            if (lastException.get() != null) {
                this.log.error("Can't update cluster state using nodes: {}. A new attempt will be made.", (Object)allNodes, (Object)lastException.getAndSet(null));
            }
            this.scheduleClusterChangeCheck(cfg);
            return;
        }
        if (this.serviceManager.isShuttingDown()) {
            return;
        }
        final RedisURI uri = iterator.next();
        final CompletionStage<RedisConnection> connectionFuture = this.connectToNode(cfg, uri, this.configEndpointHostName);
        connectionFuture.whenComplete((connection, e) -> {
            if (e != null) {
                if (!lastException.compareAndSet(null, e)) {
                    lastException.get().addSuppressed(e);
                }
                this.checkClusterState(cfg, iterator, lastException, allNodes);
            }
            else {
                this.updateClusterState(cfg, connection, iterator, uri, lastException, allNodes);
            }
        });
    }
    
    private void updateClusterState(final ClusterServersConfig cfg, final RedisConnection connection, final Iterator<RedisURI> iterator, final RedisURI uri, final AtomicReference<Throwable> lastException, final List<RedisURI> allNodes) {
        final RFuture<List<ClusterNodeInfo>> future = connection.async(StringCodec.INSTANCE, this.clusterNodesCommand, new Object[0]);
        future.whenComplete((nodes, e) -> {
            if (e != null) {
                if (!lastException.compareAndSet(null, e)) {
                    lastException.get().addSuppressed(e);
                }
                this.checkClusterState(cfg, iterator, lastException, allNodes);
            }
            else if (nodes.isEmpty()) {
                this.log.debug("cluster nodes state got from {}: doesn't contain any nodes", (Object)connection.getRedisClient().getAddr());
                this.checkClusterState(cfg, iterator, lastException, allNodes);
            }
            else {
                this.lastClusterNode = uri;
                if (this.log.isDebugEnabled()) {
                    final StringBuilder nodesValue = new StringBuilder();
                    nodes.iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final ClusterNodeInfo clusterNodeInfo = iterator2.next();
                        nodesValue.append(clusterNodeInfo.getNodeInfo()).append("\n");
                    }
                    this.log.debug("Cluster nodes state got from {}:\n{}", (Object)connection.getRedisClient().getAddr(), (Object)nodesValue);
                    this.serviceManager.setLastClusterNodes(nodesValue.toString());
                }
                final CompletableFuture<Collection<ClusterPartition>> newPartitionsFuture = this.parsePartitions(nodes);
                newPartitionsFuture.whenComplete((r, ex) -> {
                    if (ex != null) {
                        final StringBuilder nodesValue2 = new StringBuilder();
                        nodes.iterator();
                        final Iterator iterator3;
                        while (iterator3.hasNext()) {
                            final ClusterNodeInfo clusterNodeInfo2 = iterator3.next();
                            nodesValue2.append(clusterNodeInfo2.getNodeInfo()).append("\n");
                        }
                        this.log.error("Unable to parse cluster nodes state got from: {}:\n{}", new Object[] { connection.getRedisClient().getAddr(), nodesValue2, ex });
                        if (!lastException.compareAndSet(null, ex)) {
                            lastException.get().addSuppressed(ex);
                        }
                        this.checkClusterState(cfg, iterator, lastException, allNodes);
                    }
                }).thenCompose(newPartitions -> this.checkMasterNodesChange(cfg, newPartitions)).thenCompose(r -> newPartitionsFuture).thenCompose(newPartitions -> this.checkSlaveNodesChange(newPartitions)).thenCompose(r -> newPartitionsFuture).whenComplete((newPartitions, ex) -> {
                    if (newPartitions != null && !newPartitions.isEmpty()) {
                        try {
                            this.checkSlotsMigration(newPartitions);
                            this.checkSlotsChange(newPartitions);
                        }
                        catch (final Exception exc) {
                            this.log.error(exc.getMessage(), (Throwable)exc);
                        }
                    }
                    if (ex != null) {
                        this.log.error(ex.getMessage(), ex);
                    }
                    this.scheduleClusterChangeCheck(cfg);
                });
            }
        });
    }
    
    private CompletableFuture<Void> checkSlaveNodesChange(final Collection<ClusterPartition> newPartitions) {
        final List<CompletableFuture<?>> futures = new ArrayList<CompletableFuture<?>>();
        for (final ClusterPartition newPart : newPartitions) {
            final ClusterPartition currentPart = this.lastUri2Partition.get(newPart.getMasterAddress());
            if (currentPart == null) {
                continue;
            }
            final MasterSlaveEntry entry = this.getEntry(currentPart.getSlotRanges().iterator().next().getStartSlot());
            final CompletableFuture<Set<RedisURI>> addedSlavesFuture = this.addRemoveSlaves(entry, currentPart, newPart);
            final CompletableFuture<Void> f = addedSlavesFuture.thenCompose(addedSlaves -> this.upDownSlaves(entry, currentPart, newPart, addedSlaves));
            futures.add(f);
        }
        return CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0])).exceptionally(e -> {
            if (e != null) {
                this.log.error("Unable to add/remove slave nodes", e);
            }
            return null;
        });
    }
    
    private CompletableFuture<Void> upDownSlaves(final MasterSlaveEntry entry, final ClusterPartition currentPart, final ClusterPartition newPart, final Set<RedisURI> addedSlaves) {
        final List<CompletableFuture<?>> futures = new ArrayList<CompletableFuture<?>>();
        final List<RedisURI> nonFailedSlaves = currentPart.getFailedSlaveAddresses().stream().filter(uri -> !addedSlaves.contains(uri) && !newPart.getFailedSlaveAddresses().contains(uri)).collect((Collector<? super Object, ?, List<RedisURI>>)Collectors.toList());
        nonFailedSlaves.forEach(uri -> {
            if (entry.hasSlave(uri)) {
                final CompletableFuture<Boolean> f = entry.slaveUpNoMasterExclusionAsync(uri);
                final CompletableFuture<Boolean> f2 = f.thenApply(v -> {
                    if (v) {
                        this.log.info("slave: {} is up for slot ranges: {}", (Object)uri, (Object)currentPart.getSlotRanges());
                        currentPart.removeFailedSlaveAddress(uri);
                        entry.excludeMasterFromSlaves(uri);
                    }
                    return (Boolean)(Boolean)v;
                });
                futures.add(f2);
            }
            return;
        });
        newPart.getFailedSlaveAddresses().stream().filter(uri -> !currentPart.getFailedSlaveAddresses().contains(uri)).forEach(uri -> {
            currentPart.addFailedSlaveAddress(uri);
            final boolean slaveDown = entry.slaveDown(uri);
            if (this.config.isSlaveNotUsed() || slaveDown) {
                this.disconnectNode(uri);
                this.log.warn("slave: {} has down for slot ranges: {}", (Object)uri, (Object)currentPart.getSlotRanges());
            }
            return;
        });
        return CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
    }
    
    private CompletableFuture<Set<RedisURI>> addRemoveSlaves(final MasterSlaveEntry entry, final ClusterPartition currentPart, final ClusterPartition newPart) {
        final Set<RedisURI> removedSlaves = new HashSet<RedisURI>(currentPart.getSlaveAddresses());
        removedSlaves.removeAll(newPart.getSlaveAddresses());
        if (!removedSlaves.isEmpty()) {
            this.log.info("removed slaves detected for master {}. current slaves {} last slaves {}", new Object[] { currentPart.getMasterAddress(), currentPart.getSlaveAddresses(), newPart.getSlaveAddresses() });
        }
        final Iterator<RedisURI> iterator = removedSlaves.iterator();
        RedisURI uri = null;
        while (iterator.hasNext()) {
            uri = iterator.next();
            currentPart.removeSlaveAddress(uri);
            final boolean slaveDown = entry.slaveDown(uri);
            if (this.config.isSlaveNotUsed() || slaveDown) {
                this.disconnectNode(uri);
                this.log.info("slave {} removed for master {} and slot ranges: {}", new Object[] { currentPart.getMasterAddress(), uri, currentPart.getSlotRanges() });
            }
        }
        final Set<RedisURI> addedSlaves = newPart.getSlaveAddresses().stream().filter(uri -> !currentPart.getSlaveAddresses().contains(uri) && !newPart.getFailedSlaveAddresses().contains(uri)).collect((Collector<? super Object, ?, Set<RedisURI>>)Collectors.toSet());
        if (!addedSlaves.isEmpty()) {
            this.log.info("added slaves detected for master {}. current slaves {} last slaves {} last failed slaves {}", new Object[] { currentPart.getMasterAddress(), currentPart.getSlaveAddresses(), newPart.getSlaveAddresses(), newPart.getFailedSlaveAddresses() });
        }
        final List<CompletableFuture<?>> futures = new ArrayList<CompletableFuture<?>>();
        for (final RedisURI uri2 : addedSlaves) {
            final ClientConnectionsEntry slaveEntry = entry.getEntry(uri2);
            if (slaveEntry != null) {
                CompletableFuture<Boolean> slaveUpFuture = entry.slaveUpNoMasterExclusionAsync(uri2);
                slaveUpFuture = slaveUpFuture.thenApply(v -> {
                    if (v) {
                        currentPart.addSlaveAddress(uri);
                        this.log.info("slave: {} unfreezed for master {} and slot ranges: {}", new Object[] { currentPart.getMasterAddress(), uri, currentPart.getSlotRanges() });
                        entry.excludeMasterFromSlaves(uri);
                    }
                    return v;
                });
                futures.add(slaveUpFuture);
            }
            else {
                if (this.config.isSlaveNotUsed()) {
                    continue;
                }
                final CompletableFuture<Void> slaveUpFuture2 = entry.addSlave(uri2, this.configEndpointHostName);
                final CompletableFuture<Void> f = slaveUpFuture2.thenAccept(res -> {
                    currentPart.addSlaveAddress(uri);
                    this.log.info("slave: {} added for master {} and slot ranges: {}", new Object[] { currentPart.getMasterAddress(), uri, currentPart.getSlotRanges() });
                    entry.excludeMasterFromSlaves(uri);
                    return;
                });
                futures.add(f);
            }
        }
        final CompletableFuture<Void> f2 = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
        return f2.thenApply(r -> addedSlaves);
    }
    
    private ClusterPartition find(final Collection<ClusterPartition> partitions, final Integer slot) {
        return partitions.stream().filter(p -> p.hasSlot(slot)).findFirst().orElseThrow(() -> {
            new IllegalStateException("Unable to find partition with slot " + slot);
            return;
        });
    }
    
    private CompletableFuture<Void> checkMasterNodesChange(final ClusterServersConfig cfg, final Collection<ClusterPartition> newPartitions) {
        final Map<RedisURI, ClusterPartition> addedPartitions = new HashMap<RedisURI, ClusterPartition>();
        final Set<RedisURI> mastersElected = new HashSet<RedisURI>();
        final List<CompletableFuture<?>> futures = new ArrayList<CompletableFuture<?>>();
        for (final ClusterPartition newPart : newPartitions) {
            if (newPart.getSlotsAmount() == 0) {
                continue;
            }
            final ClusterPartition currentPart = this.lastUri2Partition.get(newPart.getMasterAddress());
            final boolean masterFound = currentPart != null;
            if (masterFound && newPart.isMasterFail()) {
                for (final Integer slot : currentPart.getSlots()) {
                    final ClusterPartition newMasterPart = this.find(newPartitions, slot);
                    if (!Objects.equals(newMasterPart.getMasterAddress(), currentPart.getMasterAddress())) {
                        final RedisURI newUri = newMasterPart.getMasterAddress();
                        final RedisURI oldUri = currentPart.getMasterAddress();
                        mastersElected.add(newUri);
                        final CompletableFuture<RedisClient> future = this.changeMaster(slot, newUri);
                        currentPart.setMasterAddress(newUri);
                        final CompletableFuture<RedisClient> f = future.whenComplete((res, e) -> {
                            if (e != null) {
                                currentPart.setMasterAddress(oldUri);
                            }
                            else {
                                this.disconnectNode(oldUri);
                            }
                            return;
                        });
                        futures.add(f);
                    }
                }
            }
            if (masterFound || newPart.isMasterFail()) {
                continue;
            }
            addedPartitions.put(newPart.getMasterAddress(), newPart);
        }
        addedPartitions.keySet().removeAll(mastersElected);
        for (final ClusterPartition newPart : addedPartitions.values()) {
            final CompletionStage<Void> future2 = this.addMasterEntry(newPart, cfg);
            futures.add(future2.toCompletableFuture());
        }
        return CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0])).exceptionally(e -> {
            if (e != null) {
                this.log.error("Unable to add/change master node", e);
            }
            return null;
        });
    }
    
    private void checkSlotsChange(final Collection<ClusterPartition> newPartitions) {
        final int newSlotsAmount = newPartitions.stream().mapToInt(ClusterPartition::getSlotsAmount).sum();
        if (newSlotsAmount == this.lastPartitions.size() && this.lastPartitions.size() == 16384) {
            return;
        }
        ClusterPartition p = null;
        final Set<Integer> removedSlots = this.lastPartitions.keySet().stream().filter(s -> newPartitions.stream().noneMatch(p -> p.hasSlot(s))).collect((Collector<? super Object, ?, Set<Integer>>)Collectors.toSet());
        for (final Integer slot : removedSlots) {
            p = this.lastPartitions.remove(slot);
            if (p != null && p.decReference() == 0 && this.lastUri2Partition.size() > 1) {
                this.lastUri2Partition.remove(p.getMasterAddress());
            }
            this.removeEntry(slot);
        }
        if (!removedSlots.isEmpty()) {
            this.log.info("{} slots removed", (Object)removedSlots.size());
        }
        Integer addedSlots = 0;
        for (final ClusterPartition clusterPartition : newPartitions) {
            final MasterSlaveEntry entry = this.getEntry(clusterPartition.getMasterAddress());
            for (final Integer slot2 : clusterPartition.getSlots()) {
                if (this.lastPartitions.containsKey(slot2)) {
                    continue;
                }
                if (entry == null) {
                    continue;
                }
                this.addEntry(slot2, entry);
                this.addPartition(slot2, clusterPartition);
                this.lastUri2Partition.put(clusterPartition.getMasterAddress(), clusterPartition);
                ++addedSlots;
            }
        }
        if (addedSlots > 0) {
            this.log.info("{} slots added", (Object)addedSlots);
        }
    }
    
    private void checkSlotsMigration(final Collection<ClusterPartition> newPartitions) {
        final Collection<ClusterPartition> clusterLastPartitions = this.getLastPartitions();
        final Map<String, MasterSlaveEntry> nodeEntries = clusterLastPartitions.stream().collect(Collectors.toMap(p -> p.getNodeId(), p -> this.getEntry(p.getSlotRanges().iterator().next().getStartSlot())));
        final Set<Integer> changedSlots = new HashSet<Integer>();
        for (final ClusterPartition currentPartition : clusterLastPartitions) {
            final String nodeId = currentPartition.getNodeId();
            for (final ClusterPartition newPartition : newPartitions) {
                if (Objects.equals(nodeId, newPartition.getNodeId())) {
                    if (newPartition.getSlotRanges().equals(currentPartition.getSlotRanges())) {
                        continue;
                    }
                    final MasterSlaveEntry entry = nodeEntries.get(nodeId);
                    final BitSet addedSlots = newPartition.copySlots();
                    addedSlots.andNot(currentPartition.slots());
                    addedSlots.stream().forEach(slot -> {
                        this.addEntry(slot, entry);
                        this.addPartition(slot, currentPartition);
                        changedSlots.add(slot);
                        return;
                    });
                    if (!addedSlots.isEmpty()) {
                        this.lastUri2Partition.put(currentPartition.getMasterAddress(), currentPartition);
                        this.log.info("{} slots added to {}", (Object)addedSlots.cardinality(), (Object)currentPartition.getMasterAddress());
                    }
                    final BitSet removedSlots = currentPartition.copySlots();
                    removedSlots.andNot(newPartition.slots());
                    removedSlots.stream().forEach(slot -> {
                        if (this.lastPartitions.remove(slot, currentPartition)) {
                            if (currentPartition.decReference() == 0 && this.lastUri2Partition.size() > 1) {
                                this.lastUri2Partition.remove(currentPartition.getMasterAddress());
                            }
                            this.removeEntry(slot, entry);
                            changedSlots.add(slot);
                        }
                        return;
                    });
                    if (!removedSlots.isEmpty()) {
                        this.log.info("{} slots removed from {}", (Object)removedSlots.cardinality(), (Object)currentPartition.getMasterAddress());
                    }
                    if (!addedSlots.isEmpty() || !removedSlots.isEmpty()) {
                        currentPartition.updateSlotRanges(newPartition.getSlotRanges(), newPartition.slots());
                        break;
                    }
                    break;
                }
            }
        }
        final Set<Integer> set = changedSlots;
        final PublishSubscribeService subscribeService = this.subscribeService;
        Objects.requireNonNull(subscribeService);
        set.forEach(subscribeService::reattachPubSub);
    }
    
    private int indexOf(final byte[] array, final byte element) {
        for (int i = 0; i < array.length; ++i) {
            if (array[i] == element) {
                return i;
            }
        }
        return -1;
    }
    
    @Override
    public int calcSlot(byte[] key) {
        if (key == null) {
            return 0;
        }
        final int start = this.indexOf(key, (byte)123);
        if (start != -1) {
            final int end = this.indexOf(key, (byte)125);
            if (end != -1 && start + 1 < end) {
                key = Arrays.copyOfRange(key, start + 1, end);
            }
        }
        final int result = CRC16.crc16(key) % 16384;
        return result;
    }
    
    @Override
    public int calcSlot(ByteBuf key) {
        if (key == null) {
            return 0;
        }
        final int start = key.indexOf(key.readerIndex(), key.readerIndex() + key.readableBytes(), (byte)123);
        if (start != -1) {
            final int end = key.indexOf(start + 1, key.readerIndex() + key.readableBytes(), (byte)125);
            if (end != -1 && start + 1 < end) {
                key = key.slice(start + 1, end - start - 1);
            }
        }
        final int result = CRC16.crc16(key) % 16384;
        this.log.debug("slot {} for {}", (Object)result, (Object)key);
        return result;
    }
    
    @Override
    public int calcSlot(String key) {
        if (key == null) {
            return 0;
        }
        final int start = key.indexOf(123);
        if (start != -1) {
            final int end = key.indexOf(125);
            if (end != -1 && start + 1 < end) {
                key = key.substring(start + 1, end);
            }
        }
        final int result = CRC16.crc16(key.getBytes()) % 16384;
        this.log.debug("slot {} for {}", (Object)result, (Object)key);
        return result;
    }
    
    private CompletableFuture<Collection<ClusterPartition>> parsePartitions(final List<ClusterNodeInfo> nodes) {
        final Map<String, ClusterPartition> partitions = new ConcurrentHashMap<String, ClusterPartition>();
        final List<CompletableFuture<Void>> futures = new ArrayList<CompletableFuture<Void>>();
        for (final ClusterNodeInfo clusterNodeInfo : nodes) {
            if (!clusterNodeInfo.containsFlag(ClusterNodeInfo.Flag.NOADDR) && !clusterNodeInfo.containsFlag(ClusterNodeInfo.Flag.HANDSHAKE) && clusterNodeInfo.getAddress() != null) {
                if (clusterNodeInfo.getSlotRanges().isEmpty() && clusterNodeInfo.containsFlag(ClusterNodeInfo.Flag.MASTER)) {
                    continue;
                }
                String masterId;
                if (clusterNodeInfo.containsFlag(ClusterNodeInfo.Flag.SLAVE)) {
                    masterId = clusterNodeInfo.getSlaveOf();
                }
                else {
                    masterId = clusterNodeInfo.getNodeId();
                }
                if (masterId == null) {
                    continue;
                }
                final CompletableFuture<List<RedisURI>> ipsFuture = this.serviceManager.resolveAll(clusterNodeInfo.getAddress());
                final CompletableFuture<Void> f = ipsFuture.thenAccept(addresses -> {
                    final int index = 0;
                    if (addresses.size() > 1) {
                        addresses.sort(Comparator.comparing((Function<? super E, ? extends Comparable>)RedisURI::getHost));
                    }
                    RedisURI address = addresses.get(index);
                    if (addresses.size() > 1) {
                        addresses.iterator();
                        final Iterator iterator2;
                        while (iterator2.hasNext()) {
                            final RedisURI addr = iterator2.next();
                            this.lastUri2Partition.values().iterator();
                            final Iterator iterator3;
                            while (iterator3.hasNext()) {
                                final ClusterPartition value = iterator3.next();
                                if (value.getNodeId().equals(clusterNodeInfo.getNodeId()) && value.getMasterAddress().equals(addr)) {
                                    address = addr;
                                    break;
                                }
                            }
                        }
                    }
                    if (addresses.size() == 1) {
                        if (!clusterNodeInfo.getAddress().equals(address)) {
                            this.log.debug("{} resolved to {}", (Object)clusterNodeInfo.getAddress(), (Object)address);
                        }
                    }
                    else {
                        this.log.debug("{} resolved to {} and {} selected", new Object[] { clusterNodeInfo.getAddress(), addresses, address });
                    }
                    if (clusterNodeInfo.containsFlag(ClusterNodeInfo.Flag.SLAVE)) {
                        final ClusterPartition masterPartition = partitions.computeIfAbsent(masterId, k -> new ClusterPartition(masterId));
                        final ClusterPartition slavePartition = partitions.computeIfAbsent(clusterNodeInfo.getNodeId(), k -> new ClusterPartition(clusterNodeInfo.getNodeId()));
                        slavePartition.setType(ClusterPartition.Type.SLAVE);
                        slavePartition.setParent(masterPartition);
                        masterPartition.addSlaveAddress(address);
                        if (clusterNodeInfo.containsFlag(ClusterNodeInfo.Flag.FAIL)) {
                            masterPartition.addFailedSlaveAddress(address);
                        }
                    }
                    else if (clusterNodeInfo.containsFlag(ClusterNodeInfo.Flag.MASTER)) {
                        final ClusterPartition masterPartition2 = partitions.computeIfAbsent(masterId, k -> new ClusterPartition(masterId));
                        masterPartition2.setSlotRanges(clusterNodeInfo.getSlotRanges());
                        masterPartition2.setMasterAddress(address);
                        masterPartition2.setType(ClusterPartition.Type.MASTER);
                        if (clusterNodeInfo.containsFlag(ClusterNodeInfo.Flag.FAIL)) {
                            masterPartition2.setMasterFail(true);
                        }
                    }
                    return;
                }).exceptionally(ex -> {
                    if (clusterNodeInfo.containsFlag(ClusterNodeInfo.Flag.FAIL) || clusterNodeInfo.containsFlag(ClusterNodeInfo.Flag.EVENTUAL_FAIL)) {
                        return null;
                    }
                    else {
                        this.log.error(ex.getMessage(), ex);
                        return null;
                    }
                });
                futures.add(f);
            }
        }
        final CompletableFuture<Void> future = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
        return future.thenApply(r -> {
            this.addCascadeSlaves(partitions.values());
            final List<ClusterPartition> ps = partitions.values().stream().filter(cp -> cp.getType() == ClusterPartition.Type.MASTER && cp.getMasterAddress() != null && ((!cp.slots().isEmpty() && partitions.size() == 1) || partitions.size() > 1)).collect((Collector<? super Object, ?, List<ClusterPartition>>)Collectors.toList());
            return ps;
        });
    }
    
    private void addCascadeSlaves(final Collection<ClusterPartition> partitions) {
        final Iterator<ClusterPartition> iter = partitions.iterator();
        while (iter.hasNext()) {
            final ClusterPartition cp = iter.next();
            if (cp.getType() != ClusterPartition.Type.SLAVE) {
                continue;
            }
            if (cp.getParent() != null && cp.getParent().getType() == ClusterPartition.Type.MASTER) {
                final ClusterPartition parent = cp.getParent();
                for (final RedisURI addr : cp.getSlaveAddresses()) {
                    parent.addSlaveAddress(addr);
                }
                for (final RedisURI addr : cp.getFailedSlaveAddresses()) {
                    parent.addFailedSlaveAddress(addr);
                }
            }
            iter.remove();
        }
    }
    
    @Override
    public void shutdown(final long quietPeriod, final long timeout, final TimeUnit unit) {
        if (this.monitorFuture != null) {
            this.monitorFuture.cancel();
        }
        this.closeNodeConnections();
        super.shutdown(quietPeriod, timeout, unit);
    }
    
    private Collection<ClusterPartition> getLastPartitions() {
        return this.lastUri2Partition.values().stream().collect(Collectors.toMap(e -> e.getNodeId(), (Function<? super ClusterPartition, ?>)Function.identity(), BinaryOperator.maxBy(Comparator.comparing(e -> e.getTime())))).values();
    }
    
    public int getSlot(final MasterSlaveEntry entry) {
        return this.lastPartitions.entrySet().stream().filter(e -> e.getValue().getMasterAddress().equals(entry.getClient().getConfig().getAddress())).findAny().map(m -> m.getKey()).orElse(-1);
    }
    
    @Override
    public RedisURI getLastClusterNode() {
        return this.lastClusterNode;
    }
}
