// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.config;

import org.slf4j.LoggerFactory;
import java.io.Reader;
import java.net.URL;
import java.io.File;
import java.io.InputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.Kryo5Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.SequentialDnsAddressResolverFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.client.DefaultNettyHook;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.AddressResolverGroupFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.NettyHook;
import io.netty.channel.EventLoopGroup;
import java.util.concurrent.ExecutorService;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.concurrent.Executor;
import org.slf4j.Logger;

public class Config
{
    static final Logger log;
    private SentinelServersConfig sentinelServersConfig;
    private MasterSlaveServersConfig masterSlaveServersConfig;
    private SingleServerConfig singleServerConfig;
    private ClusterServersConfig clusterServersConfig;
    private ReplicatedServersConfig replicatedServersConfig;
    private int threads;
    private int nettyThreads;
    private Executor nettyExecutor;
    private Codec codec;
    private ExecutorService executor;
    private boolean referenceEnabled;
    private TransportMode transportMode;
    private EventLoopGroup eventLoopGroup;
    private long lockWatchdogTimeout;
    private int lockWatchdogBatchSize;
    private boolean checkLockSyncedSlaves;
    private long slavesSyncTimeout;
    private long reliableTopicWatchdogTimeout;
    private boolean keepPubSubOrder;
    private boolean useScriptCache;
    private int minCleanUpDelay;
    private int maxCleanUpDelay;
    private int cleanUpKeysAmount;
    private NettyHook nettyHook;
    private ConnectionListener connectionListener;
    private boolean useThreadClassLoader;
    private AddressResolverGroupFactory addressResolverGroupFactory;
    private boolean lazyInitialization;
    private Protocol protocol;
    
    public Config() {
        this.threads = 16;
        this.nettyThreads = 32;
        this.referenceEnabled = true;
        this.transportMode = TransportMode.NIO;
        this.lockWatchdogTimeout = 30000L;
        this.lockWatchdogBatchSize = 100;
        this.checkLockSyncedSlaves = true;
        this.slavesSyncTimeout = 1000L;
        this.reliableTopicWatchdogTimeout = TimeUnit.MINUTES.toMillis(10L);
        this.keepPubSubOrder = true;
        this.useScriptCache = false;
        this.minCleanUpDelay = 5;
        this.maxCleanUpDelay = 1800;
        this.cleanUpKeysAmount = 100;
        this.nettyHook = new DefaultNettyHook();
        this.useThreadClassLoader = true;
        this.addressResolverGroupFactory = new SequentialDnsAddressResolverFactory();
        this.protocol = Protocol.RESP2;
    }
    
