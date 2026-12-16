// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.pubsub;

import java.util.HashMap;
import java.util.LinkedList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisTimeoutException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubStatusMessage;
import io.netty.util.Timeout;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.BaseRedisPubSubListener;
import java.util.concurrent.atomic.AtomicBoolean;
import io.netty.channel.ChannelFuture;
import io.netty.util.concurrent.GenericFutureListener;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.AsyncSemaphore;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.PubSubPatternMessageListener;
import ru.elementcraft.commons.__libraries__.org.redisson.PubSubMessageListener;
import java.util.EventListener;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubType;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.MasterSlaveEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ServiceManager;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisPubSubListener;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.org.redisson.client.SubscribeListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.ChannelName;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisPubSubConnection;
import java.util.concurrent.atomic.AtomicInteger;

public class PubSubConnectionEntry
{
    private final AtomicInteger subscribedChannelsAmount;
    private final RedisPubSubConnection conn;
    private final Map<ChannelName, SubscribeListener> subscribeChannelListeners;
    private final Map<ChannelName, Queue<RedisPubSubListener<?>>> channelListeners;
    private static final Queue<RedisPubSubListener<?>> EMPTY_QUEUE;
    private final ServiceManager serviceManager;
    private final PublishSubscribeService subscribeService;
    private final MasterSlaveEntry entry;
    private static final Map<PubSubType, PubSubType> SUBSCRIBE2UNSUBSCRIBE;
    
    public PubSubConnectionEntry(final RedisPubSubConnection conn, final ConnectionManager connectionManager, final MasterSlaveEntry entry) {
        this.subscribeChannelListeners = new ConcurrentHashMap<ChannelName, SubscribeListener>();
        this.channelListeners = new ConcurrentHashMap<ChannelName, Queue<RedisPubSubListener<?>>>();
        this.conn = conn;
        this.entry = entry;
        this.serviceManager = connectionManager.getServiceManager();
        this.subscribeService = connectionManager.getSubscribeService();
        this.subscribedChannelsAmount = new AtomicInteger(this.serviceManager.getConfig().getSubscriptionsPerConnection());
    }
    
    public MasterSlaveEntry getEntry() {
        return this.entry;
    }
    
    public int countListeners(final ChannelName channelName) {
        return this.channelListeners.getOrDefault(channelName, PubSubConnectionEntry.EMPTY_QUEUE).size();
    }
    
    public boolean hasListeners(final ChannelName channelName) {
        return this.channelListeners.containsKey(channelName);
    }
    
    public Queue<RedisPubSubListener<?>> getListeners(final ChannelName channelName) {
        return this.channelListeners.getOrDefault(channelName, PubSubConnectionEntry.EMPTY_QUEUE);
    }
    
    public void addListener(final ChannelName channelName, final RedisPubSubListener<?> listener) {
        if (listener == null) {
            return;
        }
        this.channelListeners.compute(channelName, (k, queue) -> {
            if (queue == null) {
                queue = new ConcurrentLinkedQueue();
            }
            queue.add(listener);
            this.conn.addListener(listener);
            return queue;
        });
    }
    
    public boolean removeListener(final ChannelName channelName, final EventListener msgListener) {
        final Queue<RedisPubSubListener<?>> listeners = this.channelListeners.get(channelName);
        for (final RedisPubSubListener<?> listener : listeners) {
            if (listener instanceof PubSubMessageListener && ((PubSubMessageListener)listener).getListener() == msgListener) {
                this.removeListener(channelName, listener);
                return true;
            }
            if (listener instanceof PubSubPatternMessageListener && ((PubSubPatternMessageListener)listener).getListener() == msgListener) {
                this.removeListener(channelName, listener);
                return true;
            }
        }
        return false;
    }
    
    public boolean removeListener(final ChannelName channelName, final int listenerId) {
        final Queue<RedisPubSubListener<?>> listeners = this.channelListeners.getOrDefault(channelName, PubSubConnectionEntry.EMPTY_QUEUE);
        for (final RedisPubSubListener<?> listener : listeners) {
            if (this.hasId(listener, listenerId)) {
                this.removeListener(channelName, listener);
                return true;
            }
        }
        return false;
    }
    
    private boolean hasId(final RedisPubSubListener<?> listener, final int listenerId) {
        return System.identityHashCode(listener) == listenerId;
    }
    
    public void removeListener(final ChannelName channelName, final RedisPubSubListener<?> listener) {
        this.channelListeners.computeIfPresent(channelName, (k, queue) -> {
            if (queue.remove(listener) && queue.isEmpty()) {
                return null;
            }
            else {
                return (Queue<RedisPubSubListener<?>>)(Queue<RedisPubSubListener<?>>)queue;
            }
        });
        this.conn.removeListener(listener);
    }
    
    public int tryAcquire() {
        while (true) {
            final int value = this.subscribedChannelsAmount.get();
            if (value == 0) {
                return -1;
            }
            if (this.subscribedChannelsAmount.compareAndSet(value, value - 1)) {
                return value - 1;
            }
        }
    }
    
    public int release() {
        return this.subscribedChannelsAmount.incrementAndGet();
    }
    
    public boolean isFree() {
        return this.subscribedChannelsAmount.get() == this.serviceManager.getConfig().getSubscriptionsPerConnection();
    }
    
