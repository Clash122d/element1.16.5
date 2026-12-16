// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import java.lang.reflect.Proxy;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationHandler;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.cache.LRUCacheMap;
import io.netty.util.Timer;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Protocol;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.CompletionStage;
import java.util.function.Supplier;
import io.netty.buffer.ByteBufUtil;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Iterator;
import io.netty.util.NetUtil;
import java.net.UnknownHostException;
import java.net.InetAddress;
import io.netty.util.concurrent.GenericFutureListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisNodeNotFoundException;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import io.netty.util.concurrent.Future;
import io.netty.resolver.AddressResolver;
import java.net.SocketAddress;
import io.netty.util.concurrent.EventExecutor;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonShutdownException;
import io.netty.util.TimerTask;
import java.util.concurrent.TimeUnit;
import io.netty.incubator.channel.uring.IOUringEventLoopGroup;
import java.util.concurrent.Executors;
import io.netty.channel.socket.nio.NioDatagramChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.incubator.channel.uring.IOUringDatagramChannel;
import io.netty.incubator.channel.uring.IOUringSocketChannel;
import io.netty.channel.kqueue.KQueueDatagramChannel;
import io.netty.channel.kqueue.KQueueDomainSocketChannel;
import io.netty.channel.kqueue.KQueueSocketChannel;
import io.netty.channel.kqueue.KQueueEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.DatagramChannel;
import io.netty.resolver.dns.DnsServerAddressStreamProviders;
import io.netty.channel.epoll.EpollDatagramChannel;
import io.netty.resolver.DefaultAddressResolverGroup;
import io.netty.util.internal.PlatformDependent;
import io.netty.channel.epoll.EpollDomainSocketChannel;
import io.netty.channel.epoll.EpollSocketChannel;
import java.util.concurrent.ThreadFactory;
import io.netty.util.concurrent.DefaultThreadFactory;
import io.netty.channel.epoll.EpollEventLoopGroup;
import ru.elementcraft.commons.__libraries__.org.redisson.config.TransportMode;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RandomXoshiro256PlusPlus;
import java.util.concurrent.ConcurrentHashMap;
import java.util.UUID;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver.MapResolver;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.FastRemovalQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.renewal.LockRenewalScheduler;
import ru.elementcraft.commons.__libraries__.org.redisson.QueueTransferService;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.ResponseEntry;
import java.util.Set;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NatMapper;
import ru.elementcraft.commons.__libraries__.org.redisson.ElementsSubscribeService;
import java.util.concurrent.atomic.AtomicBoolean;
import io.netty.util.HashedWheelTimer;
import ru.elementcraft.commons.__libraries__.org.redisson.config.MasterSlaveServersConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import java.util.concurrent.ExecutorService;
import java.net.InetSocketAddress;
import io.netty.resolver.AddressResolverGroup;
import io.netty.channel.socket.DuplexChannel;
import io.netty.channel.EventLoopGroup;
import io.netty.util.Timeout;
import org.slf4j.Logger;

public final class ServiceManager
{
    private final Logger log;
    public static final Timeout DUMMY_TIMEOUT;
    private final ConnectionEventsHub connectionEventsHub;
    private final String id;
    private final EventLoopGroup group;
    private Class<? extends DuplexChannel> socketChannelClass;
    private final AddressResolverGroup<InetSocketAddress> resolverGroup;
    private final ExecutorService executor;
    private final Config cfg;
    private MasterSlaveServersConfig config;
    private HashedWheelTimer timer;
    private IdleConnectionWatcher connectionWatcher;
    private final AtomicBoolean shutdownLatch;
    private final ElementsSubscribeService elementsSubscribeService;
    private NatMapper natMapper;
    private static final Map<InetSocketAddress, Set<String>> SCRIPT_SHA_CACHE;
    private static final Map<String, String> SHA_CACHE;
    private final Map<String, ResponseEntry> responses;
    private final QueueTransferService queueTransferService;
    private LockRenewalScheduler renewalScheduler;
    private final FastRemovalQueue<CompletableFuture<?>> lastFutures;
    private volatile String lastClusterNodes;
    private final Random random;
    private final AtomicBoolean liveObjectLatch;
    private static final Map<RedisCommand<?>, RedisCommand<?>> RESP3MAPPING;
    private final Map<String, AdderEntry> addersUsage;
    private final Map<String, AtomicInteger> addersCounter;
    private final MapResolver mapResolver;
    public static final RLock DUMMY_LOCK;
    
