// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

import java.util.concurrent.TimeUnit;
import io.netty.channel.group.ChannelGroupFuture;
import java.util.Iterator;
import io.netty.util.concurrent.FutureListener;
import io.netty.channel.Channel;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import io.netty.util.concurrent.Future;
import io.netty.resolver.AddressResolver;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.NetUtil;
import java.util.concurrent.CompletionException;
import java.net.UnknownHostException;
import java.net.InetAddress;
import io.netty.incubator.channel.uring.IOUringChannelOption;
import io.netty.incubator.channel.uring.IOUringSocketChannel;
import io.netty.channel.epoll.EpollChannelOption;
import io.netty.channel.socket.nio.NioChannelOption;
import java.net.SocketOption;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.channel.unix.DomainSocketChannel;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelHandler;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.RedisChannelInitializer;
import io.netty.util.concurrent.EventExecutor;
import io.netty.channel.group.DefaultChannelGroup;
import io.netty.channel.unix.DomainSocketAddress;
import io.netty.channel.socket.nio.NioDatagramChannel;
import io.netty.channel.kqueue.KQueueDatagramChannel;
import io.netty.channel.kqueue.KQueueSocketChannel;
import io.netty.resolver.AddressResolverGroup;
import io.netty.resolver.dns.DnsAddressResolverGroup;
import io.netty.resolver.dns.DnsServerAddressStreamProviders;
import io.netty.channel.epoll.EpollDatagramChannel;
import io.netty.channel.epoll.EpollSocketChannel;
import java.util.concurrent.Executors;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.util.HashedWheelTimer;
import io.netty.util.Timer;
import java.util.concurrent.ExecutorService;
import io.netty.channel.group.ChannelGroup;
import java.net.SocketAddress;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import io.netty.bootstrap.Bootstrap;
import java.net.InetSocketAddress;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;

public final class RedisClient
{
    private final AtomicReference<CompletableFuture<InetSocketAddress>> resolvedAddrFuture;
    private final Bootstrap bootstrap;
    private final Bootstrap pubSubBootstrap;
    private final RedisURI uri;
    private SocketAddress resolvedAddr;
    private final ChannelGroup channels;
    private final ExecutorService executor;
    private final long commandTimeout;
    private final Timer timer;
    private final RedisClientConfig config;
    private boolean hasOwnTimer;
    private boolean hasOwnExecutor;
    private boolean hasOwnGroup;
    private boolean hasOwnResolver;
    private volatile boolean shutdown;
    
    public static RedisClient create(final RedisClientConfig config) {
        return new RedisClient(config);
    }
    
