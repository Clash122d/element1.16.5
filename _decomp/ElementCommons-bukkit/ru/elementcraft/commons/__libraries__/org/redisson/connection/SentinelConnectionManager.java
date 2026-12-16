// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import ru.elementcraft.commons.__libraries__.org.redisson.config.MasterSlaveServersConfig;
import io.netty.util.internal.StringUtil;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.Collection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.org.redisson.config.BaseConfig;
import java.util.Optional;
import java.net.UnknownHostException;
import java.net.InetAddress;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClientConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisAuthRequiredException;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.redisson.config.ReadMode;
import java.util.concurrent.CompletionException;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.List;
import java.net.InetSocketAddress;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.concurrent.CompletableFuture;
import java.util.LinkedList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnectionException;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NodeType;
import java.util.HashMap;
import java.util.function.Function;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.RedisURIDecoder;
import io.netty.util.NetUtil;
import java.util.Map;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import java.util.HashSet;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.config.BaseMasterSlaveServersConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import ru.elementcraft.commons.__libraries__.org.redisson.config.SentinelServersConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisStrictCommand;
import io.netty.util.Timeout;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import java.util.Set;
import org.slf4j.Logger;

public class SentinelConnectionManager extends MasterSlaveConnectionManager
{
    private final Logger log;
    private final Set<RedisURI> sentinelHosts;
    private final ConcurrentMap<RedisURI, RedisClient> sentinels;
    private final AtomicReference<RedisURI> currentMaster;
    private volatile Timeout monitorFuture;
    private final Set<RedisURI> disconnectedSentinels;
    private RedisStrictCommand<RedisURI> masterHostCommand;
    private boolean usePassword;
    private String scheme;
    private SentinelServersConfig cfg;
    
    SentinelConnectionManager(final SentinelServersConfig cfg, final Config configCopy) {
        super(cfg, configCopy);
        this.log = LoggerFactory.getLogger((Class)this.getClass());
        this.sentinelHosts = new HashSet<RedisURI>();
        this.sentinels = new ConcurrentHashMap<RedisURI, RedisClient>();
        this.currentMaster = new AtomicReference<RedisURI>();
        this.disconnectedSentinels = Collections.newSetFromMap(new ConcurrentHashMap<RedisURI, Boolean>());
        this.usePassword = false;
        this.serviceManager.setNatMapper(cfg.getNatMapper());
        for (final String address : cfg.getSentinelAddresses()) {
            RedisURI addr = new RedisURI(address);
            this.scheme = addr.getScheme();
            addr = this.applyNatMap(addr);
            if (NetUtil.createByteArrayFromIpAddressString(addr.getHost()) == null && !addr.getHost().equals("localhost")) {
                this.sentinelHosts.add(addr);
            }
        }
        this.masterHostCommand = new RedisStrictCommand<RedisURI>("SENTINEL", "GET-MASTER-ADDR-BY-NAME", new RedisURIDecoder(this.scheme));
    }
    