    public ServiceManager(final MasterSlaveServersConfig config, final Config cfg) {
        this.log = LoggerFactory.getLogger((Class)this.getClass());
        this.connectionEventsHub = new ConnectionEventsHub();
        this.id = UUID.randomUUID().toString();
        this.shutdownLatch = new AtomicBoolean();
        this.elementsSubscribeService = new ElementsSubscribeService(this);
        this.natMapper = NatMapper.direct();
        this.responses = new ConcurrentHashMap<String, ResponseEntry>();
        this.queueTransferService = new QueueTransferService();
        this.lastFutures = new FastRemovalQueue<CompletableFuture<?>>();
        this.random = RandomXoshiro256PlusPlus.create();
        this.liveObjectLatch = new AtomicBoolean();
        this.addersUsage = new ConcurrentHashMap<String, AdderEntry>();
        this.addersCounter = new ConcurrentHashMap<String, AtomicInteger>();
        this.mapResolver = new MapResolver(this);
        RedisURI u = null;
        if (config.getMasterAddress() != null) {
            u = new RedisURI(config.getMasterAddress());
            if (u.isUDS()) {
                if (!cfg.isSingleConfig()) {
                    throw new IllegalStateException("UDS is supported only in a single server mode");
                }
                if (cfg.getTransportMode() != TransportMode.EPOLL && cfg.getTransportMode() != TransportMode.KQUEUE) {
                    throw new IllegalStateException("UDS is supported only if transportMode = EPOLL or KQUEUE");
                }
            }
        }
        if (cfg.getTransportMode() == TransportMode.EPOLL) {
            if (cfg.getEventLoopGroup() == null) {
                if (cfg.getNettyExecutor() != null) {
                    this.group = (EventLoopGroup)new EpollEventLoopGroup(cfg.getNettyThreads(), cfg.getNettyExecutor());
                }
                else {
                    this.group = (EventLoopGroup)new EpollEventLoopGroup(cfg.getNettyThreads(), (ThreadFactory)new DefaultThreadFactory("redisson-netty"));
                }
            }
            else {
                this.group = cfg.getEventLoopGroup();
            }
            this.socketChannelClass = (Class<? extends DuplexChannel>)EpollSocketChannel.class;
            if (u != null && u.isUDS()) {
                this.socketChannelClass = (Class<? extends DuplexChannel>)EpollDomainSocketChannel.class;
            }
            if (PlatformDependent.isAndroid()) {
                this.resolverGroup = (AddressResolverGroup<InetSocketAddress>)DefaultAddressResolverGroup.INSTANCE;
            }
            else {
                this.resolverGroup = cfg.getAddressResolverGroupFactory().create((Class<? extends DatagramChannel>)EpollDatagramChannel.class, (Class<? extends SocketChannel>)EpollSocketChannel.class, DnsServerAddressStreamProviders.platformDefault());
            }
        }
        else if (cfg.getTransportMode() == TransportMode.KQUEUE) {
            if (cfg.getEventLoopGroup() == null) {
                if (cfg.getNettyExecutor() != null) {
                    this.group = (EventLoopGroup)new KQueueEventLoopGroup(cfg.getNettyThreads(), cfg.getNettyExecutor());
                }
                else {
                    this.group = (EventLoopGroup)new KQueueEventLoopGroup(cfg.getNettyThreads(), (ThreadFactory)new DefaultThreadFactory("redisson-netty"));
                }
            }
            else {
                this.group = cfg.getEventLoopGroup();
            }
            this.socketChannelClass = (Class<? extends DuplexChannel>)KQueueSocketChannel.class;
            if (u != null && u.isUDS()) {
                this.socketChannelClass = (Class<? extends DuplexChannel>)KQueueDomainSocketChannel.class;
            }
            this.resolverGroup = cfg.getAddressResolverGroupFactory().create((Class<? extends DatagramChannel>)KQueueDatagramChannel.class, (Class<? extends SocketChannel>)KQueueSocketChannel.class, DnsServerAddressStreamProviders.platformDefault());
        }
        else if (cfg.getTransportMode() == TransportMode.IO_URING) {
            if (cfg.getEventLoopGroup() == null) {
                this.group = createIOUringGroup(cfg);
            }
            else {
                this.group = cfg.getEventLoopGroup();
            }
            this.socketChannelClass = (Class<? extends DuplexChannel>)IOUringSocketChannel.class;
            this.resolverGroup = cfg.getAddressResolverGroupFactory().create((Class<? extends DatagramChannel>)IOUringDatagramChannel.class, (Class<? extends SocketChannel>)IOUringSocketChannel.class, DnsServerAddressStreamProviders.platformDefault());
        }
        else {
            if (cfg.getEventLoopGroup() == null) {
                if (cfg.getNettyExecutor() != null) {
                    this.group = (EventLoopGroup)new NioEventLoopGroup(cfg.getNettyThreads(), cfg.getNettyExecutor());
                }
                else {
                    this.group = (EventLoopGroup)new NioEventLoopGroup(cfg.getNettyThreads(), (ThreadFactory)new DefaultThreadFactory("redisson-netty"));
                }
            }
            else {
                this.group = cfg.getEventLoopGroup();
            }
            this.socketChannelClass = (Class<? extends DuplexChannel>)NioSocketChannel.class;
            if (PlatformDependent.isAndroid()) {
                this.resolverGroup = (AddressResolverGroup<InetSocketAddress>)DefaultAddressResolverGroup.INSTANCE;
            }
            else {
                this.resolverGroup = cfg.getAddressResolverGroupFactory().create((Class<? extends DatagramChannel>)NioDatagramChannel.class, (Class<? extends SocketChannel>)NioSocketChannel.class, DnsServerAddressStreamProviders.platformDefault());
            }
        }
        if (cfg.getExecutor() == null) {
            int threads = Runtime.getRuntime().availableProcessors() * 2;
            if (cfg.getThreads() != 0) {
                threads = cfg.getThreads();
            }
            this.executor = Executors.newFixedThreadPool(threads, (ThreadFactory)new DefaultThreadFactory("redisson"));
        }
        else {
            this.executor = cfg.getExecutor();
        }
        this.cfg = cfg;
        this.config = config;
        if (cfg.getConnectionListener() != null) {
            this.connectionEventsHub.addListener(cfg.getConnectionListener());
        }
        this.connectionEventsHub.addListener(new ConnectionListener() {
            @Override
            public void onConnect(final InetSocketAddress addr) {
            }
            
            @Override
            public void onDisconnect(final InetSocketAddress addr) {
                ServiceManager.SCRIPT_SHA_CACHE.remove(addr);
            }
        });
        this.initTimer();
    }
    
