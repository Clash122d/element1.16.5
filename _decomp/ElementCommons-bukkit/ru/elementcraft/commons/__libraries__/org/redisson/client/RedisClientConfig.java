// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

import ru.elementcraft.commons.__libraries__.org.redisson.config.DefaultCommandMapper;
import io.netty.channel.socket.nio.NioSocketChannel;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Protocol;
import ru.elementcraft.commons.__libraries__.org.redisson.config.CommandMapper;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.redisson.config.CredentialsResolver;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.TrustManagerFactory;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.redisson.config.SslProvider;
import ru.elementcraft.commons.__libraries__.org.redisson.config.SslVerificationMode;
import io.netty.channel.socket.DuplexChannel;
import io.netty.resolver.AddressResolverGroup;
import io.netty.channel.EventLoopGroup;
import java.util.concurrent.ExecutorService;
import io.netty.util.Timer;
import java.net.InetSocketAddress;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;

public class RedisClientConfig
{
    private RedisURI address;
    private InetSocketAddress addr;
    private Timer timer;
    private ExecutorService executor;
    private EventLoopGroup group;
    private AddressResolverGroup<InetSocketAddress> resolverGroup;
    private Class<? extends DuplexChannel> socketChannelClass;
    private int connectTimeout;
    private int commandTimeout;
    private String username;
    private String password;
    private int database;
    private String clientName;
    private boolean readOnly;
    private boolean keepPubSubOrder;
    private int pingConnectionInterval;
    private boolean keepAlive;
    private int tcpKeepAliveCount;
    private int tcpKeepAliveIdle;
    private int tcpKeepAliveInterval;
    private int tcpUserTimeout;
    private boolean tcpNoDelay;
    private String sslHostname;
    private SslVerificationMode sslVerificationMode;
    private SslProvider sslProvider;
    private String sslKeystoreType;
    private URL sslTruststore;
    private String sslTruststorePassword;
    private URL sslKeystore;
    private String sslKeystorePassword;
    private String[] sslProtocols;
    private String[] sslCiphers;
    private TrustManagerFactory sslTrustManagerFactory;
    private KeyManagerFactory sslKeyManagerFactory;
    private NettyHook nettyHook;
    private CredentialsResolver credentialsResolver;
    private Consumer<InetSocketAddress> connectedListener;
    private Consumer<InetSocketAddress> disconnectedListener;
    private CommandMapper commandMapper;
    private FailedNodeDetector failedNodeDetector;
    private Protocol protocol;
    
    public RedisClientConfig() {
        this.socketChannelClass = (Class<? extends DuplexChannel>)NioSocketChannel.class;
        this.connectTimeout = 10000;
        this.commandTimeout = 10000;
        this.keepPubSubOrder = true;
        this.sslVerificationMode = SslVerificationMode.STRICT;
        this.sslProvider = SslProvider.JDK;
        this.nettyHook = new DefaultNettyHook();
        this.credentialsResolver = new DefaultCredentialsResolver();
        this.commandMapper = new DefaultCommandMapper();
        this.failedNodeDetector = new FailedConnectionDetector();
        this.protocol = Protocol.RESP2;
    }
    