    public Config(final Config oldConf) {
        this.threads = 16;
        this.nettyThreads = 32;
        this.referenceEnabled = true;
        this.transportMode = TransportMode.NIO;
        this.lockWatchdogTimeout = 30000L;
        this.lockWatchdogBatchSize = 100;
        this.checkLockSyncedSlaves = true;
        this.slavesSyncTimeout = 1000L;
        this.reliableTopicWatchdogTimeout = TimeUnit.MINUTES.toMillis(10L);
        this.keepPubSubOrder = true;
        this.useScriptCache = false;
        this.minCleanUpDelay = 5;
        this.maxCleanUpDelay = 1800;
        this.cleanUpKeysAmount = 100;
        this.nettyHook = new DefaultNettyHook();
        this.useThreadClassLoader = true;
        this.addressResolverGroupFactory = new SequentialDnsAddressResolverFactory();
        this.protocol = Protocol.RESP2;
        this.setNettyHook(oldConf.getNettyHook());
        this.setNettyExecutor(oldConf.getNettyExecutor());
        this.setExecutor(oldConf.getExecutor());
        if (oldConf.getCodec() == null) {
            oldConf.setCodec(new Kryo5Codec());
        }
        this.setConnectionListener(oldConf.getConnectionListener());
        this.setUseThreadClassLoader(oldConf.isUseThreadClassLoader());
        this.setMinCleanUpDelay(oldConf.getMinCleanUpDelay());
        this.setMaxCleanUpDelay(oldConf.getMaxCleanUpDelay());
        this.setCleanUpKeysAmount(oldConf.getCleanUpKeysAmount());
        this.setUseScriptCache(oldConf.isUseScriptCache());
        this.setKeepPubSubOrder(oldConf.isKeepPubSubOrder());
        this.setLockWatchdogTimeout(oldConf.getLockWatchdogTimeout());
        this.setLockWatchdogBatchSize(oldConf.getLockWatchdogBatchSize());
        this.setCheckLockSyncedSlaves(oldConf.isCheckLockSyncedSlaves());
        this.setSlavesSyncTimeout(oldConf.getSlavesSyncTimeout());
        this.setNettyThreads(oldConf.getNettyThreads());
        this.setThreads(oldConf.getThreads());
        this.setCodec(oldConf.getCodec());
        this.setReferenceEnabled(oldConf.isReferenceEnabled());
        this.setEventLoopGroup(oldConf.getEventLoopGroup());
        this.setTransportMode(oldConf.getTransportMode());
        this.setAddressResolverGroupFactory(oldConf.getAddressResolverGroupFactory());
        this.setReliableTopicWatchdogTimeout(oldConf.getReliableTopicWatchdogTimeout());
        this.setLazyInitialization(oldConf.isLazyInitialization());
        this.setProtocol(oldConf.getProtocol());
        if (oldConf.getSingleServerConfig() != null) {
            this.setSingleServerConfig(new SingleServerConfig(oldConf.getSingleServerConfig()));
        }
        if (oldConf.getMasterSlaveServersConfig() != null) {
            this.setMasterSlaveServersConfig(new MasterSlaveServersConfig(oldConf.getMasterSlaveServersConfig()));
        }
        if (oldConf.getSentinelServersConfig() != null) {
            this.setSentinelServersConfig(new SentinelServersConfig(oldConf.getSentinelServersConfig()));
        }
        if (oldConf.getClusterServersConfig() != null) {
            this.setClusterServersConfig(new ClusterServersConfig(oldConf.getClusterServersConfig()));
        }
        if (oldConf.getReplicatedServersConfig() != null) {
            this.setReplicatedServersConfig(new ReplicatedServersConfig(oldConf.getReplicatedServersConfig()));
        }
    }
    
    public NettyHook getNettyHook() {
        return this.nettyHook;
    }
    
    public Config setNettyHook(final NettyHook nettyHook) {
        this.nettyHook = nettyHook;
        return this;
    }
    
    public Config setCodec(final Codec codec) {
        this.codec = codec;
        return this;
    }
    
    public Codec getCodec() {
        return this.codec;
    }
    
    public boolean isReferenceEnabled() {
        return this.referenceEnabled;
    }
    
    public void setReferenceEnabled(final boolean redissonReferenceEnabled) {
        this.referenceEnabled = redissonReferenceEnabled;
    }
    
    public ClusterServersConfig useClusterServers() {
        return this.useClusterServers(new ClusterServersConfig());
    }
    
    ClusterServersConfig useClusterServers(final ClusterServersConfig config) {
        this.checkMasterSlaveServersConfig();
        this.checkSentinelServersConfig();
        this.checkSingleServerConfig();
        this.checkReplicatedServersConfig();
        if (this.clusterServersConfig == null) {
            this.clusterServersConfig = config;
        }
        return this.clusterServersConfig;
    }
    
    protected ClusterServersConfig getClusterServersConfig() {
        return this.clusterServersConfig;
    }
    
    protected void setClusterServersConfig(final ClusterServersConfig clusterServersConfig) {
        this.clusterServersConfig = clusterServersConfig;
    }
    
    public ReplicatedServersConfig useReplicatedServers() {
        return this.useReplicatedServers(new ReplicatedServersConfig());
    }
    
    ReplicatedServersConfig useReplicatedServers(final ReplicatedServersConfig config) {
        this.checkClusterServersConfig();
        this.checkMasterSlaveServersConfig();
        this.checkSentinelServersConfig();
        this.checkSingleServerConfig();
        if (this.replicatedServersConfig == null) {
            this.replicatedServersConfig = new ReplicatedServersConfig();
        }
        return this.replicatedServersConfig;
    }
    