    private static EventLoopGroup createIOUringGroup(final Config cfg) {
        return (EventLoopGroup)new IOUringEventLoopGroup(cfg.getNettyThreads(), (ThreadFactory)new DefaultThreadFactory("redisson-netty"));
    }
    
    private void initTimer() {
        int minTimeout = Math.min(this.config.getRetryInterval(), this.config.getTimeout());
        if (minTimeout % 100 != 0) {
            minTimeout = minTimeout % 100 / 2;
        }
        else if (minTimeout == 100) {
            minTimeout = 50;
        }
        else {
            minTimeout = 100;
        }
        this.timer = new HashedWheelTimer((ThreadFactory)new DefaultThreadFactory("redisson-timer"), (long)minTimeout, TimeUnit.MILLISECONDS, 1024, false);
        this.connectionWatcher = new IdleConnectionWatcher(this.group, this.config);
    }
    
    public Timeout newTimeout(final TimerTask task, final long delay, final TimeUnit unit) {
        try {
            return this.timer.newTimeout(task, delay, unit);
        }
        catch (final IllegalStateException e) {
            if (this.isShuttingDown()) {
                return ServiceManager.DUMMY_TIMEOUT;
            }
            throw e;
        }
    }
    
    public boolean isShuttingDown() {
        return this.shutdownLatch.get();
    }
    
