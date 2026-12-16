// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.ProxyUtils;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy.ProxyServer;
import java.util.Collection;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.cookie.ThreadSafeCookieStore;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.channel.DefaultKeepAliveStrategy;
import java.util.LinkedList;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.config.AsyncHttpClientConfigDefaults;
import io.netty.channel.Channel;
import java.util.function.Consumer;
import java.util.concurrent.ThreadFactory;
import io.netty.util.Timer;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.ChannelOption;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.cookie.CookieStore;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.filter.IOExceptionFilter;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.filter.ResponseFilter;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.filter.RequestFilter;
import java.util.List;
import io.netty.handler.ssl.SslContext;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.channel.KeepAliveStrategy;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ConnectionSemaphoreFactory;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.channel.ChannelPool;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy.ProxyServerSelector;

public class DefaultAsyncHttpClientConfig implements AsyncHttpClientConfig
{
    private final boolean followRedirect;
    private final int maxRedirects;
    private final boolean strict302Handling;
    private final boolean compressionEnforced;
    private final String userAgent;
    private final Realm realm;
    private final int maxRequestRetry;
    private final boolean disableUrlEncodingForBoundRequests;
    private final boolean useLaxCookieEncoder;
    private final boolean disableZeroCopy;
    private final boolean keepEncodingHeader;
    private final ProxyServerSelector proxyServerSelector;
    private final boolean validateResponseHeaders;
    private final boolean aggregateWebSocketFrameFragments;
    private final boolean enablewebSocketCompression;
    private final int webSocketMaxBufferSize;
    private final int webSocketMaxFrameSize;
    private final int connectTimeout;
    private final int requestTimeout;
    private final int readTimeout;
    private final int shutdownQuietPeriod;
    private final int shutdownTimeout;
    private final boolean keepAlive;
    private final int pooledConnectionIdleTimeout;
    private final int connectionPoolCleanerPeriod;
    private final int connectionTtl;
    private final int maxConnections;
    private final int maxConnectionsPerHost;
    private final int acquireFreeChannelTimeout;
    private final ChannelPool channelPool;
    private final ConnectionSemaphoreFactory connectionSemaphoreFactory;
    private final KeepAliveStrategy keepAliveStrategy;
    private final boolean useOpenSsl;
    private final boolean useInsecureTrustManager;
    private final boolean disableHttpsEndpointIdentificationAlgorithm;
    private final int handshakeTimeout;
    private final String[] enabledProtocols;
    private final String[] enabledCipherSuites;
    private final boolean filterInsecureCipherSuites;
    private final int sslSessionCacheSize;
    private final int sslSessionTimeout;
    private final SslContext sslContext;
    private final SslEngineFactory sslEngineFactory;
    private final List<RequestFilter> requestFilters;
    private final List<ResponseFilter> responseFilters;
    private final List<IOExceptionFilter> ioExceptionFilters;
    private final CookieStore cookieStore;
    private final int expiredCookieEvictionDelay;
    private final String threadPoolName;
    private final int httpClientCodecMaxInitialLineLength;
    private final int httpClientCodecMaxHeaderSize;
    private final int httpClientCodecMaxChunkSize;
    private final int httpClientCodecInitialBufferSize;
    private final int chunkedFileChunkSize;
    private final Map<ChannelOption<Object>, Object> channelOptions;
    private final EventLoopGroup eventLoopGroup;
    private final boolean useNativeTransport;
    private final ByteBufAllocator allocator;
    private final boolean tcpNoDelay;
    private final boolean soReuseAddress;
    private final boolean soKeepAlive;
    private final int soLinger;
    private final int soSndBuf;
    private final int soRcvBuf;
    private final Timer nettyTimer;
    private final ThreadFactory threadFactory;
    private final Consumer<Channel> httpAdditionalChannelInitializer;
    private final Consumer<Channel> wsAdditionalChannelInitializer;
    private final ResponseBodyPartFactory responseBodyPartFactory;
    private final int ioThreadsCount;
    private final long hashedWheelTimerTickDuration;
    private final int hashedWheelTimerSize;
    