    public void subscribe(final Codec codec, final ChannelName channelName, final CompletableFuture<PubSubConnectionEntry> pm, final PubSubType type, final AsyncSemaphore lock, final RedisPubSubListener<?>[] listeners) {
        final CompletableFuture<PubSubConnectionEntry> pp = new CompletableFuture<PubSubConnectionEntry>();
        pp.whenComplete((r, e) -> {
            if (e != null) {
                final PubSubType unsubscribeType = PubSubConnectionEntry.SUBSCRIBE2UNSUBSCRIBE.get(type);
                final CompletableFuture<Codec> f = this.subscribeService.unsubscribe(channelName, this, unsubscribeType);
                f.whenComplete((rr, ee) -> pm.completeExceptionally(e));
                return;
            }
            else {
                pm.complete(r);
                return;
            }
        });
        final CompletableFuture<Void> subscribeFuture = this.addListeners(channelName, pp, type, lock, listeners);
        final CompletableFuture<Void> promise = new CompletableFuture<Void>();
        promise.whenComplete((r, ex) -> {
            if (ex != null) {
                subscribeFuture.completeExceptionally(ex);
            }
            return;
        });
        ChannelFuture future;
        if (PubSubType.SUBSCRIBE == type) {
            future = this.conn.subscribe(promise, codec, channelName);
        }
        else if (PubSubType.SSUBSCRIBE == type) {
            future = this.conn.ssubscribe(promise, codec, channelName);
        }
        else {
            future = this.conn.psubscribe(promise, codec, channelName);
        }
        future.addListener((GenericFutureListener)(future1 -> {
            if (!future1.isSuccess()) {
                subscribeFuture.completeExceptionally(future1.cause());
                return;
            }
            this.serviceManager.newTimeout(t -> subscribeFuture.completeExceptionally(new RedisTimeoutException("Subscription response timeout after " + this.serviceManager.getConfig().getTimeout() + "ms. Check network and/or increase 'timeout' parameter.")), this.serviceManager.getConfig().getTimeout(), TimeUnit.MILLISECONDS);
        }));
    }
    
    private SubscribeListener getSubscribeFuture(final ChannelName channel, final PubSubType type) {
        return this.subscribeChannelListeners.computeIfAbsent(channel, k -> {
            final SubscribeListener listener = new SubscribeListener(channel, type);
            this.conn.addListener(listener);
            return listener;
        });
    }
    
    public void unsubscribe(final PubSubType commandType, final ChannelName channel, final RedisPubSubListener<?> listener) {
        final AtomicBoolean executed = new AtomicBoolean();
        this.conn.addListener(new BaseRedisPubSubListener() {
            @Override
            public void onStatus(final PubSubType type, final CharSequence ch) {
                if (type == commandType && channel.equals(ch)) {
                    executed.set(true);
                    PubSubConnectionEntry.this.conn.removeListener(this);
                    PubSubConnectionEntry.this.removeListeners(channel);
                    if (listener != null) {
                        listener.onStatus(type, ch);
                    }
                }
            }
        });
        final ChannelFuture future = this.conn.unsubscribe(commandType, channel);
        future.addListener((GenericFutureListener)(f -> {
            if (!f.isSuccess()) {
                return;
            }
            this.serviceManager.newTimeout(timeout -> {
                if (executed.get()) {
                    return;
                }
                this.conn.onMessage(new PubSubStatusMessage(commandType, channel));
            }, this.serviceManager.getConfig().getTimeout(), TimeUnit.MILLISECONDS);
        }));
    }
    
    private void removeListeners(final ChannelName channel) {
        this.conn.removeDisconnectListener(channel);
        final SubscribeListener s = this.subscribeChannelListeners.remove(channel);
        this.conn.removeListener(s);
        final Queue<RedisPubSubListener<?>> queue = this.channelListeners.remove(channel);
        if (queue == null) {
            return;
        }
        for (final RedisPubSubListener<?> listener : queue) {
            this.conn.removeListener(listener);
        }
    }
    
    public RedisPubSubConnection getConnection() {
        return this.conn;
    }
    
    @Override
    public String toString() {
        return "PubSubConnectionEntry [subscribedChannelsAmount=" + this.subscribedChannelsAmount + ", conn=" + this.conn + "]";
    }
    
    public CompletableFuture<Void> addListeners(final ChannelName channelName, final CompletableFuture<PubSubConnectionEntry> promise, final PubSubType type, final AsyncSemaphore lock, final RedisPubSubListener<?>... listeners) {
        for (final RedisPubSubListener<?> listener : listeners) {
            this.addListener(channelName, listener);
        }
        final SubscribeListener list = this.getSubscribeFuture(channelName, type);
        final CompletableFuture<Void> subscribeFuture = list.getSuccessFuture();
        subscribeFuture.whenComplete((res, e) -> {
            if (e != null) {
                promise.completeExceptionally(e);
                lock.release();
                return;
            }
            else {
                if (!promise.complete(this)) {
                    int j = 0;
                    for (int length2 = listeners.length; j < length2; ++j) {
                        final RedisPubSubListener<?> listener2 = listeners[j];
                        this.removeListener(channelName, listener2);
                    }
                    if (!this.hasListeners(channelName)) {
                        this.subscribeService.unsubscribeLocked(type, channelName, this).whenComplete((r, ex) -> lock.release());
                    }
                    else {
                        lock.release();
                    }
                }
                else {
                    lock.release();
                }
                return;
            }
        });
        return subscribeFuture;
    }
    
    static {
        EMPTY_QUEUE = new LinkedList<RedisPubSubListener<?>>();
        (SUBSCRIBE2UNSUBSCRIBE = new HashMap<PubSubType, PubSubType>()).put(PubSubType.SUBSCRIBE, PubSubType.UNSUBSCRIBE);
        PubSubConnectionEntry.SUBSCRIBE2UNSUBSCRIBE.put(PubSubType.SSUBSCRIBE, PubSubType.SUNSUBSCRIBE);
        PubSubConnectionEntry.SUBSCRIBE2UNSUBSCRIBE.put(PubSubType.PSUBSCRIBE, PubSubType.PUNSUBSCRIBE);
    }
}