    public boolean isShuttingDown(final Throwable e) {
        return e instanceof RedissonShutdownException || e.getCause() instanceof RedissonShutdownException;
    }
    
    public boolean isShutdown() {
        return this.group.isTerminated();
    }
    
    public ConnectionEventsHub getConnectionEventsHub() {
        return this.connectionEventsHub;
    }
    
    public String getId() {
        return this.id;
    }
    
    public EventLoopGroup getGroup() {
        return this.group;
    }
    
    public CompletableFuture<List<RedisURI>> resolveAll(final RedisURI uri) {
        if (uri.isIP()) {
            final RedisURI mappedUri = this.toURI(uri.getScheme(), uri.getHost(), "" + uri.getPort());
            return CompletableFuture.completedFuture(Collections.singletonList(mappedUri));
        }
        final AddressResolver<InetSocketAddress> resolver = (AddressResolver<InetSocketAddress>)this.resolverGroup.getResolver((EventExecutor)this.group.next());
        final Future<List<InetSocketAddress>> future = (Future<List<InetSocketAddress>>)resolver.resolveAll((SocketAddress)InetSocketAddress.createUnresolved(uri.getHost(), uri.getPort()));
        final CompletableFuture<List<RedisURI>> result = new CompletableFuture<List<RedisURI>>();
        future.addListener(f -> {
            if (!f.isSuccess()) {
                this.log.error("Unable to resolve {}", (Object)uri, (Object)f.cause());
                result.completeExceptionally(f.cause());
                return;
            }
            final List<RedisURI> nodes = (List<RedisURI>)((List)future.getNow()).stream().map(addr -> this.toURI(uri.getScheme(), addr.getAddress().getHostAddress(), "" + addr.getPort())).collect(Collectors.toList());
            result.complete(nodes);
        });
        return result;
    }
    
    public AddressResolverGroup<InetSocketAddress> getResolverGroup() {
        return this.resolverGroup;
    }
    
    public ExecutorService getExecutor() {
        return this.executor;
    }
    
    public Config getCfg() {
        return this.cfg;
    }
    
    public HashedWheelTimer getTimer() {
        return this.timer;
    }
    
    public IdleConnectionWatcher getConnectionWatcher() {
        return this.connectionWatcher;
    }
    
    public Class<? extends DuplexChannel> getSocketChannelClass() {
        return this.socketChannelClass;
    }
    
    public void addFuture(final CompletableFuture<?> future) {
        this.lastFutures.add(future);
        future.whenComplete((r, e) -> this.lastFutures.remove(future));
        if (this.lastFutures.size() > 100) {
            this.lastFutures.poll();
        }
    }
    
    public void shutdownFutures(final long timeout, final TimeUnit unit) {
        final Stream<CompletableFuture<?>> stream = StreamSupport.stream(this.lastFutures.spliterator(), false);
        final CompletableFuture<Void> future = CompletableFuture.allOf((CompletableFuture<?>[])stream.toArray(CompletableFuture[]::new));
        try {
            future.get(timeout, unit);
        }
        catch (final Exception ex) {}
        this.lastFutures.forEach(f -> f.completeExceptionally(new RedissonShutdownException("Redisson is shutdown")));
        this.lastFutures.clear();
    }
    
    public void close() {
        this.shutdownLatch.set(true);
    }
    
    public void setLastClusterNodes(final String lastClusterNodes) {
        this.lastClusterNodes = lastClusterNodes;
    }
    
    public <T> CompletableFuture<T> createNodeNotFoundFuture(final String channelName, final int slot) {
        final RedisNodeNotFoundException ex = new RedisNodeNotFoundException("Node for name: " + channelName + " slot: " + slot + " hasn't been discovered yet. Check cluster slots coverage using CLUSTER NODES command. Increase value of retryAttempts and/or retryInterval settings. Last cluster nodes topology: " + this.lastClusterNodes);
        final CompletableFuture<T> promise = new CompletableFuture<T>();
        promise.completeExceptionally(ex);
        return promise;
    }
    
