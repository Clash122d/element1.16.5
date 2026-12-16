// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel;

import org.slf4j.LoggerFactory;
import io.netty.handler.proxy.ProxyHandler;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Realm;
import io.netty.handler.proxy.Socks5ProxyHandler;
import io.netty.handler.proxy.Socks4ProxyHandler;
import io.netty.channel.ChannelHandlerContext;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HostStats;
import java.util.stream.Collectors;
import java.net.SocketAddress;
import java.net.InetSocketAddress;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.ClientStats;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.OnLastHttpContentCallback;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import io.netty.handler.codec.http.websocketx.WebSocketFrameAggregator;
import io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder;
import io.netty.handler.codec.http.websocketx.WebSocket08FrameEncoder;
import io.netty.util.concurrent.Promise;
import io.netty.util.concurrent.ImmediateEventExecutor;
import java.net.InetAddress;
import io.netty.resolver.NameResolver;
import io.netty.util.concurrent.Future;
import javax.net.ssl.SSLEngine;
import io.netty.handler.ssl.SslHandler;
import io.netty.handler.codec.http.HttpClientCodec;
import java.util.concurrent.TimeUnit;
import io.netty.channel.group.ChannelGroupFuture;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.channel.ChannelPoolPartitioning;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy.ProxyServer;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHandler;
import io.netty.handler.codec.http.HttpContentDecompressor;
import io.netty.handler.codec.http.websocketx.extensions.compression.WebSocketClientCompressionHandler;
import io.netty.handler.stream.ChunkedWriteHandler;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInitializer;
import io.netty.handler.logging.LoggingHandler;
import io.netty.handler.logging.LogLevel;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.handler.WebSocketHandler;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.handler.HttpHandler;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.NettyRequestSender;
import io.netty.util.internal.PlatformDependent;
import java.util.Iterator;
import java.util.Map;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelPipeline;
import java.util.concurrent.ThreadFactory;
import io.netty.channel.ChannelOption;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFactory;
import io.netty.channel.kqueue.KQueueEventLoopGroup;
import io.netty.channel.epoll.EpollEventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.util.concurrent.DefaultThreadFactory;
import io.netty.util.concurrent.EventExecutor;
import io.netty.channel.group.DefaultChannelGroup;
import io.netty.util.concurrent.GlobalEventExecutor;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.channel.NoopChannelPool;
import javax.net.ssl.SSLException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.ssl.DefaultSslEngineFactory;
import io.netty.util.Timer;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.handler.AsyncHttpClientHandler;
import io.netty.channel.group.ChannelGroup;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.channel.ChannelPool;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.EventLoopGroup;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.SslEngineFactory;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;
import org.slf4j.Logger;

public class ChannelManager
{
    public static final String HTTP_CLIENT_CODEC = "http";
    public static final String SSL_HANDLER = "ssl";
    public static final String SOCKS_HANDLER = "socks";
    public static final String INFLATER_HANDLER = "inflater";
    public static final String CHUNKED_WRITER_HANDLER = "chunked-writer";
    public static final String WS_DECODER_HANDLER = "ws-decoder";
    public static final String WS_FRAME_AGGREGATOR = "ws-aggregator";
    public static final String WS_COMPRESSOR_HANDLER = "ws-compressor";
    public static final String WS_ENCODER_HANDLER = "ws-encoder";
    public static final String AHC_HTTP_HANDLER = "ahc-http";
    public static final String AHC_WS_HANDLER = "ahc-ws";
    public static final String LOGGING_HANDLER = "logging";
    private static final Logger LOGGER;
    private final AsyncHttpClientConfig config;
    private final SslEngineFactory sslEngineFactory;
    private final EventLoopGroup eventLoopGroup;
    private final boolean allowReleaseEventLoopGroup;
    private final Bootstrap httpBootstrap;
    private final Bootstrap wsBootstrap;
    private final long handshakeTimeout;
    private final ChannelPool channelPool;
    private final ChannelGroup openChannels;
    private AsyncHttpClientHandler wsHandler;
    