    RedisClientConfig(final RedisClientConfig config) {
        this.socketChannelClass = (Class<? extends DuplexChannel>)NioSocketChannel.class;
        this.connectTimeout = 10000;
        this.commandTimeout = 10000;
        this.keepPubSubOrder = true;
        this.sslVerificationMode = SslVerificationMode.STRICT;
        this.sslProvider = SslProvider.JDK;
        this.nettyHook = new DefaultNettyHook();
        this.credentialsResolver = new DefaultCredentialsResolver();
        this.commandMapper = new DefaultCommandMapper();
        this.failedNodeDetector = new FailedConnectionDetector();
        this.protocol = Protocol.RESP2;
        this.nettyHook = config.nettyHook;
        this.addr = config.addr;
        this.address = config.address;
        this.timer = config.timer;
        this.executor = config.executor;
        this.group = config.group;
        this.socketChannelClass = config.socketChannelClass;
        this.connectTimeout = config.connectTimeout;
        this.commandTimeout = config.commandTimeout;
        this.password = config.password;
        this.username = config.username;
        this.database = config.database;
        this.clientName = config.clientName;
        this.readOnly = config.readOnly;
        this.keepPubSubOrder = config.keepPubSubOrder;
        this.pingConnectionInterval = config.pingConnectionInterval;
        this.keepAlive = config.keepAlive;
        this.tcpNoDelay = config.tcpNoDelay;
        this.sslProvider = config.sslProvider;
        this.sslTruststore = config.sslTruststore;
        this.sslTruststorePassword = config.sslTruststorePassword;
        this.sslKeystore = config.sslKeystore;
        this.sslKeystorePassword = config.sslKeystorePassword;
        this.sslProtocols = config.sslProtocols;
        this.sslCiphers = config.sslCiphers;
        this.resolverGroup = config.resolverGroup;
        this.sslHostname = config.sslHostname;
        this.credentialsResolver = config.credentialsResolver;
        this.connectedListener = config.connectedListener;
        this.disconnectedListener = config.disconnectedListener;
        this.sslKeyManagerFactory = config.sslKeyManagerFactory;
        this.sslTrustManagerFactory = config.sslTrustManagerFactory;
        this.commandMapper = config.commandMapper;
        this.failedNodeDetector = config.failedNodeDetector;
        this.tcpKeepAliveCount = config.tcpKeepAliveCount;
        this.tcpKeepAliveIdle = config.tcpKeepAliveIdle;
        this.tcpKeepAliveInterval = config.tcpKeepAliveInterval;
        this.tcpUserTimeout = config.tcpUserTimeout;
        this.protocol = config.protocol;
        this.sslKeystoreType = config.sslKeystoreType;
        this.sslVerificationMode = config.sslVerificationMode;
    }
    
    public NettyHook getNettyHook() {
        return this.nettyHook;
    }
    
    public RedisClientConfig setNettyHook(final NettyHook nettyHook) {
        this.nettyHook = nettyHook;
        return this;
    }
    
    public String getSslHostname() {
        return this.sslHostname;
    }
    
    public RedisClientConfig setSslHostname(final String sslHostname) {
        this.sslHostname = sslHostname;
        return this;
    }
    
    public RedisClientConfig setAddress(final String host, final int port) {
        this.address = new RedisURI("redis://" + host + ":" + port);
        return this;
    }
    
    public RedisClientConfig setAddress(final String address) {
        this.address = new RedisURI(address);
        return this;
    }
    
    public RedisClientConfig setAddress(final InetSocketAddress addr, final RedisURI address) {
        this.addr = addr;
        this.address = address;
        return this;
    }
    
    public RedisClientConfig setAddress(final RedisURI address) {
        this.address = address;
        return this;
    }
    
    public RedisURI getAddress() {
        return this.address;
    }
    
    public InetSocketAddress getAddr() {
        return this.addr;
    }
    
    public Timer getTimer() {
        return this.timer;
    }
    
    public RedisClientConfig setTimer(final Timer timer) {
        this.timer = timer;
        return this;
    }
    
    public ExecutorService getExecutor() {
        return this.executor;
    }
    
    public RedisClientConfig setExecutor(final ExecutorService executor) {
        this.executor = executor;
        return this;
    }
    
    public EventLoopGroup getGroup() {
        return this.group;
    }
    
    public RedisClientConfig setGroup(final EventLoopGroup group) {
        this.group = group;
        return this;
    }
    
    public Class<? extends DuplexChannel> getSocketChannelClass() {
        return this.socketChannelClass;
    }
    
    public RedisClientConfig setSocketChannelClass(final Class<? extends DuplexChannel> socketChannelClass) {
        this.socketChannelClass = socketChannelClass;
        return this;
    }
    
    public int getConnectTimeout() {
        return this.connectTimeout;
    }
    
    public RedisClientConfig setConnectTimeout(final int connectTimeout) {
        this.connectTimeout = connectTimeout;
        return this;
    }
    
    public int getCommandTimeout() {
        return this.commandTimeout;
    }
    
    public RedisClientConfig setCommandTimeout(final int commandTimeout) {
        this.commandTimeout = commandTimeout;
        return this;
    }
    