    public RedisNodeNotFoundException createNodeNotFoundException(final NodeSource source) {
        RedisNodeNotFoundException ex;
        if (this.cfg.isClusterConfig() && source.getSlot() != null && source.getAddr() == null && source.getRedisClient() == null) {
            ex = new RedisNodeNotFoundException("Node for slot: " + source.getSlot() + " hasn't been discovered yet. Increase value of retryAttempts and/or retryInterval settings. Last cluster nodes topology: " + this.lastClusterNodes);
        }
        else {
            ex = new RedisNodeNotFoundException("Node: " + source + " hasn't been discovered yet. Increase value of retryAttempts and/or retryInterval settings. Last cluster nodes topology: " + this.lastClusterNodes);
        }
        return ex;
    }
    
    public MasterSlaveServersConfig getConfig() {
        return this.config;
    }
    
    public ElementsSubscribeService getElementsSubscribeService() {
        return this.elementsSubscribeService;
    }
    
    public CompletableFuture<RedisURI> resolveIP(final RedisURI address) {
        return this.resolveIP(address.getScheme(), address);
    }
    
    public CompletableFuture<RedisURI> resolveIP(final String scheme, final RedisURI address) {
        if (address.isIP()) {
            final RedisURI addr = this.toURI(scheme, address.getHost(), "" + address.getPort());
            return CompletableFuture.completedFuture(addr);
        }
        final CompletableFuture<RedisURI> result = new CompletableFuture<RedisURI>();
        final AddressResolver<InetSocketAddress> resolver = (AddressResolver<InetSocketAddress>)this.resolverGroup.getResolver((EventExecutor)this.group.next());
        final InetSocketAddress addr2 = InetSocketAddress.createUnresolved(address.getHost(), address.getPort());
        final Future<InetSocketAddress> future = (Future<InetSocketAddress>)resolver.resolve((SocketAddress)addr2);
        future.addListener((GenericFutureListener)(f -> {
            if (!f.isSuccess()) {
                this.log.error("Unable to resolve {}", (Object)address, (Object)f.cause());
                result.completeExceptionally(f.cause());
                return;
            }
            final InetSocketAddress s = (InetSocketAddress)f.getNow();
            final RedisURI uri = this.toURI(scheme, s.getAddress().getHostAddress(), "" + address.getPort());
            result.complete(uri);
        }));
        return result;
    }
    
    public CompletableFuture<InetSocketAddress> resolve(final RedisURI address) {
        if (address.isIP()) {
            try {
                final InetAddress ip = InetAddress.getByName(address.getHost());
                final InetSocketAddress addr = new InetSocketAddress(InetAddress.getByAddress(address.getHost(), ip.getAddress()), address.getPort());
                return CompletableFuture.completedFuture(addr);
            }
            catch (final UnknownHostException e) {
                throw new IllegalArgumentException(e);
            }
        }
        final CompletableFuture<InetSocketAddress> result = new CompletableFuture<InetSocketAddress>();
        final AddressResolver<InetSocketAddress> resolver = (AddressResolver<InetSocketAddress>)this.resolverGroup.getResolver((EventExecutor)this.group.next());
        final InetSocketAddress addr2 = InetSocketAddress.createUnresolved(address.getHost(), address.getPort());
        final Future<InetSocketAddress> future = (Future<InetSocketAddress>)resolver.resolve((SocketAddress)addr2);
        future.addListener((GenericFutureListener)(f -> {
            if (!f.isSuccess()) {
                this.log.error("Unable to resolve {}", (Object)address, (Object)f.cause());
                result.completeExceptionally(f.cause());
                return;
            }
            final InetSocketAddress s = (InetSocketAddress)f.getNow();
            final RedisURI uri = this.toURI(address.getScheme(), s.getAddress().getHostAddress(), "" + address.getPort());
            if (!uri.getHost().equals(s.getAddress().getHostAddress())) {
                final InetAddress ip = InetAddress.getByName(uri.getHost());
                final InetSocketAddress mappedAddr = new InetSocketAddress(InetAddress.getByAddress(s.getAddress().getHostAddress(), ip.getAddress()), uri.getPort());
                result.complete(mappedAddr);
                return;
            }
            result.complete(s);
        }));
        return result;
    }
    