    private DefaultAsyncHttpClientConfig(final boolean followRedirect, final int maxRedirects, final boolean strict302Handling, final boolean compressionEnforced, final String userAgent, final Realm realm, final int maxRequestRetry, final boolean disableUrlEncodingForBoundRequests, final boolean useLaxCookieEncoder, final boolean disableZeroCopy, final boolean keepEncodingHeader, final ProxyServerSelector proxyServerSelector, final boolean validateResponseHeaders, final boolean aggregateWebSocketFrameFragments, final boolean enablewebSocketCompression, final int connectTimeout, final int requestTimeout, final int readTimeout, final int shutdownQuietPeriod, final int shutdownTimeout, final boolean keepAlive, final int pooledConnectionIdleTimeout, final int connectionPoolCleanerPeriod, final int connectionTtl, final int maxConnections, final int maxConnectionsPerHost, final int acquireFreeChannelTimeout, final ChannelPool channelPool, final ConnectionSemaphoreFactory connectionSemaphoreFactory, final KeepAliveStrategy keepAliveStrategy, final boolean useOpenSsl, final boolean useInsecureTrustManager, final boolean disableHttpsEndpointIdentificationAlgorithm, final int handshakeTimeout, final String[] enabledProtocols, final String[] enabledCipherSuites, final boolean filterInsecureCipherSuites, final int sslSessionCacheSize, final int sslSessionTimeout, final SslContext sslContext, final SslEngineFactory sslEngineFactory, final List<RequestFilter> requestFilters, final List<ResponseFilter> responseFilters, final List<IOExceptionFilter> ioExceptionFilters, final CookieStore cookieStore, final int expiredCookieEvictionDelay, final boolean tcpNoDelay, final boolean soReuseAddress, final boolean soKeepAlive, final int soLinger, final int soSndBuf, final int soRcvBuf, final String threadPoolName, final int httpClientCodecMaxInitialLineLength, final int httpClientCodecMaxHeaderSize, final int httpClientCodecMaxChunkSize, final int httpClientCodecInitialBufferSize, final int chunkedFileChunkSize, final int webSocketMaxBufferSize, final int webSocketMaxFrameSize, final Map<ChannelOption<Object>, Object> channelOptions, final EventLoopGroup eventLoopGroup, final boolean useNativeTransport, final ByteBufAllocator allocator, final Timer nettyTimer, final ThreadFactory threadFactory, final Consumer<Channel> httpAdditionalChannelInitializer, final Consumer<Channel> wsAdditionalChannelInitializer, final ResponseBodyPartFactory responseBodyPartFactory, final int ioThreadsCount, final long hashedWheelTimerTickDuration, final int hashedWheelTimerSize) {
        this.followRedirect = followRedirect;
        this.maxRedirects = maxRedirects;
        this.strict302Handling = strict302Handling;
        this.compressionEnforced = compressionEnforced;
        this.userAgent = userAgent;
        this.realm = realm;
        this.maxRequestRetry = maxRequestRetry;
        this.disableUrlEncodingForBoundRequests = disableUrlEncodingForBoundRequests;
        this.useLaxCookieEncoder = useLaxCookieEncoder;
        this.disableZeroCopy = disableZeroCopy;
        this.keepEncodingHeader = keepEncodingHeader;
        this.proxyServerSelector = proxyServerSelector;
        this.validateResponseHeaders = validateResponseHeaders;
        this.aggregateWebSocketFrameFragments = aggregateWebSocketFrameFragments;
        this.enablewebSocketCompression = enablewebSocketCompression;
        this.webSocketMaxBufferSize = webSocketMaxBufferSize;
        this.webSocketMaxFrameSize = webSocketMaxFrameSize;
        this.connectTimeout = connectTimeout;
        this.requestTimeout = requestTimeout;
        this.readTimeout = readTimeout;
        this.shutdownQuietPeriod = shutdownQuietPeriod;
        this.shutdownTimeout = shutdownTimeout;
        this.keepAlive = keepAlive;
        this.pooledConnectionIdleTimeout = pooledConnectionIdleTimeout;
        this.connectionPoolCleanerPeriod = connectionPoolCleanerPeriod;
        this.connectionTtl = connectionTtl;
        this.maxConnections = maxConnections;
        this.maxConnectionsPerHost = maxConnectionsPerHost;
        this.acquireFreeChannelTimeout = acquireFreeChannelTimeout;
        this.channelPool = channelPool;
        this.connectionSemaphoreFactory = connectionSemaphoreFactory;
        this.keepAliveStrategy = keepAliveStrategy;
        this.useOpenSsl = useOpenSsl;
        this.useInsecureTrustManager = useInsecureTrustManager;
        this.disableHttpsEndpointIdentificationAlgorithm = disableHttpsEndpointIdentificationAlgorithm;
        this.handshakeTimeout = handshakeTimeout;
        this.enabledProtocols = enabledProtocols;
        this.enabledCipherSuites = enabledCipherSuites;
        this.filterInsecureCipherSuites = filterInsecureCipherSuites;
        this.sslSessionCacheSize = sslSessionCacheSize;
        this.sslSessionTimeout = sslSessionTimeout;
        this.sslContext = sslContext;
        this.sslEngineFactory = sslEngineFactory;
        this.requestFilters = requestFilters;
        this.responseFilters = responseFilters;
        this.ioExceptionFilters = ioExceptionFilters;
        this.cookieStore = cookieStore;
        this.expiredCookieEvictionDelay = expiredCookieEvictionDelay;
        this.tcpNoDelay = tcpNoDelay;
        this.soReuseAddress = soReuseAddress;
        this.soKeepAlive = soKeepAlive;
        this.soLinger = soLinger;
        this.soSndBuf = soSndBuf;
        this.soRcvBuf = soRcvBuf;
        this.threadPoolName = threadPoolName;
        this.httpClientCodecMaxInitialLineLength = httpClientCodecMaxInitialLineLength;
        this.httpClientCodecMaxHeaderSize = httpClientCodecMaxHeaderSize;
        this.httpClientCodecMaxChunkSize = httpClientCodecMaxChunkSize;
        this.httpClientCodecInitialBufferSize = httpClientCodecInitialBufferSize;
        this.chunkedFileChunkSize = chunkedFileChunkSize;
        this.channelOptions = channelOptions;
        this.eventLoopGroup = eventLoopGroup;
        this.useNativeTransport = useNativeTransport;
        this.allocator = allocator;
        this.nettyTimer = nettyTimer;
        this.threadFactory = threadFactory;
        this.httpAdditionalChannelInitializer = httpAdditionalChannelInitializer;
        this.wsAdditionalChannelInitializer = wsAdditionalChannelInitializer;
        this.responseBodyPartFactory = responseBodyPartFactory;
        this.ioThreadsCount = ioThreadsCount;
        this.hashedWheelTimerTickDuration = hashedWheelTimerTickDuration;
        this.hashedWheelTimerSize = hashedWheelTimerSize;
    }
    
    @Override
    public String getAhcVersion() {
        return AsyncHttpClientConfigDefaults.AHC_VERSION;
    }
    
    @Override
    public boolean isFollowRedirect() {
        return this.followRedirect;
    }
    
    @Override
    public int getMaxRedirects() {
        return this.maxRedirects;
    }
    
    @Override
    public boolean isStrict302Handling() {
        return this.strict302Handling;
    }
    
    @Override
    public boolean isCompressionEnforced() {
        return this.compressionEnforced;
    }
    
    @Override
    public String getUserAgent() {
        return this.userAgent;
    }
    
    @Override
    public Realm getRealm() {
        return this.realm;
    }
    
    @Override
    public int getMaxRequestRetry() {
        return this.maxRequestRetry;
    }
    
    @Override
    public boolean isDisableUrlEncodingForBoundRequests() {
        return this.disableUrlEncodingForBoundRequests;
    }
    
    @Override
    public boolean isUseLaxCookieEncoder() {
        return this.useLaxCookieEncoder;
    }
    
    @Override
    public boolean isDisableZeroCopy() {
        return this.disableZeroCopy;
    }
    
    @Override
    public boolean isKeepEncodingHeader() {
        return this.keepEncodingHeader;
    }
    
    @Override
    public ProxyServerSelector getProxyServerSelector() {
        return this.proxyServerSelector;
    }
    
    @Override
    public boolean isAggregateWebSocketFrameFragments() {
        return this.aggregateWebSocketFrameFragments;
    }
    
    @Override
    public boolean isEnableWebSocketCompression() {
        return this.enablewebSocketCompression;
    }
    
    @Override
    public int getWebSocketMaxBufferSize() {
        return this.webSocketMaxBufferSize;
    }
    
    @Override
    public int getWebSocketMaxFrameSize() {
        return this.webSocketMaxFrameSize;
    }
    
    @Override
    public int getConnectTimeout() {
        return this.connectTimeout;
    }
    
    @Override
    public int getRequestTimeout() {
        return this.requestTimeout;
    }
    
    @Override
    public int getReadTimeout() {
        return this.readTimeout;
    }
    
    @Override
    public int getShutdownQuietPeriod() {
        return this.shutdownQuietPeriod;
    }
    
    @Override
    public int getShutdownTimeout() {
        return this.shutdownTimeout;
    }
    
    @Override
    public boolean isKeepAlive() {
        return this.keepAlive;
    }
    
    @Override
    public int getPooledConnectionIdleTimeout() {
        return this.pooledConnectionIdleTimeout;
    }
    
    @Override
    public int getConnectionPoolCleanerPeriod() {
        return this.connectionPoolCleanerPeriod;
    }
    
    @Override
    public int getConnectionTtl() {
        return this.connectionTtl;
    }
    
    @Override
    public int getMaxConnections() {
        return this.maxConnections;
    }
    
    @Override
    public int getMaxConnectionsPerHost() {
        return this.maxConnectionsPerHost;
    }
    
    @Override
    public int getAcquireFreeChannelTimeout() {
        return this.acquireFreeChannelTimeout;
    }
    
