// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.RedissonObjectBuilder;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import io.netty.buffer.ByteBuf;
import io.netty.util.Timer;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClientConfig;
import java.net.InetSocketAddress;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Set;
import java.util.concurrent.CompletionException;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnectionException;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisException;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NodeType;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.config.BaseConfig;
import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.config.ReadMode;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import ru.elementcraft.commons.__libraries__.org.redisson.config.BaseMasterSlaveServersConfig;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.pubsub.PublishSubscribeService;
import ru.elementcraft.commons.__libraries__.org.redisson.config.MasterSlaveServersConfig;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.redisson.cluster.ClusterSlotRange;

public class MasterSlaveConnectionManager implements ConnectionManager
{
    public static final int MAX_SLOT = 16384;
    protected final ClusterSlotRange singleSlotRange;
    private final Logger log;
    protected DNSMonitor dnsMonitor;
    protected MasterSlaveServersConfig config;
    private MasterSlaveEntry masterSlaveEntry;
    protected final PublishSubscribeService subscribeService;
    protected final ServiceManager serviceManager;
    private final Map<RedisURI, RedisConnection> nodeConnections;
    protected final AtomicReference<CompletableFuture<Void>> lazyConnectLatch;
    private boolean lastAttempt;
    
    MasterSlaveConnectionManager(final BaseMasterSlaveServersConfig<?> cfg, final Config configCopy) {
        this.singleSlotRange = new ClusterSlotRange(0, 16383);
        this.log = LoggerFactory.getLogger((Class)this.getClass());
        this.nodeConnections = new ConcurrentHashMap<RedisURI, RedisConnection>();
        this.lazyConnectLatch = new AtomicReference<CompletableFuture<Void>>();
        if (cfg instanceof MasterSlaveServersConfig) {
            this.config = (MasterSlaveServersConfig)cfg;
            if (this.config.getSlaveAddresses().isEmpty() && (this.config.getReadMode() == ReadMode.SLAVE || this.config.getReadMode() == ReadMode.MASTER_SLAVE)) {
                throw new IllegalArgumentException("Slaves aren't defined. readMode can't be SLAVE or MASTER_SLAVE");
            }
        }
        else {
            this.config = this.create(cfg);
        }
        this.serviceManager = new ServiceManager(this.config, configCopy);
        this.subscribeService = new PublishSubscribeService(this);
    }
    
    @Override
    public ServiceManager getServiceManager() {
        return this.serviceManager;
    }
    
    protected void closeNodeConnections() {
        this.nodeConnections.values().stream().map(c -> c.getRedisClient().shutdownAsync()).forEach(f -> f.toCompletableFuture().join());
    }
    
    protected void closeNodeConnection(final RedisConnection conn) {
        if (this.nodeConnections.values().removeAll(Arrays.asList(conn))) {
            conn.closeAsync();
        }
    }
    
    protected final void disconnectNode(final RedisURI addr) {
        final RedisConnection conn = this.nodeConnections.remove(addr);
        if (conn != null) {
            this.nodeConnections.values().removeAll(Arrays.asList(conn));
            conn.closeAsync();
        }
    }
    
    protected final CompletionStage<RedisConnection> connectToNode(final BaseConfig<?> cfg, final RedisURI addr, final String sslHostname) {
        return this.connectToNode(NodeType.MASTER, cfg, addr, sslHostname);
    }
    
    protected final CompletionStage<RedisConnection> connectToNode(final NodeType type, final BaseConfig<?> cfg, final RedisURI addr, final String sslHostname) {
        final RedisConnection conn = this.nodeConnections.get(addr);
        if (conn != null) {
            if (conn.isActive()) {
                return CompletableFuture.completedFuture(conn);
            }
            this.closeNodeConnection(conn);
        }
        final RedisClient client = this.createClient(type, addr, cfg.getConnectTimeout(), cfg.getTimeout(), sslHostname);
        final CompletionStage<RedisConnection> future = client.connectAsync();
        return future.thenCompose(connection -> {
            if (connection.isActive()) {
                if (!addr.isIP()) {
                    new RedisURI(addr.getScheme() + "://" + connection.getRedisClient().getAddr().getAddress().getHostAddress() + ":" + connection.getRedisClient().getAddr().getPort());
                    final RedisURI redisURI;
                    final RedisURI address = redisURI;
                    this.nodeConnections.put(address, connection);
                }
                this.nodeConnections.put(addr, connection);
                return CompletableFuture.completedFuture(connection);
            }
            else {
                connection.closeAsync();
                final CompletableFuture completableFuture;
                final CompletableFuture<RedisConnection> f = completableFuture = new CompletableFuture();
                new RedisException("Connection to " + connection.getRedisClient().getAddr() + " is not active!");
                final RedisException ex;
                completableFuture.completeExceptionally(ex);
                return f;
            }
        });
    }
    