    public RedisURI toURI(final String scheme, String host, final String port) {
        if (NetUtil.isValidIpV6Address(host)) {
            final byte[] addr = NetUtil.createByteArrayFromIpAddressString(host);
            try {
                final InetAddress ia = InetAddress.getByAddress(host, addr);
                host = ia.getHostAddress();
            }
            catch (final UnknownHostException e) {
                throw new RuntimeException(e);
            }
        }
        final RedisURI uri = new RedisURI(scheme + "://" + host + ":" + port);
        try {
            return this.natMapper.map(uri);
        }
        catch (final Exception e2) {
            this.log.error(e2.getMessage(), (Throwable)e2);
            return uri;
        }
    }
    
    public void setNatMapper(final NatMapper natMapper) {
        this.natMapper = natMapper;
    }
    
    public NatMapper getNatMapper() {
        return this.natMapper;
    }
    
    public boolean isCached(final InetSocketAddress addr, final String script) {
        final Set<String> values = ServiceManager.SCRIPT_SHA_CACHE.computeIfAbsent(addr, k -> Collections.newSetFromMap(new ConcurrentHashMap<Object, Boolean>()));
        final String sha = this.calcSHA(script);
        return values.contains(sha);
    }
    
    public void cacheScripts(final InetSocketAddress addr, final Set<String> scripts) {
        final Set<String> values = ServiceManager.SCRIPT_SHA_CACHE.computeIfAbsent(addr, k -> Collections.newSetFromMap(new ConcurrentHashMap<Object, Boolean>()));
        for (final String script : scripts) {
            values.add(this.calcSHA(script));
        }
    }
    
    public String calcSHA(final String script) {
        return ServiceManager.SHA_CACHE.computeIfAbsent(script, k -> {
            try {
                final MessageDigest mdigest = MessageDigest.getInstance("SHA-1");
                final byte[] s = mdigest.digest(script.getBytes(StandardCharsets.UTF_8));
                return ByteBufUtil.hexDump(s);
            }
            catch (final Exception e) {
                throw new IllegalStateException(e);
            }
        });
    }
    
    public <T> RFuture<T> execute(final Supplier<CompletionStage<T>> supplier) {
        final CompletableFuture<T> result = new CompletableFuture<T>();
        final int retryAttempts = this.config.getRetryAttempts();
        final AtomicInteger attempts = new AtomicInteger(retryAttempts);
        this.execute(attempts, result, supplier);
        return new CompletableFutureWrapper<T>(result);
    }
    
    private <T> void execute(final AtomicInteger attempts, final CompletableFuture<T> result, final Supplier<CompletionStage<T>> supplier) {
        final CompletionStage<T> future = supplier.get();
        future.whenComplete((r, e) -> {
            if (e != null) {
                if (e.getCause() != null && e.getCause().getMessage() != null && e.getCause().getMessage().equals("None of slaves were synced")) {
                    if (attempts.decrementAndGet() < 0) {
                        result.completeExceptionally(e);
                    }
                    else {
                        this.newTimeout(t -> this.execute(attempts, result, (Supplier<CompletionStage<Object>>)supplier), this.config.getRetryInterval(), TimeUnit.MILLISECONDS);
                    }
                }
                else {
                    result.completeExceptionally(e);
                }
            }
            else {
                result.complete(r);
            }
        });
    }
    
    public <V> void transfer(final CompletionStage<V> source, final CompletableFuture<V> dest) {
        source.whenComplete((res, e) -> {
            if (e != null) {
                dest.completeExceptionally(e);
            }
            else {
                dest.complete(res);
            }
        });
    }
    
    public Long generateValue() {
        return this.random.nextLong();
    }
    