    @Override
    public ChannelPool getChannelPool() {
        return this.channelPool;
    }
    
    @Override
    public ConnectionSemaphoreFactory getConnectionSemaphoreFactory() {
        return this.connectionSemaphoreFactory;
    }
    
    @Override
    public KeepAliveStrategy getKeepAliveStrategy() {
        return this.keepAliveStrategy;
    }
    
    @Override
    public boolean isValidateResponseHeaders() {
        return this.validateResponseHeaders;
    }
    
    @Override
    public boolean isUseOpenSsl() {
        return this.useOpenSsl;
    }
    
    @Override
    public boolean isUseInsecureTrustManager() {
        return this.useInsecureTrustManager;
    }
    
    @Override
    public boolean isDisableHttpsEndpointIdentificationAlgorithm() {
        return this.disableHttpsEndpointIdentificationAlgorithm;
    }
    
    @Override
    public int getHandshakeTimeout() {
        return this.handshakeTimeout;
    }
    
    @Override
    public String[] getEnabledProtocols() {
        return this.enabledProtocols;
    }
    
    @Override
    public String[] getEnabledCipherSuites() {
        return this.enabledCipherSuites;
    }
    
    @Override
    public boolean isFilterInsecureCipherSuites() {
        return this.filterInsecureCipherSuites;
    }
    
    @Override
    public int getSslSessionCacheSize() {
        return this.sslSessionCacheSize;
    }
    
    @Override
    public int getSslSessionTimeout() {
        return this.sslSessionTimeout;
    }
    
    @Override
    public SslContext getSslContext() {
        return this.sslContext;
    }
    
    @Override
    public SslEngineFactory getSslEngineFactory() {
        return this.sslEngineFactory;
    }
    
    @Override
    public List<RequestFilter> getRequestFilters() {
        return this.requestFilters;
    }
    
    @Override
    public List<ResponseFilter> getResponseFilters() {
        return this.responseFilters;
    }
    
    @Override
    public List<IOExceptionFilter> getIoExceptionFilters() {
        return this.ioExceptionFilters;
    }
    
    @Override
    public CookieStore getCookieStore() {
        return this.cookieStore;
    }
    
    @Override
    public int expiredCookieEvictionDelay() {
        return this.expiredCookieEvictionDelay;
    }
    
    @Override
    public boolean isTcpNoDelay() {
        return this.tcpNoDelay;
    }
    
    @Override
    public boolean isSoReuseAddress() {
        return this.soReuseAddress;
    }
    
    @Override
    public boolean isSoKeepAlive() {
        return this.soKeepAlive;
    }
    
    @Override
    public int getSoLinger() {
        return this.soLinger;
    }
    
    @Override
    public int getSoSndBuf() {
        return this.soSndBuf;
    }
    
    @Override
    public int getSoRcvBuf() {
        return this.soRcvBuf;
    }
    
    @Override
    public String getThreadPoolName() {
        return this.threadPoolName;
    }
    
    @Override
    public int getHttpClientCodecMaxInitialLineLength() {
        return this.httpClientCodecMaxInitialLineLength;
    }
    
    @Override
    public int getHttpClientCodecMaxHeaderSize() {
        return this.httpClientCodecMaxHeaderSize;
    }
    
    @Override
    public int getHttpClientCodecMaxChunkSize() {
        return this.httpClientCodecMaxChunkSize;
    }
    
    @Override
    public int getHttpClientCodecInitialBufferSize() {
        return this.httpClientCodecInitialBufferSize;
    }
    
    @Override
    public int getChunkedFileChunkSize() {
        return this.chunkedFileChunkSize;
    }
    
    @Override
    public Map<ChannelOption<Object>, Object> getChannelOptions() {
        return this.channelOptions;
    }
    
    @Override
    public EventLoopGroup getEventLoopGroup() {
        return this.eventLoopGroup;
    }
    
    @Override
    public boolean isUseNativeTransport() {
        return this.useNativeTransport;
    }
    
    @Override
    public ByteBufAllocator getAllocator() {
        return this.allocator;
    }
    
    @Override
    public Timer getNettyTimer() {
        return this.nettyTimer;
    }
    
    @Override
    public long getHashedWheelTimerTickDuration() {
        return this.hashedWheelTimerTickDuration;
    }
    
    @Override
    public int getHashedWheelTimerSize() {
        return this.hashedWheelTimerSize;
    }
    
    @Override
    public ThreadFactory getThreadFactory() {
        return this.threadFactory;
    }
    
    @Override
    public Consumer<Channel> getHttpAdditionalChannelInitializer() {
        return this.httpAdditionalChannelInitializer;
    }
    
    @Override
    public Consumer<Channel> getWsAdditionalChannelInitializer() {
        return this.wsAdditionalChannelInitializer;
    }
    
    @Override
    public ResponseBodyPartFactory getResponseBodyPartFactory() {
        return this.responseBodyPartFactory;
    }
    
    @Override
    public int getIoThreadsCount() {
        return this.ioThreadsCount;
    }
    
    public static class Builder
    {
        private final List<RequestFilter> requestFilters;
        private final List<ResponseFilter> responseFilters;
        private final List<IOExceptionFilter> ioExceptionFilters;
        private boolean followRedirect;
        private int maxRedirects;
        private boolean strict302Handling;
        private boolean compressionEnforced;
        private String userAgent;
        private Realm realm;
        private int maxRequestRetry;
        private boolean disableUrlEncodingForBoundRequests;
        private boolean useLaxCookieEncoder;
        private boolean disableZeroCopy;
        private boolean keepEncodingHeader;
        private ProxyServerSelector proxyServerSelector;
        private boolean useProxySelector;
        private boolean useProxyProperties;
        private boolean validateResponseHeaders;
        private boolean aggregateWebSocketFrameFragments;
        private boolean enablewebSocketCompression;
        private int webSocketMaxBufferSize;
        private int webSocketMaxFrameSize;
        private int connectTimeout;
        private int requestTimeout;
        private int readTimeout;
        private int shutdownQuietPeriod;
        private int shutdownTimeout;
        private boolean keepAlive;
        private int pooledConnectionIdleTimeout;
        private int connectionPoolCleanerPeriod;
        private int connectionTtl;
        private int maxConnections;
        private int maxConnectionsPerHost;
        private int acquireFreeChannelTimeout;
        private ChannelPool channelPool;
        private ConnectionSemaphoreFactory connectionSemaphoreFactory;
        private KeepAliveStrategy keepAliveStrategy;
        private boolean useOpenSsl;
        private boolean useInsecureTrustManager;
        private boolean disableHttpsEndpointIdentificationAlgorithm;
        private int handshakeTimeout;
        private String[] enabledProtocols;
        private String[] enabledCipherSuites;
        private boolean filterInsecureCipherSuites;
        private int sslSessionCacheSize;
        private int sslSessionTimeout;
        private SslContext sslContext;
        private SslEngineFactory sslEngineFactory;
        private CookieStore cookieStore;
        private int expiredCookieEvictionDelay;
        private boolean tcpNoDelay;
        private boolean soReuseAddress;
        private boolean soKeepAlive;
        private int soLinger;
        private int soSndBuf;
        private int soRcvBuf;
        private String threadPoolName;
        private int httpClientCodecMaxInitialLineLength;
        private int httpClientCodecMaxHeaderSize;
        private int httpClientCodecMaxChunkSize;
        private int httpClientCodecInitialBufferSize;
        private int chunkedFileChunkSize;
        private boolean useNativeTransport;
        private ByteBufAllocator allocator;
        private Map<ChannelOption<Object>, Object> channelOptions;
        private EventLoopGroup eventLoopGroup;
        private Timer nettyTimer;
        private ThreadFactory threadFactory;
        private Consumer<Channel> httpAdditionalChannelInitializer;
        private Consumer<Channel> wsAdditionalChannelInitializer;
        private ResponseBodyPartFactory responseBodyPartFactory;
        private int ioThreadsCount;
        private long hashedWheelTickDuration;
        private int hashedWheelSize;
        