    public void doConnect(final Function<RedisURI, String> hostnameMapper) {
        this.checkAuth(this.cfg);
        final Map<RedisURI, String> uri2hostname = new HashMap<RedisURI, String>();
        Throwable lastException = null;
        for (final String address : this.cfg.getSentinelAddresses()) {
            RedisURI addr = new RedisURI(address);
            addr = this.applyNatMap(addr);
            final RedisClient client = this.createClient(NodeType.SENTINEL, addr, this.config.getConnectTimeout(), this.config.getTimeout(), null);
            try {
                RedisConnection connection = null;
                try {
                    connection = client.connect();
                    if (!connection.isActive()) {
                        continue;
                    }
                }
                catch (final RedisConnectionException e) {
                    continue;
                }
                final List<CompletableFuture<Void>> connectionFutures = new LinkedList<CompletableFuture<Void>>();
                if (this.currentMaster.get() == null) {
                    final RedisURI master = connection.sync(this.masterHostCommand, this.cfg.getMasterName());
                    if (master == null) {
                        throw new RedisConnectionException("Master node is undefined! SENTINEL GET-MASTER-ADDR-BY-NAME command returns empty result!");
                    }
                    final InetSocketAddress masterHost = this.resolveIP(master.getHost(), String.valueOf(master.getPort())).join();
                    final RedisURI masterUri = this.toURI(masterHost);
                    if (!master.isIP()) {
                        uri2hostname.put(masterUri, master.getHost());
                    }
                    this.config.setMasterAddress(masterUri.toString());
                    this.currentMaster.set(masterUri);
                    this.log.info("master: {} added", (Object)masterHost);
                    final List<Map<String, String>> sentinelSlaves = connection.sync(StringCodec.INSTANCE, RedisCommands.SENTINEL_SLAVES, this.cfg.getMasterName());
                    for (final Map<String, String> map : sentinelSlaves) {
                        if (map.isEmpty()) {
                            continue;
                        }
                        final String host = map.get("ip");
                        final String port = map.get("port");
                        final String flags = map.getOrDefault("flags", "");
                        final String masterLinkStatus = map.getOrDefault("master-link-status", "");
                        final InetSocketAddress slaveAddr = this.resolveIP(host, port).join();
                        final RedisURI uri = this.toURI(slaveAddr);
                        if (isHostname(host)) {
                            uri2hostname.put(uri, host);
                        }
                        this.log.debug("slave {} state: {}", (Object)slaveAddr, (Object)map);
                        if (this.isSlaveDown(flags, masterLinkStatus)) {
                            this.log.warn("slave: {} is down", (Object)slaveAddr);
                        }
                        else {
                            this.config.addSlaveAddress(uri.toString());
                            this.log.info("slave: {} added", (Object)slaveAddr);
                        }
                    }
                    if (this.cfg.isSentinelsDiscovery()) {
                        final List<Map<String, String>> sentinelSentinels = connection.sync(StringCodec.INSTANCE, RedisCommands.SENTINEL_SENTINELS, this.cfg.getMasterName());
                        for (final Map<String, String> map2 : sentinelSentinels) {
                            if (map2.isEmpty()) {
                                continue;
                            }
                            final String ip = map2.get("ip");
                            final String port2 = map2.get("port");
                            final InetSocketAddress sentinelAddr = this.resolveIP(ip, port2).join();
                            final CompletionStage<Void> future = this.registerSentinel(sentinelAddr);
                            connectionFutures.add(future.toCompletableFuture());
                        }
                    }
                }
                final CompletionStage<Void> f = this.registerSentinel(connection.getRedisClient().getAddr());
                connectionFutures.add(f.toCompletableFuture());
                final CompletableFuture<Void> future2 = CompletableFuture.allOf((CompletableFuture<?>[])connectionFutures.toArray(new CompletableFuture[0]));
                try {
                    future2.get(this.config.getConnectTimeout(), TimeUnit.MILLISECONDS);
                }
                catch (final Exception ex) {}
            }
            catch (final RedisConnectionException e2) {
                this.internalShutdown();
                throw e2;
            }
            catch (final Exception e3) {
                if (e3 instanceof CompletionException) {
                    e3 = (Exception)e3.getCause();
                }
                lastException = e3;
                this.log.warn(e3.getMessage());
            }
            finally {
                client.shutdownAsync();
            }
        }
        if (this.cfg.isCheckSentinelsList() && this.cfg.isSentinelsDiscovery()) {
            if (this.sentinels.isEmpty()) {
                this.internalShutdown();
                throw new RedisConnectionException("SENTINEL SENTINELS command returns empty result or connection can't be established to some of them! Set checkSentinelsList = false to avoid this check.", lastException);
            }
            if (this.sentinels.size() < 2) {
                this.internalShutdown();
                throw new RedisConnectionException("SENTINEL SENTINELS command returns less than 2 nodes or connection can't be established to some of them! At least two sentinels should be defined in Redis configuration. Set checkSentinelsList = false to avoid this check.", lastException);
            }
        }
        if (this.currentMaster.get() == null) {
            this.internalShutdown();
            throw new RedisConnectionException("Can't connect to servers!", lastException);
        }
        if (this.config.getReadMode() != ReadMode.MASTER && this.config.getSlaveAddresses().isEmpty()) {
            this.log.warn("ReadMode = {}, but slave nodes are not found!", (Object)this.config.getReadMode());
        }
        final Map<RedisURI, String> obj = uri2hostname;
        Objects.requireNonNull((HashMap)obj);
        super.doConnect((Function<RedisURI, String>)obj::get);
        this.scheduleChangeCheck(this.cfg, null, null);
    }
    
