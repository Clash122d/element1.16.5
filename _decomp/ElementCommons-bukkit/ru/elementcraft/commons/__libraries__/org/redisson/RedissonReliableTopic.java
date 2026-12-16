// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import org.slf4j.LoggerFactory;
import java.time.Instant;
import java.util.Date;
import java.util.Collection;
import java.util.List;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamReadGroupArgs;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MessageListener;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.CompositeCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RStream;
import io.netty.util.Timeout;
import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.Map;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RReliableTopic;

public final class RedissonReliableTopic extends RedissonExpirable implements RReliableTopic
{
    private static final Logger log;
    private final Map<String, Entry> listeners;
    private final String subscriberId;
    private volatile RFuture<Map<StreamMessageId, Map<String, Object>>> readFuture;
    private volatile Timeout timeoutTask;
    private final RStream<String, Object> stream;
    private final AtomicBoolean subscribed;
    private final String timeoutName;
    
    RedissonReliableTopic(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name, String subscriberId) {
        super(codec, commandExecutor, name);
        this.listeners = new ConcurrentHashMap<String, Entry>();
        this.subscribed = new AtomicBoolean();
        this.stream = new RedissonStream<String, Object>(new CompositeCodec(StringCodec.INSTANCE, codec), commandExecutor, name);
        if (subscriberId == null) {
            subscriberId = this.getServiceManager().generateId();
        }
        this.subscriberId = subscriberId;
        this.timeoutName = this.getTimeout(this.getRawName());
    }
    
    RedissonReliableTopic(final CommandAsyncExecutor commandExecutor, final String name, final String subscriberId) {
        this(commandExecutor.getServiceManager().getCfg().getCodec(), commandExecutor, name, subscriberId);
    }
    
    private String getTimeout(final String name) {
        return RedissonObject.suffixName(name, "timeout");
    }
    
    @Override
    public long publish(final Object message) {
        return this.get(this.publishAsync(message));
    }
    
    @Override
    public <M> String addListener(final Class<M> type, final MessageListener<M> listener) {
        return this.get(this.addListenerAsync(type, listener));
    }
    
    @Override
    public void removeListener(final String... listenerIds) {
        this.get(this.removeListenerAsync(listenerIds));
    }
    
    @Override
    public void removeAllListeners() {
        this.get(this.removeAllListenersAsync());
    }
    
    @Override
    public RFuture<Void> removeAllListenersAsync() {
        this.listeners.clear();
        return this.removeSubscriber();
    }
    
    @Override
    public long size() {
        return this.get(this.sizeAsync());
    }
    
    @Override
    public RFuture<Long> sizeAsync() {
        return this.stream.sizeAsync();
    }
    
    @Override
    public int countListeners() {
        return this.listeners.size();
    }
    