        public Builder() {
            this.requestFilters = new LinkedList<RequestFilter>();
            this.responseFilters = new LinkedList<ResponseFilter>();
            this.ioExceptionFilters = new LinkedList<IOExceptionFilter>();
            this.followRedirect = AsyncHttpClientConfigDefaults.defaultFollowRedirect();
            this.maxRedirects = AsyncHttpClientConfigDefaults.defaultMaxRedirects();
            this.strict302Handling = AsyncHttpClientConfigDefaults.defaultStrict302Handling();
            this.compressionEnforced = AsyncHttpClientConfigDefaults.defaultCompressionEnforced();
            this.userAgent = AsyncHttpClientConfigDefaults.defaultUserAgent();
            this.maxRequestRetry = AsyncHttpClientConfigDefaults.defaultMaxRequestRetry();
            this.disableUrlEncodingForBoundRequests = AsyncHttpClientConfigDefaults.defaultDisableUrlEncodingForBoundRequests();
            this.useLaxCookieEncoder = AsyncHttpClientConfigDefaults.defaultUseLaxCookieEncoder();
            this.disableZeroCopy = AsyncHttpClientConfigDefaults.defaultDisableZeroCopy();
            this.keepEncodingHeader = AsyncHttpClientConfigDefaults.defaultKeepEncodingHeader();
            this.useProxySelector = AsyncHttpClientConfigDefaults.defaultUseProxySelector();
            this.useProxyProperties = AsyncHttpClientConfigDefaults.defaultUseProxyProperties();
            this.validateResponseHeaders = AsyncHttpClientConfigDefaults.defaultValidateResponseHeaders();
            this.aggregateWebSocketFrameFragments = AsyncHttpClientConfigDefaults.defaultAggregateWebSocketFrameFragments();
            this.enablewebSocketCompression = AsyncHttpClientConfigDefaults.defaultEnableWebSocketCompression();
            this.webSocketMaxBufferSize = AsyncHttpClientConfigDefaults.defaultWebSocketMaxBufferSize();
            this.webSocketMaxFrameSize = AsyncHttpClientConfigDefaults.defaultWebSocketMaxFrameSize();
            this.connectTimeout = AsyncHttpClientConfigDefaults.defaultConnectTimeout();
            this.requestTimeout = AsyncHttpClientConfigDefaults.defaultRequestTimeout();
            this.readTimeout = AsyncHttpClientConfigDefaults.defaultReadTimeout();
            this.shutdownQuietPeriod = AsyncHttpClientConfigDefaults.defaultShutdownQuietPeriod();
            this.shutdownTimeout = AsyncHttpClientConfigDefaults.defaultShutdownTimeout();
            this.keepAlive = AsyncHttpClientConfigDefaults.defaultKeepAlive();
            this.pooledConnectionIdleTimeout = AsyncHttpClientConfigDefaults.defaultPooledConnectionIdleTimeout();
            this.connectionPoolCleanerPeriod = AsyncHttpClientConfigDefaults.defaultConnectionPoolCleanerPeriod();
            this.connectionTtl = AsyncHttpClientConfigDefaults.defaultConnectionTtl();
            this.maxConnections = AsyncHttpClientConfigDefaults.defaultMaxConnections();
            this.maxConnectionsPerHost = AsyncHttpClientConfigDefaults.defaultMaxConnectionsPerHost();
            this.acquireFreeChannelTimeout = AsyncHttpClientConfigDefaults.defaultAcquireFreeChannelTimeout();
            this.keepAliveStrategy = new DefaultKeepAliveStrategy();
            this.useOpenSsl = AsyncHttpClientConfigDefaults.defaultUseOpenSsl();
            this.useInsecureTrustManager = AsyncHttpClientConfigDefaults.defaultUseInsecureTrustManager();
            this.disableHttpsEndpointIdentificationAlgorithm = AsyncHttpClientConfigDefaults.defaultDisableHttpsEndpointIdentificationAlgorithm();
            this.handshakeTimeout = AsyncHttpClientConfigDefaults.defaultHandshakeTimeout();
            this.enabledProtocols = AsyncHttpClientConfigDefaults.defaultEnabledProtocols();
            this.enabledCipherSuites = AsyncHttpClientConfigDefaults.defaultEnabledCipherSuites();
            this.filterInsecureCipherSuites = AsyncHttpClientConfigDefaults.defaultFilterInsecureCipherSuites();
            this.sslSessionCacheSize = AsyncHttpClientConfigDefaults.defaultSslSessionCacheSize();
            this.sslSessionTimeout = AsyncHttpClientConfigDefaults.defaultSslSessionTimeout();
            this.cookieStore = new ThreadSafeCookieStore();
            this.expiredCookieEvictionDelay = AsyncHttpClientConfigDefaults.defaultExpiredCookieEvictionDelay();
            this.tcpNoDelay = AsyncHttpClientConfigDefaults.defaultTcpNoDelay();
            this.soReuseAddress = AsyncHttpClientConfigDefaults.defaultSoReuseAddress();
            this.soKeepAlive = AsyncHttpClientConfigDefaults.defaultSoKeepAlive();
            this.soLinger = AsyncHttpClientConfigDefaults.defaultSoLinger();
            this.soSndBuf = AsyncHttpClientConfigDefaults.defaultSoSndBuf();
            this.soRcvBuf = AsyncHttpClientConfigDefaults.defaultSoRcvBuf();
            this.threadPoolName = AsyncHttpClientConfigDefaults.defaultThreadPoolName();
            this.httpClientCodecMaxInitialLineLength = AsyncHttpClientConfigDefaults.defaultHttpClientCodecMaxInitialLineLength();
            this.httpClientCodecMaxHeaderSize = AsyncHttpClientConfigDefaults.defaultHttpClientCodecMaxHeaderSize();
            this.httpClientCodecMaxChunkSize = AsyncHttpClientConfigDefaults.defaultHttpClientCodecMaxChunkSize();
            this.httpClientCodecInitialBufferSize = AsyncHttpClientConfigDefaults.defaultHttpClientCodecInitialBufferSize();
            this.chunkedFileChunkSize = AsyncHttpClientConfigDefaults.defaultChunkedFileChunkSize();
            this.useNativeTransport = AsyncHttpClientConfigDefaults.defaultUseNativeTransport();
            this.channelOptions = new HashMap<ChannelOption<Object>, Object>();
            this.responseBodyPartFactory = ResponseBodyPartFactory.EAGER;
            this.ioThreadsCount = AsyncHttpClientConfigDefaults.defaultIoThreadsCount();
            this.hashedWheelTickDuration = AsyncHttpClientConfigDefaults.defaultHashedWheelTimerTickDuration();
            this.hashedWheelSize = AsyncHttpClientConfigDefaults.defaultHashedWheelTimerSize();
        }
        