    @Override
    public Collection<MasterSlaveEntry> getEntrySet() {
        this.lazyConnect();
        if (this.masterSlaveEntry != null) {
            return Collections.singletonList(this.masterSlaveEntry);
        }
        return (Collection<MasterSlaveEntry>)Collections.emptyList();
    }
    
    protected final void lazyConnect() {
        if (this.isInitialized()) {
            return;
        }
        final CompletableFuture<Void> newFuture = new CompletableFuture<Void>();
        if (!this.lazyConnectLatch.compareAndSet(null, newFuture)) {
            final CompletableFuture<Void> currentFuture = this.lazyConnectLatch.get();
            if (!currentFuture.isCompletedExceptionally()) {
                this.lazyConnectLatch.get().join();
                return;
            }
            if (!this.lazyConnectLatch.compareAndSet(currentFuture, newFuture)) {
                this.lazyConnectLatch.get().join();
                return;
            }
        }
        try {
            this.connect();
            newFuture.complete(null);
        }
        catch (final Exception e) {
            newFuture.completeExceptionally(e);
            throw e;
        }
    }
    
    @Override
    public final void connect() {
        final int attempts = this.config.getRetryAttempts() + 1;
        int i = 0;
        while (i < attempts) {
            try {
                if (i == attempts - 1) {
                    this.lastAttempt = true;
                }
                this.doConnect(u -> null);
                return;
            }
            catch (final IllegalArgumentException e) {
                this.shutdown();
                throw e;
            }
            catch (final Exception e2) {
                if (i == attempts - 1) {
                    this.lastAttempt = false;
                    throw e2;
                }
                try {
                    Thread.sleep(this.config.getRetryInterval());
                }
                catch (final InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    return;
                }
                ++i;
                continue;
            }
            break;
        }
    }
    