    private static boolean isHostname(final String host) {
        return NetUtil.createByteArrayFromIpAddressString(host) == null;
    }
    
    private void checkAuth(final SentinelServersConfig cfg) {
        if (cfg.getPassword() == null) {
            return;
        }
        for (final String address : cfg.getSentinelAddresses()) {
            RedisURI addr = new RedisURI(address);
            addr = this.applyNatMap(addr);
            final RedisClient client = this.createClient(NodeType.SENTINEL, addr, this.config.getConnectTimeout(), this.config.getTimeout(), null);
            try {
                final RedisConnection c = client.connect();
                if (this.config.getPingConnectionInterval() == 0) {
                    c.sync(RedisCommands.PING, new Object[0]);
                }
                return;
            }
            catch (final RedisAuthRequiredException e) {
                this.usePassword = true;
                return;
            }
            catch (final RedisConnectionException e2) {
                this.log.warn("Can't connect to sentinel server", (Throwable)e2);
            }
            catch (final Exception ex) {}
            finally {
                client.shutdown();
            }
        }
        this.internalShutdown();
        final StringBuilder list = new StringBuilder();
        for (final String address2 : cfg.getSentinelAddresses()) {
            list.append(address2).append(", ");
        }
        throw new RedisConnectionException("Unable to connect to Redis sentinel servers: " + (Object)list);
    }
    
    @Override
    protected void startDNSMonitoring(final RedisClient masterHost) {
        if (this.config.getDnsMonitoringInterval() == -1L || this.sentinelHosts.isEmpty()) {
            return;
        }
        this.scheduleSentinelDNSCheck();
    }
    
    @Override
    protected RedisClientConfig createRedisConfig(final NodeType type, final RedisURI address, final int timeout, final int commandTimeout, final String sslHostname) {
        final RedisClientConfig result = super.createRedisConfig(type, address, timeout, commandTimeout, sslHostname);
        if (type == NodeType.SENTINEL && !this.usePassword) {
            result.setUsername(null);
            result.setPassword(null);
        }
        else if (type == NodeType.SENTINEL && this.usePassword) {
            result.setUsername(this.cfg.getSentinelUsername());
            if (this.cfg.getSentinelPassword() != null) {
                result.setPassword(this.cfg.getSentinelPassword());
            }
        }
        return result;
    }
    
    private void scheduleSentinelDNSCheck() {
        this.monitorFuture = this.serviceManager.newTimeout(t -> {
            final CompletableFuture<Void> f = this.performSentinelDNSCheck();
            f.whenComplete((r, e) -> this.scheduleSentinelDNSCheck());
        }, this.config.getDnsMonitoringInterval(), TimeUnit.MILLISECONDS);
    }
    
    private CompletableFuture<Void> performSentinelDNSCheck() {
        final List<CompletableFuture<List<RedisURI>>> futures = new ArrayList<CompletableFuture<List<RedisURI>>>();
        for (final RedisURI host : this.sentinelHosts) {
            final CompletableFuture<List<RedisURI>> allNodes = this.serviceManager.resolveAll(host);
            final CompletableFuture<List<RedisURI>> f = allNodes.whenComplete((nodes, ex) -> {
                if (ex != null) {
                    this.log.error("Unable to resolve {}", (Object)host.getHost(), (Object)ex);
                    return;
                }
                else {
                    nodes.stream().filter(uri -> !this.sentinels.containsKey(uri) && !this.disconnectedSentinels.contains(uri)).forEach(uri -> {
                        try {
                            final byte[] addr = NetUtil.createByteArrayFromIpAddressString(uri.getHost());
                            final InetSocketAddress address = new InetSocketAddress(InetAddress.getByAddress(host.getHost(), addr), uri.getPort());
                            this.registerSentinel(address);
                        }
                        catch (final UnknownHostException e) {
                            this.log.error(e.getMessage(), (Throwable)e);
                        }
                    });
                    return;
                }
            });
            futures.add(f);
        }
        return CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
    }
    