        public Builder(final AsyncHttpClientConfig config) {
            this.requestFilters = new LinkedList<RequestFilter>();
            this.responseFilters = new LinkedList<ResponseFilter>();
            this.ioExceptionFilters = new LinkedList<IOExceptionFilter>();
            this.followRedirect = AsyncHttpClientConfigDefaults.defaultFollowRedirect();
            this.maxRedirects = AsyncHttpClientConfigDefaults.defaultMaxRedirects();
            this.strict302Handling = AsyncHttpClientConfigDefaults.defaultStrict302Handling();
            this.compressionEnforced = AsyncHttpClientConfigDefaults.defaultCompressionEnforced();
            this.userAgent = AsyncHttpClientConfigDefaults.defaultUserAgent();
            this.maxRequestRetry = AsyncHttpClientConfigDefaults.defaultMaxRequestRetry();
            this.disableUrlEncodingForBoundRequests = AsyncHttpClientConfigDefaults.defaultDisableUrlEncodingForBoundRequests();
            this.useLaxCookieEncoder = AsyncHttpClientConfigDefaults.defaultUseLaxCookieEncoder();
            this.disableZeroCopy = AsyncHttpClientConfigDefaults.defaultDisableZeroCopy();
            this.keepEncodingHeader = AsyncHttpClientConfigDefaults.defaultKeepEncodingHeader();
            this.useProxySelector = AsyncHttpClientConfigDefaults.defaultUseProxySelector();
            this.useProxyProperties = AsyncHttpClientConfigDefaults.defaultUseProxyProperties();
            this.validateResponseHeaders = AsyncHttpClientConfigDefaults.defaultValidateResponseHeaders();
            this.aggregateWebSocketFrameFragments = AsyncHttpClientConfigDefaults.defaultAggregateWebSocketFrameFragments();
            this.enablewebSocketCompression = AsyncHttpClientConfigDefaults.defaultEnableWebSocketCompression();
            this.webSocketMaxBufferSize = AsyncHttpClientConfigDefaults.defaultWebSocketMaxBufferSize();
            this.webSocketMaxFrameSize = AsyncHttpClientConfigDefaults.defaultWebSocketMaxFrameSize();
            this.connectTimeout = AsyncHttpClientConfigDefaults.defaultConnectTimeout();
            this.requestTimeout = AsyncHttpClientConfigDefaults.defaultRequestTimeout();
            this.readTimeout = AsyncHttpClientConfigDefaults.defaultReadTimeout();
            this.shutdownQuietPeriod = AsyncHttpClientConfigDefaults.defaultShutdownQuietPeriod();
            this.shutdownTimeout = AsyncHttpClientConfigDefaults.defaultShutdownTimeout();
            this.keepAlive = AsyncHttpClientConfigDefaults.defaultKeepAlive();
            this.pooledConnectionIdleTimeout = AsyncHttpClientConfigDefaults.defaultPooledConnectionIdleTimeout();
            this.connectionPoolCleanerPeriod = AsyncHttpClientConfigDefaults.defaultConnectionPoolCleanerPeriod();
            this.connectionTtl = AsyncHttpClientConfigDefaults.defaultConnectionTtl();
            this.maxConnections = AsyncHttpClientConfigDefaults.defaultMaxConnections();
            this.maxConnectionsPerHost = AsyncHttpClientConfigDefaults.defaultMaxConnectionsPerHost();
            this.acquireFreeChannelTimeout = AsyncHttpClientConfigDefaults.defaultAcquireFreeChannelTimeout();
            this.keepAliveStrategy = new DefaultKeepAliveStrategy();
            this.useOpenSsl = AsyncHttpClientConfigDefaults.defaultUseOpenSsl();
            this.useInsecureTrustManager = AsyncHttpClientConfigDefaults.defaultUseInsecureTrustManager();
            this.disableHttpsEndpointIdentificationAlgorithm = AsyncHttpClientConfigDefaults.defaultDisableHttpsEndpointIdentificationAlgorithm();
            this.handshakeTimeout = AsyncHttpClientConfigDefaults.defaultHandshakeTimeout();
            this.enabledProtocols = AsyncHttpClientConfigDefaults.defaultEnabledProtocols();
            this.enabledCipherSuites = AsyncHttpClientConfigDefaults.defaultEnabledCipherSuites();
            this.filterInsecureCipherSuites = AsyncHttpClientConfigDefaults.defaultFilterInsecureCipherSuites();
            this.sslSessionCacheSize = AsyncHttpClientConfigDefaults.defaultSslSessionCacheSize();
            this.sslSessionTimeout = AsyncHttpClientConfigDefaults.defaultSslSessionTimeout();
            this.cookieStore = new ThreadSafeCookieStore();
            this.expiredCookieEvictionDelay = AsyncHttpClientConfigDefaults.defaultExpiredCookieEvictionDelay();
            this.tcpNoDelay = AsyncHttpClientConfigDefaults.defaultTcpNoDelay();
            this.soReuseAddress = AsyncHttpClientConfigDefaults.defaultSoReuseAddress();
            this.soKeepAlive = AsyncHttpClientConfigDefaults.defaultSoKeepAlive();
            this.soLinger = AsyncHttpClientConfigDefaults.defaultSoLinger();
            this.soSndBuf = AsyncHttpClientConfigDefaults.defaultSoSndBuf();
            this.soRcvBuf = AsyncHttpClientConfigDefaults.defaultSoRcvBuf();
            this.threadPoolName = AsyncHttpClientConfigDefaults.defaultThreadPoolName();
            this.httpClientCodecMaxInitialLineLength = AsyncHttpClientConfigDefaults.defaultHttpClientCodecMaxInitialLineLength();
            this.httpClientCodecMaxHeaderSize = AsyncHttpClientConfigDefaults.defaultHttpClientCodecMaxHeaderSize();
            this.httpClientCodecMaxChunkSize = AsyncHttpClientConfigDefaults.defaultHttpClientCodecMaxChunkSize();
            this.httpClientCodecInitialBufferSize = AsyncHttpClientConfigDefaults.defaultHttpClientCodecInitialBufferSize();
            this.chunkedFileChunkSize = AsyncHttpClientConfigDefaults.defaultChunkedFileChunkSize();
            this.useNativeTransport = AsyncHttpClientConfigDefaults.defaultUseNativeTransport();
            this.channelOptions = new HashMap<ChannelOption<Object>, Object>();
            this.responseBodyPartFactory = ResponseBodyPartFactory.EAGER;
            this.ioThreadsCount = AsyncHttpClientConfigDefaults.defaultIoThreadsCount();
            this.hashedWheelTickDuration = AsyncHttpClientConfigDefaults.defaultHashedWheelTimerTickDuration();
            this.hashedWheelSize = AsyncHttpClientConfigDefaults.defaultHashedWheelTimerSize();
            this.followRedirect = config.isFollowRedirect();
            this.maxRedirects = config.getMaxRedirects();
            this.strict302Handling = config.isStrict302Handling();
            this.compressionEnforced = config.isCompressionEnforced();
            this.userAgent = config.getUserAgent();
            this.realm = config.getRealm();
            this.maxRequestRetry = config.getMaxRequestRetry();
            this.disableUrlEncodingForBoundRequests = config.isDisableUrlEncodingForBoundRequests();
            this.useLaxCookieEncoder = config.isUseLaxCookieEncoder();
            this.disableZeroCopy = config.isDisableZeroCopy();
            this.keepEncodingHeader = config.isKeepEncodingHeader();
            this.proxyServerSelector = config.getProxyServerSelector();
            this.aggregateWebSocketFrameFragments = config.isAggregateWebSocketFrameFragments();
            this.enablewebSocketCompression = config.isEnableWebSocketCompression();
            this.webSocketMaxBufferSize = config.getWebSocketMaxBufferSize();
            this.webSocketMaxFrameSize = config.getWebSocketMaxFrameSize();
            this.connectTimeout = config.getConnectTimeout();
            this.requestTimeout = config.getRequestTimeout();
            this.readTimeout = config.getReadTimeout();
            this.shutdownQuietPeriod = config.getShutdownQuietPeriod();
            this.shutdownTimeout = config.getShutdownTimeout();
            this.keepAlive = config.isKeepAlive();
            this.pooledConnectionIdleTimeout = config.getPooledConnectionIdleTimeout();
            this.connectionTtl = config.getConnectionTtl();
            this.maxConnections = config.getMaxConnections();
            this.maxConnectionsPerHost = config.getMaxConnectionsPerHost();
            this.channelPool = config.getChannelPool();
            this.connectionSemaphoreFactory = config.getConnectionSemaphoreFactory();
            this.keepAliveStrategy = config.getKeepAliveStrategy();
            this.useInsecureTrustManager = config.isUseInsecureTrustManager();
            this.handshakeTimeout = config.getHandshakeTimeout();
            this.enabledProtocols = config.getEnabledProtocols();
            this.enabledCipherSuites = config.getEnabledCipherSuites();
            this.filterInsecureCipherSuites = config.isFilterInsecureCipherSuites();
            this.sslSessionCacheSize = config.getSslSessionCacheSize();
            this.sslSessionTimeout = config.getSslSessionTimeout();
            this.sslContext = config.getSslContext();
            this.sslEngineFactory = config.getSslEngineFactory();
            this.requestFilters.addAll(config.getRequestFilters());
            this.responseFilters.addAll(config.getResponseFilters());
            this.ioExceptionFilters.addAll(config.getIoExceptionFilters());
            this.tcpNoDelay = config.isTcpNoDelay();
            this.soReuseAddress = config.isSoReuseAddress();
            this.soKeepAlive = config.isSoKeepAlive();
            this.soLinger = config.getSoLinger();
            this.soSndBuf = config.getSoSndBuf();
            this.soRcvBuf = config.getSoRcvBuf();
            this.threadPoolName = config.getThreadPoolName();
            this.httpClientCodecMaxInitialLineLength = config.getHttpClientCodecMaxInitialLineLength();
            this.httpClientCodecMaxHeaderSize = config.getHttpClientCodecMaxHeaderSize();
            this.httpClientCodecMaxChunkSize = config.getHttpClientCodecMaxChunkSize();
            this.chunkedFileChunkSize = config.getChunkedFileChunkSize();
            this.channelOptions.putAll(config.getChannelOptions());
            this.eventLoopGroup = config.getEventLoopGroup();
            this.useNativeTransport = config.isUseNativeTransport();
            this.allocator = config.getAllocator();
            this.nettyTimer = config.getNettyTimer();
            this.threadFactory = config.getThreadFactory();
            this.httpAdditionalChannelInitializer = config.getHttpAdditionalChannelInitializer();
            this.wsAdditionalChannelInitializer = config.getWsAdditionalChannelInitializer();
            this.responseBodyPartFactory = config.getResponseBodyPartFactory();
            this.ioThreadsCount = config.getIoThreadsCount();
            this.hashedWheelTickDuration = config.getHashedWheelTimerTickDuration();
            this.hashedWheelSize = config.getHashedWheelTimerSize();
        }
        