    public String generateId() {
        return ByteBufUtil.hexDump(this.generateIdArray());
    }
    
    public byte[] generateIdArray() {
        return this.generateIdArray(16);
    }
    
    public byte[] generateIdArray(final int size) {
        final byte[] id = new byte[size];
        this.random.nextBytes(id);
        return id;
    }
    
    public AtomicBoolean getLiveObjectLatch() {
        return this.liveObjectLatch;
    }
    
    public boolean isResp3() {
        return this.cfg.getProtocol() == Protocol.RESP3;
    }
    
    public <R> RedisCommand<R> resp3(final RedisCommand<R> command) {
        if (this.isResp3()) {
            return (RedisCommand)ServiceManager.RESP3MAPPING.getOrDefault(command, command);
        }
        return command;
    }
    
    public Map<String, ResponseEntry> getResponses() {
        return this.responses;
    }
    
    public QueueTransferService getQueueTransferService() {
        return this.queueTransferService;
    }
    
    public Codec getCodec(final Codec codec) {
        if (codec == null) {
            return this.cfg.getCodec();
        }
        return codec;
    }
    
    public Map<String, AdderEntry> getAddersUsage() {
        return this.addersUsage;
    }
    
    public Map<String, AtomicInteger> getAddersCounter() {
        return this.addersCounter;
    }
    
    public MapResolver getLiveObjectMapResolver() {
        return this.mapResolver;
    }
    
    public void register(final LockRenewalScheduler renewalScheduler) {
        this.renewalScheduler = renewalScheduler;
    }
    
    public LockRenewalScheduler getRenewalScheduler() {
        return this.renewalScheduler;
    }
    
    static {
        DUMMY_TIMEOUT = (Timeout)new Timeout() {
            public Timer timer() {
                return null;
            }
            
            public TimerTask task() {
                return null;
            }
            
            public boolean isExpired() {
                return false;
            }
            
            public boolean isCancelled() {
                return false;
            }
            
            public boolean cancel() {
                return true;
            }
        };
        SCRIPT_SHA_CACHE = new ConcurrentHashMap<InetSocketAddress, Set<String>>();
        SHA_CACHE = new LRUCacheMap<String, String>(500, 0L, 0L);
        (RESP3MAPPING = new HashMap<RedisCommand<?>, RedisCommand<?>>()).put(RedisCommands.XREADGROUP_BLOCKING, RedisCommands.XREADGROUP_BLOCKING_V2);
        ServiceManager.RESP3MAPPING.put(RedisCommands.XREADGROUP, RedisCommands.XREADGROUP_V2);
        ServiceManager.RESP3MAPPING.put(RedisCommands.XREADGROUP_BLOCKING_SINGLE, RedisCommands.XREADGROUP_BLOCKING_SINGLE_V2);
        ServiceManager.RESP3MAPPING.put(RedisCommands.XREADGROUP_SINGLE, RedisCommands.XREADGROUP_SINGLE_V2);
        ServiceManager.RESP3MAPPING.put(RedisCommands.XREAD_BLOCKING_SINGLE, RedisCommands.XREAD_BLOCKING_SINGLE_V2);
        ServiceManager.RESP3MAPPING.put(RedisCommands.XREAD_SINGLE, RedisCommands.XREAD_SINGLE_V2);
        ServiceManager.RESP3MAPPING.put(RedisCommands.XREAD_BLOCKING, RedisCommands.XREAD_BLOCKING_V2);
        ServiceManager.RESP3MAPPING.put(RedisCommands.XREAD, RedisCommands.XREAD_V2);
        ServiceManager.RESP3MAPPING.put(RedisCommands.HRANDFIELD, RedisCommands.HRANDFIELD_V2);
        DUMMY_LOCK = (RLock)Proxy.newProxyInstance(ServiceManager.class.getClassLoader(), new Class[] { RLock.class }, new InvocationHandler() {
            @Override
            public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
                if (method.getName().endsWith("lockAsync")) {
                    return new CompletableFutureWrapper((Object)null);
                }
                return null;
            }
        });
    }
}