    private void scheduleChangeCheck(final SentinelServersConfig cfg, final Iterator<RedisClient> iterator, final AtomicReference<Throwable> lastException) {
        final AtomicReference<Throwable> exceptionReference = Optional.ofNullable(lastException).orElseGet(() -> new AtomicReference());
        this.monitorFuture = this.serviceManager.newTimeout(t -> {
            final Iterator<RedisClient> iter = Optional.ofNullable(iterator).orElseGet(() -> {
                final List<RedisClient> clients = new ArrayList<RedisClient>(this.sentinels.values());
                Collections.shuffle(clients);
                return clients.iterator();
            });
            this.checkState(cfg, iter, exceptionReference);
        }, cfg.getScanInterval(), TimeUnit.MILLISECONDS);
    }
    
    private void checkState(final SentinelServersConfig cfg, final Iterator<RedisClient> iterator, final AtomicReference<Throwable> lastException) {
        if (!iterator.hasNext()) {
            if (lastException.get() != null) {
                this.log.error("Can't update cluster state. A new attempt will be made.", (Throwable)lastException.getAndSet(null));
            }
            this.disconnectedSentinels.clear();
            final CompletableFuture<Void> f = this.performSentinelDNSCheck();
            f.whenComplete((r, e) -> this.scheduleChangeCheck(cfg, null, null));
            return;
        }
        if (this.serviceManager.isShuttingDown()) {
            return;
        }
        final RedisClient client = iterator.next();
        final RedisURI addr = this.toURI(client.getAddr());
        String hostname = null;
        if (isHostname(client.getAddr().getHostName())) {
            hostname = client.getAddr().getHostName();
        }
        final CompletionStage<RedisConnection> connectionFuture = this.connectToNode(NodeType.SENTINEL, cfg, addr, hostname);
        connectionFuture.whenComplete((connection, e) -> {
            if (e != null) {
                if (!lastException.compareAndSet(null, e)) {
                    lastException.get().addSuppressed(e);
                }
                this.checkState(cfg, iterator, lastException);
            }
            else {
                this.updateState(cfg, connection, iterator, lastException);
            }
        });
    }
    
    private void updateState(final SentinelServersConfig cfg, final RedisConnection connection, final Iterator<RedisClient> iterator, final AtomicReference<Throwable> lastException) {
        final List<CompletableFuture<?>> futures = new ArrayList<CompletableFuture<?>>();
        CompletionStage<?> f = this.checkMasterChange(cfg, connection);
        if (!this.config.isSlaveNotUsed()) {
            f = f.thenCompose(r -> this.checkSlavesChange(cfg, connection));
        }
        futures.add(f.toCompletableFuture());
        final CompletionStage<Void> sentinelsFuture = this.checkSentinelsChange(cfg, connection);
        futures.add(sentinelsFuture.toCompletableFuture());
        final CompletableFuture<Void> future = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
        future.whenComplete((r, e) -> {
            if (e != null) {
                if (!lastException.compareAndSet(null, e)) {
                    lastException.get().addSuppressed(e);
                }
                this.scheduleChangeCheck(cfg, iterator, lastException);
            }
            else {
                this.scheduleChangeCheck(cfg, null, null);
            }
        });
    }
    
