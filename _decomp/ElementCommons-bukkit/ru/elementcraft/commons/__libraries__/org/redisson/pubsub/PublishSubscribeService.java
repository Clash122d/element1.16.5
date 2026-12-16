// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.pubsub;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.Objects;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.config.ShardedSubscriptionMode;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import java.util.function.Consumer;
import java.util.EventListener;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.org.redisson.client.BaseRedisPubSubListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisTimeoutException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisNodeNotFoundException;
import io.netty.util.Timeout;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.StatusListener;
import ru.elementcraft.commons.__libraries__.org.redisson.PubSubStatusListener;
import ru.elementcraft.commons.__libraries__.org.redisson.config.ReadMode;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisPubSubConnection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.TrackingListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.FlushListener;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubType;
import ru.elementcraft.commons.__libraries__.org.redisson.PubSubPatternStatusListener;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisPubSubListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.Iterator;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ClientConnectionsEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.Tuple;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.MasterSlaveEntry;
import java.util.concurrent.ConcurrentMap;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.ChannelName;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.AsyncSemaphore;
import ru.elementcraft.commons.__libraries__.org.redisson.config.MasterSlaveServersConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import org.slf4j.Logger;

public class PublishSubscribeService
{
    private static final Logger log;
    private final ConnectionManager connectionManager;
    private final MasterSlaveServersConfig config;
    private final AsyncSemaphore[] locks;
    private final AsyncSemaphore freePubSubLock;
    private final Map<ChannelName, Collection<PubSubConnectionEntry>> name2entry;
    private final ConcurrentMap<PubSubKey, PubSubConnectionEntry> name2PubSubConnection;
    private final ConcurrentMap<MasterSlaveEntry, PubSubEntry> entry2PubSubConnection;
    private final Map<Tuple<ChannelName, ClientConnectionsEntry>, PubSubConnectionEntry> key2connection;
    private final SemaphorePubSub semaphorePubSub;
    private final CountDownLatchPubSub countDownLatchPubSub;
    private final LockPubSub lockPubSub;
    private final Set<PubSubConnectionEntry> trackedEntries;
    private boolean shardingSupported;
    private boolean patternSupported;
    private final Map<Integer, Collection<Integer>> flushListeners;
    
    public PublishSubscribeService(final ConnectionManager connectionManager) {
        this.locks = new AsyncSemaphore[50];
        this.freePubSubLock = new AsyncSemaphore(1);
        this.name2entry = new ConcurrentHashMap<ChannelName, Collection<PubSubConnectionEntry>>();
        this.name2PubSubConnection = new ConcurrentHashMap<PubSubKey, PubSubConnectionEntry>();
        this.entry2PubSubConnection = new ConcurrentHashMap<MasterSlaveEntry, PubSubEntry>();
        this.key2connection = new ConcurrentHashMap<Tuple<ChannelName, ClientConnectionsEntry>, PubSubConnectionEntry>();
        this.semaphorePubSub = new SemaphorePubSub(this);
        this.countDownLatchPubSub = new CountDownLatchPubSub(this);
        this.lockPubSub = new LockPubSub(this);
        this.trackedEntries = Collections.newSetFromMap(new ConcurrentHashMap<PubSubConnectionEntry, Boolean>());
        this.shardingSupported = false;
        this.patternSupported = true;
        this.flushListeners = new ConcurrentHashMap<Integer, Collection<Integer>>();
        this.connectionManager = connectionManager;
        this.config = connectionManager.getServiceManager().getConfig();
        for (int i = 0; i < this.locks.length; ++i) {
            this.locks[i] = new AsyncSemaphore(1);
        }
    }
    
    public LockPubSub getLockPubSub() {
        return this.lockPubSub;
    }
    
    public CountDownLatchPubSub getCountDownLatchPubSub() {
        return this.countDownLatchPubSub;
    }
    
    public SemaphorePubSub getSemaphorePubSub() {
        return this.semaphorePubSub;
    }
    
    public int countListeners(final ChannelName channelName) {
        final Collection<PubSubConnectionEntry> entries = this.name2entry.getOrDefault(channelName, (Collection<PubSubConnectionEntry>)Collections.emptySet());
        final Iterator<PubSubConnectionEntry> it = entries.iterator();
        if (it.hasNext()) {
            return it.next().countListeners(channelName);
        }
        return 0;
    }
    
    public boolean hasEntry(final ChannelName channelName) {
        return this.name2entry.containsKey(channelName);
    }
    
    public CompletableFuture<Collection<PubSubConnectionEntry>> psubscribe(final ChannelName channelName, final Codec codec, final RedisPubSubListener<?>... listeners) {
        if (this.isMultiEntity(channelName)) {
            final Collection<MasterSlaveEntry> entrySet = this.connectionManager.getEntrySet();
            final AtomicInteger statusCounter = new AtomicInteger(entrySet.size());
            final RedisPubSubListener[] ls = Arrays.stream(listeners).map(l -> {
                if (l instanceof PubSubPatternStatusListener) {
                    return new PubSubPatternStatusListener((PubSubPatternStatusListener)l) {
                        final /* synthetic */ AtomicInteger val$statusCounter;
                        
                        @Override
                        public void onStatus(final PubSubType type, final CharSequence channel) {
                            if (this.val$statusCounter.get() == 0 || this.val$statusCounter.decrementAndGet() == 0) {
                                super.onStatus(type, channel);
                            }
                        }
                    };
                }
                else {
                    return l;
                }
            }).toArray(RedisPubSubListener[]::new);
            final List<CompletableFuture<PubSubConnectionEntry>> futures = new ArrayList<CompletableFuture<PubSubConnectionEntry>>();
            for (final MasterSlaveEntry entry : entrySet) {
                final CompletableFuture<PubSubConnectionEntry> future = this.subscribe(PubSubType.PSUBSCRIBE, codec, channelName, entry, entry.getEntry(), (RedisPubSubListener<?>[])ls);
                futures.add(future);
            }
            final CompletableFuture<Void> future2 = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
            return future2.thenApply(r -> futures.stream().map(v -> v.getNow(null)).collect(Collectors.toList()));
        }
        final MasterSlaveEntry entry2 = this.getEntry(channelName);
        if (entry2 == null) {
            final int slot = this.connectionManager.calcSlot(channelName.getName());
            return this.connectionManager.getServiceManager().createNodeNotFoundFuture(channelName.toString(), slot);
        }
        final CompletableFuture<PubSubConnectionEntry> f = this.subscribe(PubSubType.PSUBSCRIBE, codec, channelName, entry2, null, listeners);
        return f.thenApply(res -> Collections.singletonList(res));
    }
    