        public Builder setFollowRedirect(final boolean followRedirect) {
            this.followRedirect = followRedirect;
            return this;
        }
        
        public Builder setMaxRedirects(final int maxRedirects) {
            this.maxRedirects = maxRedirects;
            return this;
        }
        
        public Builder setStrict302Handling(final boolean strict302Handling) {
            this.strict302Handling = strict302Handling;
            return this;
        }
        
        public Builder setCompressionEnforced(final boolean compressionEnforced) {
            this.compressionEnforced = compressionEnforced;
            return this;
        }
        
        public Builder setUserAgent(final String userAgent) {
            this.userAgent = userAgent;
            return this;
        }
        
        public Builder setRealm(final Realm realm) {
            this.realm = realm;
            return this;
        }
        
        public Builder setRealm(final Realm.Builder realmBuilder) {
            this.realm = realmBuilder.build();
            return this;
        }
        
        public Builder setMaxRequestRetry(final int maxRequestRetry) {
            this.maxRequestRetry = maxRequestRetry;
            return this;
        }
        
        public Builder setDisableUrlEncodingForBoundRequests(final boolean disableUrlEncodingForBoundRequests) {
            this.disableUrlEncodingForBoundRequests = disableUrlEncodingForBoundRequests;
            return this;
        }
        
        public Builder setUseLaxCookieEncoder(final boolean useLaxCookieEncoder) {
            this.useLaxCookieEncoder = useLaxCookieEncoder;
            return this;
        }
        
        public Builder setDisableZeroCopy(final boolean disableZeroCopy) {
            this.disableZeroCopy = disableZeroCopy;
            return this;
        }
        
        public Builder setKeepEncodingHeader(final boolean keepEncodingHeader) {
            this.keepEncodingHeader = keepEncodingHeader;
            return this;
        }
        
        public Builder setProxyServerSelector(final ProxyServerSelector proxyServerSelector) {
            this.proxyServerSelector = proxyServerSelector;
            return this;
        }
        
        public Builder setValidateResponseHeaders(final boolean validateResponseHeaders) {
            this.validateResponseHeaders = validateResponseHeaders;
            return this;
        }
        
        public Builder setProxyServer(final ProxyServer proxyServer) {
            this.proxyServerSelector = (uri -> proxyServer);
            return this;
        }
        