    protected ReplicatedServersConfig getReplicatedServersConfig() {
        return this.replicatedServersConfig;
    }
    
    protected void setReplicatedServersConfig(final ReplicatedServersConfig replicatedServersConfig) {
        this.replicatedServersConfig = replicatedServersConfig;
    }
    
    public SingleServerConfig useSingleServer() {
        return this.useSingleServer(new SingleServerConfig());
    }
    
    SingleServerConfig useSingleServer(final SingleServerConfig config) {
        this.checkClusterServersConfig();
        this.checkMasterSlaveServersConfig();
        this.checkSentinelServersConfig();
        this.checkReplicatedServersConfig();
        if (this.singleServerConfig == null) {
            this.singleServerConfig = config;
        }
        return this.singleServerConfig;
    }
    
    protected SingleServerConfig getSingleServerConfig() {
        return this.singleServerConfig;
    }
    
    protected void setSingleServerConfig(final SingleServerConfig singleConnectionConfig) {
        this.singleServerConfig = singleConnectionConfig;
    }
    
    public SentinelServersConfig useSentinelServers() {
        return this.useSentinelServers(new SentinelServersConfig());
    }
    
    SentinelServersConfig useSentinelServers(final SentinelServersConfig sentinelServersConfig) {
        this.checkClusterServersConfig();
        this.checkSingleServerConfig();
        this.checkMasterSlaveServersConfig();
        this.checkReplicatedServersConfig();
        if (this.sentinelServersConfig == null) {
            this.sentinelServersConfig = sentinelServersConfig;
        }
        return this.sentinelServersConfig;
    }
    
    protected SentinelServersConfig getSentinelServersConfig() {
        return this.sentinelServersConfig;
    }
    
    protected void setSentinelServersConfig(final SentinelServersConfig sentinelConnectionConfig) {
        this.sentinelServersConfig = sentinelConnectionConfig;
    }
    
    public MasterSlaveServersConfig useMasterSlaveServers() {
        return this.useMasterSlaveServers(new MasterSlaveServersConfig());
    }
    
    MasterSlaveServersConfig useMasterSlaveServers(final MasterSlaveServersConfig config) {
        this.checkClusterServersConfig();
        this.checkSingleServerConfig();
        this.checkSentinelServersConfig();
        this.checkReplicatedServersConfig();
        if (this.masterSlaveServersConfig == null) {
            this.masterSlaveServersConfig = config;
        }
        return this.masterSlaveServersConfig;
    }
    
    protected MasterSlaveServersConfig getMasterSlaveServersConfig() {
        return this.masterSlaveServersConfig;
    }
    
    protected void setMasterSlaveServersConfig(final MasterSlaveServersConfig masterSlaveConnectionConfig) {
        this.masterSlaveServersConfig = masterSlaveConnectionConfig;
    }
    
    public boolean isClusterConfig() {
        return this.clusterServersConfig != null;
    }
    
    public boolean isSentinelConfig() {
        return this.sentinelServersConfig != null;
    }
    
    public boolean isSingleConfig() {
        return this.singleServerConfig != null;
    }
    
    public int getThreads() {
        return this.threads;
    }
    
    public Config setThreads(final int threads) {
        this.threads = threads;
        return this;
    }
    
    private void checkClusterServersConfig() {
        if (this.clusterServersConfig != null) {
            throw new IllegalStateException("cluster servers config already used!");
        }
    }
    
    private void checkSentinelServersConfig() {
        if (this.sentinelServersConfig != null) {
            throw new IllegalStateException("sentinel servers config already used!");
        }
    }
    
    private void checkMasterSlaveServersConfig() {
        if (this.masterSlaveServersConfig != null) {
            throw new IllegalStateException("master/slave servers already used!");
        }
    }
    
    private void checkSingleServerConfig() {
        if (this.singleServerConfig != null) {
            throw new IllegalStateException("single server config already used!");
        }
    }
    