    public ChannelManager(final AsyncHttpClientConfig config, final Timer nettyTimer) {
        this.config = config;
        this.sslEngineFactory = ((config.getSslEngineFactory() != null) ? config.getSslEngineFactory() : new DefaultSslEngineFactory());
        try {
            this.sslEngineFactory.init(config);
        }
        catch (final SSLException e) {
            throw new RuntimeException("Could not initialize sslEngineFactory", e);
        }
        ChannelPool channelPool = config.getChannelPool();
        if (channelPool == null) {
            if (config.isKeepAlive()) {
                channelPool = new DefaultChannelPool(config, nettyTimer);
            }
            else {
                channelPool = NoopChannelPool.INSTANCE;
            }
        }
        this.channelPool = channelPool;
        this.openChannels = (ChannelGroup)new DefaultChannelGroup("asyncHttpClient", (EventExecutor)GlobalEventExecutor.INSTANCE);
        this.handshakeTimeout = config.getHandshakeTimeout();
        final ThreadFactory threadFactory = (ThreadFactory)((config.getThreadFactory() != null) ? config.getThreadFactory() : new DefaultThreadFactory(config.getThreadPoolName()));
        this.allowReleaseEventLoopGroup = (config.getEventLoopGroup() == null);
        TransportFactory<? extends Channel, ? extends EventLoopGroup> transportFactory;
        if (this.allowReleaseEventLoopGroup) {
            if (config.isUseNativeTransport()) {
                transportFactory = this.getNativeTransportFactory();
            }
            else {
                transportFactory = (TransportFactory<? extends Channel, ? extends EventLoopGroup>)NioTransportFactory.INSTANCE;
            }
            this.eventLoopGroup = (EventLoopGroup)transportFactory.newEventLoopGroup(config.getIoThreadsCount(), threadFactory);
        }
        else {
            this.eventLoopGroup = config.getEventLoopGroup();
            if (this.eventLoopGroup instanceof NioEventLoopGroup) {
                transportFactory = (TransportFactory<? extends Channel, ? extends EventLoopGroup>)NioTransportFactory.INSTANCE;
            }
            else if (this.eventLoopGroup instanceof EpollEventLoopGroup) {
                transportFactory = (TransportFactory<? extends Channel, ? extends EventLoopGroup>)new EpollTransportFactory();
            }
            else {
                if (!(this.eventLoopGroup instanceof KQueueEventLoopGroup)) {
                    throw new IllegalArgumentException("Unknown event loop group " + this.eventLoopGroup.getClass().getSimpleName());
                }
                transportFactory = (TransportFactory<? extends Channel, ? extends EventLoopGroup>)new KQueueTransportFactory();
            }
        }
        this.httpBootstrap = this.newBootstrap((ChannelFactory<? extends Channel>)transportFactory, this.eventLoopGroup, config);
        this.wsBootstrap = this.newBootstrap((ChannelFactory<? extends Channel>)transportFactory, this.eventLoopGroup, config);
        this.httpBootstrap.option(ChannelOption.AUTO_READ, (Object)false);
    }
    
    public static boolean isSslHandlerConfigured(final ChannelPipeline pipeline) {
        return pipeline.get("ssl") != null;
    }
    