    public boolean isMultiEntity(final ChannelName channelName) {
        return !this.connectionManager.getServiceManager().getCfg().isSingleConfig() && channelName.isKeyspace();
    }
    
    public CompletableFuture<PubSubConnectionEntry> subscribe(final MasterSlaveEntry entry, final ClientConnectionsEntry clientEntry, final Codec codec, final ChannelName channelName, final RedisPubSubListener<?>... listeners) {
        return this.subscribe(PubSubType.SUBSCRIBE, codec, channelName, entry, clientEntry, listeners);
    }
    
    public CompletableFuture<Integer> subscribe(final CommandAsyncExecutor commandExecutor, final FlushListener listener) {
        final int listenerId = System.identityHashCode(listener);
        final List<CompletableFuture<PubSubConnectionEntry>> ffs = new ArrayList<CompletableFuture<PubSubConnectionEntry>>();
        for (final MasterSlaveEntry entry : this.connectionManager.getEntrySet()) {
            final RedisPubSubListener<Object> entryListener = new RedisPubSubListener<Object>() {
                @Override
                public void onMessage(final CharSequence channel, final Object msg) {
                    if (msg == null && channel.equals(ChannelName.TRACKING.toString())) {
                        listener.onFlush(entry.getClient().getAddr());
                    }
                }
            };
            final int entryListenerId = System.identityHashCode(entryListener);
            final Collection<Integer> listeners = this.flushListeners.computeIfAbsent(Integer.valueOf(listenerId), k -> new HashSet());
            listeners.add(entryListenerId);
            final CompletableFuture<PubSubConnectionEntry> future = this.subscribe(PubSubType.SUBSCRIBE, StringCodec.INSTANCE, ChannelName.TRACKING, entry, entry.getEntry(), entryListener);
            ffs.add(future);
        }
        return this.registerClientTrackingListener(commandExecutor, ffs, listenerId, null);
    }
    
    public CompletableFuture<Integer> subscribe(final CommandAsyncExecutor commandExecutor, final TrackingListener listener) {
        final int listenerId = System.identityHashCode(listener);
        final List<CompletableFuture<PubSubConnectionEntry>> ffs = new ArrayList<CompletableFuture<PubSubConnectionEntry>>();
        for (final MasterSlaveEntry entry : this.connectionManager.getEntrySet()) {
            final RedisPubSubListener<Object> entryListener = new RedisPubSubListener<Object>() {
                @Override
                public void onMessage(final CharSequence channel, final Object msg) {
                    if (msg != null && channel.equals(ChannelName.TRACKING.toString())) {
                        listener.onChange((String)msg);
                    }
                }
            };
            final int entryListenerId = System.identityHashCode(entryListener);
            final Collection<Integer> listeners = this.flushListeners.computeIfAbsent(Integer.valueOf(listenerId), k -> new HashSet());
            listeners.add(entryListenerId);
            final CompletableFuture<PubSubConnectionEntry> future = this.subscribe(PubSubType.SUBSCRIBE, StringCodec.INSTANCE, ChannelName.TRACKING, entry, entry.getEntry(), entryListener);
            ffs.add(future);
        }
        return this.registerClientTrackingListener(commandExecutor, ffs, listenerId, null);
    }
    