    private void checkReplicatedServersConfig() {
        if (this.replicatedServersConfig != null) {
            throw new IllegalStateException("Replication servers config already used!");
        }
    }
    
    public Config setTransportMode(final TransportMode transportMode) {
        this.transportMode = transportMode;
        return this;
    }
    
    public TransportMode getTransportMode() {
        return this.transportMode;
    }
    
    public Config setNettyThreads(final int nettyThreads) {
        this.nettyThreads = nettyThreads;
        return this;
    }
    
    public int getNettyThreads() {
        return this.nettyThreads;
    }
    
    public Executor getNettyExecutor() {
        return this.nettyExecutor;
    }
    
    public Config setNettyExecutor(final Executor nettyExecutor) {
        this.nettyExecutor = nettyExecutor;
        return this;
    }
    
    public Config setExecutor(final ExecutorService executor) {
        this.executor = executor;
        return this;
    }
    
    public ExecutorService getExecutor() {
        return this.executor;
    }
    
    public Config setEventLoopGroup(final EventLoopGroup eventLoopGroup) {
        this.eventLoopGroup = eventLoopGroup;
        return this;
    }
    
    public EventLoopGroup getEventLoopGroup() {
        return this.eventLoopGroup;
    }
    
    public Config setLockWatchdogTimeout(final long lockWatchdogTimeout) {
        this.lockWatchdogTimeout = lockWatchdogTimeout;
        return this;
    }
    
    public long getLockWatchdogTimeout() {
        return this.lockWatchdogTimeout;
    }
    
    public Config setLockWatchdogBatchSize(final int lockWatchdogBatchSize) {
        this.lockWatchdogBatchSize = lockWatchdogBatchSize;
        return this;
    }
    
    public int getLockWatchdogBatchSize() {
        return this.lockWatchdogBatchSize;
    }
    
    public Config setCheckLockSyncedSlaves(final boolean checkLockSyncedSlaves) {
        this.checkLockSyncedSlaves = checkLockSyncedSlaves;
        return this;
    }
    
    public boolean isCheckLockSyncedSlaves() {
        return this.checkLockSyncedSlaves;
    }
    
    public Config setKeepPubSubOrder(final boolean keepPubSubOrder) {
        this.keepPubSubOrder = keepPubSubOrder;
        return this;
    }
    
    public boolean isKeepPubSubOrder() {
        return this.keepPubSubOrder;
    }
    
    public Config setAddressResolverGroupFactory(final AddressResolverGroupFactory addressResolverGroupFactory) {
        this.addressResolverGroupFactory = addressResolverGroupFactory;
        return this;
    }
    
    public AddressResolverGroupFactory getAddressResolverGroupFactory() {
        return this.addressResolverGroupFactory;
    }
    
    @Deprecated
    public static Config fromJSON(final String content) throws IOException {
        Config.log.error("JSON configuration is deprecated and will be removed in future!");
        final ConfigSupport support = new ConfigSupport();
        return support.fromJSON(content, Config.class);
    }
    
    @Deprecated
    public static Config fromJSON(final InputStream inputStream) throws IOException {
        Config.log.error("JSON configuration is deprecated and will be removed in future!");
        final ConfigSupport support = new ConfigSupport();
        return support.fromJSON(inputStream, Config.class);
    }
    
    @Deprecated
    public static Config fromJSON(final File file, final ClassLoader classLoader) throws IOException {
        Config.log.error("JSON configuration is deprecated and will be removed in future!");
        final ConfigSupport support = new ConfigSupport();
        return support.fromJSON(file, Config.class, classLoader);
    }
    
    @Deprecated
    public static Config fromJSON(final File file) throws IOException {
        Config.log.error("JSON configuration is deprecated and will be removed in future!");
        return fromJSON(file, null);
    }
    
    @Deprecated
    public static Config fromJSON(final URL url) throws IOException {
        Config.log.error("JSON configuration is deprecated and will be removed in future!");
        final ConfigSupport support = new ConfigSupport();
        return support.fromJSON(url, Config.class);
    }
    
