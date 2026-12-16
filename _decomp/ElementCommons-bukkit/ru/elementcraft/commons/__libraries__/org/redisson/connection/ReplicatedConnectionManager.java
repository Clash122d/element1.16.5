// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import java.util.List;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NodeType;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.config.MasterSlaveServersConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import java.util.concurrent.CompletionStage;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.config.ReadMode;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnectionException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import ru.elementcraft.commons.__libraries__.org.redisson.config.BaseConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import java.util.function.Function;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.config.BaseMasterSlaveServersConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import ru.elementcraft.commons.__libraries__.org.redisson.config.ReplicatedServersConfig;
import io.netty.util.Timeout;
import java.net.InetSocketAddress;
import java.util.concurrent.atomic.AtomicReference;
import org.slf4j.Logger;

public class ReplicatedConnectionManager extends MasterSlaveConnectionManager
{
    private static final String ROLE_KEY = "role";
    private final Logger log;
    private final AtomicReference<InetSocketAddress> currentMaster;
    private volatile Timeout monitorFuture;
    private ReplicatedServersConfig cfg;
    
    ReplicatedConnectionManager(final ReplicatedServersConfig cfg, final Config configCopy) {
        super(cfg, configCopy);
        this.log = LoggerFactory.getLogger((Class)this.getClass());
        this.currentMaster = new AtomicReference<InetSocketAddress>();
    }
    
    public void doConnect(final Function<RedisURI, String> hostnameMapper) {
        if (this.cfg.getNodeAddresses().isEmpty()) {
            throw new IllegalArgumentException("At least one Redis node should be defined!");
        }
        Exception ex = null;
        for (final String address : this.cfg.getNodeAddresses()) {
            final RedisURI addr = new RedisURI(address);
            final CompletionStage<RedisConnection> connectionFuture = this.connectToNode(this.cfg, addr, addr.getHost());
            RedisConnection connection = null;
            try {
                connection = connectionFuture.toCompletableFuture().join();
            }
            catch (final Exception e) {
                if (ex != null) {
                    ex.addSuppressed(e);
                }
                else {
                    ex = e;
                }
            }
            if (connection == null) {
                continue;
            }
            final Role role = Role.valueOf(connection.sync(RedisCommands.INFO_REPLICATION, new Object[0]).get("role"));
            if (Role.master.equals(role)) {
                this.currentMaster.set(connection.getRedisClient().getAddr());
                this.log.info("{} is the master", (Object)addr);
                this.config.setMasterAddress(addr.toString());
            }
            else {
                this.log.info("{} is a slave", (Object)addr);
                this.config.addSlaveAddress(addr.toString());
            }
        }
        if (this.currentMaster.get() == null) {
            this.internalShutdown();
            throw new RedisConnectionException("Can't connect to servers!", ex);
        }
        if (this.config.getReadMode() != ReadMode.MASTER && this.config.getSlaveAddresses().isEmpty()) {
            this.log.warn("ReadMode = {}, but slave nodes are not found! Please specify all nodes in replicated mode.", (Object)this.config.getReadMode());
        }
        super.doConnect(hostnameMapper);
        this.scheduleMasterChangeCheck(this.cfg);
    }
    
    @Override
    protected void startDNSMonitoring(final RedisClient masterHost) {
    }
    
    @Override
    protected MasterSlaveServersConfig create(final BaseMasterSlaveServersConfig<?> cfg) {
        this.cfg = (ReplicatedServersConfig)cfg;
        final MasterSlaveServersConfig res = super.create(cfg);
        res.setDatabase(((ReplicatedServersConfig)cfg).getDatabase());
        return res;
    }
    
    private void scheduleMasterChangeCheck(final ReplicatedServersConfig cfg) {
        if (this.serviceManager.isShuttingDown()) {
            return;
        }
        this.monitorFuture = this.serviceManager.newTimeout(t -> {
            if (this.serviceManager.isShuttingDown()) {
                return;
            }
            final Set<InetSocketAddress> slaveIPs = Collections.newSetFromMap(new ConcurrentHashMap<InetSocketAddress, Boolean>());
            final List<CompletableFuture<Role>> roles = cfg.getNodeAddresses().stream().map(address -> {
                final RedisURI uri = new RedisURI(address);
                return this.checkNode(uri, cfg, slaveIPs);
            }).collect((Collector<? super Object, ?, List<CompletableFuture<Role>>>)Collectors.toList());
            final CompletableFuture<Void> f = CompletableFuture.allOf((CompletableFuture<?>[])roles.toArray(new CompletableFuture[0]));
            f.whenComplete((r, e) -> {
                if (e == null) {
                    if (roles.stream().noneMatch(role -> Role.master.equals(role.getNow(Role.slave)))) {
                        this.log.error("No master available among the configured addresses, please check your configuration.");
                    }
                    this.checkFailedSlaves(slaveIPs);
                }
                this.scheduleMasterChangeCheck(cfg);
            });
        }, cfg.getScanInterval(), TimeUnit.MILLISECONDS);
    }
    