    private Bootstrap newBootstrap(final ChannelFactory<? extends Channel> channelFactory, final EventLoopGroup eventLoopGroup, final AsyncHttpClientConfig config) {
        final Bootstrap bootstrap = (Bootstrap)((Bootstrap)((Bootstrap)((Bootstrap)((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().channelFactory((ChannelFactory)channelFactory)).group(eventLoopGroup)).option(ChannelOption.ALLOCATOR, (Object)((config.getAllocator() != null) ? config.getAllocator() : ByteBufAllocator.DEFAULT))).option(ChannelOption.TCP_NODELAY, (Object)config.isTcpNoDelay())).option(ChannelOption.SO_REUSEADDR, (Object)config.isSoReuseAddress())).option(ChannelOption.SO_KEEPALIVE, (Object)config.isSoKeepAlive())).option(ChannelOption.AUTO_CLOSE, (Object)false);
        if (config.getConnectTimeout() > 0) {
            bootstrap.option(ChannelOption.CONNECT_TIMEOUT_MILLIS, (Object)config.getConnectTimeout());
        }
        if (config.getSoLinger() >= 0) {
            bootstrap.option(ChannelOption.SO_LINGER, (Object)config.getSoLinger());
        }
        if (config.getSoSndBuf() >= 0) {
            bootstrap.option(ChannelOption.SO_SNDBUF, (Object)config.getSoSndBuf());
        }
        if (config.getSoRcvBuf() >= 0) {
            bootstrap.option(ChannelOption.SO_RCVBUF, (Object)config.getSoRcvBuf());
        }
        for (final Map.Entry<ChannelOption<Object>, Object> entry : config.getChannelOptions().entrySet()) {
            bootstrap.option((ChannelOption)entry.getKey(), entry.getValue());
        }
        return bootstrap;
    }
    
    private TransportFactory<? extends Channel, ? extends EventLoopGroup> getNativeTransportFactory() {
        String nativeTransportFactoryClassName = null;
        if (PlatformDependent.isOsx()) {
            nativeTransportFactoryClassName = "ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.KQueueTransportFactory";
        }
        else if (!PlatformDependent.isWindows()) {
            nativeTransportFactoryClassName = "ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.EpollTransportFactory";
        }
        try {
            if (nativeTransportFactoryClassName != null) {
                return (TransportFactory)Class.forName(nativeTransportFactoryClassName).newInstance();
            }
        }
        catch (final Exception ex) {}
        throw new IllegalArgumentException("No suitable native transport (epoll or kqueue) available");
    }
    
    public void configureBootstraps(final NettyRequestSender requestSender) {
        final AsyncHttpClientHandler httpHandler = new HttpHandler(this.config, this, requestSender);
        this.wsHandler = new WebSocketHandler(this.config, this, requestSender);
        final LoggingHandler loggingHandler = new LoggingHandler(LogLevel.TRACE);
        this.httpBootstrap.handler((ChannelHandler)new ChannelInitializer<Channel>() {
            protected void initChannel(final Channel ch) {
                final ChannelPipeline pipeline = ch.pipeline().addLast("http", (ChannelHandler)ChannelManager.this.newHttpClientCodec()).addLast("inflater", (ChannelHandler)ChannelManager.this.newHttpContentDecompressor()).addLast("chunked-writer", (ChannelHandler)new ChunkedWriteHandler()).addLast("ahc-http", (ChannelHandler)httpHandler);
                if (ChannelManager.LOGGER.isTraceEnabled()) {
                    pipeline.addFirst("logging", (ChannelHandler)loggingHandler);
                }
                if (ChannelManager.this.config.getHttpAdditionalChannelInitializer() != null) {
                    ChannelManager.this.config.getHttpAdditionalChannelInitializer().accept(ch);
                }
            }
        });
        this.wsBootstrap.handler((ChannelHandler)new ChannelInitializer<Channel>() {
            protected void initChannel(final Channel ch) {
                final ChannelPipeline pipeline = ch.pipeline().addLast("http", (ChannelHandler)ChannelManager.this.newHttpClientCodec()).addLast("ahc-ws", (ChannelHandler)ChannelManager.this.wsHandler);
                if (ChannelManager.this.config.isEnableWebSocketCompression()) {
                    pipeline.addBefore("ahc-ws", "ws-compressor", (ChannelHandler)WebSocketClientCompressionHandler.INSTANCE);
                }
                if (ChannelManager.LOGGER.isDebugEnabled()) {
                    pipeline.addFirst("logging", (ChannelHandler)loggingHandler);
                }
                if (ChannelManager.this.config.getWsAdditionalChannelInitializer() != null) {
                    ChannelManager.this.config.getWsAdditionalChannelInitializer().accept(ch);
                }
            }
        });
    }
    
    private HttpContentDecompressor newHttpContentDecompressor() {
        if (this.config.isKeepEncodingHeader()) {
            return new HttpContentDecompressor() {
                protected String getTargetContentEncoding(final String contentEncoding) {
                    return contentEncoding;
                }
            };
        }
        return new HttpContentDecompressor();
    }
    
    public final void tryToOfferChannelToPool(final Channel channel, final AsyncHandler<?> asyncHandler, final boolean keepAlive, final Object partitionKey) {
        if (channel.isActive() && keepAlive) {
            ChannelManager.LOGGER.debug("Adding key: {} for channel {}", partitionKey, (Object)channel);
            Channels.setDiscard(channel);
            try {
                asyncHandler.onConnectionOffer(channel);
            }
            catch (final Exception e) {
                ChannelManager.LOGGER.error("onConnectionOffer crashed", (Throwable)e);
            }
            if (!this.channelPool.offer(channel, partitionKey)) {
                this.closeChannel(channel);
            }
        }
        else {
            this.closeChannel(channel);
        }
    }
    
    public Channel poll(final Uri uri, final String virtualHost, final ProxyServer proxy, final ChannelPoolPartitioning connectionPoolPartitioning) {
        final Object partitionKey = connectionPoolPartitioning.getPartitionKey(uri, virtualHost, proxy);
        return this.channelPool.poll(partitionKey);
    }
    
    public void removeAll(final Channel connection) {
        this.channelPool.removeAll(connection);
    }
    
    private void doClose() {
        final ChannelGroupFuture groupFuture = this.openChannels.close();
        this.channelPool.destroy();
        groupFuture.addListener(future -> this.sslEngineFactory.destroy());
    }
    
    public void close() {
        if (this.allowReleaseEventLoopGroup) {
            this.eventLoopGroup.shutdownGracefully((long)this.config.getShutdownQuietPeriod(), (long)this.config.getShutdownTimeout(), TimeUnit.MILLISECONDS).addListener(future -> this.doClose());
        }
        else {
            this.doClose();
        }
    }
    
    public void closeChannel(final Channel channel) {
        ChannelManager.LOGGER.debug("Closing Channel {} ", (Object)channel);
        Channels.setDiscard(channel);
        this.removeAll(channel);
        Channels.silentlyCloseChannel(channel);
    }
    
    public void registerOpenChannel(final Channel channel) {
        this.openChannels.add((Object)channel);
    }
    
    private HttpClientCodec newHttpClientCodec() {
        return new HttpClientCodec(this.config.getHttpClientCodecMaxInitialLineLength(), this.config.getHttpClientCodecMaxHeaderSize(), this.config.getHttpClientCodecMaxChunkSize(), false, this.config.isValidateResponseHeaders(), this.config.getHttpClientCodecInitialBufferSize());
    }
    
    private SslHandler createSslHandler(final String peerHost, final int peerPort) {
        final SSLEngine sslEngine = this.sslEngineFactory.newSslEngine(this.config, peerHost, peerPort);
        final SslHandler sslHandler = new SslHandler(sslEngine);
        if (this.handshakeTimeout > 0L) {
            sslHandler.setHandshakeTimeoutMillis(this.handshakeTimeout);
        }
        return sslHandler;
    }
    
    public Future<Channel> updatePipelineForHttpTunneling(final ChannelPipeline pipeline, final Uri requestUri) {
        Future<Channel> whenHandshaked = null;
        if (pipeline.get("http") != null) {
            pipeline.remove("http");
        }
        if (requestUri.isSecured()) {
            if (!isSslHandlerConfigured(pipeline)) {
                final SslHandler sslHandler = this.createSslHandler(requestUri.getHost(), requestUri.getExplicitPort());
                whenHandshaked = (Future<Channel>)sslHandler.handshakeFuture();
                pipeline.addBefore("inflater", "ssl", (ChannelHandler)sslHandler);
            }
            pipeline.addAfter("ssl", "http", (ChannelHandler)this.newHttpClientCodec());
        }
        else {
            pipeline.addBefore("ahc-http", "http", (ChannelHandler)this.newHttpClientCodec());
        }
        if (requestUri.isWebSocket()) {
            pipeline.addAfter("ahc-http", "ahc-ws", (ChannelHandler)this.wsHandler);
            if (this.config.isEnableWebSocketCompression()) {
                pipeline.addBefore("ahc-ws", "ws-compressor", (ChannelHandler)WebSocketClientCompressionHandler.INSTANCE);
            }
            pipeline.remove("ahc-http");
        }
        return whenHandshaked;
    }
    
    public SslHandler addSslHandler(final ChannelPipeline pipeline, final Uri uri, final String virtualHost, final boolean hasSocksProxyHandler) {
        String peerHost;
        int peerPort;
        if (virtualHost != null) {
            final int i = virtualHost.indexOf(58);
            if (i == -1) {
                peerHost = virtualHost;
                peerPort = uri.getSchemeDefaultPort();
            }
            else {
                peerHost = virtualHost.substring(0, i);
                peerPort = Integer.valueOf(virtualHost.substring(i + 1));
            }
        }
        else {
            peerHost = uri.getHost();
            peerPort = uri.getExplicitPort();
        }
        final SslHandler sslHandler = this.createSslHandler(peerHost, peerPort);
        if (hasSocksProxyHandler) {
            pipeline.addAfter("socks", "ssl", (ChannelHandler)sslHandler);
        }
        else {
            pipeline.addFirst("ssl", (ChannelHandler)sslHandler);
        }
        return sslHandler;
    }
    
    public Future<Bootstrap> getBootstrap(final Uri uri, final NameResolver<InetAddress> nameResolver, final ProxyServer proxy) {
        final Promise<Bootstrap> promise = (Promise<Bootstrap>)ImmediateEventExecutor.INSTANCE.newPromise();
        if (uri.isWebSocket() && proxy == null) {
            return (Future<Bootstrap>)promise.setSuccess((Object)this.wsBootstrap);
        }
        if (proxy != null && proxy.getProxyType().isSocks()) {
            final Bootstrap socksBootstrap = this.httpBootstrap.clone();
            final ChannelHandler httpBootstrapHandler = socksBootstrap.config().handler();
            nameResolver.resolve(proxy.getHost()).addListener(whenProxyAddress -> {
                if (whenProxyAddress.isSuccess()) {
                    socksBootstrap.handler((ChannelHandler)new ChannelInitializer<Channel>() {
                        final /* synthetic */ ChannelHandler val$httpBootstrapHandler;
                        final /* synthetic */ Future val$whenProxyAddress;
                        final /* synthetic */ ProxyServer val$proxy;
                        
                        public void handlerAdded(final ChannelHandlerContext ctx) throws Exception {
                            this.val$httpBootstrapHandler.handlerAdded(ctx);
                            super.handlerAdded(ctx);
                        }
                        
                        protected void initChannel(final Channel channel) throws Exception {
                            final InetSocketAddress proxyAddress = new InetSocketAddress((InetAddress)this.val$whenProxyAddress.get(), this.val$proxy.getPort());
                            final Realm realm = this.val$proxy.getRealm();
                            final String username = (realm != null) ? realm.getPrincipal() : null;
                            final String password = (realm != null) ? realm.getPassword() : null;
                            ProxyHandler socksProxyHandler = null;
                            switch (this.val$proxy.getProxyType()) {
                                case SOCKS_V4: {
                                    socksProxyHandler = (ProxyHandler)new Socks4ProxyHandler((SocketAddress)proxyAddress, username);
                                    break;
                                }
                                case SOCKS_V5: {
                                    socksProxyHandler = (ProxyHandler)new Socks5ProxyHandler((SocketAddress)proxyAddress, username, password);
                                    break;
                                }
                                default: {
                                    throw new IllegalArgumentException("Only SOCKS4 and SOCKS5 supported at the moment.");
                                }
                            }
                            channel.pipeline().addFirst("socks", (ChannelHandler)socksProxyHandler);
                        }
                    });
                    promise.setSuccess((Object)socksBootstrap);
                }
                else {
                    promise.setFailure(whenProxyAddress.cause());
                }
            });
        }
        else {
            promise.setSuccess((Object)this.httpBootstrap);
        }
        return (Future<Bootstrap>)promise;
    }
    
    public void upgradePipelineForWebSockets(final ChannelPipeline pipeline) {
        pipeline.addAfter("http", "ws-encoder", (ChannelHandler)new WebSocket08FrameEncoder(true));
        pipeline.addAfter("ws-encoder", "ws-decoder", (ChannelHandler)new WebSocket08FrameDecoder(false, this.config.isEnableWebSocketCompression(), this.config.getWebSocketMaxFrameSize()));
        if (this.config.isAggregateWebSocketFrameFragments()) {
            pipeline.addAfter("ws-decoder", "ws-aggregator", (ChannelHandler)new WebSocketFrameAggregator(this.config.getWebSocketMaxBufferSize()));
        }
        pipeline.remove("http");
    }
    
    private OnLastHttpContentCallback newDrainCallback(final NettyResponseFuture<?> future, final Channel channel, final boolean keepAlive, final Object partitionKey) {
        return new OnLastHttpContentCallback(future) {
            @Override
            public void call() {
                ChannelManager.this.tryToOfferChannelToPool(channel, this.future.getAsyncHandler(), keepAlive, partitionKey);
            }
        };
    }
    
    public void drainChannelAndOffer(final Channel channel, final NettyResponseFuture<?> future) {
        this.drainChannelAndOffer(channel, future, future.isKeepAlive(), future.getPartitionKey());
    }
    
    public void drainChannelAndOffer(final Channel channel, final NettyResponseFuture<?> future, final boolean keepAlive, final Object partitionKey) {
        Channels.setAttribute(channel, this.newDrainCallback(future, channel, keepAlive, partitionKey));
    }
    
    public ChannelPool getChannelPool() {
        return this.channelPool;
    }
    
    public EventLoopGroup getEventLoopGroup() {
        return this.eventLoopGroup;
    }
    
    public ClientStats getClientStats() {
        final Map<String, Long> totalConnectionsPerHost = this.openChannels.stream().map(Channel::remoteAddress).filter(a -> a instanceof InetSocketAddress).map(a -> a).map((Function<? super Object, ?>)InetSocketAddress::getHostString).collect(Collectors.groupingBy((Function<? super Object, ? extends String>)Function.identity(), Collectors.counting()));
        final Map<String, Long> idleConnectionsPerHost = this.channelPool.getIdleChannelCountPerHost();
        final Map<String, HostStats> statsPerHost = totalConnectionsPerHost.entrySet().stream().collect(Collectors.toMap((Function<? super Object, ? extends String>)Map.Entry::getKey, entry -> {
            final long totalConnectionCount = entry.getValue();
            final long idleConnectionCount = idleConnectionsPerHost.getOrDefault(entry.getKey(), 0L);
            final long activeConnectionCount = totalConnectionCount - idleConnectionCount;
            return new HostStats(activeConnectionCount, idleConnectionCount);
        }));
        return new ClientStats(statsPerHost);
    }
    
    public boolean isOpen() {
        return this.channelPool.isOpen();
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)ChannelManager.class);
    }
}