    public SslProvider getSslProvider() {
        return this.sslProvider;
    }
    
    public RedisClientConfig setSslProvider(final SslProvider sslMode) {
        this.sslProvider = sslMode;
        return this;
    }
    
    public URL getSslTruststore() {
        return this.sslTruststore;
    }
    
    public RedisClientConfig setSslTruststore(final URL sslTruststore) {
        this.sslTruststore = sslTruststore;
        return this;
    }
    
    public URL getSslKeystore() {
        return this.sslKeystore;
    }
    
    public RedisClientConfig setSslKeystore(final URL sslKeystore) {
        this.sslKeystore = sslKeystore;
        return this;
    }
    
    public String getSslKeystorePassword() {
        return this.sslKeystorePassword;
    }
    
    public RedisClientConfig setSslKeystorePassword(final String sslKeystorePassword) {
        this.sslKeystorePassword = sslKeystorePassword;
        return this;
    }
    
    public String getSslTruststorePassword() {
        return this.sslTruststorePassword;
    }
    
    public RedisClientConfig setSslTruststorePassword(final String sslTruststorePassword) {
        this.sslTruststorePassword = sslTruststorePassword;
        return this;
    }
    
    @Deprecated
    public boolean isSslEnableEndpointIdentification() {
        return this.sslVerificationMode == SslVerificationMode.STRICT;
    }
    
    @Deprecated
    public RedisClientConfig setSslEnableEndpointIdentification(final boolean enableEndpointIdentification) {
        if (enableEndpointIdentification) {
            this.sslVerificationMode = SslVerificationMode.STRICT;
        }
        else {
            this.sslVerificationMode = SslVerificationMode.NONE;
        }
        return this;
    }
    
    public String getPassword() {
        return this.password;
    }
    
    public RedisClientConfig setPassword(final String password) {
        this.password = password;
        return this;
    }
    
    public int getDatabase() {
        return this.database;
    }
    
    public RedisClientConfig setDatabase(final int database) {
        this.database = database;
        return this;
    }
    
    public String getClientName() {
        return this.clientName;
    }
    
    public RedisClientConfig setClientName(final String clientName) {
        this.clientName = clientName;
        return this;
    }
    
    public boolean isReadOnly() {
        return this.readOnly;
    }
    
    public RedisClientConfig setReadOnly(final boolean readOnly) {
        this.readOnly = readOnly;
        return this;
    }
    
    public boolean isKeepPubSubOrder() {
        return this.keepPubSubOrder;
    }
    
    public RedisClientConfig setKeepPubSubOrder(final boolean keepPubSubOrder) {
        this.keepPubSubOrder = keepPubSubOrder;
        return this;
    }
    
    public int getPingConnectionInterval() {
        return this.pingConnectionInterval;
    }
    
    public RedisClientConfig setPingConnectionInterval(final int pingConnectionInterval) {
        this.pingConnectionInterval = pingConnectionInterval;
        return this;
    }
    
    public boolean isKeepAlive() {
        return this.keepAlive;
    }
    
    public RedisClientConfig setKeepAlive(final boolean keepAlive) {
        this.keepAlive = keepAlive;
        return this;
    }
    
    public int getTcpKeepAliveCount() {
        return this.tcpKeepAliveCount;
    }
    
    public RedisClientConfig setTcpKeepAliveCount(final int tcpKeepAliveCount) {
        this.tcpKeepAliveCount = tcpKeepAliveCount;
        return this;
    }
    
    public int getTcpKeepAliveIdle() {
        return this.tcpKeepAliveIdle;
    }
    
    public RedisClientConfig setTcpKeepAliveIdle(final int tcpKeepAliveIdle) {
        this.tcpKeepAliveIdle = tcpKeepAliveIdle;
        return this;
    }
    
    public int getTcpKeepAliveInterval() {
        return this.tcpKeepAliveInterval;
    }
    
    public RedisClientConfig setTcpKeepAliveInterval(final int tcpKeepAliveInterval) {
        this.tcpKeepAliveInterval = tcpKeepAliveInterval;
        return this;
    }
    
    public int getTcpUserTimeout() {
        return this.tcpUserTimeout;
    }
    