    @Deprecated
    public static Config fromJSON(final Reader reader) throws IOException {
        Config.log.error("JSON configuration is deprecated and will be removed in future!");
        final ConfigSupport support = new ConfigSupport();
        return support.fromJSON(reader, Config.class);
    }
    
    @Deprecated
    public String toJSON() throws IOException {
        Config.log.error("JSON configuration is deprecated and will be removed in future!");
        final ConfigSupport support = new ConfigSupport();
        return support.toJSON(this);
    }
    
    public static Config fromYAML(final String content) throws IOException {
        final ConfigSupport support = new ConfigSupport();
        return support.fromYAML(content, Config.class);
    }
    
    public static Config fromYAML(final InputStream inputStream) throws IOException {
        final ConfigSupport support = new ConfigSupport();
        return support.fromYAML(inputStream, Config.class);
    }
    
    public static Config fromYAML(final File file) throws IOException {
        return fromYAML(file, null);
    }
    
    public static Config fromYAML(final File file, final ClassLoader classLoader) throws IOException {
        final ConfigSupport support = new ConfigSupport();
        return support.fromYAML(file, Config.class, classLoader);
    }
    
    public static Config fromYAML(final URL url) throws IOException {
        final ConfigSupport support = new ConfigSupport();
        return support.fromYAML(url, Config.class);
    }
    
    public static Config fromYAML(final Reader reader) throws IOException {
        final ConfigSupport support = new ConfigSupport();
        return support.fromYAML(reader, Config.class);
    }
    
    public String toYAML() throws IOException {
        final ConfigSupport support = new ConfigSupport();
        return support.toYAML(this);
    }
    
    public Config setUseScriptCache(final boolean useScriptCache) {
        this.useScriptCache = useScriptCache;
        return this;
    }
    
    public boolean isUseScriptCache() {
        return this.useScriptCache;
    }
    
    public int getMinCleanUpDelay() {
        return this.minCleanUpDelay;
    }
    
    public Config setMinCleanUpDelay(final int minCleanUpDelay) {
        this.minCleanUpDelay = minCleanUpDelay;
        return this;
    }
    
    public int getMaxCleanUpDelay() {
        return this.maxCleanUpDelay;
    }
    
    public Config setMaxCleanUpDelay(final int maxCleanUpDelay) {
        this.maxCleanUpDelay = maxCleanUpDelay;
        return this;
    }
    
    public int getCleanUpKeysAmount() {
        return this.cleanUpKeysAmount;
    }
    
    public Config setCleanUpKeysAmount(final int cleanUpKeysAmount) {
        this.cleanUpKeysAmount = cleanUpKeysAmount;
        return this;
    }
    
    public boolean isUseThreadClassLoader() {
        return this.useThreadClassLoader;
    }
    
    public Config setUseThreadClassLoader(final boolean useThreadClassLoader) {
        this.useThreadClassLoader = useThreadClassLoader;
        return this;
    }
    
    public long getReliableTopicWatchdogTimeout() {
        return this.reliableTopicWatchdogTimeout;
    }
    
    public Config setReliableTopicWatchdogTimeout(final long timeout) {
        this.reliableTopicWatchdogTimeout = timeout;
        return this;
    }
    
    public ConnectionListener getConnectionListener() {
        return this.connectionListener;
    }
    
    public Config setConnectionListener(final ConnectionListener connectionListener) {
        this.connectionListener = connectionListener;
        return this;
    }
    
    public long getSlavesSyncTimeout() {
        return this.slavesSyncTimeout;
    }
    
    public Config setSlavesSyncTimeout(final long timeout) {
        this.slavesSyncTimeout = timeout;
        return this;
    }
    
    public boolean isLazyInitialization() {
        return this.lazyInitialization;
    }
    
    public Config setLazyInitialization(final boolean lazyInitialization) {
        this.lazyInitialization = lazyInitialization;
        return this;
    }
    
    public Protocol getProtocol() {
        return this.protocol;
    }
    
    public Config setProtocol(final Protocol protocol) {
        this.protocol = protocol;
        return this;
    }
    
    static {
        log = LoggerFactory.getLogger((Class)Config.class);
    }
}