    private RedisClient(final RedisClientConfig config) {
        this.resolvedAddrFuture = new AtomicReference<CompletableFuture<InetSocketAddress>>();
        final RedisClientConfig copy = new RedisClientConfig(config);
        if (copy.getTimer() == null) {
            copy.setTimer((Timer)new HashedWheelTimer());
            this.hasOwnTimer = true;
        }
        if (copy.getGroup() == null) {
            copy.setGroup((EventLoopGroup)new NioEventLoopGroup());
            this.hasOwnGroup = true;
        }
        if (copy.getExecutor() == null) {
            copy.setExecutor(Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors() * 2));
            this.hasOwnExecutor = true;
        }
        if (copy.getResolverGroup() == null) {
            if (config.getSocketChannelClass() == EpollSocketChannel.class) {
                copy.setResolverGroup((AddressResolverGroup<InetSocketAddress>)new DnsAddressResolverGroup((Class)EpollDatagramChannel.class, DnsServerAddressStreamProviders.platformDefault()));
            }
            else if (config.getSocketChannelClass() == KQueueSocketChannel.class) {
                copy.setResolverGroup((AddressResolverGroup<InetSocketAddress>)new DnsAddressResolverGroup((Class)KQueueDatagramChannel.class, DnsServerAddressStreamProviders.platformDefault()));
            }
            else {
                copy.setResolverGroup((AddressResolverGroup<InetSocketAddress>)new DnsAddressResolverGroup((Class)NioDatagramChannel.class, DnsServerAddressStreamProviders.platformDefault()));
            }
            this.hasOwnResolver = true;
        }
        this.config = copy;
        this.executor = copy.getExecutor();
        this.timer = copy.getTimer();
        this.uri = copy.getAddress();
        this.resolvedAddr = copy.getAddr();
        if (this.uri.isUDS()) {
            this.resolvedAddr = (SocketAddress)new DomainSocketAddress(this.uri.getHost());
        }
        if (this.resolvedAddr != null) {
            this.resolvedAddrFuture.set(CompletableFuture.completedFuture(this.getAddr()));
        }
        this.channels = (ChannelGroup)new DefaultChannelGroup((EventExecutor)copy.getGroup().next());
        this.bootstrap = this.createBootstrap(copy, RedisChannelInitializer.Type.PLAIN);
        this.pubSubBootstrap = this.createBootstrap(copy, RedisChannelInitializer.Type.PUBSUB);
        this.commandTimeout = copy.getCommandTimeout();
    }
    
    private Bootstrap createBootstrap(final RedisClientConfig config, final RedisChannelInitializer.Type type) {
        final Bootstrap bootstrap = (Bootstrap)((Bootstrap)new Bootstrap().resolver((AddressResolverGroup)config.getResolverGroup()).channel((Class)config.getSocketChannelClass())).group(config.getGroup());
        bootstrap.handler((ChannelHandler)new RedisChannelInitializer(bootstrap, config, this, this.channels, type));
        bootstrap.option(ChannelOption.CONNECT_TIMEOUT_MILLIS, (Object)config.getConnectTimeout());
        if (!DomainSocketChannel.class.isAssignableFrom(config.getSocketChannelClass())) {
            this.applyTCPOptions(config, bootstrap);
        }
        config.getNettyHook().afterBoostrapInitialization(bootstrap);
        return bootstrap;
    }
    
    private void applyTCPOptions(final RedisClientConfig config, final Bootstrap bootstrap) {
        bootstrap.option(ChannelOption.SO_KEEPALIVE, (Object)config.isKeepAlive());
        bootstrap.option(ChannelOption.TCP_NODELAY, (Object)config.isTcpNoDelay());
        if (config.getSocketChannelClass() == NioSocketChannel.class) {
            SocketOption<Integer> countOption = null;
            SocketOption<Integer> idleOption = null;
            SocketOption<Integer> intervalOption = null;
            try {
                final Class<?> options = Class.forName("jdk.net.ExtendedSocketOptions");
                countOption = (SocketOption)options.getDeclaredField("TCP_KEEPCOUNT").get(null);
                idleOption = (SocketOption)options.getDeclaredField("TCP_KEEPIDLE").get(null);
                intervalOption = (SocketOption)options.getDeclaredField("TCP_KEEPINTERVAL").get(null);
            }
            catch (final ReflectiveOperationException ex) {}
            if (config.getTcpKeepAliveCount() > 0 && countOption != null) {
                bootstrap.option(NioChannelOption.of((SocketOption)countOption), (Object)config.getTcpKeepAliveCount());
            }
            if (config.getTcpKeepAliveIdle() > 0 && idleOption != null) {
                bootstrap.option(NioChannelOption.of((SocketOption)idleOption), (Object)config.getTcpKeepAliveIdle());
            }
            if (config.getTcpKeepAliveInterval() > 0 && intervalOption != null) {
                bootstrap.option(NioChannelOption.of((SocketOption)intervalOption), (Object)config.getTcpKeepAliveInterval());
            }
        }
        else if (config.getSocketChannelClass() == EpollSocketChannel.class) {
            if (config.getTcpKeepAliveCount() > 0) {
                bootstrap.option(EpollChannelOption.TCP_KEEPCNT, (Object)config.getTcpKeepAliveCount());
            }
            if (config.getTcpKeepAliveIdle() > 0) {
                bootstrap.option(EpollChannelOption.TCP_KEEPIDLE, (Object)config.getTcpKeepAliveIdle());
            }
            if (config.getTcpKeepAliveInterval() > 0) {
                bootstrap.option(EpollChannelOption.TCP_KEEPINTVL, (Object)config.getTcpKeepAliveInterval());
            }
            if (config.getTcpUserTimeout() > 0) {
                bootstrap.option(EpollChannelOption.TCP_USER_TIMEOUT, (Object)config.getTcpUserTimeout());
            }
        }
        else if (config.getSocketChannelClass() == IOUringSocketChannel.class) {
            if (config.getTcpKeepAliveCount() > 0) {
                bootstrap.option(IOUringChannelOption.TCP_KEEPCNT, (Object)config.getTcpKeepAliveCount());
            }
            if (config.getTcpKeepAliveIdle() > 0) {
                bootstrap.option(IOUringChannelOption.TCP_KEEPIDLE, (Object)config.getTcpKeepAliveIdle());
            }
            if (config.getTcpKeepAliveInterval() > 0) {
                bootstrap.option(IOUringChannelOption.TCP_KEEPINTVL, (Object)config.getTcpKeepAliveInterval());
            }
            if (config.getTcpUserTimeout() > 0) {
                bootstrap.option(IOUringChannelOption.TCP_USER_TIMEOUT, (Object)config.getTcpUserTimeout());
            }
        }
    }
    
    public InetSocketAddress getAddr() {
        if (this.resolvedAddr instanceof DomainSocketAddress) {
            try {
                return new InetSocketAddress(InetAddress.getByAddress(((DomainSocketAddress)this.resolvedAddr).path(), new byte[] { 127, 0, 0, 1 }), this.uri.getPort()) {
                    @Override
                    public String toString() {
                        return ((DomainSocketAddress)RedisClient.this.resolvedAddr).path();
                    }
                };
            }
            catch (final UnknownHostException e) {
                throw new IllegalArgumentException(e);
            }
        }
        return (InetSocketAddress)this.resolvedAddr;
    }
    
    public long getCommandTimeout() {
        return this.commandTimeout;
    }
    
    public RedisClientConfig getConfig() {
        return this.config;
    }
    
    public Timer getTimer() {
        return this.timer;
    }
    
    public RedisConnection connect() {
        try {
            return this.connectAsync().toCompletableFuture().join();
        }
        catch (final CompletionException e) {
            if (e.getCause() instanceof RedisException) {
                throw (RedisException)e.getCause();
            }
            throw new RedisConnectionException("Unable to connect to: " + this.uri, e);
        }
    }
    
    public CompletableFuture<InetSocketAddress> resolveAddr() {
        if (this.resolvedAddrFuture.get() != null) {
            return this.resolvedAddrFuture.get();
        }
        final CompletableFuture<InetSocketAddress> promise = new CompletableFuture<InetSocketAddress>();
        if (!this.resolvedAddrFuture.compareAndSet(null, promise)) {
            return this.resolvedAddrFuture.get();
        }
        final byte[] addr = NetUtil.createByteArrayFromIpAddressString(this.uri.getHost());
        if (addr != null) {
            try {
                this.resolvedAddr = new InetSocketAddress(InetAddress.getByAddress(this.uri.getHost(), addr), this.uri.getPort());
            }
            catch (final UnknownHostException ex) {}
            promise.complete((InetSocketAddress)this.resolvedAddr);
            return promise;
        }
        final AddressResolver<InetSocketAddress> resolver = (AddressResolver<InetSocketAddress>)this.bootstrap.config().resolver().getResolver((EventExecutor)this.bootstrap.config().group().next());
        final Future<InetSocketAddress> resolveFuture = (Future<InetSocketAddress>)resolver.resolve((SocketAddress)InetSocketAddress.createUnresolved(this.uri.getHost(), this.uri.getPort()));
        resolveFuture.addListener((GenericFutureListener)(future -> {
            if (!future.isSuccess()) {
                promise.completeExceptionally(new RedisConnectionException(future.cause()));
                return;
            }
            final InetSocketAddress resolved = (InetSocketAddress)future.getNow();
            final byte[] addr1 = resolved.getAddress().getAddress();
            this.resolvedAddr = new InetSocketAddress(InetAddress.getByAddress(this.uri.getHost(), addr1), resolved.getPort());
            promise.complete(this.resolvedAddr);
        }));
        return promise;
    }
    
    public RFuture<RedisConnection> connectAsync() {
        final CompletionStage<SocketAddress> addrFuture = this.resolveSocket();
        final CompletionStage<RedisConnection> f = addrFuture.thenCompose(res -> {
            final CompletableFuture<RedisConnection> r = new CompletableFuture<RedisConnection>();
            final ChannelFuture channelFuture = this.bootstrap.connect(res);
            channelFuture.addListener((GenericFutureListener)new ChannelFutureListener() {
                final /* synthetic */ CompletableFuture val$r;
                
                public void operationComplete(final ChannelFuture future) throws Exception {
                    if (RedisClient.this.isShutdown()) {
                        final RedisConnectionException cause = new RedisConnectionException("RedisClient is shutdown");
                        this.val$r.completeExceptionally(cause);
                        return;
                    }
                    if (future.isSuccess()) {
                        final RedisConnection c = RedisConnection.getFrom(future.channel());
                        c.getConnectionPromise().whenComplete((res, e) -> {
                            final Object val$r = this.val$r;
                            RedisClient.this.bootstrap.config().group().execute((Runnable)new Runnable() {
                                final /* synthetic */ Throwable val$e;
                                final /* synthetic */ CompletableFuture val$r;
                                final /* synthetic */ RedisConnection val$c;
                                
                                @Override
                                public void run() {
                                    if (this.val$e == null) {
                                        if (!this.val$r.complete(this.val$c)) {
                                            this.val$c.closeAsync();
                                        }
                                        else {
                                            RedisClient.this.executor.execute(() -> {
                                                if (RedisClient.this.config.getConnectedListener() != null) {
                                                    RedisClient.this.config.getConnectedListener().accept(RedisClient.this.getAddr());
                                                }
                                            });
                                        }
                                    }
                                    else {
                                        this.val$r.completeExceptionally(this.val$e);
                                        this.val$c.closeAsync();
                                    }
                                }
                            });
                        });
                    }
                    else {
                        RedisClient.this.bootstrap.config().group().execute((Runnable)new Runnable() {
                            final /* synthetic */ ChannelFuture val$future;
                            
                            @Override
                            public void run() {
                                ChannelFutureListener.this.val$r.completeExceptionally(this.val$future.cause());
                            }
                        });
                    }
                }
            });
            return r;
        });
        return new CompletableFutureWrapper<RedisConnection>(f);
    }
    
    private CompletionStage<SocketAddress> resolveSocket() {
        if (this.uri.isUDS()) {
            return CompletableFuture.completedFuture(this.resolvedAddr);
        }
        return (CompletionStage<SocketAddress>)this.resolveAddr().thenApply(s -> s);
    }
    
    public RedisPubSubConnection connectPubSub() {
        try {
            return this.connectPubSubAsync().toCompletableFuture().join();
        }
        catch (final CompletionException e) {
            if (e.getCause() instanceof RedisException) {
                throw (RedisException)e.getCause();
            }
            throw new RedisConnectionException("Unable to connect to: " + this.uri, e);
        }
    }
    
    public RFuture<RedisPubSubConnection> connectPubSubAsync() {
        final CompletionStage<SocketAddress> nameFuture = this.resolveSocket();
        final CompletionStage<RedisPubSubConnection> f = nameFuture.thenCompose(res -> {
            final CompletableFuture<RedisPubSubConnection> r = new CompletableFuture<RedisPubSubConnection>();
            final ChannelFuture channelFuture = this.pubSubBootstrap.connect(res);
            channelFuture.addListener((GenericFutureListener)new ChannelFutureListener() {
                final /* synthetic */ CompletableFuture val$r;
                
                public void operationComplete(final ChannelFuture future) throws Exception {
                    if (RedisClient.this.isShutdown()) {
                        final RedisConnectionException cause = new RedisConnectionException("RedisClient is shutdown");
                        this.val$r.completeExceptionally(cause);
                        return;
                    }
                    if (future.isSuccess()) {
                        final RedisPubSubConnection c = RedisConnection.getFrom(future.channel());
                        c.getConnectionPromise().whenComplete((res, e) -> {
                            final Object val$r = this.val$r;
                            RedisClient.this.pubSubBootstrap.config().group().execute((Runnable)new Runnable() {
                                final /* synthetic */ Throwable val$e;
                                final /* synthetic */ CompletableFuture val$r;
                                final /* synthetic */ RedisPubSubConnection val$c;
                                
                                @Override
                                public void run() {
                                    if (this.val$e == null) {
                                        if (!this.val$r.complete(this.val$c)) {
                                            this.val$c.closeAsync();
                                        }
                                    }
                                    else {
                                        this.val$r.completeExceptionally(this.val$e);
                                        this.val$c.closeAsync();
                                    }
                                }
                            });
                        });
                    }
                    else {
                        RedisClient.this.pubSubBootstrap.config().group().execute((Runnable)new Runnable() {
                            final /* synthetic */ ChannelFuture val$future;
                            
                            @Override
                            public void run() {
                                ChannelFutureListener.this.val$r.completeExceptionally(this.val$future.cause());
                            }
                        });
                    }
                }
            });
            return r;
        });
        return new CompletableFutureWrapper<RedisPubSubConnection>(f);
    }
    
    public void shutdown() {
        this.shutdownAsync().toCompletableFuture().join();
    }
    
    public RFuture<Void> shutdownAsync() {
        this.shutdown = true;
        final CompletableFuture<Void> result = new CompletableFuture<Void>();
        if (this.channels.isEmpty() || this.config.getGroup().isShuttingDown()) {
            this.shutdown(result);
            return new CompletableFutureWrapper<Void>(result);
        }
        for (final Channel channel : this.channels) {
            final RedisConnection connection = RedisConnection.getFrom(channel);
            if (connection != null) {
                connection.closeAsync();
            }
        }
        final ChannelGroupFuture channelsFuture = this.channels.close();
        channelsFuture.addListener((GenericFutureListener)new FutureListener<Void>() {
            public void operationComplete(final Future<Void> future) throws Exception {
                if (!future.isSuccess()) {
                    result.completeExceptionally(future.cause());
                    return;
                }
                RedisClient.this.shutdown(result);
            }
        });
        return new CompletableFutureWrapper<Void>(result);
    }
    
    public boolean isShutdown() {
        return this.shutdown || this.bootstrap.config().group().isShuttingDown();
    }
    
    private void shutdown(final CompletableFuture<Void> result) {
        if (!this.hasOwnTimer && !this.hasOwnExecutor && !this.hasOwnResolver && !this.hasOwnGroup) {
            result.complete(null);
        }
        else {
            final Thread t = new Thread() {
                @Override
                public void run() {
                    try {
                        if (RedisClient.this.hasOwnTimer) {
                            RedisClient.this.timer.stop();
                        }
                        if (RedisClient.this.hasOwnExecutor) {
                            RedisClient.this.executor.shutdown();
                            RedisClient.this.executor.awaitTermination(15L, TimeUnit.SECONDS);
                        }
                        if (RedisClient.this.hasOwnResolver) {
                            RedisClient.this.bootstrap.config().resolver().close();
                        }
                        if (RedisClient.this.hasOwnGroup) {
                            RedisClient.this.bootstrap.config().group().shutdownGracefully();
                        }
                    }
                    catch (final Exception e) {
                        result.completeExceptionally(e);
                        return;
                    }
                    result.complete(null);
                }
            };
            t.start();
        }
    }
    
    @Override
    public String toString() {
        return "[addr=" + this.uri + "," + this.resolvedAddr + "]";
    }
}