    public RedisClientConfig setTcpUserTimeout(final int tcpUserTimeout) {
        this.tcpUserTimeout = tcpUserTimeout;
        return this;
    }
    
    public boolean isTcpNoDelay() {
        return this.tcpNoDelay;
    }
    
    public RedisClientConfig setTcpNoDelay(final boolean tcpNoDelay) {
        this.tcpNoDelay = tcpNoDelay;
        return this;
    }
    
    public AddressResolverGroup<InetSocketAddress> getResolverGroup() {
        return this.resolverGroup;
    }
    
    public RedisClientConfig setResolverGroup(final AddressResolverGroup<InetSocketAddress> resolverGroup) {
        this.resolverGroup = resolverGroup;
        return this;
    }
    
    public String getUsername() {
        return this.username;
    }
    
    public RedisClientConfig setUsername(final String username) {
        this.username = username;
        return this;
    }
    
    public String[] getSslProtocols() {
        return this.sslProtocols;
    }
    
    public RedisClientConfig setSslProtocols(final String[] sslProtocols) {
        this.sslProtocols = sslProtocols;
        return this;
    }
    
    public String[] getSslCiphers() {
        return this.sslCiphers;
    }
    
    public RedisClientConfig setSslCiphers(final String[] sslCiphers) {
        this.sslCiphers = sslCiphers;
        return this;
    }
    
    public CredentialsResolver getCredentialsResolver() {
        return this.credentialsResolver;
    }
    
    public RedisClientConfig setCredentialsResolver(final CredentialsResolver credentialsResolver) {
        this.credentialsResolver = credentialsResolver;
        return this;
    }
    
    public Consumer<InetSocketAddress> getConnectedListener() {
        return this.connectedListener;
    }
    
    public RedisClientConfig setConnectedListener(final Consumer<InetSocketAddress> connectedListener) {
        this.connectedListener = connectedListener;
        return this;
    }
    
    public Consumer<InetSocketAddress> getDisconnectedListener() {
        return this.disconnectedListener;
    }
    
    public RedisClientConfig setDisconnectedListener(final Consumer<InetSocketAddress> disconnectedListener) {
        this.disconnectedListener = disconnectedListener;
        return this;
    }
    
    public TrustManagerFactory getSslTrustManagerFactory() {
        return this.sslTrustManagerFactory;
    }
    
    public RedisClientConfig setSslTrustManagerFactory(final TrustManagerFactory sslTrustManagerFactory) {
        this.sslTrustManagerFactory = sslTrustManagerFactory;
        return this;
    }
    
    public KeyManagerFactory getSslKeyManagerFactory() {
        return this.sslKeyManagerFactory;
    }
    
    public RedisClientConfig setSslKeyManagerFactory(final KeyManagerFactory sslKeyManagerFactory) {
        this.sslKeyManagerFactory = sslKeyManagerFactory;
        return this;
    }
    
    public CommandMapper getCommandMapper() {
        return this.commandMapper;
    }
    
    public RedisClientConfig setCommandMapper(final CommandMapper commandMapper) {
        this.commandMapper = commandMapper;
        return this;
    }
    
    public FailedNodeDetector getFailedNodeDetector() {
        return this.failedNodeDetector;
    }
    
    public RedisClientConfig setFailedNodeDetector(final FailedNodeDetector failedNodeDetector) {
        this.failedNodeDetector = failedNodeDetector;
        return this;
    }
    
    public Protocol getProtocol() {
        return this.protocol;
    }
    
    public RedisClientConfig setProtocol(final Protocol protocol) {
        this.protocol = protocol;
        return this;
    }
    
    public String getSslKeystoreType() {
        return this.sslKeystoreType;
    }
    
    public RedisClientConfig setSslKeystoreType(final String sslKeystoreType) {
        this.sslKeystoreType = sslKeystoreType;
        return this;
    }
    
    public SslVerificationMode getSslVerificationMode() {
        return this.sslVerificationMode;
    }
    
    public RedisClientConfig setSslVerificationMode(final SslVerificationMode sslVerificationMode) {
        this.sslVerificationMode = sslVerificationMode;
        return this;
    }
}