    private CompletionStage<Void> checkSentinelsChange(final SentinelServersConfig cfg, final RedisConnection connection) {
        if (!cfg.isSentinelsDiscovery()) {
            return (CompletionStage<Void>)CompletableFuture.completedFuture((Object)null);
        }
        final RFuture<List<Map<String, String>>> sentinelsFuture = connection.async(1, cfg.getRetryInterval(), cfg.getTimeout(), StringCodec.INSTANCE, RedisCommands.SENTINEL_SENTINELS, cfg.getMasterName());
        return sentinelsFuture.thenCompose(list -> {
            if (list.isEmpty()) {
                return CompletableFuture.completedFuture((Object)null);
            }
            else {
                final List<CompletableFuture<InetSocketAddress>> newUris = (List<CompletableFuture<InetSocketAddress>>)list.stream().filter(m -> {
                    final String flags = m.getOrDefault("flags", "");
                    final String masterLinkStatus = m.getOrDefault("master-link-status", "");
                    return !m.isEmpty() && !this.isSlaveDown(flags, masterLinkStatus);
                }).map(m -> {
                    final String ip = m.get("ip");
                    final String port = m.get("port");
                    final CompletionStage<InetSocketAddress> f = this.resolveIP(ip, port);
                    return f.exceptionally(ex -> {
                        this.log.error("unable to resolve hostname", ex);
                        return null;
                    }).toCompletableFuture();
                }).collect(Collectors.toList());
                final CompletableFuture<Void> futures = CompletableFuture.allOf((CompletableFuture<?>[])newUris.toArray(new CompletableFuture[0]));
                return (CompletableFuture<Object>)futures.whenComplete((r, ex) -> {
                    final List<InetSocketAddress> uris = (List<InetSocketAddress>)newUris.stream().map(u -> {
                        try {
                            return (InetSocketAddress)u.getNow(null);
                        }
                        catch (final Exception exc) {
                            return null;
                        }
                    }).filter(u -> u != null).collect(Collectors.toList());
                    final InetSocketAddress addr = connection.getRedisClient().getAddr();
                    uris.add(addr);
                    this.updateSentinels(uris);
                });
            }
        });
    }
    