    @Override
    public RFuture<Long> publishAsync(final Object message) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_LONG, "redis.call('xadd', KEYS[1], '*', 'm', ARGV[1]); local v = redis.call('xinfo', 'groups', KEYS[1]); return #v;", Arrays.asList(this.getRawName()), this.encode(message));
    }
    
    @Override
    public <M> RFuture<String> addListenerAsync(final Class<M> type, final MessageListener<M> listener) {
        final String id = this.getServiceManager().generateId();
        this.listeners.put(id, new Entry(type, listener));
        if (!this.subscribed.compareAndSet(false, true)) {
            return new CompletableFutureWrapper<String>(id);
        }
        final RFuture<Void> addFuture = this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_VOID, "redis.call('zadd', KEYS[2], ARGV[3], ARGV[2]);redis.call('xgroup', 'create', KEYS[1], ARGV[2], ARGV[1], 'MKSTREAM'); ", Arrays.asList(this.getRawName(), this.timeoutName), StreamMessageId.ALL, this.subscriberId, System.currentTimeMillis() + this.getServiceManager().getCfg().getReliableTopicWatchdogTimeout());
        final CompletionStage<String> f = addFuture.thenApply(r -> {
            this.renewExpiration();
            this.poll(this.subscriberId);
            return id;
        });
        return new CompletableFutureWrapper<String>(f);
    }
    
    private void poll(final String id) {
        final RFuture<Map<StreamMessageId, Map<String, Object>>> f = this.stream.pendingRangeAsync(id, StreamMessageId.MIN, StreamMessageId.MAX, 100);
        final CompletionStage<Map<StreamMessageId, Map<String, Object>>> ff = f.thenCompose(r -> {
            if (!this.subscribed.get()) {
                return CompletableFuture.completedFuture(r);
            }
            else if (r.isEmpty()) {
                return (CompletableFuture<Map>)(this.readFuture = this.stream.readGroupAsync(id, "consumer", StreamReadGroupArgs.neverDelivered().timeout(Duration.ofSeconds(0L))));
            }
            else {
                return CompletableFuture.completedFuture(r);
            }
        });
        ff.whenComplete((res, ex) -> {
            if (ex != null) {
                if (!this.getServiceManager().isShuttingDown(ex)) {
                    if (ex.getCause() == null || !ex.getCause().getMessage().contains("NOGROUP")) {
                        RedissonReliableTopic.log.error("Unable to poll a new element. Subscriber id: {}", (Object)id, (Object)ex.getCause());
                        this.getServiceManager().newTimeout(task -> {
                            if (this.getServiceManager().isShuttingDown()) {
                                return;
                            }
                            this.poll(id);
                        }, 1L, TimeUnit.SECONDS);
                    }
                }
            }
            else {
                final CompletableFuture<Void> done = new CompletableFuture<Void>();
                if (!this.listeners.isEmpty()) {
                    this.getServiceManager().getExecutor().execute(() -> {
                        res.entrySet().iterator();
                        final Iterator iterator;
                        while (iterator.hasNext()) {
                            final Map.Entry<StreamMessageId, Map<String, Object>> entry = iterator.next();
                            final Object m = entry.getValue().get("m");
                            this.listeners.values().forEach(e -> {
                                if (e.getType().isInstance(m)) {
                                    e.getListener().onMessage(this.getRawName(), m);
                                    this.stream.ack(id, entry.getKey());
                                }
                                return;
                            });
                        }
                        done.complete(null);
                        return;
                    });
                }
                else {
                    done.complete(null);
                }
                done.thenAccept(r -> {
                    final long time = System.currentTimeMillis();
                    final RFuture<Boolean> updateFuture = this.commandExecutor.evalWriteAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local expired = redis.call('zrangebyscore', KEYS[2], 0, tonumber(ARGV[2]) - 1); for i, v in ipairs(expired) do redis.call('xgroup', 'destroy', KEYS[1], v); end; local r = redis.call('zscore', KEYS[2], ARGV[1]); local score = 92233720368547758;local groups = redis.call('xinfo', 'groups', KEYS[1]); for i, v in ipairs(groups) do local id1, id2 = string.match(v[8], '(.*)%-(.*)'); score = math.min(tonumber(id1), score); end; score = tostring(score) .. '-0';local range = redis.call('xrange', KEYS[1], score, '+'); if #range == 0 or (#range == 1 and range[1][1] == score) then redis.call('xtrim', KEYS[1], 'maxlen', 0); else redis.call('xtrim', KEYS[1], 'maxlen', #range); end;return r ~= false; ", Arrays.asList(this.getRawName(), this.timeoutName), id, time);
                    updateFuture.whenComplete((re, exc) -> {
                        if (exc != null) {
                            if (!this.getServiceManager().isShuttingDown(exc)) {
                                RedissonReliableTopic.log.error("Unable to update subscriber status", exc);
                            }
                        }
                        else if (re && this.subscribed.get()) {
                            this.poll(id);
                        }
                    });
                });
            }
        });
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        return this.deleteAsync(this.getRawName(), this.timeoutName);
    }
    
    @Override
    public RFuture<Long> sizeInMemoryAsync() {
        return super.sizeInMemoryAsync(Arrays.asList(this.getRawName(), this.timeoutName));
    }
    
    public RFuture<Boolean> copyAsync(final List<Object> keys, final int database, final boolean replace) {
        final String newName = keys.get(1);
        final List<Object> kks = Arrays.asList(this.getRawName(), this.timeoutName, newName, this.getTimeout(newName));
        return super.copyAsync(kks, database, replace);
    }
    
    public RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
        return super.expireAsync(timeToLive, timeUnit, param, this.getRawName(), this.timeoutName);
    }
    
    @Override
    protected RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
        return super.expireAtAsync(timestamp, param, this.getRawName(), this.timeoutName);
    }
    
    @Override
    public RFuture<Boolean> clearExpireAsync() {
        return this.clearExpireAsync(this.getRawName(), this.timeoutName);
    }
    
    @Override
    public RFuture<Void> removeListenerAsync(final String... listenerIds) {
        this.listeners.keySet().removeAll(Arrays.asList(listenerIds));
        if (this.listeners.isEmpty()) {
            return this.removeSubscriber();
        }
        return new CompletableFutureWrapper<Void>((Void)null);
    }
    
    private RFuture<Void> removeSubscriber() {
        this.subscribed.set(false);
        this.readFuture.cancel(false);
        this.timeoutTask.cancel();
        return this.commandExecutor.evalWriteAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_VOID, "redis.call('xgroup', 'destroy', KEYS[1], ARGV[1]); redis.call('zrem', KEYS[2], ARGV[1]); ", Arrays.asList(this.getRawName(), this.timeoutName), this.subscriberId);
    }
    
    @Override
    public int countSubscribers() {
        return this.get(this.countSubscribersAsync());
    }
    
    @Override
    public RFuture<Integer> countSubscribersAsync() {
        return this.commandExecutor.evalReadAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "local v = redis.call('xinfo', 'groups', KEYS[1]); return #v;", Arrays.asList(this.getRawName()), new Object[0]);
    }
    
    private void renewExpiration() {
        this.timeoutTask = this.getServiceManager().newTimeout(t -> {
            if (!this.subscribed.get() || this.getServiceManager().isShuttingDown()) {
                return;
            }
            final RFuture<Boolean> future = this.commandExecutor.evalWriteAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "if redis.call('zscore', KEYS[1], ARGV[2]) == false then return 0; end; redis.call('zadd', KEYS[1], ARGV[1], ARGV[2]); return 1; ", Arrays.asList(this.timeoutName), System.currentTimeMillis() + this.getServiceManager().getCfg().getReliableTopicWatchdogTimeout(), this.subscriberId);
            future.whenComplete((res, e) -> {
                if (e != null) {
                    RedissonReliableTopic.log.error("Can't update reliable topic {} expiration time", (Object)this.getRawName(), (Object)e);
                }
                else if (res) {
                    this.renewExpiration();
                }
            });
        }, this.getServiceManager().getCfg().getReliableTopicWatchdogTimeout() / 3L, TimeUnit.MILLISECONDS);
    }
    
    static {
        log = LoggerFactory.getLogger((Class)RedissonReliableTopic.class);
    }
    
    private static class Entry
    {
        private final Class<?> type;
        private final MessageListener<?> listener;
        
        Entry(final Class<?> type, final MessageListener<?> listener) {
            this.type = type;
            this.listener = listener;
        }
        
        public Class<?> getType() {
            return this.type;
        }
        
        public MessageListener<?> getListener() {
            return this.listener;
        }
    }
}