    private CompletableFuture<Integer> registerClientTrackingListener(final CommandAsyncExecutor commandExecutor, final List<CompletableFuture<PubSubConnectionEntry>> ffs, final int listenerId, final String key) {
        final CompletableFuture<Void> future = CompletableFuture.allOf((CompletableFuture<?>[])ffs.toArray(new CompletableFuture[0]));
        return future.thenCompose(r -> {
            final List<PubSubConnectionEntry> ees = (List<PubSubConnectionEntry>)ffs.stream().map(v -> v.join()).filter(e -> !this.trackedEntries.contains(e)).collect(Collectors.toList());
            if (ees.isEmpty()) {
                return CompletableFuture.completedFuture(listenerId);
            }
            else {
                this.trackedEntries.addAll(ees);
                final List<CompletableFuture<Void>> futures = new ArrayList<CompletableFuture<Void>>();
                ees.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final PubSubConnectionEntry ee = iterator.next();
                    final RedisPubSubConnection c = ee.getConnection();
                    final RFuture<Long> idFuture = c.async(RedisCommands.CLIENT_ID, new Object[0]);
                    final CompletionStage<Void> f = idFuture.thenCompose(id -> {
                        if (key != null) {
                            return commandExecutor.readAsync(c.getRedisClient(), key, StringCodec.INSTANCE, RedisCommands.CLIENT_TRACKING, "ON", "REDIRECT", id);
                        }
                        else {
                            return commandExecutor.readAsync(c.getRedisClient(), StringCodec.INSTANCE, RedisCommands.CLIENT_TRACKING, "ON", "REDIRECT", id);
                        }
                    });
                    futures.add(f.toCompletableFuture());
                }
                final CompletableFuture<Void> f2 = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
                return f2.thenApply(r2 -> listenerId);
            }
        });
    }
    
    public CompletableFuture<Void> removeFlushListenerAsync(final int listenerId) {
        final Collection<Integer> ids = this.flushListeners.remove(listenerId);
        if (ids == null) {
            return CompletableFuture.completedFuture((Void)null);
        }
        final List<CompletableFuture<Void>> futures = new ArrayList<CompletableFuture<Void>>();
        for (final Integer id : ids) {
            final CompletableFuture<Void> f = this.removeListenerAsync(PubSubType.UNSUBSCRIBE, ChannelName.TRACKING, id);
            futures.add(f);
        }
        return CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
    }
    
    public CompletableFuture<Integer> subscribe(final String key, final Codec codec, final CommandAsyncExecutor commandExecutor, final TrackingListener listener) {
        final MasterSlaveEntry entry = this.connectionManager.getEntry(key);
        final RedisPubSubListener<Object> redisPubSubListener = new RedisPubSubListener<Object>() {
            @Override
            public void onMessage(final CharSequence channel, final Object msg) {
                if (channel.equals(ChannelName.TRACKING.toString()) && key.equals(msg)) {
                    listener.onChange((String)msg);
                }
            }
        };
        final int listenerId = System.identityHashCode(redisPubSubListener);
        Collection<ClientConnectionsEntry> entries = entry.getAllEntries();
        if (this.config.getReadMode() != ReadMode.MASTER_SLAVE) {
            entries = entry.getAllEntries().stream().filter(e -> !e.isFreezed()).collect((Collector<? super ClientConnectionsEntry, ?, Collection<ClientConnectionsEntry>>)Collectors.toList());
        }
        final List<CompletableFuture<PubSubConnectionEntry>> ffs = new ArrayList<CompletableFuture<PubSubConnectionEntry>>();
        for (final ClientConnectionsEntry ee : entries) {
            final CompletableFuture<PubSubConnectionEntry> future = this.subscribe(PubSubType.SUBSCRIBE, codec, ChannelName.TRACKING, entry, ee, redisPubSubListener);
            ffs.add(future);
        }
        return this.registerClientTrackingListener(commandExecutor, ffs, listenerId, key);
    }
    
    public CompletableFuture<List<PubSubConnectionEntry>> subscribe(final Codec codec, final ChannelName channelName, final RedisPubSubListener<?>... listeners) {
        if (this.isMultiEntity(channelName)) {
            final Collection<MasterSlaveEntry> entrySet = this.connectionManager.getEntrySet();
            final AtomicInteger statusCounter = new AtomicInteger(entrySet.size());
            final RedisPubSubListener[] ls = Arrays.stream(listeners).map(l -> {
                if (l instanceof PubSubStatusListener) {
                    return new PubSubStatusListener(((PubSubStatusListener)l).getListener(), ((PubSubStatusListener)l).getName()) {
                        final /* synthetic */ AtomicInteger val$statusCounter;
                        
                        @Override
                        public void onStatus(final PubSubType type, final CharSequence channel) {
                            if (this.val$statusCounter.get() == 0 || this.val$statusCounter.decrementAndGet() == 0) {
                                super.onStatus(type, channel);
                            }
                        }
                    };
                }
                else {
                    return l;
                }
            }).toArray(RedisPubSubListener[]::new);
            final List<CompletableFuture<PubSubConnectionEntry>> futures = new ArrayList<CompletableFuture<PubSubConnectionEntry>>();
            for (final MasterSlaveEntry entry : entrySet) {
                final CompletableFuture<PubSubConnectionEntry> future = this.subscribe(PubSubType.SUBSCRIBE, codec, channelName, entry, entry.getEntry(), (RedisPubSubListener<?>[])ls);
                futures.add(future);
            }
            final CompletableFuture<Void> future2 = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
            return future2.thenApply(r -> futures.stream().map(v -> v.getNow(null)).collect(Collectors.toList()));
        }
        final MasterSlaveEntry entry2 = this.getEntry(channelName);
        if (entry2 == null) {
            final int slot = this.connectionManager.calcSlot(channelName.getName());
            return this.connectionManager.getServiceManager().createNodeNotFoundFuture(channelName.toString(), slot);
        }
        final CompletableFuture<PubSubConnectionEntry> f = this.subscribe(PubSubType.SUBSCRIBE, codec, channelName, entry2, null, listeners);
        return f.thenApply(res -> Collections.singletonList(res));
    }
    
    public CompletableFuture<PubSubConnectionEntry> ssubscribe(final Codec codec, final ChannelName channelName, final RedisPubSubListener<?>... listeners) {
        final MasterSlaveEntry entry = this.getEntry(channelName);
        if (entry == null) {
            final int slot = this.connectionManager.calcSlot(channelName.getName());
            return this.connectionManager.getServiceManager().createNodeNotFoundFuture(channelName.toString(), slot);
        }
        return this.subscribe(PubSubType.SSUBSCRIBE, codec, channelName, entry, null, listeners);
    }
    
    private CompletableFuture<PubSubConnectionEntry> subscribe(final PubSubType type, final Codec codec, final ChannelName channelName, final MasterSlaveEntry entry, final ClientConnectionsEntry clientEntry, final RedisPubSubListener<?>... listeners) {
        final CompletableFuture<PubSubConnectionEntry> promise = new CompletableFuture<PubSubConnectionEntry>();
        final AsyncSemaphore lock = this.getSemaphore(channelName);
        final int timeout = this.config.getSubscriptionTimeout();
        final long start = System.nanoTime();
        final Timeout lockTimeout = this.connectionManager.getServiceManager().newTimeout(t -> promise.completeExceptionally(new RedisTimeoutException("Unable to acquire subscription lock after " + timeout + "ms. Try to increase 'subscriptionTimeout', 'subscriptionsPerConnection', 'subscriptionConnectionPoolSize' parameters.")), timeout, TimeUnit.MILLISECONDS);
        lock.acquire().thenAccept(r -> {
            if (!lockTimeout.cancel() || promise.isDone()) {
                lock.release();
                return;
            }
            else {
                final long newTimeout = timeout - TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
                this.subscribeNoTimeout(codec, channelName, entry, clientEntry, promise, type, lock, new AtomicInteger(), (RedisPubSubListener<?>[])listeners);
                this.timeout(promise, newTimeout);
                return;
            }
        });
        return promise;
    }
    
    CompletableFuture<PubSubConnectionEntry> subscribeNoTimeout(final Codec codec, final String channelName, final AsyncSemaphore semaphore, final RedisPubSubListener<?>... listeners) {
        final MasterSlaveEntry entry = this.getEntry(new ChannelName(channelName));
        if (entry == null) {
            final int slot = this.connectionManager.calcSlot(channelName);
            return this.connectionManager.getServiceManager().createNodeNotFoundFuture(channelName, slot);
        }
        PubSubType type;
        if (this.shardingSupported) {
            type = PubSubType.SSUBSCRIBE;
        }
        else {
            type = PubSubType.SUBSCRIBE;
        }
        final CompletableFuture<PubSubConnectionEntry> promise = new CompletableFuture<PubSubConnectionEntry>();
        this.subscribeNoTimeout(codec, new ChannelName(channelName), entry, null, promise, type, semaphore, new AtomicInteger(), listeners);
        return promise;
    }
    
    AsyncSemaphore getSemaphore(final ChannelName channelName) {
        return this.locks[Math.abs(channelName.hashCode() % this.locks.length)];
    }
    
    void timeout(final CompletableFuture<?> promise) {
        this.timeout(promise, this.config.getSubscriptionTimeout());
    }
    
    void timeout(final CompletableFuture<?> promise, final long timeout) {
        final Timeout task = this.connectionManager.getServiceManager().newTimeout(t -> promise.completeExceptionally(new RedisTimeoutException("Unable to acquire subscription lock after " + timeout + "ms. Try to increase 'subscriptionTimeout', 'subscriptionsPerConnection', 'subscriptionConnectionPoolSize' parameters.")), timeout, TimeUnit.MILLISECONDS);
        promise.whenComplete((r, e) -> task.cancel());
    }
    
    private void trySubscribe(final Codec codec, final ChannelName channelName, final CompletableFuture<PubSubConnectionEntry> promise, final PubSubType type, final AsyncSemaphore lock, final AtomicInteger attempts, final RedisPubSubListener<?>... listeners) {
        if (attempts.get() == this.config.getRetryAttempts()) {
            lock.release();
            final MasterSlaveEntry entry = this.getEntry(channelName);
            if (entry == null) {
                final RedisNodeNotFoundException ex = new RedisNodeNotFoundException("Node for name: " + (Object)channelName + " hasn't been discovered yet. Check cluster slots coverage using CLUSTER NODES command. Increase value of retryAttempts and/or retryInterval settings.");
                promise.completeExceptionally(ex);
                return;
            }
            promise.completeExceptionally(new RedisTimeoutException("Unable to acquire connection for subscription after " + attempts.get() + " attempts. Increase 'subscriptionsPerConnection' and/or 'subscriptionConnectionPoolSize' parameters."));
        }
        else {
            attempts.incrementAndGet();
            final MasterSlaveEntry entry = this.getEntry(channelName);
            if (entry == null) {
                this.connectionManager.getServiceManager().newTimeout(tt -> this.trySubscribe(codec, channelName, promise, type, lock, attempts, (RedisPubSubListener<?>[])listeners), this.config.getRetryInterval(), TimeUnit.MILLISECONDS);
                return;
            }
            this.subscribeNoTimeout(codec, channelName, entry, null, promise, type, lock, attempts, listeners);
        }
    }
    
    private void subscribeNoTimeout(final Codec codec, final ChannelName channelName, final MasterSlaveEntry entry, final ClientConnectionsEntry clientEntry, final CompletableFuture<PubSubConnectionEntry> promise, final PubSubType type, final AsyncSemaphore lock, final AtomicInteger attempts, final RedisPubSubListener<?>... listeners) {
        PubSubConnectionEntry connEntry;
        if (clientEntry != null) {
            connEntry = this.key2connection.get(new Tuple(channelName, clientEntry));
        }
        else {
            connEntry = this.name2PubSubConnection.get(new PubSubKey(channelName, entry));
        }
        if (connEntry != null) {
            if (clientEntry != null && channelName.isTracking()) {
                clientEntry.getTrackedConnectionsHolder().incUsage();
            }
            connEntry.addListeners(channelName, promise, type, lock, listeners);
            return;
        }
        this.freePubSubLock.acquire().thenAccept(c -> {
            if (promise.isDone()) {
                lock.release();
                this.freePubSubLock.release();
            }
            else {
                final PubSubEntry freePubSubConnections = this.entry2PubSubConnection.getOrDefault(entry, new PubSubEntry());
                PubSubConnectionEntry freeEntry = freePubSubConnections.getEntries().peek();
                if (freeEntry != null && clientEntry != null && !clientEntry.getClient().equals(freeEntry.getConnection().getRedisClient())) {
                    freeEntry = null;
                }
                if (freeEntry == null) {
                    this.freePubSubLock.release();
                    this.connect(codec, channelName, entry, clientEntry, promise, type, lock, attempts, (RedisPubSubListener<?>[])listeners);
                }
                else {
                    final int remainFreeAmount = freeEntry.tryAcquire();
                    if (remainFreeAmount == -1) {
                        throw new IllegalStateException();
                    }
                    else {
                        PubSubConnectionEntry oldEntry = null;
                        if (clientEntry != null) {
                            final Tuple<ChannelName, ClientConnectionsEntry> key = new Tuple<ChannelName, ClientConnectionsEntry>(channelName, clientEntry);
                            oldEntry = this.key2connection.putIfAbsent(key, freeEntry);
                            if (channelName.isTracking()) {
                                clientEntry.getTrackedConnectionsHolder().incUsage();
                            }
                        }
                        final PubSubKey key2 = new PubSubKey(channelName, entry);
                        final PubSubConnectionEntry oe = this.name2PubSubConnection.putIfAbsent(key2, freeEntry);
                        if (clientEntry == null) {
                            oldEntry = oe;
                        }
                        if (oldEntry != null) {
                            freeEntry.release();
                            this.freePubSubLock.release();
                            oldEntry.addListeners(channelName, promise, type, lock, (RedisPubSubListener<?>[])listeners);
                        }
                        else {
                            final Collection<PubSubConnectionEntry> coll = this.name2entry.computeIfAbsent(channelName, k -> Collections.newSetFromMap(new ConcurrentHashMap<Object, Boolean>()));
                            coll.add(freeEntry);
                            if (remainFreeAmount == 0) {
                                freePubSubConnections.getEntries().poll();
                            }
                            this.freePubSubLock.release();
                            freeEntry.subscribe(codec, channelName, promise, type, lock, listeners);
                        }
                    }
                }
            }
        });
    }
    
    private MasterSlaveEntry getEntry(final ChannelName channelName) {
        final int slot = this.connectionManager.calcSlot(channelName.getName());
        return this.connectionManager.getWriteEntry(slot);
    }
    
    private void connect(final Codec codec, final ChannelName channelName, final MasterSlaveEntry msEntry, final ClientConnectionsEntry clientEntry, final CompletableFuture<PubSubConnectionEntry> promise, final PubSubType type, final AsyncSemaphore lock, final AtomicInteger attempts, final RedisPubSubListener<?>... listeners) {
        final CompletableFuture<RedisPubSubConnection> connFuture = msEntry.nextPubSubConnection(clientEntry);
        this.connectionManager.getServiceManager().newTimeout(t -> {
            if (!connFuture.cancel(false) && !connFuture.isCompletedExceptionally()) {
                return;
            }
            this.trySubscribe(codec, channelName, promise, type, lock, attempts, (RedisPubSubListener<?>[])listeners);
        }, this.config.getRetryInterval(), TimeUnit.MILLISECONDS);
        promise.whenComplete((res, e) -> {
            if (e != null) {
                connFuture.completeExceptionally(e);
            }
            return;
        });
        connFuture.thenAccept(conn -> this.freePubSubLock.acquire().thenAccept(c -> {
            final PubSubConnectionEntry entry = new PubSubConnectionEntry(conn, this.connectionManager, msEntry);
            final int remainFreeAmount = entry.tryAcquire();
            PubSubConnectionEntry oldEntry = null;
            if (clientEntry != null) {
                final Tuple<ChannelName, ClientConnectionsEntry> key = new Tuple<ChannelName, ClientConnectionsEntry>(channelName, clientEntry);
                oldEntry = this.key2connection.putIfAbsent(key, entry);
                if (channelName.isTracking()) {
                    clientEntry.getTrackedConnectionsHolder().incUsage();
                }
            }
            final PubSubKey key2 = new PubSubKey(channelName, msEntry);
            final PubSubConnectionEntry oe = this.name2PubSubConnection.putIfAbsent(key2, entry);
            if (clientEntry == null) {
                oldEntry = oe;
            }
            if (oldEntry != null) {
                msEntry.returnPubSubConnection(entry.getConnection());
                this.freePubSubLock.release();
                oldEntry.addListeners(channelName, promise, type, lock, (RedisPubSubListener<?>[])listeners);
            }
            else {
                final Collection<PubSubConnectionEntry> coll = this.name2entry.computeIfAbsent(channelName, k -> Collections.newSetFromMap(new ConcurrentHashMap<Object, Boolean>()));
                coll.add(entry);
                if (remainFreeAmount > 0) {
                    final PubSubEntry psEntry = this.entry2PubSubConnection.computeIfAbsent(msEntry, e -> new PubSubEntry());
                    psEntry.getEntries().add(entry);
                }
                this.freePubSubLock.release();
                entry.subscribe(codec, channelName, promise, type, lock, listeners);
            }
        }));
    }
    
    CompletableFuture<Void> unsubscribeLocked(final ChannelName channelName) {
        final Collection<PubSubConnectionEntry> coll = this.name2entry.get(channelName);
        if (coll == null || coll.isEmpty()) {
            final RedisException ex = new RedisException("Channel: " + (Object)channelName + " is not registered");
            final CompletableFuture<Void> promise = new CompletableFuture<Void>();
            promise.completeExceptionally(ex);
            return promise;
        }
        PubSubType topicType = PubSubType.UNSUBSCRIBE;
        if (this.shardingSupported) {
            topicType = PubSubType.SUNSUBSCRIBE;
        }
        return this.unsubscribeLocked(topicType, channelName, coll.iterator().next());
    }
    
    CompletableFuture<Void> unsubscribeLocked(final PubSubType topicType, final ChannelName channelName, final PubSubConnectionEntry ce) {
        this.remove(channelName, ce);
        if (this.connectionManager.getServiceManager().isShuttingDown()) {
            return CompletableFuture.completedFuture((Void)null);
        }
        final CompletableFuture<Void> result = new CompletableFuture<Void>();
        final BaseRedisPubSubListener listener = new BaseRedisPubSubListener() {
            @Override
            public void onStatus(final PubSubType type, final CharSequence channel) {
                if (type == topicType && channel.equals(channelName)) {
                    PublishSubscribeService.this.freePubSubLock.acquire().thenAccept(c -> {
                        final Object val$ce = ce;
                        final Object val$result = result;
                        try {
                            PublishSubscribeService.this.release(ce);
                        }
                        catch (final Exception e) {
                            result.completeExceptionally(e);
                        }
                        finally {
                            PublishSubscribeService.this.freePubSubLock.release();
                        }
                        result.complete(null);
                    });
                }
            }
        };
        ce.unsubscribe(topicType, channelName, listener);
        return result;
    }
    
    private void remove(final ChannelName channelName, final PubSubConnectionEntry entry) {
        this.name2PubSubConnection.remove(new PubSubKey(channelName, entry.getEntry()));
        final ClientConnectionsEntry e = entry.getEntry().getEntry(entry.getConnection().getRedisClient());
        if (e != null) {
            final Tuple<ChannelName, ClientConnectionsEntry> key = new Tuple<ChannelName, ClientConnectionsEntry>(channelName, e);
            this.key2connection.remove(key);
            if (e.getTrackedConnectionsHolder().decUsage() == 0) {
                e.getTrackedConnectionsHolder().reset();
                this.trackedEntries.remove(entry);
            }
        }
        this.name2entry.computeIfPresent(channelName, (name, entries) -> {
            entries.remove(entry);
            if (entries.isEmpty()) {
                return null;
            }
            else {
                return (Collection<PubSubConnectionEntry>)(Collection<PubSubConnectionEntry>)entries;
            }
        });
    }
    
    private void release(final PubSubConnectionEntry entry) {
        entry.release();
        if (entry.isFree()) {
            final PubSubEntry ee = this.entry2PubSubConnection.get(entry.getEntry());
            if (ee != null) {
                ee.getEntries().remove(entry);
            }
            entry.getEntry().returnPubSubConnection(entry.getConnection());
            return;
        }
        final PubSubEntry ee = this.entry2PubSubConnection.computeIfAbsent(entry.getEntry(), e -> new PubSubEntry());
        if (!ee.getEntries().contains(entry)) {
            ee.getEntries().add(entry);
        }
    }
    
    public void remove(final MasterSlaveEntry entry) {
        this.entry2PubSubConnection.remove(entry);
        this.name2entry.values().removeIf(v -> {
            v.removeIf(e -> e.getEntry().equals(entry));
            return v.isEmpty();
        });
    }
    
    public CompletableFuture<Codec> unsubscribe(final ChannelName channelName, final PubSubType topicType) {
        final Collection<PubSubConnectionEntry> coll = this.name2entry.get(channelName);
        if (coll == null || coll.isEmpty()) {
            final RedisException ex = new RedisException("Channel: " + (Object)channelName + " is not registered");
            final CompletableFuture<Codec> promise = new CompletableFuture<Codec>();
            promise.completeExceptionally(ex);
            return promise;
        }
        return this.unsubscribe(channelName, coll.iterator().next(), topicType);
    }
    
    CompletableFuture<Codec> unsubscribe(final ChannelName channelName, final PubSubConnectionEntry entry, final PubSubType topicType) {
        if (this.connectionManager.getServiceManager().isShuttingDown()) {
            return CompletableFuture.completedFuture((Codec)null);
        }
        final AsyncSemaphore lock = this.getSemaphore(channelName);
        final CompletableFuture<Void> f = lock.acquire();
        return f.thenCompose(v -> {
            Codec entryCodec;
            if (topicType == PubSubType.PUNSUBSCRIBE) {
                entryCodec = entry.getConnection().getPatternChannels().get(channelName);
            }
            else if (topicType == PubSubType.SUNSUBSCRIBE) {
                entryCodec = entry.getConnection().getShardedChannels().get(channelName);
            }
            else {
                entryCodec = entry.getConnection().getChannels().get(channelName);
            }
            final CompletableFuture<Void> result = this.unsubscribeLocked(topicType, channelName, entry);
            return result.thenApply(r -> {
                lock.release();
                return entryCodec;
            });
        });
    }
    
    public void reattachPubSub(final int slot) {
        this.name2PubSubConnection.entrySet().stream().filter(e -> this.connectionManager.calcSlot(e.getKey().getChannelName().getName()) == slot).forEach(entry -> {
            final PubSubConnectionEntry pubSubEntry = entry.getValue();
            final Codec codec = pubSubEntry.getConnection().getChannels().get(entry.getKey().getChannelName());
            if (codec != null) {
                final Queue<RedisPubSubListener<?>> listeners = pubSubEntry.getListeners(entry.getKey().getChannelName());
                this.unsubscribe(entry.getKey().getChannelName(), pubSubEntry, PubSubType.UNSUBSCRIBE);
                this.subscribe(codec, entry.getKey().getChannelName(), (RedisPubSubListener<?>[])listeners.toArray((Object[])new RedisPubSubListener[0]));
            }
            final Codec scodec = pubSubEntry.getConnection().getShardedChannels().get(entry.getKey().getChannelName());
            if (scodec != null) {
                final Queue<RedisPubSubListener<?>> listeners2 = pubSubEntry.getListeners(entry.getKey().getChannelName());
                this.unsubscribe(entry.getKey().getChannelName(), pubSubEntry, PubSubType.SUNSUBSCRIBE);
                this.ssubscribe(codec, entry.getKey().getChannelName(), (RedisPubSubListener<?>[])listeners2.toArray((Object[])new RedisPubSubListener[0]));
            }
            final Codec patternCodec = pubSubEntry.getConnection().getPatternChannels().get(entry.getKey().getChannelName());
            if (patternCodec != null) {
                final Queue<RedisPubSubListener<?>> listeners3 = pubSubEntry.getListeners(entry.getKey().getChannelName());
                this.unsubscribe(entry.getKey().getChannelName(), pubSubEntry, PubSubType.PUNSUBSCRIBE);
                this.psubscribe(entry.getKey().getChannelName(), patternCodec, (RedisPubSubListener<?>[])listeners3.toArray((Object[])new RedisPubSubListener[0]));
            }
        });
    }
    
    public void reattachPubSub(final RedisPubSubConnection redisPubSubConnection) {
        final MasterSlaveEntry en = this.connectionManager.getEntry(redisPubSubConnection.getRedisClient());
        if (en == null) {
            return;
        }
        this.reattachPubSubListeners(redisPubSubConnection.getChannels().keySet(), en, PubSubType.UNSUBSCRIBE);
        this.reattachPubSubListeners(redisPubSubConnection.getShardedChannels().keySet(), en, PubSubType.SUNSUBSCRIBE);
        this.reattachPubSubListeners(redisPubSubConnection.getPatternChannels().keySet(), en, PubSubType.PUNSUBSCRIBE);
    }
    
    private void reattachPubSubListeners(final Set<ChannelName> channels, final MasterSlaveEntry en, final PubSubType topicType) {
        for (final ChannelName channelName : channels) {
            final PubSubConnectionEntry entry = this.name2PubSubConnection.get(new PubSubKey(channelName, en));
            if (entry == null) {
                continue;
            }
            final Collection<RedisPubSubListener<?>> listeners = entry.getListeners(channelName);
            final CompletableFuture<Codec> subscribeCodecFuture = this.unsubscribe(channelName, entry, topicType);
            if (listeners.isEmpty()) {
                continue;
            }
            subscribeCodecFuture.whenComplete((subscribeCodec, e) -> {
                if (e != null) {
                    PublishSubscribeService.log.error(e.getMessage(), e);
                }
                else if (subscribeCodec != null) {
                    if (topicType == PubSubType.PUNSUBSCRIBE) {
                        this.psubscribe(en, channelName, listeners, subscribeCodec);
                    }
                    else if (topicType == PubSubType.SUNSUBSCRIBE) {
                        this.ssubscribe(channelName, listeners, subscribeCodec);
                    }
                    else {
                        this.subscribe(channelName, listeners, subscribeCodec);
                    }
                }
            });
        }
    }
    
    private void subscribe(final ChannelName channelName, final Collection<RedisPubSubListener<?>> listeners, final Codec subscribeCodec) {
        if (this.connectionManager.getServiceManager().isShuttingDown()) {
            PublishSubscribeService.log.warn("listeners of '{}' channel haven't been resubscribed due to Redisson shutdown process", (Object)channelName);
            return;
        }
        MasterSlaveEntry entry = this.getEntry(channelName);
        if (this.isMultiEntity(channelName)) {
            entry = this.connectionManager.getEntrySet().stream().filter(e -> !this.name2PubSubConnection.containsKey(new PubSubKey(channelName, e))).findFirst().orElse(null);
        }
        CompletableFuture<PubSubConnectionEntry> subscribeFuture;
        if (entry != null) {
            subscribeFuture = this.subscribe(PubSubType.SUBSCRIBE, subscribeCodec, channelName, entry, null, (RedisPubSubListener<?>[])listeners.toArray(new RedisPubSubListener[0]));
        }
        else {
            subscribeFuture = this.subscribe(subscribeCodec, channelName, (RedisPubSubListener<?>[])listeners.toArray(new RedisPubSubListener[0])).thenApply(r -> r.iterator().next());
        }
        subscribeFuture.whenComplete((res, e) -> {
            if (e != null) {
                this.connectionManager.getServiceManager().newTimeout(task -> this.subscribe(channelName, listeners, subscribeCodec), 1L, TimeUnit.SECONDS);
            }
            else {
                PublishSubscribeService.log.info("listeners of '{}' channel have been resubscribed to '{}'", (Object)channelName, (Object)res);
            }
        });
    }
    
    private void ssubscribe(final ChannelName channelName, final Collection<RedisPubSubListener<?>> listeners, final Codec subscribeCodec) {
        if (this.connectionManager.getServiceManager().isShuttingDown()) {
            PublishSubscribeService.log.warn("listeners of '{}' channel haven't been resubscribed due to Redisson shutdown process", (Object)channelName);
            return;
        }
        final CompletableFuture<PubSubConnectionEntry> subscribeFuture = this.ssubscribe(subscribeCodec, channelName, (RedisPubSubListener<?>[])listeners.toArray(new RedisPubSubListener[0]));
        subscribeFuture.whenComplete((res, e) -> {
            if (e != null) {
                this.connectionManager.getServiceManager().newTimeout(task -> this.ssubscribe(channelName, listeners, subscribeCodec), 1L, TimeUnit.SECONDS);
            }
            else {
                PublishSubscribeService.log.info("listeners of '{}' sharded-channel have been resubscribed to '{}'", (Object)channelName, (Object)res);
            }
        });
    }
    
    private void psubscribe(final MasterSlaveEntry oldEntry, final ChannelName channelName, final Collection<RedisPubSubListener<?>> listeners, final Codec subscribeCodec) {
        if (this.connectionManager.getServiceManager().isShuttingDown()) {
            PublishSubscribeService.log.warn("listeners of '{}' channel-pattern haven't been resubscribed due to Redisson shutdown process", (Object)channelName);
            return;
        }
        MasterSlaveEntry entry = this.getEntry(channelName);
        if (this.isMultiEntity(channelName)) {
            entry = this.connectionManager.getEntrySet().stream().filter(e -> !this.name2PubSubConnection.containsKey(new PubSubKey(channelName, e)) && e != oldEntry).findFirst().orElse(null);
        }
        if (entry == null) {
            this.connectionManager.getServiceManager().newTimeout(task -> this.psubscribe(oldEntry, channelName, listeners, subscribeCodec), 1L, TimeUnit.SECONDS);
            return;
        }
        final CompletableFuture<PubSubConnectionEntry> subscribeFuture = this.subscribe(PubSubType.PSUBSCRIBE, subscribeCodec, channelName, entry, null, (RedisPubSubListener<?>[])listeners.toArray(new RedisPubSubListener[0]));
        subscribeFuture.whenComplete((res, e) -> {
            if (e != null) {
                this.connectionManager.getServiceManager().newTimeout(task -> this.psubscribe(oldEntry, channelName, listeners, subscribeCodec), 1L, TimeUnit.SECONDS);
            }
            else {
                PublishSubscribeService.log.info("listeners of '{}' channel-pattern have been resubscribed to '{}'", (Object)channelName, (Object)res);
            }
        });
    }
    
    public CompletableFuture<Void> removeListenerAsync(final PubSubType type, final ChannelName channelName, final EventListener listener) {
        return this.removeListenerAsync(type, channelName, entry -> entry.removeListener(channelName, listener));
    }
    
    public CompletableFuture<Void> removeListenerAsync(final PubSubType type, final ChannelName channelName, final Integer... listenerIds) {
        return this.removeListenerAsync(type, channelName, entry -> {
            int i = 0;
            for (int length = listenerIds.length; i < length; ++i) {
                final int id = listenerIds[i];
                entry.removeListener(channelName, id);
            }
        });
    }
    
    private CompletableFuture<Void> removeListenerAsync(final PubSubType type, final ChannelName channelName, final Consumer<PubSubConnectionEntry> consumer) {
        if (!this.name2entry.containsKey(channelName) || this.connectionManager.getServiceManager().isShuttingDown()) {
            return CompletableFuture.completedFuture((Void)null);
        }
        final AsyncSemaphore semaphore = this.getSemaphore(channelName);
        final CompletableFuture<Void> sf = semaphore.acquire();
        final int timeout = this.config.getSubscriptionTimeout();
        final Exception stackTrace = new Exception("Stack trace");
        final Timeout r = this.connectionManager.getServiceManager().newTimeout(t -> {
            final RedisTimeoutException ee = new RedisTimeoutException("Remove listeners operation timeout: (" + timeout + "ms) for " + (Object)channelName + " topic");
            ee.addSuppressed(stackTrace);
            sf.completeExceptionally(ee);
        }, timeout, TimeUnit.MILLISECONDS);
        return sf.thenCompose(res -> {
            r.cancel();
            final Collection<PubSubConnectionEntry> entries = this.name2entry.get(channelName);
            if (entries == null || entries.isEmpty() || this.connectionManager.getServiceManager().isShuttingDown()) {
                semaphore.release();
                return CompletableFuture.completedFuture((Object)null);
            }
            else {
                final List<CompletableFuture<?>> futures = new ArrayList<CompletableFuture<?>>(entries.size());
                entries.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final PubSubConnectionEntry entry = iterator.next();
                    consumer.accept(entry);
                    CompletableFuture<Void> f;
                    if (!entry.hasListeners(channelName)) {
                        f = this.unsubscribeLocked(type, channelName, entry).exceptionally(ex -> null);
                    }
                    else {
                        f = CompletableFuture.completedFuture((Void)null);
                    }
                    futures.add(f);
                }
                final CompletableFuture<Void> ff = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
                return (CompletableFuture<Object>)ff.whenComplete((v, e) -> semaphore.release());
            }
        });
    }
    
    public CompletableFuture<Void> removeAllListenersAsync(final PubSubType type, final ChannelName channelName) {
        if (!this.name2entry.containsKey(channelName)) {
            return CompletableFuture.completedFuture((Void)null);
        }
        final AsyncSemaphore semaphore = this.getSemaphore(channelName);
        final CompletableFuture<Void> sf = semaphore.acquire();
        final int timeout = this.config.getSubscriptionTimeout();
        this.connectionManager.getServiceManager().newTimeout(t -> sf.completeExceptionally(new RedisTimeoutException("Remove listeners operation timeout: (" + timeout + "ms) for " + (Object)channelName + " topic")), timeout, TimeUnit.MILLISECONDS);
        final CompletableFuture<Void> f = sf.thenCompose(r -> {
            final Collection<PubSubConnectionEntry> entries = this.name2entry.getOrDefault(channelName, (Collection<PubSubConnectionEntry>)Collections.emptySet());
            if (entries.isEmpty()) {
                semaphore.release();
                return CompletableFuture.completedFuture((Object)null);
            }
            else {
                final List<CompletableFuture<Void>> futures = new ArrayList<CompletableFuture<Void>>();
                entries.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final PubSubConnectionEntry entry = iterator.next();
                    if (entry.hasListeners(channelName)) {
                        final CompletableFuture<Void> ff = this.unsubscribeLocked(type, channelName, entry);
                        futures.add(ff);
                    }
                }
                if (!futures.isEmpty()) {
                    return (CompletableFuture<Object>)CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0])).whenComplete((res, e) -> semaphore.release());
                }
                else {
                    semaphore.release();
                    return CompletableFuture.completedFuture((Object)null);
                }
            }
        });
        return f;
    }
    
    public void checkPatternSupport(final RedisConnection connection) {
        try {
            connection.sync(RedisCommands.PUBSUB_NUMPAT, new Object[0]);
        }
        catch (final Exception e) {
            this.setPatternSupported(false);
        }
    }
    
    public void checkShardingSupport(final ShardedSubscriptionMode mode, final RedisConnection connection) {
        if (mode == ShardedSubscriptionMode.AUTO) {
            try {
                connection.sync(RedisCommands.PUBSUB_SHARDNUMSUB, new Object[0]);
                this.setShardingSupported(true);
            }
            catch (final Exception ex) {}
        }
        else if (mode == ShardedSubscriptionMode.ON) {
            this.setShardingSupported(true);
        }
    }
    
    public boolean isPatternSupported() {
        return this.patternSupported;
    }
    
    public void setPatternSupported(final boolean patternSupported) {
        this.patternSupported = patternSupported;
    }
    
    public void setShardingSupported(final boolean shardingSupported) {
        this.shardingSupported = shardingSupported;
    }
    
    public boolean isShardingSupported() {
        return this.shardingSupported;
    }
    
    public String getPublishCommand() {
        if (this.shardingSupported) {
            return RedisCommands.SPUBLISH.getName();
        }
        return RedisCommands.PUBLISH.getName();
    }
    
    @Override
    public String toString() {
        return "PublishSubscribeService [name2PubSubConnection=" + this.name2PubSubConnection + ", entry2PubSubConnection=" + this.entry2PubSubConnection + "]";
    }
    
    static {
        log = LoggerFactory.getLogger((Class)PublishSubscribeService.class);
    }
    
    public static class PubSubKey
    {
        private final ChannelName channelName;
        private final MasterSlaveEntry entry;
        
        public PubSubKey(final ChannelName channelName, final MasterSlaveEntry entry) {
            this.channelName = channelName;
            this.entry = entry;
        }
        
        public ChannelName getChannelName() {
            return this.channelName;
        }
        
        public MasterSlaveEntry getEntry() {
            return this.entry;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final PubSubKey key = (PubSubKey)o;
            return Objects.equals(this.channelName, key.channelName) && Objects.equals(this.entry, key.entry);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.channelName, this.entry);
        }
        
        @Override
        public String toString() {
            return "PubSubKey{channelName=" + (Object)this.channelName + ", entry=" + this.entry + '}';
        }
    }
    
    public static class PubSubEntry
    {
        Queue<PubSubConnectionEntry> entries;
        
        public PubSubEntry() {
            this.entries = new ConcurrentLinkedQueue<PubSubConnectionEntry>();
        }
        
        public Queue<PubSubConnectionEntry> getEntries() {
            return this.entries;
        }
    }
}