        public Builder setProxyServer(final ProxyServer.Builder proxyServerBuilder) {
            return this.setProxyServer(proxyServerBuilder.build());
        }
        
        public Builder setUseProxySelector(final boolean useProxySelector) {
            this.useProxySelector = useProxySelector;
            return this;
        }
        
        public Builder setUseProxyProperties(final boolean useProxyProperties) {
            this.useProxyProperties = useProxyProperties;
            return this;
        }
        
        public Builder setAggregateWebSocketFrameFragments(final boolean aggregateWebSocketFrameFragments) {
            this.aggregateWebSocketFrameFragments = aggregateWebSocketFrameFragments;
            return this;
        }
        
        public Builder setEnablewebSocketCompression(final boolean enablewebSocketCompression) {
            this.enablewebSocketCompression = enablewebSocketCompression;
            return this;
        }
        
        public Builder setWebSocketMaxBufferSize(final int webSocketMaxBufferSize) {
            this.webSocketMaxBufferSize = webSocketMaxBufferSize;
            return this;
        }
        
        public Builder setWebSocketMaxFrameSize(final int webSocketMaxFrameSize) {
            this.webSocketMaxFrameSize = webSocketMaxFrameSize;
            return this;
        }
        
        public Builder setConnectTimeout(final int connectTimeout) {
            this.connectTimeout = connectTimeout;
            return this;
        }
        
        public Builder setRequestTimeout(final int requestTimeout) {
            this.requestTimeout = requestTimeout;
            return this;
        }
        
        public Builder setReadTimeout(final int readTimeout) {
            this.readTimeout = readTimeout;
            return this;
        }
        
        public Builder setShutdownQuietPeriod(final int shutdownQuietPeriod) {
            this.shutdownQuietPeriod = shutdownQuietPeriod;
            return this;
        }
        
        public Builder setShutdownTimeout(final int shutdownTimeout) {
            this.shutdownTimeout = shutdownTimeout;
            return this;
        }
        
        public Builder setKeepAlive(final boolean keepAlive) {
            this.keepAlive = keepAlive;
            return this;
        }
        
        public Builder setPooledConnectionIdleTimeout(final int pooledConnectionIdleTimeout) {
            this.pooledConnectionIdleTimeout = pooledConnectionIdleTimeout;
            return this;
        }
        
        public Builder setConnectionPoolCleanerPeriod(final int connectionPoolCleanerPeriod) {
            this.connectionPoolCleanerPeriod = connectionPoolCleanerPeriod;
            return this;
        }
        
        public Builder setConnectionTtl(final int connectionTtl) {
            this.connectionTtl = connectionTtl;
            return this;
        }
        
        public Builder setMaxConnections(final int maxConnections) {
            this.maxConnections = maxConnections;
            return this;
        }
        
        public Builder setMaxConnectionsPerHost(final int maxConnectionsPerHost) {
            this.maxConnectionsPerHost = maxConnectionsPerHost;
            return this;
        }
        
        public Builder setAcquireFreeChannelTimeout(final int acquireFreeChannelTimeout) {
            this.acquireFreeChannelTimeout = acquireFreeChannelTimeout;
            return this;
        }
        
        public Builder setChannelPool(final ChannelPool channelPool) {
            this.channelPool = channelPool;
            return this;
        }
        
        public Builder setConnectionSemaphoreFactory(final ConnectionSemaphoreFactory connectionSemaphoreFactory) {
            this.connectionSemaphoreFactory = connectionSemaphoreFactory;
            return this;
        }
        
        public Builder setKeepAliveStrategy(final KeepAliveStrategy keepAliveStrategy) {
            this.keepAliveStrategy = keepAliveStrategy;
            return this;
        }
        
        public Builder setUseOpenSsl(final boolean useOpenSsl) {
            this.useOpenSsl = useOpenSsl;
            return this;
        }
        
        public Builder setUseInsecureTrustManager(final boolean useInsecureTrustManager) {
            this.useInsecureTrustManager = useInsecureTrustManager;
            return this;
        }
        
        public Builder setDisableHttpsEndpointIdentificationAlgorithm(final boolean disableHttpsEndpointIdentificationAlgorithm) {
            this.disableHttpsEndpointIdentificationAlgorithm = disableHttpsEndpointIdentificationAlgorithm;
            return this;
        }
        
        public Builder setHandshakeTimeout(final int handshakeTimeout) {
            this.handshakeTimeout = handshakeTimeout;
            return this;
        }
        
        public Builder setEnabledProtocols(final String[] enabledProtocols) {
            this.enabledProtocols = enabledProtocols;
            return this;
        }
        
        public Builder setEnabledCipherSuites(final String[] enabledCipherSuites) {
            this.enabledCipherSuites = enabledCipherSuites;
            return this;
        }
        
        public Builder setFilterInsecureCipherSuites(final boolean filterInsecureCipherSuites) {
            this.filterInsecureCipherSuites = filterInsecureCipherSuites;
            return this;
        }
        
        public Builder setSslSessionCacheSize(final Integer sslSessionCacheSize) {
            this.sslSessionCacheSize = sslSessionCacheSize;
            return this;
        }
        
        public Builder setSslSessionTimeout(final Integer sslSessionTimeout) {
            this.sslSessionTimeout = sslSessionTimeout;
            return this;
        }
        
        public Builder setSslContext(final SslContext sslContext) {
            this.sslContext = sslContext;
            return this;
        }
        
        public Builder setSslEngineFactory(final SslEngineFactory sslEngineFactory) {
            this.sslEngineFactory = sslEngineFactory;
            return this;
        }
        
        public Builder addRequestFilter(final RequestFilter requestFilter) {
            this.requestFilters.add(requestFilter);
            return this;
        }
        
        public Builder removeRequestFilter(final RequestFilter requestFilter) {
            this.requestFilters.remove(requestFilter);
            return this;
        }
        
        public Builder addResponseFilter(final ResponseFilter responseFilter) {
            this.responseFilters.add(responseFilter);
            return this;
        }
        
        public Builder removeResponseFilter(final ResponseFilter responseFilter) {
            this.responseFilters.remove(responseFilter);
            return this;
        }
        
        public Builder addIOExceptionFilter(final IOExceptionFilter ioExceptionFilter) {
            this.ioExceptionFilters.add(ioExceptionFilter);
            return this;
        }
        
        public Builder removeIOExceptionFilter(final IOExceptionFilter ioExceptionFilter) {
            this.ioExceptionFilters.remove(ioExceptionFilter);
            return this;
        }
        
        public Builder setCookieStore(final CookieStore cookieStore) {
            this.cookieStore = cookieStore;
            return this;
        }
        
        public Builder setExpiredCookieEvictionDelay(final int expiredCookieEvictionDelay) {
            this.expiredCookieEvictionDelay = expiredCookieEvictionDelay;
            return this;
        }
        
        public Builder setTcpNoDelay(final boolean tcpNoDelay) {
            this.tcpNoDelay = tcpNoDelay;
            return this;
        }
        