    private void checkFailedSlaves(final Set<InetSocketAddress> slaveIPs) {
        final MasterSlaveEntry entry = this.getEntry(this.singleSlotRange.getStartSlot());
        final Set<RedisClient> failedSlaves = entry.getAllEntries().stream().filter(e -> e.getNodeType() == NodeType.SLAVE && !slaveIPs.contains(e.getClient().getAddr())).map(e -> e.getClient()).collect((Collector<? super Object, ?, Set<RedisClient>>)Collectors.toSet());
        for (final RedisClient slave : failedSlaves) {
            if (this.config.isSlaveNotUsed() || entry.slaveDown(slave.getAddr())) {
                this.log.info("slave: {} is down", (Object)slave);
                this.disconnectNode(new RedisURI(slave.getConfig().getAddress().getScheme(), slave.getAddr().getAddress().getHostAddress(), slave.getAddr().getPort()));
            }
        }
    }
    
    private CompletableFuture<Role> checkNode(final RedisURI uri, final ReplicatedServersConfig cfg, final Set<InetSocketAddress> slaveIPs) {
        final CompletionStage<RedisConnection> connectionFuture = this.connectToNode(cfg, uri, uri.getHost());
        return connectionFuture.thenCompose(c -> {
            if (cfg.isMonitorIPChanges()) {
                return this.serviceManager.resolveIP(uri);
            }
            else {
                return CompletableFuture.completedFuture(uri);
            }
        }).thenCompose(ip -> {
            if (this.serviceManager.isShuttingDown()) {
                return (CompletionStage<Object>)(CompletionStage<Object>)CompletableFuture.completedFuture((Object)null);
            }
            else {
                final RedisConnection connection = connectionFuture.toCompletableFuture().join();
                if (cfg.isMonitorIPChanges() && !ip.equals(connection.getRedisClient().getAddr())) {
                    this.disconnectNode(uri);
                    this.log.info("Hostname: {} has changed IP from: {} to {}", new Object[] { uri, connection.getRedisClient().getAddr(), ip });
                    return (CompletionStage<Object>)(CompletionStage<Object>)CompletableFuture.completedFuture((Object)null);
                }
                else {
                    return (CompletionStage<Object>)(CompletionStage<Object>)connection.async(1, cfg.getRetryInterval(), cfg.getTimeout(), StringCodec.INSTANCE, RedisCommands.INFO_REPLICATION, new Object[0]);
                }
            }
        }).thenCompose(r -> {
            if (r == null) {
                return CompletableFuture.completedFuture((Object)null);
            }
            else {
                final RedisConnection connection2 = connectionFuture.toCompletableFuture().join();
                final InetSocketAddress addr = connection2.getRedisClient().getAddr();
                final Role role = Role.valueOf(r.get("role"));
                if (Role.master.equals(role)) {
                    final InetSocketAddress master = this.currentMaster.get();
                    if (master.equals(addr)) {
                        this.log.debug("Current master {} unchanged", (Object)master);
                    }
                    else if (this.currentMaster.compareAndSet(master, addr)) {
                        final CompletableFuture<RedisClient> changeFuture = this.changeMaster(this.singleSlotRange.getStartSlot(), uri);
                        return changeFuture.handle((ignored, e) -> {
                            if (e != null) {
                                this.log.error("Unable to change master to {}", (Object)addr, (Object)e);
                                this.currentMaster.compareAndSet(addr, master);
                            }
                            return role;
                        });
                    }
                }
                else if (!this.config.isSlaveNotUsed()) {
                    final CompletableFuture<Void> f = this.slaveUp(addr, uri);
                    slaveIPs.add(addr);
                    return f.thenApply(re -> role);
                }
                return (CompletableFuture<Object>)CompletableFuture.completedFuture(role);
            }
        }).whenComplete((r, ex) -> {
            if (ex != null) {
                this.log.error("Unable to update node {} status. A new attempt will be made.", (Object)uri, (Object)ex);
            }
        }).toCompletableFuture();
    }
    
    private CompletableFuture<Void> slaveUp(final InetSocketAddress address, final RedisURI uri) {
        final MasterSlaveEntry entry = this.getEntry(this.singleSlotRange.getStartSlot());
        if (!entry.hasSlave(address)) {
            final CompletableFuture<Void> f = entry.addSlave(address, uri, uri.getHost());
            return f.whenComplete((r, e) -> {
                if (e != null) {
                    this.log.error("Unable to add slave", e);
                    return;
                }
                else {
                    entry.excludeMasterFromSlaves(address);
                    this.log.info("slave: {} added", (Object)address);
                    return;
                }
            });
        }
        return entry.slaveUpAsync(address).thenAccept(r -> {
            if (r) {
                this.log.info("slave: {} is up", (Object)address);
            }
        });
    }
    
    @Override
    public void shutdown(final long quietPeriod, final long timeout, final TimeUnit unit) {
        if (this.monitorFuture != null) {
            this.monitorFuture.cancel();
        }
        this.closeNodeConnections();
        super.shutdown(quietPeriod, timeout, unit);
    }
    
    private enum Role
    {
        master, 
        slave;
    }
}