    private CompletionStage<Void> checkSlavesChange(final SentinelServersConfig cfg, final RedisConnection connection) {
        final RFuture<List<Map<String, String>>> slavesFuture = connection.async(1, cfg.getRetryInterval(), cfg.getTimeout(), StringCodec.INSTANCE, RedisCommands.SENTINEL_SLAVES, cfg.getMasterName());
        return slavesFuture.thenCompose(slavesMap -> {
            final Set<RedisURI> currentSlaves = Collections.newSetFromMap(new ConcurrentHashMap<RedisURI, Boolean>(slavesMap.size()));
            final List<CompletableFuture<Void>> futures = new ArrayList<CompletableFuture<Void>>();
            slavesMap.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Map<String, String> map = iterator.next();
                if (map.isEmpty()) {
                    continue;
                }
                else {
                    final String host = map.get("ip");
                    final String port = map.get("port");
                    final String flags = map.getOrDefault("flags", "");
                    final String masterLinkStatus = map.getOrDefault("master-link-status", "");
                    final String masterHost = map.get("master-host");
                    final String masterPort = map.get("master-port");
                    final CompletableFuture<InetSocketAddress> slaveAddrFuture = this.resolveIP(host, port);
                    CompletableFuture<InetSocketAddress> masterAddrFuture;
                    if ("?".equals(masterHost)) {
                        masterAddrFuture = CompletableFuture.completedFuture((InetSocketAddress)null);
                    }
                    else {
                        masterAddrFuture = this.resolveIP(masterHost, masterPort);
                    }
                    final CompletableFuture<Void> resolvedFuture = CompletableFuture.allOf(masterAddrFuture, slaveAddrFuture);
                    futures.add(resolvedFuture.whenComplete((r, exc) -> {
                        if (exc != null) {
                            this.log.error("Unable to resolve addresses {} and/or {}", new Object[] { host, masterHost, exc });
                        }
                        return;
                    }).thenCompose(res -> {
                        final InetSocketAddress slaveAddr = slaveAddrFuture.getNow(null);
                        final InetSocketAddress masterAddr = masterAddrFuture.getNow(null);
                        if (this.isSlaveDown(flags, masterLinkStatus)) {
                            this.slaveDown(slaveAddr);
                            return CompletableFuture.completedFuture(res);
                        }
                        else if ("?".equals(masterHost) || !this.isUseSameMaster(slaveAddr, masterAddr)) {
                            return CompletableFuture.completedFuture(res);
                        }
                        else {
                            final RedisURI uri = this.toURI(slaveAddr);
                            currentSlaves.add(uri);
                            return this.addSlave(slaveAddr).whenComplete((r, e) -> {
                                if (e != null) {
                                    this.log.error("Unable to add slave {}", (Object)slaveAddr, (Object)e);
                                }
                                return;
                            });
                        }
                    }));
                }
            }
            final CompletableFuture<Void> future = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
            return future.whenComplete((r, exc) -> {
                final MasterSlaveEntry entry = this.getEntry(this.singleSlotRange.getStartSlot());
                entry.getAllEntries().stream().map(e -> e.getClient().getAddr()).filter(a -> {
                    final RedisURI uri2 = this.toURI(a);
                    return !currentSlaves.contains(uri2) && !uri2.equals(this.currentMaster.get());
                }).forEach(a -> this.slaveDown(a));
            });
        });
    }
    
    private CompletionStage<RedisClient> checkMasterChange(final SentinelServersConfig cfg, final RedisConnection connection) {
        final RFuture<RedisURI> masterFuture = connection.async(1, cfg.getRetryInterval(), cfg.getTimeout(), StringCodec.INSTANCE, this.masterHostCommand, cfg.getMasterName());
        return masterFuture.thenCompose(u -> this.resolveIP(u.getHost(), "" + u.getPort())).thenApply((Function<? super Object, ?>)this::toURI).thenCompose(newMaster -> {
            final RedisURI current = this.currentMaster.get();
            if (!newMaster.equals(current) && this.currentMaster.compareAndSet(current, newMaster)) {
                RedisURI host = newMaster;
                if (newMaster.isSsl()) {
                    final RedisURI h = (RedisURI)masterFuture.toCompletableFuture().join();
                    if (!h.isIP()) {
                        host = new RedisURI(this.scheme, h.getHost(), h.getPort());
                    }
                }
                final CompletableFuture<RedisClient> changeFuture = this.changeMaster(this.singleSlotRange.getStartSlot(), host);
                return changeFuture.exceptionally(ex -> {
                    this.currentMaster.compareAndSet(newMaster, current);
                    return null;
                });
            }
            else {
                return CompletableFuture.completedFuture((RedisClient)null);
            }
        });
    }
    
    private void updateSentinels(final Collection<InetSocketAddress> newAddrs) {
        newAddrs.stream().filter(addr -> {
            final RedisURI uri = this.toURI(addr);
            return !this.sentinels.containsKey(uri);
        }).forEach(addr -> {
            final RedisURI uri2 = this.toURI(addr);
            this.disconnectedSentinels.remove(uri2);
            this.registerSentinel(addr);
            return;
        });
        this.sentinels.keySet().stream().filter(uri -> {
            newAddrs.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final InetSocketAddress addr2 = iterator.next();
                if (uri.equals(addr2)) {
                    return false;
                }
            }
            return true;
        }).forEach(uri -> {
            final RedisClient sentinel = this.sentinels.remove(uri);
            if (sentinel != null) {
                this.disconnectNode(uri);
                sentinel.shutdownAsync();
                this.disconnectedSentinels.add(uri);
                this.log.warn("sentinel: {} is down", (Object)uri);
            }
        });
    }
    
    private CompletionStage<Void> registerSentinel(final InetSocketAddress addr) {
        final RedisURI uri = this.toURI(addr);
        final RedisClient sentinel = this.sentinels.get(uri);
        if (sentinel != null) {
            return (CompletionStage<Void>)CompletableFuture.completedFuture((Object)null);
        }
        final RedisURI hostname = this.serviceManager.toURI(this.scheme, addr.getAddress().getHostName(), "" + addr.getPort());
        final RedisClient client = this.createClient(NodeType.SENTINEL, addr, hostname, null);
        final CompletableFuture<InetSocketAddress> future = client.resolveAddr();
        return (CompletionStage<Void>)future.thenCompose(res -> {
            final RedisURI ipAddr = this.toURI(res);
            final RedisClient s = this.sentinels.get(ipAddr);
            if (s != null) {
                return CompletableFuture.completedFuture((Object)null);
            }
            else {
                final CompletionStage<RedisConnection> f = client.connectAsync();
                return f.handle((resp, e) -> {
                    if (e != null) {
                        this.log.error(e.getMessage(), e);
                        throw new CompletionException(e);
                    }
                    else {
                        if (this.sentinels.putIfAbsent(ipAddr, client) == null) {
                            this.log.info("sentinel: {} added", (Object)ipAddr);
                        }
                        else {
                            client.shutdownAsync();
                        }
                        return null;
                    }
                });
            }
        });
    }
    
    private CompletableFuture<InetSocketAddress> resolveIP(final String host, final String port) {
        final RedisURI uri = this.serviceManager.toURI(this.scheme, host, port);
        return this.serviceManager.resolve(uri);
    }
    
    private RedisURI toURI(final InetSocketAddress addr) {
        return this.serviceManager.toURI(this.scheme, addr.getAddress().getHostAddress(), "" + addr.getPort());
    }
    
    private CompletableFuture<Void> addSlave(final InetSocketAddress addr) {
        if (this.config.isSlaveNotUsed()) {
            this.log.info("slave: {} is up", (Object)addr);
            return CompletableFuture.completedFuture((Void)null);
        }
        final MasterSlaveEntry entry = this.getEntry(this.singleSlotRange.getStartSlot());
        if (!entry.hasSlave(addr)) {
            final RedisURI uri = this.serviceManager.toURI(this.scheme, addr.getHostName(), "" + addr.getPort());
            final CompletableFuture<Void> future = entry.addSlave(addr, uri);
            return future.thenApply(res -> {
                this.log.info("slave: {} added", (Object)addr);
                return null;
            });
        }
        final CompletableFuture<Boolean> f = entry.slaveUpNoMasterExclusionAsync(addr);
        return f.thenApply(e -> {
            if (e) {
                this.log.info("slave: {} is up", (Object)addr);
                entry.excludeMasterFromSlaves(addr);
            }
            return null;
        });
    }
    
    private void slaveDown(final InetSocketAddress addr) {
        if (this.config.isSlaveNotUsed()) {
            this.log.warn("slave: {} is down", (Object)addr);
        }
        else {
            final MasterSlaveEntry entry = this.getEntry(this.singleSlotRange.getStartSlot());
            if (entry.slaveDown(addr)) {
                this.log.warn("slave: {} is down", (Object)addr);
            }
        }
    }
    
    private boolean isSlaveDown(final String flags, final String masterLinkStatus) {
        final boolean baseStatus = flags.contains("s_down") || flags.contains("disconnected");
        if (this.cfg.isCheckSlaveStatusWithSyncing() && !StringUtil.isNullOrEmpty(masterLinkStatus)) {
            return baseStatus || masterLinkStatus.contains("err");
        }
        return baseStatus;
    }
    
    private boolean isUseSameMaster(final InetSocketAddress slaveAddr, final InetSocketAddress slaveMasterAddr) {
        final RedisURI master = this.currentMaster.get();
        if (!master.equals(slaveMasterAddr) && !master.equals(slaveAddr)) {
            this.log.warn("Skipped slave up {} for master {} differs from current {}", new Object[] { slaveAddr, slaveMasterAddr, master });
            return false;
        }
        return true;
    }
    
    @Override
    protected MasterSlaveServersConfig create(final BaseMasterSlaveServersConfig<?> cfg) {
        this.cfg = (SentinelServersConfig)cfg;
        if (this.cfg.getMasterName() == null) {
            throw new IllegalArgumentException("masterName parameter is not defined!");
        }
        if (this.cfg.getSentinelAddresses().isEmpty()) {
            throw new IllegalArgumentException("At least one sentinel node should be defined!");
        }
        final MasterSlaveServersConfig res = super.create(cfg);
        res.setDatabase(this.cfg.getDatabase());
        return res;
    }
    
    public Collection<RedisClient> getSentinels() {
        return this.sentinels.values();
    }
    
    @Override
    public void shutdown(final long quietPeriod, final long timeout, final TimeUnit unit) {
        if (this.monitorFuture != null) {
            this.monitorFuture.cancel();
        }
        this.sentinels.values().stream().map(s -> s.shutdownAsync()).forEach(f -> f.toCompletableFuture().join());
        super.shutdown(quietPeriod, timeout, unit);
    }
    
    private RedisURI applyNatMap(final RedisURI address) {
        final RedisURI result = this.cfg.getNatMapper().map(address);
        if (!result.equals(address)) {
            this.log.debug("nat mapped uri: {} to {}", (Object)address, (Object)result);
        }
        return result;
    }
}