        public Builder setSoReuseAddress(final boolean soReuseAddress) {
            this.soReuseAddress = soReuseAddress;
            return this;
        }
        
        public Builder setSoKeepAlive(final boolean soKeepAlive) {
            this.soKeepAlive = soKeepAlive;
            return this;
        }
        
        public Builder setSoLinger(final int soLinger) {
            this.soLinger = soLinger;
            return this;
        }
        
        public Builder setSoSndBuf(final int soSndBuf) {
            this.soSndBuf = soSndBuf;
            return this;
        }
        
        public Builder setSoRcvBuf(final int soRcvBuf) {
            this.soRcvBuf = soRcvBuf;
            return this;
        }
        
        public Builder setThreadPoolName(final String threadPoolName) {
            this.threadPoolName = threadPoolName;
            return this;
        }
        
        public Builder setHttpClientCodecMaxInitialLineLength(final int httpClientCodecMaxInitialLineLength) {
            this.httpClientCodecMaxInitialLineLength = httpClientCodecMaxInitialLineLength;
            return this;
        }
        
        public Builder setHttpClientCodecMaxHeaderSize(final int httpClientCodecMaxHeaderSize) {
            this.httpClientCodecMaxHeaderSize = httpClientCodecMaxHeaderSize;
            return this;
        }
        
        public Builder setHttpClientCodecMaxChunkSize(final int httpClientCodecMaxChunkSize) {
            this.httpClientCodecMaxChunkSize = httpClientCodecMaxChunkSize;
            return this;
        }
        
        public Builder setHttpClientCodecInitialBufferSize(final int httpClientCodecInitialBufferSize) {
            this.httpClientCodecInitialBufferSize = httpClientCodecInitialBufferSize;
            return this;
        }
        
        public Builder setChunkedFileChunkSize(final int chunkedFileChunkSize) {
            this.chunkedFileChunkSize = chunkedFileChunkSize;
            return this;
        }
        
        public Builder setHashedWheelTickDuration(final long hashedWheelTickDuration) {
            this.hashedWheelTickDuration = hashedWheelTickDuration;
            return this;
        }
        
        public Builder setHashedWheelSize(final int hashedWheelSize) {
            this.hashedWheelSize = hashedWheelSize;
            return this;
        }
        
        public <T> Builder addChannelOption(final ChannelOption<T> name, final T value) {
            this.channelOptions.put((ChannelOption<Object>)name, value);
            return this;
        }
        
        public Builder setEventLoopGroup(final EventLoopGroup eventLoopGroup) {
            this.eventLoopGroup = eventLoopGroup;
            return this;
        }
        
        public Builder setUseNativeTransport(final boolean useNativeTransport) {
            this.useNativeTransport = useNativeTransport;
            return this;
        }
        
        public Builder setAllocator(final ByteBufAllocator allocator) {
            this.allocator = allocator;
            return this;
        }
        
        public Builder setNettyTimer(final Timer nettyTimer) {
            this.nettyTimer = nettyTimer;
            return this;
        }
        
        public Builder setThreadFactory(final ThreadFactory threadFactory) {
            this.threadFactory = threadFactory;
            return this;
        }
        
        public Builder setHttpAdditionalChannelInitializer(final Consumer<Channel> httpAdditionalChannelInitializer) {
            this.httpAdditionalChannelInitializer = httpAdditionalChannelInitializer;
            return this;
        }
        
        public Builder setWsAdditionalChannelInitializer(final Consumer<Channel> wsAdditionalChannelInitializer) {
            this.wsAdditionalChannelInitializer = wsAdditionalChannelInitializer;
            return this;
        }
        
        public Builder setResponseBodyPartFactory(final ResponseBodyPartFactory responseBodyPartFactory) {
            this.responseBodyPartFactory = responseBodyPartFactory;
            return this;
        }
        
        public Builder setIoThreadsCount(final int ioThreadsCount) {
            this.ioThreadsCount = ioThreadsCount;
            return this;
        }
        
        private ProxyServerSelector resolveProxyServerSelector() {
            if (this.proxyServerSelector != null) {
                return this.proxyServerSelector;
            }
            if (this.useProxySelector) {
                return ProxyUtils.getJdkDefaultProxyServerSelector();
            }
            if (this.useProxyProperties) {
                return ProxyUtils.createProxyServerSelector(System.getProperties());
            }
            return ProxyServerSelector.NO_PROXY_SELECTOR;
        }
        
        public DefaultAsyncHttpClientConfig build() {
            return new DefaultAsyncHttpClientConfig(this.followRedirect, this.maxRedirects, this.strict302Handling, this.compressionEnforced, this.userAgent, this.realm, this.maxRequestRetry, this.disableUrlEncodingForBoundRequests, this.useLaxCookieEncoder, this.disableZeroCopy, this.keepEncodingHeader, this.resolveProxyServerSelector(), this.validateResponseHeaders, this.aggregateWebSocketFrameFragments, this.enablewebSocketCompression, this.connectTimeout, this.requestTimeout, this.readTimeout, this.shutdownQuietPeriod, this.shutdownTimeout, this.keepAlive, this.pooledConnectionIdleTimeout, this.connectionPoolCleanerPeriod, this.connectionTtl, this.maxConnections, this.maxConnectionsPerHost, this.acquireFreeChannelTimeout, this.channelPool, this.connectionSemaphoreFactory, this.keepAliveStrategy, this.useOpenSsl, this.useInsecureTrustManager, this.disableHttpsEndpointIdentificationAlgorithm, this.handshakeTimeout, this.enabledProtocols, this.enabledCipherSuites, this.filterInsecureCipherSuites, this.sslSessionCacheSize, this.sslSessionTimeout, this.sslContext, this.sslEngineFactory, this.requestFilters.isEmpty() ? Collections.emptyList() : Collections.unmodifiableList((List<?>)this.requestFilters), this.responseFilters.isEmpty() ? Collections.emptyList() : Collections.unmodifiableList((List<?>)this.responseFilters), this.ioExceptionFilters.isEmpty() ? Collections.emptyList() : Collections.unmodifiableList((List<?>)this.ioExceptionFilters), this.cookieStore, this.expiredCookieEvictionDelay, this.tcpNoDelay, this.soReuseAddress, this.soKeepAlive, this.soLinger, this.soSndBuf, this.soRcvBuf, this.threadPoolName, this.httpClientCodecMaxInitialLineLength, this.httpClientCodecMaxHeaderSize, this.httpClientCodecMaxChunkSize, this.httpClientCodecInitialBufferSize, this.chunkedFileChunkSize, this.webSocketMaxBufferSize, this.webSocketMaxFrameSize, this.channelOptions.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap((Map<?, ?>)this.channelOptions), this.eventLoopGroup, this.useNativeTransport, this.allocator, this.nettyTimer, this.threadFactory, this.httpAdditionalChannelInitializer, this.wsAdditionalChannelInitializer, this.responseBodyPartFactory, this.ioThreadsCount, this.hashedWheelTickDuration, this.hashedWheelSize, null);
        }
    }
}