    protected void doConnect(final Function<RedisURI, String> hostnameMapper) {
        try {
            if (this.config.isSlaveNotUsed()) {
                this.masterSlaveEntry = new SingleEntry(this, this.config);
            }
            else {
                this.masterSlaveEntry = new MasterSlaveEntry(this, this.config);
            }
            final RedisURI uri = new RedisURI(this.config.getMasterAddress());
            final String hostname = hostnameMapper.apply(uri);
            final CompletableFuture<RedisClient> masterFuture = this.masterSlaveEntry.setupMasterEntry(uri, hostname);
            try {
                if (this.config.getMasterConnectionMinimumIdleSize() == 0) {
                    masterFuture.join();
                }
                else {
                    masterFuture.get(this.config.getConnectTimeout() * this.config.getMasterConnectionMinimumIdleSize(), TimeUnit.MILLISECONDS);
                }
            }
            catch (final InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            catch (final ExecutionException | TimeoutException e2) {
                throw new RedisConnectionException(e2);
            }
            if (!this.config.isSlaveNotUsed()) {
                final CompletableFuture<Void> fs = this.masterSlaveEntry.initSlaveBalancer(hostnameMapper);
                try {
                    if (this.config.getSlaveConnectionMinimumIdleSize() == 0) {
                        fs.join();
                    }
                    else {
                        fs.get(this.config.getConnectTimeout() * this.config.getSlaveConnectionMinimumIdleSize(), TimeUnit.MILLISECONDS);
                    }
                }
                catch (final InterruptedException e3) {
                    Thread.currentThread().interrupt();
                }
                catch (final ExecutionException | TimeoutException e4) {
                    throw new RedisConnectionException(e4);
                }
            }
            this.startDNSMonitoring(masterFuture.getNow(null));
        }
        catch (final Exception e5) {
            this.internalShutdown();
            if (!(e5 instanceof CompletionException)) {
                throw e5;
            }
            if (e5.getCause() instanceof RuntimeException) {
                throw (RuntimeException)e5.getCause();
            }
            throw new RedisConnectionException(e5.getCause());
        }
    }
    
    protected void startDNSMonitoring(final RedisClient masterHost) {
        if (masterHost.getConfig().getAddress().isIP()) {
            return;
        }
        if (this.config.getDnsMonitoringInterval() != -1L) {
            final Set<RedisURI> slaveAddresses = this.config.getSlaveAddresses().stream().map(r -> new RedisURI(r)).collect((Collector<? super Object, ?, Set<RedisURI>>)Collectors.toSet());
            (this.dnsMonitor = new DNSMonitor(this, masterHost, slaveAddresses, this.config.getDnsMonitoringInterval(), this.serviceManager.getResolverGroup())).start();
        }
    }
    
    protected MasterSlaveServersConfig create(final BaseMasterSlaveServersConfig<?> cfg) {
        final MasterSlaveServersConfig c = new MasterSlaveServersConfig();
        c.setPingConnectionInterval(cfg.getPingConnectionInterval());
        c.setSslProvider(cfg.getSslProvider());
        c.setSslKeystoreType(cfg.getSslKeystoreType());
        c.setSslTruststore(cfg.getSslTruststore());
        c.setSslTruststorePassword(cfg.getSslTruststorePassword());
        c.setSslKeystore(cfg.getSslKeystore());
        c.setSslKeystorePassword(cfg.getSslKeystorePassword());
        c.setSslProtocols(cfg.getSslProtocols());
        c.setSslCiphers(cfg.getSslCiphers());
        c.setSslKeyManagerFactory(cfg.getSslKeyManagerFactory());
        c.setSslTrustManagerFactory(cfg.getSslTrustManagerFactory());
        c.setRetryInterval(cfg.getRetryInterval());
        c.setRetryAttempts(cfg.getRetryAttempts());
        c.setTimeout(cfg.getTimeout());
        c.setLoadBalancer(cfg.getLoadBalancer());
        c.setPassword(cfg.getPassword());
        c.setUsername(cfg.getUsername());
        c.setClientName(cfg.getClientName());
        c.setMasterConnectionPoolSize(cfg.getMasterConnectionPoolSize());
        c.setSlaveConnectionPoolSize(cfg.getSlaveConnectionPoolSize());
        c.setSubscriptionConnectionPoolSize(cfg.getSubscriptionConnectionPoolSize());
        c.setSubscriptionsPerConnection(cfg.getSubscriptionsPerConnection());
        c.setConnectTimeout(cfg.getConnectTimeout());
        c.setIdleConnectionTimeout(cfg.getIdleConnectionTimeout());
        c.setFailedSlaveReconnectionInterval(cfg.getFailedSlaveReconnectionInterval());
        c.setFailedSlaveNodeDetector(cfg.getFailedSlaveNodeDetector());
        c.setMasterConnectionMinimumIdleSize(cfg.getMasterConnectionMinimumIdleSize());
        c.setSlaveConnectionMinimumIdleSize(cfg.getSlaveConnectionMinimumIdleSize());
        c.setSubscriptionConnectionMinimumIdleSize(cfg.getSubscriptionConnectionMinimumIdleSize());
        c.setReadMode(cfg.getReadMode());
        c.setSubscriptionMode(cfg.getSubscriptionMode());
        c.setDnsMonitoringInterval(cfg.getDnsMonitoringInterval());
        c.setKeepAlive(cfg.isKeepAlive());
        c.setTcpKeepAliveCount(cfg.getTcpKeepAliveCount());
        c.setTcpKeepAliveIdle(cfg.getTcpKeepAliveIdle());
        c.setTcpKeepAliveInterval(cfg.getTcpKeepAliveInterval());
        c.setTcpUserTimeout(cfg.getTcpUserTimeout());
        c.setTcpNoDelay(cfg.isTcpNoDelay());
        c.setNameMapper(cfg.getNameMapper());
        c.setCredentialsResolver(cfg.getCredentialsResolver());
        c.setCommandMapper(cfg.getCommandMapper());
        c.setSubscriptionTimeout(cfg.getSubscriptionTimeout());
        c.setSslVerificationMode(cfg.getSslVerificationMode());
        return c;
    }
    
    @Override
    public RedisClient createClient(final NodeType type, final RedisURI address, final String sslHostname) {
        final RedisClient client = this.createClient(type, address, this.config.getConnectTimeout(), this.config.getTimeout(), sslHostname);
        return client;
    }
    
    @Override
    public RedisClient createClient(final NodeType type, final InetSocketAddress address, final RedisURI uri, final String sslHostname) {
        final RedisClient client = this.createClient(type, address, uri, this.config.getConnectTimeout(), this.config.getTimeout(), sslHostname);
        return client;
    }
    
    protected RedisClient createClient(final NodeType type, final RedisURI address, final int timeout, final int commandTimeout, final String sslHostname) {
        final RedisClientConfig redisConfig = this.createRedisConfig(type, address, timeout, commandTimeout, sslHostname);
        return RedisClient.create(redisConfig);
    }
    
    private RedisClient createClient(final NodeType type, final InetSocketAddress address, final RedisURI uri, final int timeout, final int commandTimeout, final String sslHostname) {
        final RedisClientConfig redisConfig = this.createRedisConfig(type, null, timeout, commandTimeout, sslHostname);
        redisConfig.setAddress(address, uri);
        return RedisClient.create(redisConfig);
    }
    
    protected RedisClientConfig createRedisConfig(final NodeType type, final RedisURI address, final int timeout, final int commandTimeout, final String sslHostname) {
        final RedisClientConfig redisConfig = new RedisClientConfig();
        redisConfig.setAddress(address).setTimer((Timer)this.serviceManager.getTimer()).setExecutor(this.serviceManager.getExecutor()).setResolverGroup(this.serviceManager.getResolverGroup()).setGroup(this.serviceManager.getGroup()).setSocketChannelClass(this.serviceManager.getSocketChannelClass()).setConnectTimeout(timeout).setCommandTimeout(commandTimeout).setSslHostname(sslHostname).setSslVerificationMode(this.config.getSslVerificationMode()).setSslProvider(this.config.getSslProvider()).setSslKeystoreType(this.config.getSslKeystoreType()).setSslTruststore(this.config.getSslTruststore()).setSslTruststorePassword(this.config.getSslTruststorePassword()).setSslKeystore(this.config.getSslKeystore()).setSslKeystorePassword(this.config.getSslKeystorePassword()).setSslProtocols(this.config.getSslProtocols()).setSslCiphers(this.config.getSslCiphers()).setSslKeyManagerFactory(this.config.getSslKeyManagerFactory()).setSslTrustManagerFactory(this.config.getSslTrustManagerFactory()).setClientName(this.config.getClientName()).setKeepPubSubOrder(this.serviceManager.getCfg().isKeepPubSubOrder()).setPingConnectionInterval(this.config.getPingConnectionInterval()).setKeepAlive(this.config.isKeepAlive()).setTcpKeepAliveCount(this.config.getTcpKeepAliveCount()).setTcpKeepAliveIdle(this.config.getTcpKeepAliveIdle()).setTcpKeepAliveInterval(this.config.getTcpKeepAliveInterval()).setTcpUserTimeout(this.config.getTcpUserTimeout()).setTcpNoDelay(this.config.isTcpNoDelay()).setUsername(this.config.getUsername()).setPassword(this.config.getPassword()).setNettyHook(this.serviceManager.getCfg().getNettyHook()).setFailedNodeDetector(this.config.getFailedSlaveNodeDetector()).setProtocol(this.serviceManager.getCfg().getProtocol()).setCommandMapper(this.config.getCommandMapper()).setCredentialsResolver(this.config.getCredentialsResolver()).setConnectedListener(addr -> {
            if (!this.serviceManager.isShuttingDown()) {
                final NodeType nt = this.getNodeType(type, addr);
                this.serviceManager.getConnectionEventsHub().fireConnect(addr, nt);
            }
            return;
        }).setDisconnectedListener(addr -> {
            if (!this.serviceManager.isShuttingDown()) {
                final NodeType nt2 = this.getNodeType(type, addr);
                this.serviceManager.getConnectionEventsHub().fireDisconnect(addr, nt2);
            }
            return;
        });
        if (type != NodeType.SENTINEL) {
            redisConfig.setDatabase(this.config.getDatabase());
        }
        return redisConfig;
    }
    
    private NodeType getNodeType(final NodeType type, final InetSocketAddress address) {
        if (this.getServiceManager().getCfg().isSingleConfig()) {
            return NodeType.MASTER;
        }
        if (type != NodeType.SENTINEL) {
            final MasterSlaveEntry entry = this.getEntry(address);
            if (entry != null) {
                if (!entry.isInit()) {
                    return type;
                }
                final InetSocketAddress addr = entry.getClient().getAddr();
                if (addr.getAddress().equals(address.getAddress()) && addr.getPort() == address.getPort()) {
                    return NodeType.MASTER;
                }
            }
            return NodeType.SLAVE;
        }
        return type;
    }
    
    @Override
    public int calcSlot(final String key) {
        return this.singleSlotRange.getStartSlot();
    }
    
    @Override
    public int calcSlot(final byte[] key) {
        return this.singleSlotRange.getStartSlot();
    }
    
    @Override
    public int calcSlot(final ByteBuf key) {
        return this.singleSlotRange.getStartSlot();
    }
    
    @Override
    public MasterSlaveEntry getEntry(final InetSocketAddress address) {
        this.lazyConnect();
        return this.masterSlaveEntry;
    }
    
    @Override
    public MasterSlaveEntry getEntry(final RedisURI addr) {
        this.lazyConnect();
        return this.masterSlaveEntry;
    }
    
    @Override
    public MasterSlaveEntry getEntry(final RedisClient redisClient) {
        this.lazyConnect();
        return this.masterSlaveEntry;
    }
    
    @Override
    public MasterSlaveEntry getEntry(final String name) {
        final int slot = this.calcSlot(name);
        return this.getEntry(slot);
    }
    
    @Override
    public MasterSlaveEntry getEntry(final int slot) {
        this.lazyConnect();
        return this.masterSlaveEntry;
    }
    
    @Override
    public MasterSlaveEntry getWriteEntry(final int slot) {
        return this.getEntry(slot);
    }
    
    @Override
    public MasterSlaveEntry getReadEntry(final int slot) {
        return this.getEntry(slot);
    }
    
    protected CompletableFuture<RedisClient> changeMaster(final int slot, final RedisURI address) {
        final MasterSlaveEntry entry = this.getEntry(slot);
        return entry.changeMaster(address);
    }
    
    protected void internalShutdown() {
        if (this.lazyConnectLatch.get() == null && this.lastAttempt) {
            this.shutdown();
        }
    }
    
    @Override
    public void shutdown() {
        this.shutdown(0L, 10L, TimeUnit.SECONDS);
    }
    
    @Override
    public void shutdown(long quietPeriod, final long timeout, final TimeUnit unit) {
        if (this.dnsMonitor != null) {
            this.dnsMonitor.stop();
        }
        long timeoutInNanos = unit.toNanos(timeout);
        this.serviceManager.close();
        this.serviceManager.getConnectionWatcher().stop();
        this.serviceManager.getResolverGroup().close();
        long startTime = System.nanoTime();
        this.serviceManager.shutdownFutures(timeout, unit);
        timeoutInNanos = Math.max(0L, timeoutInNanos - (System.nanoTime() - startTime));
        if (this.isInitialized()) {
            final List<CompletableFuture<Void>> futures = new ArrayList<CompletableFuture<Void>>();
            for (final MasterSlaveEntry entry : this.getEntrySet()) {
                futures.add(entry.shutdownAsync());
            }
            final CompletableFuture<Void> future = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
            try {
                startTime = System.nanoTime();
                future.get(timeoutInNanos, TimeUnit.NANOSECONDS);
                timeoutInNanos = Math.max(0L, timeoutInNanos - (System.nanoTime() - startTime));
            }
            catch (final Exception ex) {}
        }
        if (this.serviceManager.getCfg().getExecutor() == null) {
            this.serviceManager.getExecutor().shutdown();
            try {
                startTime = System.nanoTime();
                this.serviceManager.getExecutor().awaitTermination(timeoutInNanos, TimeUnit.NANOSECONDS);
                timeoutInNanos = Math.max(0L, timeoutInNanos - (System.nanoTime() - startTime));
            }
            catch (final InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        this.serviceManager.getTimer().stop();
        if (this.serviceManager.getCfg().getEventLoopGroup() == null) {
            if (timeoutInNanos < quietPeriod) {
                quietPeriod = 0L;
            }
            this.serviceManager.getGroup().shutdownGracefully(unit.toNanos(quietPeriod), timeoutInNanos, TimeUnit.NANOSECONDS).syncUninterruptibly();
        }
    }
    
    private boolean isInitialized() {
        return !this.serviceManager.getCfg().isLazyInitialization() || (this.lazyConnectLatch.get() != null && this.lazyConnectLatch.get().isDone() && !this.lazyConnectLatch.get().isCompletedExceptionally());
    }
    
    @Override
    public PublishSubscribeService getSubscribeService() {
        return this.subscribeService;
    }
    
    @Override
    public RedisURI getLastClusterNode() {
        return null;
    }
    
    @Override
    public CommandAsyncExecutor createCommandExecutor(final RedissonObjectBuilder objectBuilder, final RedissonObjectBuilder.ReferenceType referenceType) {
        return CommandAsyncExecutor.create(this, objectBuilder, referenceType);
    }
}
